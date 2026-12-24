            package com.github.catvod.spider.merge.u;

            import java.util.BitSet;
            import java.util.Collection;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class W {
                public static boolean a(C0314c c0314c) {
                    Iterator<C0313b> it = c0314c.iterator();
                    while (it.hasNext()) {
                        if (!(it.next().a instanceof Z)) {
                            return false;
                        }
                    }
                    return true;
                }

                public static Collection<BitSet> b(C0314c c0314c) {
                    V v = new V();
                    for (C0313b c0313b : c0314c) {
                        BitSet bitSet = (BitSet) v.get(c0313b);
                        if (bitSet == null) {
                            bitSet = new BitSet();
                            v.put(c0313b, bitSet);
                        }
                        bitSet.set(c0313b.b);
                    }
                    return v.values();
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
