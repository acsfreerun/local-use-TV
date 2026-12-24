            package org.brotli.dec;
            
            /* JADX INFO: loaded from: classes.dex */
            final class Decode {
                private static final int CODE_LENGTH_CODES = 18;
                private static final int CODE_LENGTH_REPEAT_CODE = 16;
                private static final int DEFAULT_CODE_LENGTH = 8;
                private static final int DISTANCE_CONTEXT_BITS = 2;
                private static final int HUFFMAN_TABLE_BITS = 8;
                private static final int HUFFMAN_TABLE_MASK = 255;
                private static final int LITERAL_CONTEXT_BITS = 6;
                private static final int NUM_BLOCK_LENGTH_CODES = 26;
                private static final int NUM_DISTANCE_SHORT_CODES = 16;
                private static final int NUM_INSERT_AND_COPY_CODES = 704;
                private static final int NUM_LITERAL_CODES = 256;
                private static final int[] CODE_LENGTH_CODE_ORDER = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
                private static final int[] DISTANCE_SHORT_CODE_INDEX_OFFSET = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
                private static final int[] DISTANCE_SHORT_CODE_VALUE_OFFSET = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
                private static final int[] FIXED_TABLE = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

                Decode() {
                }

                private static void copyUncompressedData(State state) {
                    BitReader bitReader = state.br;
                    byte[] bArr = state.ringBuffer;
                    if (state.metaBlockLength <= 0) {
                        BitReader.reload(bitReader);
                        state.runningState = 1;
                        return;
                    }
                    int iMin = Math.min(state.ringBufferSize - state.pos, state.metaBlockLength);
                    BitReader.copyBytes(bitReader, bArr, state.pos, iMin);
                    state.metaBlockLength -= iMin;
                    state.pos += iMin;
                    if (state.pos != state.ringBufferSize) {
                        BitReader.reload(bitReader);
                        state.runningState = 1;
                    } else {
                        state.nextRunningState = 5;
                        state.bytesToWrite = state.ringBufferSize;
                        state.bytesWritten = 0;
                        state.runningState = 12;
                    }
                }

                private static void decodeBlockTypeAndLength(State state, int i) {
                    int i2;
                    BitReader bitReader = state.br;
                    int[] iArr = state.blockTypeRb;
                    int i3 = i * 2;
                    BitReader.fillBitWindow(bitReader);
                    int symbol = readSymbol(state.blockTypeTrees, i * 1080, bitReader);
                    state.blockLength[i] = readBlockLength(state.blockLenTrees, i * 1080, bitReader);
                    if (symbol == 1) {
                        i2 = iArr[i3 + 1] + 1;
                    } else {
                        i2 = symbol == 0 ? iArr[i3] : symbol - 2;
                    }
                    if (i2 >= state.numBlockTypes[i]) {
                        i2 -= state.numBlockTypes[i];
                    }
                    iArr[i3] = iArr[i3 + 1];
                    iArr[i3 + 1] = i2;
                }

                private static void decodeCommandBlockSwitch(State state) {
                    decodeBlockTypeAndLength(state, 1);
                    state.treeCommandOffset = state.hGroup1.trees[state.blockTypeRb[3]];
                }

                private static int decodeContextMap(int i, byte[] bArr, BitReader bitReader) {
                    BitReader.readMoreInput(bitReader);
                    int iDecodeVarLenUnsignedByte = decodeVarLenUnsignedByte(bitReader) + 1;
                    if (iDecodeVarLenUnsignedByte == 1) {
                        Utils.fillWithZeroes(bArr, 0, i);
                        return iDecodeVarLenUnsignedByte;
                    }
                    int bits = BitReader.readBits(bitReader, 1) == 1 ? BitReader.readBits(bitReader, 4) + 1 : 0;
                    int[] iArr = new int[1080];
                    readHuffmanCode(iDecodeVarLenUnsignedByte + bits, iArr, 0, bitReader);
                    int i2 = 0;
                    while (i2 < i) {
                        BitReader.readMoreInput(bitReader);
                        BitReader.fillBitWindow(bitReader);
                        int symbol = readSymbol(iArr, 0, bitReader);
                        if (symbol == 0) {
                            bArr[i2] = 0;
                            i2++;
                        } else if (symbol <= bits) {
                            for (int bits2 = (1 << symbol) + BitReader.readBits(bitReader, symbol); bits2 != 0; bits2--) {
                                if (i2 >= i) {
                                    throw new BrotliRuntimeException("Corrupted context map");
                                }
                                bArr[i2] = 0;
                                i2++;
                            }
                        } else {
                            bArr[i2] = (byte) (symbol - bits);
                            i2++;
                        }
                    }
                    if (BitReader.readBits(bitReader, 1) == 1) {
                        inverseMoveToFrontTransform(bArr, i);
                    }
                    return iDecodeVarLenUnsignedByte;
                }

                private static void decodeDistanceBlockSwitch(State state) {
                    decodeBlockTypeAndLength(state, 2);
                    state.distContextMapSlice = state.blockTypeRb[5] << 2;
                }

                private static void decodeLiteralBlockSwitch(State state) {
                    decodeBlockTypeAndLength(state, 0);
                    int i = state.blockTypeRb[1];
                    state.contextMapSlice = i << 6;
                    state.literalTreeIndex = state.contextMap[state.contextMapSlice] & 255;
                    state.literalTree = state.hGroup0.trees[state.literalTreeIndex];
                    byte b = state.contextModes[i];
                    state.contextLookupOffset1 = Context.LOOKUP_OFFSETS[b];
                    state.contextLookupOffset2 = Context.LOOKUP_OFFSETS[b + 1];
                }

                private static void decodeMetaBlockLength(BitReader bitReader, State state) {
                    state.inputEnd = BitReader.readBits(bitReader, 1) == 1;
                    state.metaBlockLength = 0;
                    state.isUncompressed = false;
                    state.isMetadata = false;
                    if (!state.inputEnd || BitReader.readBits(bitReader, 1) == 0) {
                        int bits = BitReader.readBits(bitReader, 2) + 4;
                        if (bits == 7) {
                            state.isMetadata = true;
                            if (BitReader.readBits(bitReader, 1) != 0) {
                                throw new BrotliRuntimeException("Corrupted reserved bit");
                            }
                            int bits2 = BitReader.readBits(bitReader, 2);
                            if (bits2 == 0) {
                                return;
                            }
                            for (int i = 0; i < bits2; i++) {
                                int bits3 = BitReader.readBits(bitReader, 8);
                                if (bits3 == 0 && i + 1 == bits2 && bits2 > 1) {
                                    throw new BrotliRuntimeException("Exuberant nibble");
                                }
                                state.metaBlockLength |= bits3 << (i * 8);
                            }
                        } else {
                            for (int i2 = 0; i2 < bits; i2++) {
                                int bits4 = BitReader.readBits(bitReader, 4);
                                if (bits4 == 0 && i2 + 1 == bits && bits > 4) {
                                    throw new BrotliRuntimeException("Exuberant nibble");
                                }
                                state.metaBlockLength |= bits4 << (i2 * 4);
                            }
                        }
                        state.metaBlockLength++;
                        if (state.inputEnd) {
                            return;
                        }
                        state.isUncompressed = BitReader.readBits(bitReader, 1) == 1;
                    }
                }

                private static int decodeVarLenUnsignedByte(BitReader bitReader) {
                    if (BitReader.readBits(bitReader, 1) == 0) {
                        return 0;
                    }
                    int bits = BitReader.readBits(bitReader, 3);
                    if (bits == 0) {
                        return 1;
                    }
                    return BitReader.readBits(bitReader, bits) + (1 << bits);
                }

                /* JADX WARN: Code duplicated, block: B:102:0x02ed  */
                /* JADX WARN: Code duplicated, block: B:105:0x0302  */
                /* JADX WARN: Code duplicated, block: B:108:0x0318  */
                /* JADX WARN: Code duplicated, block: B:116:0x0342  */
                /* JADX WARN: Code duplicated, block: B:161:0x0112 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:162:0x0232 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:163:0x010e A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:164:0x0242 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:165:0x023d A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:166:0x037c A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:167:0x02e9 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:168:0x02e3 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:169:0x0376 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:170:0x0371 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:178:0x0015 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:179:0x0015 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:188:0x01ae A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:189:? A[LOOP:2: B:53:0x0176->B:189:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:192:0x0360 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:193:? A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:194:? A[LOOP:4: B:114:0x033c->B:194:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:195:0x021e A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:46:0x011b  */
                /* JADX WARN: Code duplicated, block: B:49:0x0138  */
                /* JADX WARN: Code duplicated, block: B:53:0x0176 A[LOOP:2: B:53:0x0176->B:189:?, LOOP_START] */
                /* JADX WARN: Code duplicated, block: B:55:0x017c  */
                /* JADX WARN: Code duplicated, block: B:57:0x0185  */
                /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
                /* JADX WARN: Code duplicated, block: B:64:0x01cf  */
                /* JADX WARN: Code duplicated, block: B:66:0x01d8  */
                /* JADX WARN: Code duplicated, block: B:70:0x0229 A[LOOP:5: B:62:0x01c9->B:70:0x0229, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:79:0x0246  */
                /* JADX WARN: Code duplicated, block: B:81:0x0250  */
                /* JADX WARN: Code duplicated, block: B:84:0x026e  */
                /* JADX WARN: Code duplicated, block: B:85:0x0270  */
                /* JADX WARN: Code duplicated, block: B:88:0x0287  */
                /* JADX WARN: Code duplicated, block: B:91:0x02c4  */
                /* JADX WARN: Code duplicated, block: B:93:0x02ca  */
                /* JADX WARN: Code duplicated, block: B:96:0x02d5  */
                static void decompress(State state) {
                    int i;
                    int i2;
                    int i3;
                    int symbol;
                    int i4;
                    int i5;
                    int i6;
                    int i7;
                    int i8;
                    if (state.runningState == 0) {
                        throw new IllegalStateException("Can't decompress until initialized");
                    }
                    if (state.runningState == 11) {
                        throw new IllegalStateException("Can't decompress after close");
                    }
                    BitReader bitReader = state.br;
                    int i9 = state.ringBufferSize - 1;
                    byte[] bArr = state.ringBuffer;
                    while (state.runningState != 10) {
                        switch (state.runningState) {
                            case 1:
                                if (state.metaBlockLength < 0) {
                                    throw new BrotliRuntimeException("Invalid metablock length");
                                }
                                readMetablockInfo(state);
                                i9 = state.ringBufferSize - 1;
                                bArr = state.ringBuffer;
                                break;
                                break;
                            case 2:
                                readMetablockHuffmanCodesAndContextMaps(state);
                                state.runningState = 3;
                                if (state.metaBlockLength <= 0) {
                                    state.runningState = 1;
                                } else {
                                    BitReader.readMoreInput(bitReader);
                                    if (state.blockLength[1] == 0) {
                                        decodeCommandBlockSwitch(state);
                                    }
                                    int[] iArr = state.blockLength;
                                    iArr[1] = iArr[1] - 1;
                                    BitReader.fillBitWindow(bitReader);
                                    int symbol2 = readSymbol(state.hGroup1.codes, state.treeCommandOffset, bitReader);
                                    i8 = symbol2 >>> 6;
                                    state.distanceCode = 0;
                                    if (i8 >= 2) {
                                        i8 -= 2;
                                        state.distanceCode = -1;
                                    }
                                    int i10 = Prefix.INSERT_RANGE_LUT[i8] + ((symbol2 >>> 3) & 7);
                                    int i11 = Prefix.COPY_RANGE_LUT[i8] + (symbol2 & 7);
                                    state.insertLength = Prefix.INSERT_LENGTH_OFFSET[i10] + BitReader.readBits(bitReader, Prefix.INSERT_LENGTH_N_BITS[i10]);
                                    state.copyLength = Prefix.COPY_LENGTH_OFFSET[i11] + BitReader.readBits(bitReader, Prefix.COPY_LENGTH_N_BITS[i11]);
                                    state.j = 0;
                                    state.runningState = 6;
                                    if (state.trivialLiteralContext) {
                                        while (state.j < state.insertLength) {
                                            BitReader.readMoreInput(bitReader);
                                            if (state.blockLength[0] == 0) {
                                                decodeLiteralBlockSwitch(state);
                                            }
                                            int[] iArr2 = state.blockLength;
                                            iArr2[0] = iArr2[0] - 1;
                                            BitReader.fillBitWindow(bitReader);
                                            bArr[state.pos] = (byte) readSymbol(state.hGroup0.codes, state.literalTree, bitReader);
                                            state.j++;
                                            i7 = state.pos;
                                            state.pos = i7 + 1;
                                            if (i7 == i9) {
                                                state.nextRunningState = 6;
                                                state.bytesToWrite = state.ringBufferSize;
                                                state.bytesWritten = 0;
                                                state.runningState = 12;
                                            }
                                        }
                                    } else {
                                        symbol = bArr[(state.pos - 1) & i9] & 255;
                                        i4 = bArr[(state.pos - 2) & i9] & 255;
                                        while (state.j < state.insertLength) {
                                            BitReader.readMoreInput(bitReader);
                                            if (state.blockLength[0] == 0) {
                                                decodeLiteralBlockSwitch(state);
                                            }
                                            int i12 = state.contextMap[state.contextMapSlice + (Context.LOOKUP[state.contextLookupOffset1 + symbol] | Context.LOOKUP[state.contextLookupOffset2 + i4])] & 255;
                                            int[] iArr3 = state.blockLength;
                                            iArr3[0] = iArr3[0] - 1;
                                            i4 = symbol;
                                            BitReader.fillBitWindow(bitReader);
                                            symbol = readSymbol(state.hGroup0.codes, state.hGroup0.trees[i12], bitReader);
                                            bArr[state.pos] = (byte) symbol;
                                            state.j++;
                                            i5 = state.pos;
                                            state.pos = i5 + 1;
                                            if (i5 == i9) {
                                                state.nextRunningState = 6;
                                                state.bytesToWrite = state.ringBufferSize;
                                                state.bytesWritten = 0;
                                                state.runningState = 12;
                                            }
                                        }
                                    }
                                    if (state.runningState != 6) {
                                        continue;
                                    } else {
                                        state.metaBlockLength -= state.insertLength;
                                        if (state.metaBlockLength <= 0) {
                                            state.runningState = 3;
                                        } else {
                                            if (state.distanceCode < 0) {
                                                BitReader.readMoreInput(bitReader);
                                                if (state.blockLength[2] == 0) {
                                                    decodeDistanceBlockSwitch(state);
                                                }
                                                int[] iArr4 = state.blockLength;
                                                iArr4[2] = iArr4[2] - 1;
                                                BitReader.fillBitWindow(bitReader);
                                                int[] iArr5 = state.hGroup2.codes;
                                                int[] iArr6 = state.hGroup2.trees;
                                                byte[] bArr2 = state.distContextMap;
                                                int i13 = state.distContextMapSlice;
                                                if (state.copyLength > 4) {
                                                    i6 = 3;
                                                } else {
                                                    i6 = state.copyLength - 2;
                                                }
                                                state.distanceCode = readSymbol(iArr5, iArr6[bArr2[i13 + i6] & 255], bitReader);
                                                if (state.distanceCode >= state.numDirectDistanceCodes) {
                                                    state.distanceCode -= state.numDirectDistanceCodes;
                                                    int i14 = state.distanceCode & state.distancePostfixMask;
                                                    state.distanceCode >>>= state.distancePostfixBits;
                                                    int i15 = (state.distanceCode >>> 1) + 1;
                                                    state.distanceCode = state.numDirectDistanceCodes + i14 + ((BitReader.readBits(bitReader, i15) + ((((state.distanceCode & 1) + 2) << i15) - 4)) << state.distancePostfixBits);
                                                }
                                            }
                                            state.distance = translateShortCodes(state.distanceCode, state.distRb, state.distRbIdx);
                                            if (state.distance < 0) {
                                                throw new BrotliRuntimeException("Negative distance");
                                            }
                                            if (state.maxDistance != state.maxBackwardDistance || state.pos >= state.maxBackwardDistance) {
                                                state.maxDistance = state.maxBackwardDistance;
                                            } else {
                                                state.maxDistance = state.pos;
                                            }
                                            state.copyDst = state.pos;
                                            if (state.distance > state.maxDistance) {
                                                state.runningState = 9;
                                            } else {
                                                if (state.distanceCode > 0) {
                                                    state.distRb[state.distRbIdx & 3] = state.distance;
                                                    state.distRbIdx++;
                                                }
                                                if (state.copyLength > state.metaBlockLength) {
                                                    throw new BrotliRuntimeException("Invalid backward reference");
                                                }
                                                state.j = 0;
                                                state.runningState = 7;
                                                i = (state.pos - state.distance) & i9;
                                                int i16 = state.pos;
                                                i2 = state.copyLength - state.j;
                                                if (i + i2 < i9 || i16 + i2 >= i9) {
                                                    while (state.j < state.copyLength) {
                                                        bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                                        state.metaBlockLength--;
                                                        state.j++;
                                                        i3 = state.pos;
                                                        state.pos = i3 + 1;
                                                        if (i3 == i9) {
                                                            state.nextRunningState = 7;
                                                            state.bytesToWrite = state.ringBufferSize;
                                                            state.bytesWritten = 0;
                                                            state.runningState = 12;
                                                        }
                                                    }
                                                } else {
                                                    int i17 = 0;
                                                    while (i17 < i2) {
                                                        bArr[i16] = bArr[i];
                                                        i17++;
                                                        i16++;
                                                        i++;
                                                    }
                                                    state.j += i2;
                                                    state.metaBlockLength -= i2;
                                                    state.pos += i2;
                                                }
                                                if (state.runningState == 7) {
                                                    state.runningState = 3;
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 3:
                                if (state.metaBlockLength <= 0) {
                                    state.runningState = 1;
                                } else {
                                    BitReader.readMoreInput(bitReader);
                                    if (state.blockLength[1] == 0) {
                                        decodeCommandBlockSwitch(state);
                                    }
                                    int[] iArr7 = state.blockLength;
                                    iArr7[1] = iArr7[1] - 1;
                                    BitReader.fillBitWindow(bitReader);
                                    int symbol3 = readSymbol(state.hGroup1.codes, state.treeCommandOffset, bitReader);
                                    i8 = symbol3 >>> 6;
                                    state.distanceCode = 0;
                                    if (i8 >= 2) {
                                        i8 -= 2;
                                        state.distanceCode = -1;
                                    }
                                    int i18 = Prefix.INSERT_RANGE_LUT[i8] + ((symbol3 >>> 3) & 7);
                                    int i19 = Prefix.COPY_RANGE_LUT[i8] + (symbol3 & 7);
                                    state.insertLength = Prefix.INSERT_LENGTH_OFFSET[i18] + BitReader.readBits(bitReader, Prefix.INSERT_LENGTH_N_BITS[i18]);
                                    state.copyLength = Prefix.COPY_LENGTH_OFFSET[i19] + BitReader.readBits(bitReader, Prefix.COPY_LENGTH_N_BITS[i19]);
                                    state.j = 0;
                                    state.runningState = 6;
                                    if (state.trivialLiteralContext) {
                                        while (state.j < state.insertLength) {
                                            BitReader.readMoreInput(bitReader);
                                            if (state.blockLength[0] == 0) {
                                                decodeLiteralBlockSwitch(state);
                                            }
                                            int[] iArr8 = state.blockLength;
                                            iArr8[0] = iArr8[0] - 1;
                                            BitReader.fillBitWindow(bitReader);
                                            bArr[state.pos] = (byte) readSymbol(state.hGroup0.codes, state.literalTree, bitReader);
                                            state.j++;
                                            i7 = state.pos;
                                            state.pos = i7 + 1;
                                            if (i7 == i9) {
                                                state.nextRunningState = 6;
                                                state.bytesToWrite = state.ringBufferSize;
                                                state.bytesWritten = 0;
                                                state.runningState = 12;
                                            }
                                        }
                                    } else {
                                        symbol = bArr[(state.pos - 1) & i9] & 255;
                                        i4 = bArr[(state.pos - 2) & i9] & 255;
                                        while (state.j < state.insertLength) {
                                            BitReader.readMoreInput(bitReader);
                                            if (state.blockLength[0] == 0) {
                                                decodeLiteralBlockSwitch(state);
                                            }
                                            int i110 = state.contextMap[state.contextMapSlice + (Context.LOOKUP[state.contextLookupOffset1 + symbol] | Context.LOOKUP[state.contextLookupOffset2 + i4])] & 255;
                                            int[] iArr9 = state.blockLength;
                                            iArr9[0] = iArr9[0] - 1;
                                            i4 = symbol;
                                            BitReader.fillBitWindow(bitReader);
                                            symbol = readSymbol(state.hGroup0.codes, state.hGroup0.trees[i110], bitReader);
                                            bArr[state.pos] = (byte) symbol;
                                            state.j++;
                                            i5 = state.pos;
                                            state.pos = i5 + 1;
                                            if (i5 == i9) {
                                                state.nextRunningState = 6;
                                                state.bytesToWrite = state.ringBufferSize;
                                                state.bytesWritten = 0;
                                                state.runningState = 12;
                                            }
                                        }
                                    }
                                    if (state.runningState != 6) {
                                        continue;
                                    } else {
                                        state.metaBlockLength -= state.insertLength;
                                        if (state.metaBlockLength <= 0) {
                                            state.runningState = 3;
                                        } else {
                                            if (state.distanceCode < 0) {
                                                BitReader.readMoreInput(bitReader);
                                                if (state.blockLength[2] == 0) {
                                                    decodeDistanceBlockSwitch(state);
                                                }
                                                int[] iArr10 = state.blockLength;
                                                iArr10[2] = iArr10[2] - 1;
                                                BitReader.fillBitWindow(bitReader);
                                                int[] iArr11 = state.hGroup2.codes;
                                                int[] iArr12 = state.hGroup2.trees;
                                                byte[] bArr3 = state.distContextMap;
                                                int i111 = state.distContextMapSlice;
                                                if (state.copyLength > 4) {
                                                    i6 = 3;
                                                } else {
                                                    i6 = state.copyLength - 2;
                                                }
                                                state.distanceCode = readSymbol(iArr11, iArr12[bArr3[i111 + i6] & 255], bitReader);
                                                if (state.distanceCode >= state.numDirectDistanceCodes) {
                                                    state.distanceCode -= state.numDirectDistanceCodes;
                                                    int i112 = state.distanceCode & state.distancePostfixMask;
                                                    state.distanceCode >>>= state.distancePostfixBits;
                                                    int i113 = (state.distanceCode >>> 1) + 1;
                                                    state.distanceCode = state.numDirectDistanceCodes + i112 + ((BitReader.readBits(bitReader, i113) + ((((state.distanceCode & 1) + 2) << i113) - 4)) << state.distancePostfixBits);
                                                }
                                            }
                                            state.distance = translateShortCodes(state.distanceCode, state.distRb, state.distRbIdx);
                                            if (state.distance < 0) {
                                                throw new BrotliRuntimeException("Negative distance");
                                            }
                                            if (state.maxDistance != state.maxBackwardDistance) {
                                                state.maxDistance = state.maxBackwardDistance;
                                            } else {
                                                state.maxDistance = state.maxBackwardDistance;
                                            }
                                            state.copyDst = state.pos;
                                            if (state.distance > state.maxDistance) {
                                                state.runningState = 9;
                                            } else {
                                                if (state.distanceCode > 0) {
                                                    state.distRb[state.distRbIdx & 3] = state.distance;
                                                    state.distRbIdx++;
                                                }
                                                if (state.copyLength > state.metaBlockLength) {
                                                    throw new BrotliRuntimeException("Invalid backward reference");
                                                }
                                                state.j = 0;
                                                state.runningState = 7;
                                                i = (state.pos - state.distance) & i9;
                                                int i114 = state.pos;
                                                i2 = state.copyLength - state.j;
                                                if (i + i2 < i9) {
                                                    while (state.j < state.copyLength) {
                                                        bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                                        state.metaBlockLength--;
                                                        state.j++;
                                                        i3 = state.pos;
                                                        state.pos = i3 + 1;
                                                        if (i3 == i9) {
                                                            state.nextRunningState = 7;
                                                            state.bytesToWrite = state.ringBufferSize;
                                                            state.bytesWritten = 0;
                                                            state.runningState = 12;
                                                        }
                                                    }
                                                } else {
                                                    while (state.j < state.copyLength) {
                                                        bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                                        state.metaBlockLength--;
                                                        state.j++;
                                                        i3 = state.pos;
                                                        state.pos = i3 + 1;
                                                        if (i3 == i9) {
                                                            state.nextRunningState = 7;
                                                            state.bytesToWrite = state.ringBufferSize;
                                                            state.bytesWritten = 0;
                                                            state.runningState = 12;
                                                        }
                                                    }
                                                }
                                                if (state.runningState == 7) {
                                                    state.runningState = 3;
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 4:
                                while (state.metaBlockLength > 0) {
                                    BitReader.readMoreInput(bitReader);
                                    BitReader.readBits(bitReader, 8);
                                    state.metaBlockLength--;
                                }
                                state.runningState = 1;
                                break;
                            case 5:
                                copyUncompressedData(state);
                                break;
                            case 6:
                                if (state.trivialLiteralContext) {
                                    while (state.j < state.insertLength) {
                                        BitReader.readMoreInput(bitReader);
                                        if (state.blockLength[0] == 0) {
                                            decodeLiteralBlockSwitch(state);
                                        }
                                        int[] iArr13 = state.blockLength;
                                        iArr13[0] = iArr13[0] - 1;
                                        BitReader.fillBitWindow(bitReader);
                                        bArr[state.pos] = (byte) readSymbol(state.hGroup0.codes, state.literalTree, bitReader);
                                        state.j++;
                                        i7 = state.pos;
                                        state.pos = i7 + 1;
                                        if (i7 == i9) {
                                            state.nextRunningState = 6;
                                            state.bytesToWrite = state.ringBufferSize;
                                            state.bytesWritten = 0;
                                            state.runningState = 12;
                                        }
                                    }
                                } else {
                                    symbol = bArr[(state.pos - 1) & i9] & 255;
                                    i4 = bArr[(state.pos - 2) & i9] & 255;
                                    while (state.j < state.insertLength) {
                                        BitReader.readMoreInput(bitReader);
                                        if (state.blockLength[0] == 0) {
                                            decodeLiteralBlockSwitch(state);
                                        }
                                        int i115 = state.contextMap[state.contextMapSlice + (Context.LOOKUP[state.contextLookupOffset1 + symbol] | Context.LOOKUP[state.contextLookupOffset2 + i4])] & 255;
                                        int[] iArr14 = state.blockLength;
                                        iArr14[0] = iArr14[0] - 1;
                                        i4 = symbol;
                                        BitReader.fillBitWindow(bitReader);
                                        symbol = readSymbol(state.hGroup0.codes, state.hGroup0.trees[i115], bitReader);
                                        bArr[state.pos] = (byte) symbol;
                                        state.j++;
                                        i5 = state.pos;
                                        state.pos = i5 + 1;
                                        if (i5 == i9) {
                                            state.nextRunningState = 6;
                                            state.bytesToWrite = state.ringBufferSize;
                                            state.bytesWritten = 0;
                                            state.runningState = 12;
                                        }
                                    }
                                }
                                if (state.runningState != 6) {
                                    continue;
                                } else {
                                    state.metaBlockLength -= state.insertLength;
                                    if (state.metaBlockLength <= 0) {
                                        state.runningState = 3;
                                    } else {
                                        if (state.distanceCode < 0) {
                                            BitReader.readMoreInput(bitReader);
                                            if (state.blockLength[2] == 0) {
                                                decodeDistanceBlockSwitch(state);
                                            }
                                            int[] iArr15 = state.blockLength;
                                            iArr15[2] = iArr15[2] - 1;
                                            BitReader.fillBitWindow(bitReader);
                                            int[] iArr16 = state.hGroup2.codes;
                                            int[] iArr17 = state.hGroup2.trees;
                                            byte[] bArr4 = state.distContextMap;
                                            int i116 = state.distContextMapSlice;
                                            if (state.copyLength > 4) {
                                                i6 = 3;
                                            } else {
                                                i6 = state.copyLength - 2;
                                            }
                                            state.distanceCode = readSymbol(iArr16, iArr17[bArr4[i116 + i6] & 255], bitReader);
                                            if (state.distanceCode >= state.numDirectDistanceCodes) {
                                                state.distanceCode -= state.numDirectDistanceCodes;
                                                int i117 = state.distanceCode & state.distancePostfixMask;
                                                state.distanceCode >>>= state.distancePostfixBits;
                                                int i118 = (state.distanceCode >>> 1) + 1;
                                                state.distanceCode = state.numDirectDistanceCodes + i117 + ((BitReader.readBits(bitReader, i118) + ((((state.distanceCode & 1) + 2) << i118) - 4)) << state.distancePostfixBits);
                                            }
                                        }
                                        state.distance = translateShortCodes(state.distanceCode, state.distRb, state.distRbIdx);
                                        if (state.distance < 0) {
                                            throw new BrotliRuntimeException("Negative distance");
                                        }
                                        if (state.maxDistance != state.maxBackwardDistance) {
                                            state.maxDistance = state.maxBackwardDistance;
                                        } else {
                                            state.maxDistance = state.maxBackwardDistance;
                                        }
                                        state.copyDst = state.pos;
                                        if (state.distance > state.maxDistance) {
                                            state.runningState = 9;
                                        } else {
                                            if (state.distanceCode > 0) {
                                                state.distRb[state.distRbIdx & 3] = state.distance;
                                                state.distRbIdx++;
                                            }
                                            if (state.copyLength > state.metaBlockLength) {
                                                throw new BrotliRuntimeException("Invalid backward reference");
                                            }
                                            state.j = 0;
                                            state.runningState = 7;
                                            i = (state.pos - state.distance) & i9;
                                            int i119 = state.pos;
                                            i2 = state.copyLength - state.j;
                                            if (i + i2 < i9) {
                                                while (state.j < state.copyLength) {
                                                    bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                                    state.metaBlockLength--;
                                                    state.j++;
                                                    i3 = state.pos;
                                                    state.pos = i3 + 1;
                                                    if (i3 == i9) {
                                                        state.nextRunningState = 7;
                                                        state.bytesToWrite = state.ringBufferSize;
                                                        state.bytesWritten = 0;
                                                        state.runningState = 12;
                                                    }
                                                }
                                            } else {
                                                while (state.j < state.copyLength) {
                                                    bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                                    state.metaBlockLength--;
                                                    state.j++;
                                                    i3 = state.pos;
                                                    state.pos = i3 + 1;
                                                    if (i3 == i9) {
                                                        state.nextRunningState = 7;
                                                        state.bytesToWrite = state.ringBufferSize;
                                                        state.bytesWritten = 0;
                                                        state.runningState = 12;
                                                    }
                                                }
                                            }
                                            if (state.runningState == 7) {
                                                state.runningState = 3;
                                            }
                                        }
                                    }
                                }
                                break;
                            case 7:
                                i = (state.pos - state.distance) & i9;
                                int i1110 = state.pos;
                                i2 = state.copyLength - state.j;
                                if (i + i2 < i9) {
                                    while (state.j < state.copyLength) {
                                        bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                        state.metaBlockLength--;
                                        state.j++;
                                        i3 = state.pos;
                                        state.pos = i3 + 1;
                                        if (i3 == i9) {
                                            state.nextRunningState = 7;
                                            state.bytesToWrite = state.ringBufferSize;
                                            state.bytesWritten = 0;
                                            state.runningState = 12;
                                        }
                                    }
                                } else {
                                    while (state.j < state.copyLength) {
                                        bArr[state.pos] = bArr[(state.pos - state.distance) & i9];
                                        state.metaBlockLength--;
                                        state.j++;
                                        i3 = state.pos;
                                        state.pos = i3 + 1;
                                        if (i3 == i9) {
                                            state.nextRunningState = 7;
                                            state.bytesToWrite = state.ringBufferSize;
                                            state.bytesWritten = 0;
                                            state.runningState = 12;
                                        }
                                    }
                                }
                                if (state.runningState == 7) {
                                    state.runningState = 3;
                                }
                                break;
                            case 8:
                                System.arraycopy(bArr, state.ringBufferSize, bArr, 0, state.copyDst - state.ringBufferSize);
                                state.runningState = 3;
                                break;
                            case 9:
                                if (state.copyLength < 4 || state.copyLength > 24) {
                                    throw new BrotliRuntimeException("Invalid backward reference");
                                }
                                int i20 = Dictionary.OFFSETS_BY_LENGTH[state.copyLength];
                                int i21 = (state.distance - state.maxDistance) - 1;
                                int i22 = Dictionary.SIZE_BITS_BY_LENGTH[state.copyLength];
                                int i23 = i21 >>> i22;
                                int i24 = i20 + (state.copyLength * (i21 & ((1 << i22) - 1)));
                                if (i23 >= Transform.TRANSFORMS.length) {
                                    throw new BrotliRuntimeException("Invalid backward reference");
                                }
                                int iTransformDictionaryWord = Transform.transformDictionaryWord(bArr, state.copyDst, Dictionary.getData(), i24, state.copyLength, Transform.TRANSFORMS[i23]);
                                state.copyDst += iTransformDictionaryWord;
                                state.pos += iTransformDictionaryWord;
                                state.metaBlockLength -= iTransformDictionaryWord;
                                if (state.copyDst >= state.ringBufferSize) {
                                    state.nextRunningState = 8;
                                    state.bytesToWrite = state.ringBufferSize;
                                    state.bytesWritten = 0;
                                    state.runningState = 12;
                                } else {
                                    state.runningState = 3;
                                }
                                break;
                                break;
                            case 10:
                            case 11:
                            default:
                                throw new BrotliRuntimeException("Unexpected state " + state.runningState);
                            case 12:
                                if (!writeRingBuffer(state)) {
                                    return;
                                }
                                if (state.pos >= state.maxBackwardDistance) {
                                    state.maxDistance = state.maxBackwardDistance;
                                }
                                state.pos &= i9;
                                state.runningState = state.nextRunningState;
                                break;
                        }
                    }
                    if (state.runningState == 10) {
                        if (state.metaBlockLength < 0) {
                            throw new BrotliRuntimeException("Invalid metablock length");
                        }
                        BitReader.jumpToByteBoundary(bitReader);
                        BitReader.checkHealth(state.br, true);
                    }
                }

                private static void inverseMoveToFrontTransform(byte[] bArr, int i) {
                    int[] iArr = new int[NUM_LITERAL_CODES];
                    for (int i2 = 0; i2 < NUM_LITERAL_CODES; i2++) {
                        iArr[i2] = i2;
                    }
                    for (int i3 = 0; i3 < i; i3++) {
                        int i4 = bArr[i3] & 255;
                        bArr[i3] = (byte) iArr[i4];
                        if (i4 != 0) {
                            moveToFront(iArr, i4);
                        }
                    }
                }

                private static void maybeReallocateRingBuffer(State state) {
                    int i = state.maxRingBufferSize;
                    if (i > state.expectedTotalSize) {
                        while ((i >> 1) > ((int) state.expectedTotalSize) + state.customDictionary.length) {
                            i >>= 1;
                        }
                        if (!state.inputEnd && i < 16384 && state.maxRingBufferSize >= 16384) {
                            i = BrotliInputStream.DEFAULT_INTERNAL_BUFFER_SIZE;
                        }
                    }
                    if (i <= state.ringBufferSize) {
                        return;
                    }
                    byte[] bArr = new byte[i + 37];
                    if (state.ringBuffer != null) {
                        System.arraycopy(state.ringBuffer, 0, bArr, 0, state.ringBufferSize);
                    } else if (state.customDictionary.length != 0) {
                        int length = state.customDictionary.length;
                        int i2 = 0;
                        if (length > state.maxBackwardDistance) {
                            i2 = length - state.maxBackwardDistance;
                            length = state.maxBackwardDistance;
                        }
                        System.arraycopy(state.customDictionary, i2, bArr, 0, length);
                        state.pos = length;
                        state.bytesToIgnore = length;
                    }
                    state.ringBuffer = bArr;
                    state.ringBufferSize = i;
                }

                private static void moveToFront(int[] iArr, int i) {
                    int i2 = iArr[i];
                    while (i > 0) {
                        iArr[i] = iArr[i - 1];
                        i--;
                    }
                    iArr[0] = i2;
                }

                private static int readBlockLength(int[] iArr, int i, BitReader bitReader) {
                    BitReader.fillBitWindow(bitReader);
                    int symbol = readSymbol(iArr, i, bitReader);
                    return Prefix.BLOCK_LENGTH_OFFSET[symbol] + BitReader.readBits(bitReader, Prefix.BLOCK_LENGTH_N_BITS[symbol]);
                }

                static void readHuffmanCode(int i, int[] iArr, int i2, BitReader bitReader) {
                    boolean z = true;
                    BitReader.readMoreInput(bitReader);
                    int[] iArr2 = new int[i];
                    int bits = BitReader.readBits(bitReader, 2);
                    boolean z2 = false;
                    if (bits == 1) {
                        int i3 = i - 1;
                        int i4 = 0;
                        int[] iArr3 = new int[4];
                        int bits2 = BitReader.readBits(bitReader, 2) + 1;
                        while (i3 != 0) {
                            i3 >>= 1;
                            i4++;
                        }
                        for (int i5 = 0; i5 < bits2; i5++) {
                            iArr3[i5] = BitReader.readBits(bitReader, i4) % i;
                            iArr2[iArr3[i5]] = 2;
                        }
                        iArr2[iArr3[0]] = 1;
                        switch (bits2) {
                            case 1:
                                break;
                            case 2:
                                z = iArr3[0] != iArr3[1];
                                iArr2[iArr3[1]] = 1;
                                break;
                            case 3:
                                if (iArr3[0] != iArr3[1] && iArr3[0] != iArr3[2] && iArr3[1] != iArr3[2]) {
                                    z2 = true;
                                }
                                z = z2;
                                break;
                            default:
                                z = (iArr3[0] == iArr3[1] || iArr3[0] == iArr3[2] || iArr3[0] == iArr3[3] || iArr3[1] == iArr3[2] || iArr3[1] == iArr3[3] || iArr3[2] == iArr3[3]) ? false : true;
                                if (BitReader.readBits(bitReader, 1) == 1) {
                                    iArr2[iArr3[2]] = 3;
                                    iArr2[iArr3[3]] = 3;
                                } else {
                                    iArr2[iArr3[0]] = 2;
                                }
                                break;
                        }
                    } else {
                        int[] iArr4 = new int[18];
                        int i6 = 32;
                        int i7 = 0;
                        for (int i8 = bits; i8 < 18 && i6 > 0; i8++) {
                            int i9 = CODE_LENGTH_CODE_ORDER[i8];
                            BitReader.fillBitWindow(bitReader);
                            int i10 = ((int) (bitReader.accumulator >>> bitReader.bitOffset)) & 15;
                            int i11 = bitReader.bitOffset;
                            int[] iArr5 = FIXED_TABLE;
                            bitReader.bitOffset = i11 + (iArr5[i10] >> 16);
                            int i12 = iArr5[i10] & 65535;
                            iArr4[i9] = i12;
                            if (i12 != 0) {
                                i6 -= 32 >> i12;
                                i7++;
                            }
                        }
                        z = i7 == 1 || i6 == 0;
                        readHuffmanCodeLengths(iArr4, i, iArr2, bitReader);
                    }
                    if (!z) {
                        throw new BrotliRuntimeException("Can't readHuffmanCode");
                    }
                    Huffman.buildHuffmanTable(iArr, i2, 8, iArr2, i);
                }

                private static void readHuffmanCodeLengths(int[] iArr, int i, int[] iArr2, BitReader bitReader) {
                    int i2 = 0;
                    int i3 = 8;
                    int bits = 0;
                    int i4 = 0;
                    int i5 = 32768;
                    int[] iArr3 = new int[32];
                    Huffman.buildHuffmanTable(iArr3, 0, 5, iArr, 18);
                    while (i2 < i && i5 > 0) {
                        BitReader.readMoreInput(bitReader);
                        BitReader.fillBitWindow(bitReader);
                        int i6 = ((int) (bitReader.accumulator >>> bitReader.bitOffset)) & 31;
                        bitReader.bitOffset += iArr3[i6] >> 16;
                        int i7 = iArr3[i6] & 65535;
                        if (i7 < 16) {
                            bits = 0;
                            int i8 = i2 + 1;
                            iArr2[i2] = i7;
                            if (i7 != 0) {
                                i5 -= 32768 >> i7;
                                i3 = i7;
                                i2 = i8;
                            } else {
                                i2 = i8;
                            }
                        } else {
                            int i9 = i7 - 14;
                            int i10 = i7 == 16 ? i3 : 0;
                            if (i4 != i10) {
                                bits = 0;
                                i4 = i10;
                            }
                            int i11 = bits;
                            if (bits > 0) {
                                bits = (bits - 2) << i9;
                            }
                            bits += BitReader.readBits(bitReader, i9) + 3;
                            int i12 = bits - i11;
                            if (i2 + i12 > i) {
                                throw new BrotliRuntimeException("symbol + repeatDelta > numSymbols");
                            }
                            int i13 = 0;
                            while (i13 < i12) {
                                iArr2[i2] = i4;
                                i13++;
                                i2++;
                            }
                            if (i4 != 0) {
                                i5 -= i12 << (15 - i4);
                            }
                        }
                    }
                    if (i5 != 0) {
                        throw new BrotliRuntimeException("Unused space");
                    }
                    Utils.fillWithZeroes(iArr2, i2, i - i2);
                }

                private static void readMetablockHuffmanCodesAndContextMaps(State state) {
                    BitReader bitReader = state.br;
                    for (int i = 0; i < 3; i++) {
                        state.numBlockTypes[i] = decodeVarLenUnsignedByte(bitReader) + 1;
                        state.blockLength[i] = 268435456;
                        if (state.numBlockTypes[i] > 1) {
                            readHuffmanCode(state.numBlockTypes[i] + 2, state.blockTypeTrees, i * 1080, bitReader);
                            readHuffmanCode(26, state.blockLenTrees, i * 1080, bitReader);
                            state.blockLength[i] = readBlockLength(state.blockLenTrees, i * 1080, bitReader);
                        }
                    }
                    BitReader.readMoreInput(bitReader);
                    state.distancePostfixBits = BitReader.readBits(bitReader, 2);
                    state.numDirectDistanceCodes = (BitReader.readBits(bitReader, 4) << state.distancePostfixBits) + 16;
                    state.distancePostfixMask = (1 << state.distancePostfixBits) - 1;
                    int i2 = state.numDirectDistanceCodes + (48 << state.distancePostfixBits);
                    state.contextModes = new byte[state.numBlockTypes[0]];
                    int i3 = 0;
                    while (i3 < state.numBlockTypes[0]) {
                        int iMin = Math.min(i3 + 96, state.numBlockTypes[0]);
                        while (i3 < iMin) {
                            state.contextModes[i3] = (byte) (BitReader.readBits(bitReader, 2) << 1);
                            i3++;
                        }
                        BitReader.readMoreInput(bitReader);
                    }
                    state.contextMap = new byte[state.numBlockTypes[0] << 6];
                    int iDecodeContextMap = decodeContextMap(state.numBlockTypes[0] << 6, state.contextMap, bitReader);
                    state.trivialLiteralContext = true;
                    for (int i4 = 0; i4 < (state.numBlockTypes[0] << 6); i4++) {
                        if (state.contextMap[i4] != (i4 >> 6)) {
                            state.trivialLiteralContext = false;
                            break;
                        }
                    }
                    state.distContextMap = new byte[state.numBlockTypes[2] << 2];
                    int iDecodeContextMap2 = decodeContextMap(state.numBlockTypes[2] << 2, state.distContextMap, bitReader);
                    HuffmanTreeGroup.init(state.hGroup0, NUM_LITERAL_CODES, iDecodeContextMap);
                    HuffmanTreeGroup.init(state.hGroup1, NUM_INSERT_AND_COPY_CODES, state.numBlockTypes[1]);
                    HuffmanTreeGroup.init(state.hGroup2, i2, iDecodeContextMap2);
                    HuffmanTreeGroup.decode(state.hGroup0, bitReader);
                    HuffmanTreeGroup.decode(state.hGroup1, bitReader);
                    HuffmanTreeGroup.decode(state.hGroup2, bitReader);
                    state.contextMapSlice = 0;
                    state.distContextMapSlice = 0;
                    state.contextLookupOffset1 = Context.LOOKUP_OFFSETS[state.contextModes[0]];
                    state.contextLookupOffset2 = Context.LOOKUP_OFFSETS[state.contextModes[0] + 1];
                    state.literalTreeIndex = 0;
                    state.literalTree = state.hGroup0.trees[0];
                    state.treeCommandOffset = state.hGroup1.trees[0];
                    int[] iArr = state.blockTypeRb;
                    int[] iArr2 = state.blockTypeRb;
                    state.blockTypeRb[4] = 1;
                    iArr2[2] = 1;
                    iArr[0] = 1;
                    int[] iArr3 = state.blockTypeRb;
                    int[] iArr4 = state.blockTypeRb;
                    state.blockTypeRb[5] = 0;
                    iArr4[3] = 0;
                    iArr3[1] = 0;
                }

                private static void readMetablockInfo(State state) {
                    BitReader bitReader = state.br;
                    if (state.inputEnd) {
                        state.nextRunningState = 10;
                        state.bytesToWrite = state.pos;
                        state.bytesWritten = 0;
                        state.runningState = 12;
                        return;
                    }
                    state.hGroup0.codes = null;
                    state.hGroup0.trees = null;
                    state.hGroup1.codes = null;
                    state.hGroup1.trees = null;
                    state.hGroup2.codes = null;
                    state.hGroup2.trees = null;
                    BitReader.readMoreInput(bitReader);
                    decodeMetaBlockLength(bitReader, state);
                    if (state.metaBlockLength != 0 || state.isMetadata) {
                        if (state.isUncompressed || state.isMetadata) {
                            BitReader.jumpToByteBoundary(bitReader);
                            state.runningState = state.isMetadata ? 4 : 5;
                        } else {
                            state.runningState = 2;
                        }
                        if (state.isMetadata) {
                            return;
                        }
                        state.expectedTotalSize += (long) state.metaBlockLength;
                        if (state.ringBufferSize < state.maxRingBufferSize) {
                            maybeReallocateRingBuffer(state);
                        }
                    }
                }

                private static int readSymbol(int[] iArr, int i, BitReader bitReader) {
                    int i2 = (int) (bitReader.accumulator >>> bitReader.bitOffset);
                    int i3 = i + (i2 & HUFFMAN_TABLE_MASK);
                    int i4 = iArr[i3] >> 16;
                    int i5 = iArr[i3] & 65535;
                    if (i4 <= 8) {
                        bitReader.bitOffset += i4;
                        return i5;
                    }
                    int i6 = i3 + i5 + ((i2 & ((1 << i4) - 1)) >>> 8);
                    bitReader.bitOffset += (iArr[i6] >> 16) + 8;
                    return 65535 & iArr[i6];
                }

                static void setCustomDictionary(State state, byte[] bArr) {
                    state.customDictionary = bArr == null ? new byte[0] : bArr;
                }

                private static int translateShortCodes(int i, int[] iArr, int i2) {
                    return i < 16 ? iArr[(i2 + DISTANCE_SHORT_CODE_INDEX_OFFSET[i]) & 3] + DISTANCE_SHORT_CODE_VALUE_OFFSET[i] : (i - 16) + 1;
                }

                private static boolean writeRingBuffer(State state) {
                    if (state.bytesToIgnore != 0) {
                        state.bytesWritten += state.bytesToIgnore;
                        state.bytesToIgnore = 0;
                    }
                    int iMin = Math.min(state.outputLength - state.outputUsed, state.bytesToWrite - state.bytesWritten);
                    if (iMin != 0) {
                        System.arraycopy(state.ringBuffer, state.bytesWritten, state.output, state.outputOffset + state.outputUsed, iMin);
                        state.outputUsed += iMin;
                        state.bytesWritten += iMin;
                    }
                    return state.outputUsed < state.outputLength;
                }
            }
