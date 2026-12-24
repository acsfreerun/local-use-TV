            package com.github.catvod.js;

            import com.fongmi.quickjs.JSCallFunction;
            import com.fongmi.quickjs.JSObject;
            import com.fongmi.quickjs.QuickJSContext;
            import com.github.catvod.js.Function;
            import com.github.catvod.spider.merge.js.i.a;
            import com.github.catvod.spider.merge.js.m.g;
            import com.github.catvod.spider.merge.js.o.i;
            import com.github.catvod.spider.merge.js.o.p;
            import com.github.catvod.spider.merge.js.q.e;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Function {
                private final QuickJSContext ctx;
                private final a parser = new a();

                public Function(QuickJSContext quickJSContext) {
                    this.ctx = quickJSContext;
                    bindFunctions();
                }

                private void bindFunctions() {
                    JSObject globalObject = this.ctx.getGlobalObject();
                    final byte b = 0;
                    globalObject.setProperty("pd", new JSCallFunction(this) { // from class: com.github.catvod.spider.merge.js.g.a
                        public final /* synthetic */ Function b;

                        {
                            this.b = this;
                        }

                        public final Object call(Object[] objArr) {
                            byte b2 = b;
                            Function function = this.b;
                            switch (b2) {
                                case 0:
                                    return function.lambda$bindFunctions$0(objArr);
                                case 1:
                                    return function.lambda$bindFunctions$1(objArr);
                                case 2:
                                    return function.lambda$bindFunctions$2(objArr);
                                default:
                                    return function.lambda$bindFunctions$3(objArr);
                            }
                        }
                    });
                    final byte b2 = 1;
                    globalObject.setProperty("pdfh", new JSCallFunction(this) { // from class: com.github.catvod.spider.merge.js.g.a
                        public final /* synthetic */ Function b;

                        {
                            this.b = this;
                        }

                        public final Object call(Object[] objArr) {
                            byte b3 = b2;
                            Function function = this.b;
                            switch (b3) {
                                case 0:
                                    return function.lambda$bindFunctions$0(objArr);
                                case 1:
                                    return function.lambda$bindFunctions$1(objArr);
                                case 2:
                                    return function.lambda$bindFunctions$2(objArr);
                                default:
                                    return function.lambda$bindFunctions$3(objArr);
                            }
                        }
                    });
                    final byte b3 = 2;
                    globalObject.setProperty("pdfa", new JSCallFunction(this) { // from class: com.github.catvod.spider.merge.js.g.a
                        public final /* synthetic */ Function b;

                        {
                            this.b = this;
                        }

                        public final Object call(Object[] objArr) {
                            byte b4 = b3;
                            Function function = this.b;
                            switch (b4) {
                                case 0:
                                    return function.lambda$bindFunctions$0(objArr);
                                case 1:
                                    return function.lambda$bindFunctions$1(objArr);
                                case 2:
                                    return function.lambda$bindFunctions$2(objArr);
                                default:
                                    return function.lambda$bindFunctions$3(objArr);
                            }
                        }
                    });
                    final byte b4 = 3;
                    globalObject.setProperty("pdfl", new JSCallFunction(this) { // from class: com.github.catvod.spider.merge.js.g.a
                        public final /* synthetic */ Function b;

                        {
                            this.b = this;
                        }

                        public final Object call(Object[] objArr) {
                            byte b5 = b4;
                            Function function = this.b;
                            switch (b5) {
                                case 0:
                                    return function.lambda$bindFunctions$0(objArr);
                                case 1:
                                    return function.lambda$bindFunctions$1(objArr);
                                case 2:
                                    return function.lambda$bindFunctions$2(objArr);
                                default:
                                    return function.lambda$bindFunctions$3(objArr);
                            }
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: private */
                public /* synthetic */ Object lambda$bindFunctions$0(Object[] objArr) {
                    return pd((String) objArr[0], (String) objArr[1], (String) objArr[2]);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public /* synthetic */ Object lambda$bindFunctions$1(Object[] objArr) {
                    return pdfh((String) objArr[0], (String) objArr[1]);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public /* synthetic */ Object lambda$bindFunctions$2(Object[] objArr) {
                    return pdfa((String) objArr[0], (String) objArr[1]);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public /* synthetic */ Object lambda$bindFunctions$3(Object[] objArr) {
                    return pdfl((String) objArr[0], (String) objArr[1], (String) objArr[2], (String) objArr[3], (String) objArr[4]);
                }

                public String pd(String str, String str2, String str3) {
                    return this.parser.a(str, str2, str3);
                }

                public Object[] pdfa(String str, String str2) {
                    ArrayList arrayList;
                    a aVar = this.parser;
                    com.github.catvod.spider.merge.js.h.a aVar2 = aVar.e;
                    if (!str.equals(aVar2.b)) {
                        aVar2.b = str;
                        aVar2.d = g.g(str);
                    }
                    i iVar = aVar2.d;
                    int i = 0;
                    String[] strArrSplit = aVar.b(str2, false).split(" ");
                    e eVar = new e();
                    for (String str3 : strArrSplit) {
                        eVar = a.c(iVar, str3, eVar);
                        if (eVar.isEmpty()) {
                            arrayList = new ArrayList();
                            return arrayList.toArray();
                        }
                    }
                    arrayList = new ArrayList();
                    int size = eVar.size();
                    while (i < size) {
                        Object obj = eVar.get(i);
                        i++;
                        arrayList.add(((p) obj).s());
                    }
                    return arrayList.toArray();
                }

                public String pdfh(String str, String str2) {
                    return this.parser.a(str, str2, "");
                }

                public Object[] pdfl(String str, String str2, String str3, String str4, String str5) {
                    List list;
                    a aVar = this.parser;
                    int i = 0;
                    String[] strArrSplit = aVar.b(str2, false).split(" ");
                    e eVar = new e();
                    for (String str6 : strArrSplit) {
                        com.github.catvod.spider.merge.js.h.a aVar2 = aVar.e;
                        if (!str.equals(aVar2.b)) {
                            aVar2.b = str;
                            aVar2.d = g.g(str);
                        }
                        eVar = a.c(aVar2.d, str6, eVar);
                        if (eVar.isEmpty()) {
                            list = Collections.EMPTY_LIST;
                            return list.toArray();
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    int size = eVar.size();
                    while (i < size) {
                        Object obj = eVar.get(i);
                        i++;
                        String strS = ((p) obj).s();
                        arrayList.add(aVar.a(strS, str3, "").trim() + '$' + aVar.a(strS, str4, str5));
                    }
                    list = arrayList;
                    return list.toArray();
                }
            }
