            package com.github.catvod.spider.merge.js.b;

            import com.thegrizzlylabs.sardineandroid.DavResource;
            import java.util.Comparator;
            import java.util.Date;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e implements Comparator {
                public final /* synthetic */ byte a;
                public String b;
                public String c;

                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Date dateA;
                    Date dateA2;
                    String strB;
                    String strB2;
                    Date modified;
                    Date modified2;
                    String name;
                    String name2;
                    switch (this.a) {
                        case 0:
                            b bVar = (b) obj;
                            b bVar2 = (b) obj2;
                            boolean zEquals = this.c.equals("asc");
                            String str = this.b;
                            str.getClass();
                            switch (str) {
                                case "date":
                                    if (zEquals) {
                                        dateA = bVar.a();
                                        dateA2 = bVar2.a();
                                    } else {
                                        dateA = bVar2.a();
                                        dateA2 = bVar.a();
                                    }
                                    return dateA.compareTo(dateA2);
                                case "name":
                                    if (zEquals) {
                                        strB = bVar.b();
                                        strB2 = bVar2.b();
                                    } else {
                                        strB = bVar2.b();
                                        strB2 = bVar.b();
                                    }
                                    return strB.compareTo(strB2);
                                case "size":
                                    return zEquals ? Long.compare(bVar.c(), bVar2.c()) : Long.compare(bVar2.c(), bVar.c());
                                default:
                                    return 0;
                            }
                        default:
                            DavResource davResource = (DavResource) obj;
                            DavResource davResource2 = (DavResource) obj2;
                            boolean zEquals2 = this.c.equals("asc");
                            String str2 = this.b;
                            str2.getClass();
                            switch (str2.hashCode()) {
                                case 3076014:
                                    if (!str2.equals("date")) {
                                    }
                                    break;
                                case 3373707:
                                    if (!str2.equals("name")) {
                                    }
                                    break;
                                case 3530753:
                                    if (!str2.equals("size")) {
                                    }
                                    break;
                                default:
                                    break;
                            }
                            /*  JADX ERROR: Method code generation error
                                java.lang.NullPointerException: Switch insn not found in header
                                	at java.base/java.util.Objects.requireNonNull(Unknown Source)
                                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                */
                            /*
                                Method dump skipped, instruction units count: 346
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.github.catvod.spider.merge.js.b.e.compare(java.lang.Object, java.lang.Object):int");
                        }
                    }
