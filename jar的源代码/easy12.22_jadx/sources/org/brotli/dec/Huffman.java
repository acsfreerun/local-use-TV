            package org.brotli.dec;
            
            /* JADX INFO: loaded from: classes.dex */
            final class Huffman {
                static final int HUFFMAN_MAX_TABLE_SIZE = 1080;
                private static final int MAX_LENGTH = 15;

                Huffman() {
                }

                static void buildHuffmanTable(int[] iArr, int i, int i2, int[] iArr2, int i3) {
                    int i4;
                    int[] iArr3 = new int[i3];
                    int[] iArr4 = new int[16];
                    int[] iArr5 = new int[16];
                    for (int i5 = 0; i5 < i3; i5++) {
                        int i6 = iArr2[i5];
                        iArr4[i6] = iArr4[i6] + 1;
                    }
                    iArr5[1] = 0;
                    int i7 = 1;
                    while (true) {
                        if (i7 >= 15) {
                            break;
                        }
                        iArr5[i7 + 1] = iArr5[i7] + iArr4[i7];
                        i7++;
                    }
                    for (int i8 = 0; i8 < i3; i8++) {
                        if (iArr2[i8] != 0) {
                            int i9 = iArr2[i8];
                            int i10 = iArr5[i9];
                            iArr5[i9] = i10 + 1;
                            iArr3[i10] = i8;
                        }
                    }
                    int i11 = 1 << i2;
                    int i12 = i11;
                    if (iArr5[15] == 1) {
                        for (int i13 = 0; i13 < i12; i13++) {
                            iArr[i + i13] = iArr3[0];
                        }
                        return;
                    }
                    int nextKey = 0;
                    int i14 = 0;
                    int i15 = 1;
                    int i16 = 2;
                    while (i15 <= i2) {
                        while (iArr4[i15] > 0) {
                            replicateValue(iArr, i + nextKey, i16, i11, (i15 << 16) | iArr3[i14]);
                            nextKey = getNextKey(nextKey, i15);
                            iArr4[i15] = iArr4[i15] - 1;
                            i14++;
                        }
                        i15++;
                        i16 <<= 1;
                    }
                    int i17 = i12 - 1;
                    int i18 = -1;
                    int i19 = i;
                    int i20 = i2 + 1;
                    int i21 = 2;
                    for (i4 = 15; i20 <= i4; i4 = 15) {
                        while (iArr4[i20] > 0) {
                            if ((nextKey & i17) != i18) {
                                i19 += i11;
                                int iNextTableBitSize = nextTableBitSize(iArr4, i20, i2);
                                i11 = 1 << iNextTableBitSize;
                                i12 += i11;
                                i18 = nextKey & i17;
                                iArr[i + i18] = ((iNextTableBitSize + i2) << 16) | ((i19 - i) - i18);
                            }
                            replicateValue(iArr, (nextKey >> i2) + i19, i21, i11, ((i20 - i2) << 16) | iArr3[i14]);
                            nextKey = getNextKey(nextKey, i20);
                            iArr4[i20] = iArr4[i20] - 1;
                            i14++;
                        }
                        i20++;
                        i21 <<= 1;
                    }
                }

                private static int getNextKey(int i, int i2) {
                    int i3 = 1 << (i2 - 1);
                    while ((i & i3) != 0) {
                        i3 >>= 1;
                    }
                    return ((i3 - 1) & i) + i3;
                }

                private static int nextTableBitSize(int[] iArr, int i, int i2) {
                    int i3;
                    int i4 = 1 << (i - i2);
                    while (i < 15 && (i3 = i4 - iArr[i]) > 0) {
                        i++;
                        i4 = i3 << 1;
                    }
                    return i - i2;
                }

                private static void replicateValue(int[] iArr, int i, int i2, int i3, int i4) {
                    do {
                        i3 -= i2;
                        iArr[i + i3] = i4;
                    } while (i3 > 0);
                }
            }
