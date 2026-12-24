            package com.github.catvod.spider.merge.p029d;

            import android.text.TextUtils;
            import com.google.gson.annotations.SerializedName;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c {

                @SerializedName("redirectUri")
                private String a;

                public final String a() throws IllegalArgumentException {
                    String str = this.a;
                    if (TextUtils.isEmpty(str)) {
                        return "";
                    }
                    if (!str.contains("code=")) {
                        throw new IllegalArgumentException("Redirect URI does not contain authorization code");
                    }
                    String[] strArrSplit = str.split("code=");
                    if (strArrSplit.length < 1) {
                        throw new IllegalArgumentException("Invalid redirect URI format");
                    }
                    String str2 = strArrSplit[1];
                    int iIndexOf = str2.indexOf("&");
                    return iIndexOf >= 0 ? str2.substring(0, iIndexOf) : str2;
                }
            }
