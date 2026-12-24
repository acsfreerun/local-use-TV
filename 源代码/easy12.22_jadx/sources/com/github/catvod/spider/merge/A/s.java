            package com.github.catvod.spider.merge.A;

            import android.os.Build;
            
            /* JADX INFO: loaded from: classes.dex */
            public class s {
                public static String android_version = e(Build.VERSION.RELEASE, "13");
                public static String device_name = e(Build.MODEL, "M2004J7AC");
                public static String device_model = e(Build.MODEL, "M2004J7AC");
                public static String device_brand = e(Build.BRAND, "Xiaomi");
                public static String build_device = e(Build.DEVICE, "M2004J7AC");
                public static String build_product = e(Build.PRODUCT, "M2004J7AC");
                public static String build = e(Build.DISPLAY, "UKQ1.231108.001");

                public static String a() {
                    return "Mozilla/5.0 (Linux; U; Android " + android_version + "; zh-cn; " + device_model + " Build/" + build + ") AppleWebKit/533.1 (KHTML, like Gecko) Mobile Safari/533.1";
                }

                public static String b() {
                    return "&device_brand=" + device_brand + "&platform=tv&device_name=" + device_name + "&device_model=" + device_model + "&build_device=" + build_device + "&build_product=" + build_product + "&activity_rect=%7B%7D&channel=UCTVOFFICIALWEB&client_id=";
                }

                public static String c(String str, String str2, String str3) {
                    return "https://open-api-drive.uc.cn/oauth/authorize?req_id=" + str + "&access_token=&app_ver=1.7.8&device_id=" + str2 + "&device_brand=" + device_brand + "&platform=tv&device_name=" + device_name + "&device_model=" + device_model + "&build_device=" + build_device + "&build_product=" + build_product + "&activity_rect=%7B%7D&channel=UCTVOFFICIALWEB&auth_type=code&client_id=" + str3 + "&scope=netdisk&qrcode=1&qr_width=460&qr_height=460";
                }

                public static String d() {
                    return "&device_brand=" + device_brand + "&platform=tv&device_name=" + device_name + "&device_model=" + device_model + "&build_device=" + build_device + "&build_product=" + build_product + "&activity_rect=%7B%7D&channel=UCTVOFFICIALWEB&method=streaming&group_by=source&fid=";
                }

                public static String e(String str, String str2) {
                    if (str != null && !str.trim().isEmpty()) {
                        String strTrim = str.replace(';', ' ').replace('\r', ' ').replace('\n', ' ').trim();
                        if (!strTrim.isEmpty()) {
                            return strTrim;
                        }
                    }
                    return str2;
                }
            }
