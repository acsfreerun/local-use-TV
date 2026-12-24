            package com.github.catvod.spider.merge.FM.p024y;

            import java.util.BitSet;
            import java.util.Collection;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class b0 {
                public static boolean a(C0221f c0221f) {
                    Iterator<C0217b> it = c0221f.iterator();
                    while (it.hasNext()) {
                        if (!(it.next().a instanceof e0)) {
                            return false;
                        }
                    }
                    return true;
                }

                public static Collection<BitSet> b(C0221f c0221f) {
                    a0 a0Var = new a0();
                    for (C0217b c0217b : c0221f) {
                        BitSet bitSet = (BitSet) a0Var.get(c0217b);
                        if (bitSet == null) {
                            bitSet = new BitSet();
                            a0Var.put(c0217b, bitSet);
                        }
                        bitSet.set(c0217b.b);
                    }
                    return a0Var.values();
                }

                public static int c(Collection<BitSet> collection) {
                    BitSet bitSet = new BitSet();
                    Iterator<BitSet> it = collection.iterator();
                    while (it.hasNext()) {
                        bitSet.set(it.next().nextSetBit(0));
                        if (bitSet.cardinality() > 1) {
                            return 0;
                        }
                    }
                    return bitSet.nextSetBit(0);
                }
            }
