            package com.github.catvod.spider.merge.FM.p019s;

            import com.whl.quickjs.wrapper.JSCallFunction;
            import com.whl.quickjs.wrapper.JSObject;
            import java.lang.reflect.Method;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class a implements JSCallFunction {
                public final /* synthetic */ Method a;
                public final /* synthetic */ Object b;

                public /* synthetic */ a(Method method, Object obj) {
                    this.a = method;
                    this.b = obj;
                }

                public final Object call(Object[] objArr) {
                    return JSObject.a(this.a, this.b, objArr);
                }
            }
