            package com.github.catvod.spider.merge.FM.p004d;

            import com.google.gson.annotations.SerializedName;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i {

                @SerializedName("live_transcoding_task_list")
                private List<j> a;

                @SerializedName("live_transcoding_subtitle_task_list")
                private List<j> b;

                public final List<j> a() {
                    List<j> list = this.b;
                    return list == null ? Collections.emptyList() : list;
                }

                public final List<j> b() {
                    List<j> list = this.a;
                    return list == null ? Collections.emptyList() : list;
                }
            }
