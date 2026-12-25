            package com.github.catvod.spider.merge.js.j;

            import com.github.catvod.spider.Samba;
            import com.hierynomus.msfscc.FileAttributes;
            import com.hierynomus.msfscc.fileinformation.FileIdBothDirectoryInformation;
            import com.hierynomus.protocol.commons.EnumWithValue;
            import java.util.Comparator;
            import java.util.Locale;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class g implements Comparator {
                public final /* synthetic */ byte a = 1;

                public /* synthetic */ g() {
                }

                public /* synthetic */ g(Samba samba) {
                }

                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    switch (this.a) {
                        case 0:
                            FileIdBothDirectoryInformation fileIdBothDirectoryInformation = (FileIdBothDirectoryInformation) obj;
                            FileIdBothDirectoryInformation fileIdBothDirectoryInformation2 = (FileIdBothDirectoryInformation) obj2;
                            int i = Samba.c;
                            long fileAttributes = fileIdBothDirectoryInformation.getFileAttributes();
                            FileAttributes fileAttributes2 = FileAttributes.FILE_ATTRIBUTE_DIRECTORY;
                            if (EnumWithValue.EnumUtils.isSet(fileAttributes, fileAttributes2) && !EnumWithValue.EnumUtils.isSet(fileIdBothDirectoryInformation2.getFileAttributes(), fileAttributes2)) {
                                return -1;
                            }
                            if (!EnumWithValue.EnumUtils.isSet(fileIdBothDirectoryInformation.getFileAttributes(), fileAttributes2) && EnumWithValue.EnumUtils.isSet(fileIdBothDirectoryInformation2.getFileAttributes(), fileAttributes2)) {
                                return 1;
                            }
                            String fileName = fileIdBothDirectoryInformation.getFileName();
                            Locale locale = Locale.ROOT;
                            return fileName.toLowerCase(locale).compareTo(fileIdBothDirectoryInformation2.getFileName().toLowerCase(locale));
                        default:
                            return ((String) obj2).length() - ((String) obj).length();
                    }
                }
            }
