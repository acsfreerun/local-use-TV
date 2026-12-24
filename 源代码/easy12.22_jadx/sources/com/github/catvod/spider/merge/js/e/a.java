            package com.github.catvod.spider.merge.js.e;

            import android.net.Uri;
            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            import com.hierynomus.smbj.SMBClient;
            import com.hierynomus.smbj.auth.AuthenticationContext;
            import com.hierynomus.smbj.connection.Connection;
            import com.hierynomus.smbj.session.Session;
            import com.hierynomus.smbj.share.DiskShare;
            
            /* JADX INFO: loaded from: classes.dex */
            public class a {

                @SerializedName("name")
                private String a;

                @SerializedName("server")
                private String b;
                public transient Connection c;
                public transient SMBClient d;
                public transient DiskShare e;
                public transient Session f;
                public transient String g;

                private a() {
                }

                public static AuthenticationContext a(Uri uri) {
                    String userInfo = uri.getUserInfo();
                    if (userInfo == null) {
                        return AuthenticationContext.guest();
                    }
                    String[] strArrSplit = userInfo.split(":", 2);
                    return new AuthenticationContext(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1].toCharArray() : new char[0], (String) null);
                }

                public final String b() {
                    return TextUtils.isEmpty(this.a) ? "" : this.a;
                }

                public final String c() {
                    return TextUtils.isEmpty(this.b) ? "" : this.b;
                }

                public final void d(String str) {
                    this.a = str;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof a) {
                        return b().equals(((a) obj).b());
                    }
                    return false;
                }
            }
