            package org.brotli.dec;
            
            /* JADX INFO: loaded from: classes.dex */
            final class IntReader {
                private byte[] byteBuffer;
                private int[] intBuffer;

                IntReader() {
                }

                static void convert(IntReader intReader, int i) {
                    for (int i2 = 0; i2 < i; i2++) {
                        int[] iArr = intReader.intBuffer;
                        byte[] bArr = intReader.byteBuffer;
                        iArr[i2] = ((bArr[(i2 * 4) + 3] & 255) << 24) | (bArr[i2 * 4] & 255) | ((bArr[(i2 * 4) + 1] & 255) << 8) | ((bArr[(i2 * 4) + 2] & 255) << 16);
                    }
                }

                static void init(IntReader intReader, byte[] bArr, int[] iArr) {
                    intReader.byteBuffer = bArr;
                    intReader.intBuffer = iArr;
                }
            }
