            package com.github.catvod.spider.merge.js.p;

            import java.util.Objects;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e0 implements Cloneable {
                public final String a;
                public String b;
                public final String c;
                public int d = 0;
                public int e = 0;

                public e0(String str, String str2, String str3) {
                    this.b = str;
                    this.c = str2;
                    this.a = str3;
                    g();
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final e0 clone() {
                    try {
                        return (e0) super.clone();
                    } catch (CloneNotSupportedException e) {
                        throw new RuntimeException(e);
                    }
                }

                public final boolean b(int i) {
                    return (this.e & i) != 0;
                }

                public final boolean c(int i) {
                    return (this.d & i) != 0;
                }

                public final boolean d() {
                    return (this.d & 2) != 0;
                }

                public final boolean e() {
                    int i = this.d;
                    return ((i & 16) == 0 && (i & 2) == 0) ? false : true;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof e0)) {
                        return false;
                    }
                    e0 e0Var = (e0) obj;
                    return Objects.equals(this.b, e0Var.b) && Objects.equals(this.a, e0Var.a) && Objects.equals(this.c, e0Var.c) && this.d == e0Var.d;
                }

                public final void f(int i) {
                    if ((i & 384) != 0) {
                        String str = this.b;
                        boolean z = !str.isEmpty() && com.github.catvod.spider.merge.js.n.j.e(str.charAt(0));
                        for (int i2 = 0; z && i2 < str.length(); i2++) {
                            char cCharAt = str.charAt(i2);
                            z = (cCharAt == '<' || cCharAt == '>' || cCharAt == '/' || cCharAt == 0 || cCharAt == 65533 || com.github.catvod.spider.merge.js.n.j.i(cCharAt)) ? false : true;
                        }
                        com.github.catvod.spider.merge.js.m.g.a("Data and RcData tag names must start with an ASCII letter and contain no whitespace, '<', '>', '/', null, or replacement characters", z);
                    }
                    this.d = i | this.d | 1;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x003f  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public final void g() {
                    String str = this.a;
                    str.getClass();
                    int i = 0;
                    byte b = -1;
                    switch (str.hashCode()) {
                        case -2078206768:
                            if (str.equals("http://www.w3.org/1999/xhtml")) {
                                b = 0;
                            }
                            break;
                        case -296110905:
                            if (str.equals("http://www.w3.org/2000/svg")) {
                                b = 1;
                            }
                            break;
                        case 1725132794:
                            if (str.equals("http://www.w3.org/1998/Math/MathML")) {
                                b = 2;
                            }
                            break;
                    }
                    String str2 = this.c;
                    switch (b) {
                        case 0:
                            i = com.github.catvod.spider.merge.js.n.j.d(str2, b.h) ? 32 : 0;
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.i)) {
                                i |= 64;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.g)) {
                                i |= 16;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.a)) {
                                i |= 1;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.d)) {
                                i |= 2;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.e)) {
                                i |= 4;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.f)) {
                                i |= 8;
                            }
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.j)) {
                                i |= 128;
                            }
                            break;
                        case 1:
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.c)) {
                                i = 129;
                            }
                            break;
                        case 2:
                            if (com.github.catvod.spider.merge.js.n.j.d(str2, b.b)) {
                                i = 129;
                            }
                            break;
                    }
                    this.e = i;
                }

                public final l3 h() {
                    if (c(128)) {
                        return l3.c;
                    }
                    if (c(256)) {
                        return l3.e;
                    }
                    return null;
                }

                public final int hashCode() {
                    return Objects.hash(this.b, this.a);
                }

                public final String toString() {
                    return this.b;
                }
            }
