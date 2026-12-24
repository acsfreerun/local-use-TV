            package com.github.catvod.spider.merge.p038m;

            import android.R;
            import android.app.Activity;
            import android.app.AlertDialog;
            import android.app.Application;
            import android.content.ClipData;
            import android.content.ClipboardManager;
            import android.content.Context;
            import android.content.DialogInterface;
            import android.content.Intent;
            import android.content.pm.PackageManager;
            import android.graphics.Bitmap;
            import android.graphics.Typeface;
            import android.graphics.drawable.GradientDrawable;
            import android.net.Uri;
            import android.net.wifi.WifiManager;
            import android.os.Build;
            import android.os.Handler;
            import android.os.Looper;
            import android.text.TextUtils;
            import android.util.Log;
            import android.view.KeyEvent;
            import android.view.View;
            import android.view.ViewGroup;
            import android.view.Window;
            import android.view.WindowManager;
            import android.widget.AbsListView;
            import android.widget.ArrayAdapter;
            import android.widget.Button;
            import android.widget.EditText;
            import android.widget.ImageView;
            import android.widget.LinearLayout;
            import android.widget.ListView;
            import android.widget.RelativeLayout;
            import android.widget.TextView;
            import android.widget.Toast;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.AmuBiliV2;
            import com.github.catvod.spider.Config;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.Proxy;
            import com.github.catvod.spider.merge.A.aa;
            import com.github.catvod.spider.merge.A.ab;
            import com.github.catvod.spider.merge.A.ad;
            import com.github.catvod.spider.merge.A.g;
            import com.github.catvod.spider.merge.A.h;
            import com.github.catvod.spider.merge.A.i;
            import com.github.catvod.spider.merge.A.k;
            import com.github.catvod.spider.merge.p026a.b0;
            import com.github.catvod.spider.merge.p026a.c0;
            import com.github.catvod.spider.merge.p026a.d0;
            import com.github.catvod.spider.merge.p026a.e;
            import com.github.catvod.spider.merge.p026a.e0;
            import com.github.catvod.spider.merge.p026a.f;
            import com.github.catvod.spider.merge.p026a.g0;
            import com.github.catvod.spider.merge.p027b.A;
            import com.github.catvod.spider.merge.p027b.B;
            import com.github.catvod.spider.merge.p027b.Gb;
            import com.github.catvod.spider.merge.p027b.X;
            import com.github.catvod.spider.merge.p027b.d;
            import com.github.catvod.spider.merge.p027b.j;
            import com.github.catvod.spider.merge.p027b.l;
            import com.github.catvod.spider.merge.p027b.m;
            import com.github.catvod.spider.merge.p027b.r;
            import com.github.catvod.spider.merge.p027b.w;
            import com.google.gson.JsonParser;
            import java.io.ByteArrayInputStream;
            import java.io.File;
            import java.io.FileInputStream;
            import java.io.FileOutputStream;
            import java.io.IOException;
            import java.net.Inet4Address;
            import java.net.InetAddress;
            import java.net.NetworkInterface;
            import java.net.SocketException;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Collections;
            import java.util.Date;
            import java.util.Enumeration;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedList;
            import java.util.List;
            import java.util.Locale;
            import java.util.Map;
            import java.util.concurrent.Executors;
            import java.util.concurrent.ScheduledExecutorService;
            import java.util.concurrent.TimeUnit;
            import java.util.zip.ZipEntry;
            import java.util.zip.ZipOutputStream;
            import org.json.JSONArray;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class G {
                public static AlertDialog currentDialog;
                static int lastFocusPosition;
                static int lastFocusViewId;
                static ListView listView;
                static boolean needRestoreFocus;
                public static int restoreRetryCount;
                private AlertDialog a;
                private String b;
                private ScheduledExecutorService c;
                private boolean d;

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.G$8, reason: invalid class name */
                /* synthetic */ class AnonymousClass8 implements View.OnClickListener {
                    AnonymousClass8() {
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        G.this.dismissAlertDialog();
                    }
                }

                class ArrowAdapter extends ArrayAdapter {
                    public final ArrayList<String> items;

                    ArrowAdapter(Context context, int i, ArrayList arrayList) {
                        super(context, i, arrayList);
                        this.items = arrayList;
                    }

                    @Override // android.widget.ArrayAdapter, android.widget.Adapter
                    public View getView(final int i, View view, ViewGroup viewGroup) {
                        TextView textView;
                        RelativeLayout relativeLayout = view == null ? new RelativeLayout(viewGroup.getContext()) : (RelativeLayout) view;
                        relativeLayout.setFocusable(false);
                        relativeLayout.setDescendantFocusability(262144);
                        if (relativeLayout.getChildCount() == 0) {
                            textView = new TextView(viewGroup.getContext());
                            textView.setId(R.id.text1);
                            textView.setTypeface(Typeface.create("monospace", 0));
                            textView.setGravity(17);
                            textView.setTextSize(16.0f);
                            textView.setTextColor(G.getButtonTextColor());
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                            layoutParams.addRule(15);
                            textView.setLayoutParams(layoutParams);
                            TextView textView2 = new TextView(viewGroup.getContext());
                            textView2.setId(1);
                            textView2.setText("▲");
                            textView2.setTextSize(18.0f);
                            textView2.setTextColor(G.getButtonTextColor());
                            textView2.setFocusable(true);
                            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams2.addRule(11);
                            layoutParams2.addRule(15);
                            layoutParams2.rightMargin = (int) (50.0f * viewGroup.getContext().getResources().getDisplayMetrics().density);
                            textView2.setLayoutParams(layoutParams2);
                            TextView textView3 = new TextView(viewGroup.getContext());
                            textView3.setId(2);
                            textView3.setText("▼");
                            textView3.setTextSize(18.0f);
                            textView3.setTextColor(G.getButtonTextColor());
                            textView3.setFocusable(true);
                            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams3.addRule(11);
                            layoutParams3.addRule(15);
                            layoutParams3.rightMargin = (int) (15.0f * viewGroup.getContext().getResources().getDisplayMetrics().density);
                            textView3.setLayoutParams(layoutParams3);
                            relativeLayout.addView(textView);
                            relativeLayout.addView(textView2);
                            relativeLayout.addView(textView3);
                            relativeLayout.setLayoutParams(new AbsListView.LayoutParams(-1, (int) (40.0f * relativeLayout.getContext().getResources().getDisplayMetrics().density)));
                        } else {
                            textView = (TextView) relativeLayout.findViewById(R.id.text1);
                        }
                        textView.setText(this.items.get(i));
                        TextView textView4 = (TextView) relativeLayout.findViewById(1);
                        final boolean z = true;
                        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.ArrowAdapter.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view2) {
                                int size = ArrowAdapter.this.items.size();
                                int i2 = i;
                                if (z) {
                                    if (i2 > 0) {
                                        String str = ArrowAdapter.this.items.get(i2 - 1);
                                        ArrowAdapter.this.items.set(i2 - 1, ArrowAdapter.this.items.get(i2));
                                        ArrowAdapter.this.items.set(i2, str);
                                        G.lastFocusPosition = i2 - 1;
                                        G.lastFocusViewId = 1;
                                        G.needRestoreFocus = true;
                                        G.restoreRetryCount = 0;
                                        ArrowAdapter.this.notifyDataSetChanged();
                                        ListView listView = G.listView;
                                        if (listView != null) {
                                            listView.post(new FocusRestorer());
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (i2 < size - 1) {
                                    String str2 = ArrowAdapter.this.items.get(i2 + 1);
                                    ArrowAdapter.this.items.set(i2 + 1, ArrowAdapter.this.items.get(i2));
                                    ArrowAdapter.this.items.set(i2, str2);
                                    G.lastFocusPosition = i2 + 1;
                                    G.lastFocusViewId = 2;
                                    G.needRestoreFocus = true;
                                    G.restoreRetryCount = 0;
                                    ArrowAdapter.this.notifyDataSetChanged();
                                    ListView listView2 = G.listView;
                                    if (listView2 != null) {
                                        listView2.post(new FocusRestorer());
                                    }
                                }
                            }
                        });
                        textView4.setOnFocusChangeListener(new View.OnFocusChangeListener(textView4) { // from class: com.github.catvod.spider.merge.m.G.ArrowAdapter.2
                            private int originalColor;
                            final /* synthetic */ TextView val$textView;

                            {
                                this.val$textView = textView4;
                                this.originalColor = textView4.getCurrentTextColor();
                            }

                            @Override // android.view.View.OnFocusChangeListener
                            public void onFocusChange(View view2, boolean z2) {
                                TextView textView5 = this.val$textView;
                                if (z2) {
                                    textView5.setTextColor(-16776961);
                                } else {
                                    textView5.setTextColor(this.originalColor);
                                }
                            }
                        });
                        final int i2 = 1;
                        textView4.setOnKeyListener(new View.OnKeyListener() { // from class: com.github.catvod.spider.merge.m.G.ArrowAdapter.3
                            @Override // android.view.View.OnKeyListener
                            public boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                                View viewFindViewById;
                                View viewFindViewById2;
                                Button button;
                                View childAt;
                                View viewFindViewById3;
                                int i4;
                                int firstVisiblePosition;
                                View childAt2;
                                View viewFindViewById4;
                                if (keyEvent.getAction() != 0) {
                                    return false;
                                }
                                if (i3 == 19) {
                                    ListView listView = G.listView;
                                    if (listView == null || (i4 = i) <= 0 || (firstVisiblePosition = (i4 - 1) - listView.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= listView.getChildCount() || (childAt2 = listView.getChildAt(firstVisiblePosition)) == null || (viewFindViewById4 = ((ViewGroup) childAt2).findViewById(i2)) == null) {
                                        return true;
                                    }
                                    viewFindViewById4.requestFocus();
                                    return true;
                                }
                                if (i3 != 20) {
                                    if (i3 == 21) {
                                        if (i2 != 2 || (viewFindViewById2 = ((ViewGroup) view2.getParent()).findViewById(1)) == null) {
                                            return true;
                                        }
                                        viewFindViewById2.requestFocus();
                                        return true;
                                    }
                                    if (i3 != 22) {
                                        return false;
                                    }
                                    if (i2 != 1 || (viewFindViewById = ((ViewGroup) view2.getParent()).findViewById(2)) == null) {
                                        return true;
                                    }
                                    viewFindViewById.requestFocus();
                                    return true;
                                }
                                ListView listView2 = G.listView;
                                if (listView2 == null) {
                                    return false;
                                }
                                int i5 = i + 1;
                                if (i5 >= ArrowAdapter.this.items.size()) {
                                    AlertDialog alertDialog = G.currentDialog;
                                    if (alertDialog == null || (button = alertDialog.getButton(-1)) == null) {
                                        return false;
                                    }
                                    button.requestFocus();
                                    return true;
                                }
                                int firstVisiblePosition2 = i5 - listView2.getFirstVisiblePosition();
                                if (firstVisiblePosition2 < 0 || firstVisiblePosition2 >= listView2.getChildCount() || (childAt = listView2.getChildAt(firstVisiblePosition2)) == null || (viewFindViewById3 = ((ViewGroup) childAt).findViewById(i2)) == null) {
                                    return true;
                                }
                                viewFindViewById3.requestFocus();
                                return true;
                            }
                        });
                        TextView textView5 = (TextView) relativeLayout.findViewById(2);
                        final boolean z2 = false;
                        textView5.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.ArrowAdapter.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view2) {
                                int size = ArrowAdapter.this.items.size();
                                int i3 = i;
                                if (z2) {
                                    if (i3 > 0) {
                                        String str = ArrowAdapter.this.items.get(i3 - 1);
                                        ArrowAdapter.this.items.set(i3 - 1, ArrowAdapter.this.items.get(i3));
                                        ArrowAdapter.this.items.set(i3, str);
                                        G.lastFocusPosition = i3 - 1;
                                        G.lastFocusViewId = 1;
                                        G.needRestoreFocus = true;
                                        G.restoreRetryCount = 0;
                                        ArrowAdapter.this.notifyDataSetChanged();
                                        ListView listView = G.listView;
                                        if (listView != null) {
                                            listView.post(new FocusRestorer());
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (i3 < size - 1) {
                                    String str2 = ArrowAdapter.this.items.get(i3 + 1);
                                    ArrowAdapter.this.items.set(i3 + 1, ArrowAdapter.this.items.get(i3));
                                    ArrowAdapter.this.items.set(i3, str2);
                                    G.lastFocusPosition = i3 + 1;
                                    G.lastFocusViewId = 2;
                                    G.needRestoreFocus = true;
                                    G.restoreRetryCount = 0;
                                    ArrowAdapter.this.notifyDataSetChanged();
                                    ListView listView2 = G.listView;
                                    if (listView2 != null) {
                                        listView2.post(new FocusRestorer());
                                    }
                                }
                            }
                        });
                        textView5.setOnFocusChangeListener(new View.OnFocusChangeListener(textView5) { // from class: com.github.catvod.spider.merge.m.G.ArrowAdapter.2
                            private int originalColor;
                            final /* synthetic */ TextView val$textView;

                            {
                                this.val$textView = textView5;
                                this.originalColor = textView5.getCurrentTextColor();
                            }

                            @Override // android.view.View.OnFocusChangeListener
                            public void onFocusChange(View view2, boolean z3) {
                                TextView textView6 = this.val$textView;
                                if (z3) {
                                    textView6.setTextColor(-16776961);
                                } else {
                                    textView6.setTextColor(this.originalColor);
                                }
                            }
                        });
                        final int i3 = 2;
                        textView5.setOnKeyListener(new View.OnKeyListener() { // from class: com.github.catvod.spider.merge.m.G.ArrowAdapter.3
                            @Override // android.view.View.OnKeyListener
                            public boolean onKey(View view2, int i4, KeyEvent keyEvent) {
                                View viewFindViewById;
                                View viewFindViewById2;
                                Button button;
                                View childAt;
                                View viewFindViewById3;
                                int i5;
                                int firstVisiblePosition;
                                View childAt2;
                                View viewFindViewById4;
                                if (keyEvent.getAction() != 0) {
                                    return false;
                                }
                                if (i4 == 19) {
                                    ListView listView = G.listView;
                                    if (listView == null || (i5 = i) <= 0 || (firstVisiblePosition = (i5 - 1) - listView.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= listView.getChildCount() || (childAt2 = listView.getChildAt(firstVisiblePosition)) == null || (viewFindViewById4 = ((ViewGroup) childAt2).findViewById(i3)) == null) {
                                        return true;
                                    }
                                    viewFindViewById4.requestFocus();
                                    return true;
                                }
                                if (i4 != 20) {
                                    if (i4 == 21) {
                                        if (i3 != 2 || (viewFindViewById2 = ((ViewGroup) view2.getParent()).findViewById(1)) == null) {
                                            return true;
                                        }
                                        viewFindViewById2.requestFocus();
                                        return true;
                                    }
                                    if (i4 != 22) {
                                        return false;
                                    }
                                    if (i3 != 1 || (viewFindViewById = ((ViewGroup) view2.getParent()).findViewById(2)) == null) {
                                        return true;
                                    }
                                    viewFindViewById.requestFocus();
                                    return true;
                                }
                                ListView listView2 = G.listView;
                                if (listView2 == null) {
                                    return false;
                                }
                                int i6 = i + 1;
                                if (i6 >= ArrowAdapter.this.items.size()) {
                                    AlertDialog alertDialog = G.currentDialog;
                                    if (alertDialog == null || (button = alertDialog.getButton(-1)) == null) {
                                        return false;
                                    }
                                    button.requestFocus();
                                    return true;
                                }
                                int firstVisiblePosition2 = i6 - listView2.getFirstVisiblePosition();
                                if (firstVisiblePosition2 < 0 || firstVisiblePosition2 >= listView2.getChildCount() || (childAt = listView2.getChildAt(firstVisiblePosition2)) == null || (viewFindViewById3 = ((ViewGroup) childAt).findViewById(i3)) == null) {
                                    return true;
                                }
                                viewFindViewById3.requestFocus();
                                return true;
                            }
                        });
                        return relativeLayout;
                    }
                }

                class ArrowConfirm implements DialogInterface.OnClickListener {
                    final /* synthetic */ ArrayList val$items;

                    ArrowConfirm(ArrayList arrayList) {
                        this.val$items = arrayList;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (i != -1) {
                            return;
                        }
                        try {
                            File fileD = k.d("/config.json");
                            JSONObject jSONObject = new JSONObject();
                            if (fileD.exists()) {
                                String strA = k.a(fileD);
                                if (!strA.isEmpty() && strA.length() > 0) {
                                    jSONObject = new JSONObject(strA);
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            boolean z = true;
                            for (String str : this.val$items) {
                                if (!z) {
                                    sb.append(",");
                                }
                                z = false;
                                sb.append(str);
                            }
                            jSONObject.put("panOrder", sb.toString());
                            k.c(fileD, jSONObject.toString());
                            I.i("排序已保存");
                        } catch (Exception e) {
                            I.i("排序设置失败: " + e);
                            Log.e("Config", "保存排序配置失败", e);
                        }
                        dialogInterface.dismiss();
                    }
                }

                class DeleteBackup implements DialogInterface.OnClickListener {
                    private final Context context;

                    public DeleteBackup(Context context) {
                        this.context = context;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        File file = new File("/sdcard/TVBoxBackup.zip");
                        if (!file.exists()) {
                            Toast.makeText(this.context, "备份文件不存在", 0).show();
                        } else if (file.delete()) {
                            Toast.makeText(this.context, "备份已删除", 0).show();
                        } else {
                            Toast.makeText(this.context, "删除备份失败", 0).show();
                        }
                    }
                }

                class FocusRestorer implements Runnable {
                    FocusRestorer() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ListView listView;
                        View childAt;
                        View viewFindViewById;
                        if (G.needRestoreFocus && (listView = G.listView) != null) {
                            int i = G.lastFocusPosition;
                            listView.setSelection(i);
                            int firstVisiblePosition = i - listView.getFirstVisiblePosition();
                            if (firstVisiblePosition >= 0 && firstVisiblePosition < listView.getChildCount() && (childAt = listView.getChildAt(firstVisiblePosition)) != null && (viewFindViewById = ((ViewGroup) childAt).findViewById(G.lastFocusViewId)) != null && viewFindViewById.requestFocus()) {
                                G.needRestoreFocus = false;
                                G.restoreRetryCount = 0;
                                return;
                            }
                            int i2 = G.restoreRetryCount;
                            if (i2 >= 3) {
                                G.needRestoreFocus = false;
                                G.restoreRetryCount = 0;
                            } else {
                                G.restoreRetryCount = i2 + 1;
                                listView.post(new FocusRestorer());
                            }
                        }
                    }
                }

                public class HomePageOption implements DialogInterface.OnMultiChoiceClickListener {
                    private boolean[] selectedOptions;

                    public HomePageOption(int i) {
                        this.selectedOptions = new boolean[i];
                    }

                    public boolean[] getSelectedOptions() {
                        return this.selectedOptions;
                    }

                    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
                    public void onClick(DialogInterface dialogInterface, int i, boolean z) {
                        this.selectedOptions[i] = z;
                    }

                    public void setInitialSelection(boolean[] zArr) {
                        int i = 0;
                        while (true) {
                            boolean[] zArr2 = this.selectedOptions;
                            if (i >= zArr2.length) {
                                return;
                            }
                            zArr2[i] = zArr[i];
                            i++;
                        }
                    }
                }

                class ListColorRunnable implements Runnable {
                    private final ListView listView;

                    ListColorRunnable(ListView listView) {
                        this.listView = listView;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ListView listView = this.listView;
                        if (listView == null) {
                            return;
                        }
                        for (int i = 0; i < listView.getChildCount(); i++) {
                            View childAt = listView.getChildAt(i);
                            if (childAt != null && (childAt instanceof TextView)) {
                            }
                        }
                    }
                }

                class LocalBackup implements DialogInterface.OnClickListener {
                    final /* synthetic */ Context val$context;

                    LocalBackup(Context context) {
                        this.val$context = context;
                    }

                    public static void zipFolder(File file, File file2) throws IOException {
                        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
                        byte[] bArr = new byte[1024];
                        try {
                            LinkedList linkedList = new LinkedList();
                            Collections.addAll(linkedList, file.listFiles());
                            while (!linkedList.isEmpty()) {
                                File file3 = (File) linkedList.remove(0);
                                String str = "TVBox/" + file3.getAbsolutePath().substring(file.getAbsolutePath().length() + 1);
                                if (file3.isDirectory()) {
                                    zipOutputStream.putNextEntry(new ZipEntry(str + "/"));
                                    zipOutputStream.closeEntry();
                                    File[] fileArrListFiles = file3.listFiles();
                                    if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                                        Collections.addAll(linkedList, fileArrListFiles);
                                    }
                                } else {
                                    zipOutputStream.putNextEntry(new ZipEntry(str));
                                    FileInputStream fileInputStream = new FileInputStream(file3);
                                    while (true) {
                                        int i = fileInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            zipOutputStream.write(bArr, 0, i);
                                        }
                                    }
                                    fileInputStream.close();
                                    zipOutputStream.closeEntry();
                                }
                            }
                            zipOutputStream.close();
                        } finally {
                            zipOutputStream.close();
                        }
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        try {
                            File file = new File("/sdcard/TVBox");
                            if (!file.exists()) {
                                Toast.makeText(this.val$context, "TVBox文件夹不存在", 0).show();
                                return;
                            }
                            File file2 = new File("/sdcard/TVBoxBackup.zip");
                            zipFolder(file, file2);
                            Toast.makeText(this.val$context, "备份成功: " + file2.getName(), 1).show();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(this.val$context, e.getMessage(), 0).show();
                        }
                    }
                }

                public static class Option implements DialogInterface.OnClickListener {
                    private int selectedOption = 0;

                    public int getSelectedOption() {
                        return this.selectedOption;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        this.selectedOption = i;
                    }
                }

                class UpdateListener implements DialogInterface.OnClickListener {
                    private final boolean enable;

                    public UpdateListener(boolean z) {
                        this.enable = z;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (this.enable) {
                            Config.enableUpdateCheck();
                        } else {
                            Config.disableUpdateCheck();
                        }
                        dialogInterface.dismiss();
                    }
                }

                private static class a {
                    static volatile G a = new G();
                }

                class b implements Runnable {
                    final /* synthetic */ TextView val$goView;
                    final /* synthetic */ TextView val$javaView;

                    b(TextView textView, TextView textView2) {
                        this.val$goView = textView;
                        this.val$javaView = textView2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String str = com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:5266/api/ping", null).contains("ok") ? "🐹 Go: 🟢 在线" : "🐹 Go: ⚫ 离线";
                            TextView textView = this.val$goView;
                            textView.post(new c(textView, str));
                        } catch (Exception e) {
                            TextView textView2 = this.val$goView;
                            textView2.post(new c(textView2, "🐹 Go: 🔴 错误"));
                        }
                        try {
                            String str2 = com.github.catvod.spider.merge.p036k.b.l("http://127.0.0.1:9978/proxy?do=ck", null).contains("ok") ? "☕ Java: 🟢 在线" : "☕ Java: ⚫ 离线";
                            TextView textView3 = this.val$javaView;
                            textView3.post(new c(textView3, str2));
                        } catch (Exception e2) {
                            TextView textView4 = this.val$javaView;
                            textView4.post(new c(textView4, "☕ Java: 🔴 错误"));
                        }
                    }
                }

                class c implements Runnable {
                    final /* synthetic */ TextView val$targetView;
                    final /* synthetic */ String val$text;

                    c(TextView textView, String str) {
                        this.val$targetView = textView;
                        this.val$text = str;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.val$targetView.setText(this.val$text);
                    }
                }

                /* JADX INFO: renamed from: 123Quality, reason: not valid java name */
                private void m25123Quality(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("123云盘画质"));
                    String[] strArr = {"123原画", "123无限"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("123Quality");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new f()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                /* JADX INFO: renamed from: 189tip, reason: not valid java name */
                private void m26189tip(Map<String, String> map) {
                    Activity configActivity = Init.getConfigActivity();
                    AlertDialog.Builder builder = new AlertDialog.Builder(Init.getConfigActivity());
                    builder.setCustomTitle(createTitleView(map.get("flag")));
                    LinearLayout linearLayout = new LinearLayout(configActivity);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    int iC = I.c(24);
                    int iC2 = I.c(20);
                    linearLayout.setPadding(iC, iC2, iC, iC2);
                    TextView textView = new TextView(configActivity);
                    textView.setText("1. 请确认您输入的账号和密码准确无误\n\n2. 建议尝试在账号后添加@189.cn后缀进行登录\n\n3. 请点击下方链接或者扫描二维码，通过浏览器访问天翼云官网完成登录，并在账号安全设置中关闭设备锁功能");
                    textView.setGravity(0);
                    textView.setTextSize(14.0f);
                    textView.setTextColor(getButtonTextColor());
                    textView.setLineSpacing(1.5f, 1.5f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = I.c(16);
                    linearLayout.addView(textView, layoutParams);
                    TextView textView2 = new TextView(configActivity);
                    textView2.setText("https://e.dlife.cn/user/index.do");
                    textView2.setGravity(17);
                    textView2.setTextColor(-15043608);
                    textView2.setTextSize(12.0f);
                    textView2.setClickable(true);
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            String string = ((TextView) view).getText().toString();
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
                            intent.addFlags(268435456);
                            Init.context().startActivity(intent);
                            Application applicationContext = Init.context();
                            ((ClipboardManager) applicationContext.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("URL", string));
                            Toast.makeText(applicationContext, "链接已复制并打开", 0).show();
                        }
                    });
                    linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
                    ImageView imageView = new ImageView(configActivity);
                    Bitmap bitmapA = m.a("https://e.dlife.cn/user/index.do");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(I.c(120), I.c(120));
                    layoutParams2.topMargin = I.c(16);
                    layoutParams2.bottomMargin = I.c(16);
                    linearLayout.addView(imageView, layoutParams2);
                    TextView textView3 = new TextView(configActivity);
                    textView3.setText("✓ 我知道了");
                    textView3.setGravity(17);
                    textView3.setTextColor(-15043608);
                    textView3.setTextSize(16.0f);
                    textView3.setOnClickListener(new AnonymousClass8());
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams3.topMargin = I.c(24);
                    layoutParams3.gravity = 1;
                    linearLayout.addView(textView3, layoutParams3);
                    AlertDialog alertDialogShow = builder.setView(linearLayout).setCancelable(true).show();
                    Init.execute(new q(this, map, 0));
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                    this.a = alertDialogShow;
                }

                G() {
                    String hostAddress;
                    this.b = "";
                    Init.checkPermission();
                    this.d = I.f();
                    StringBuilder sb = new StringBuilder();
                    String url = Proxy.getUrl();
                    int ipAddress = ((WifiManager) Init.context().getSystemService("wifi")).getConnectionInfo().getIpAddress();
                    if (ipAddress == 0) {
                        try {
                            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                            while (networkInterfaces.hasMoreElements()) {
                                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                                String displayName = networkInterfaceNextElement.getDisplayName();
                                if (displayName.equals("eth0") || displayName.equals("wlan0")) {
                                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                                    while (inetAddresses.hasMoreElements()) {
                                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                        if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                            hostAddress = inetAddressNextElement.getHostAddress();
                                        }
                                    }
                                }
                            }
                        } catch (SocketException e) {
                            e.printStackTrace();
                        }
                        hostAddress = "127.0.0.1";
                    } else {
                        hostAddress = String.format("%d.%d.%d.%d", Integer.valueOf(ipAddress & 255), Integer.valueOf((ipAddress >> 8) & 255), Integer.valueOf((ipAddress >> 16) & 255), Integer.valueOf((ipAddress >> 24) & 255));
                    }
                    sb.append(url.replace("127.0.0.1", hostAddress));
                    sb.append("?do=push&operate=web");
                    this.b = sb.toString();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A(Map<String, String> map) {
                    ScheduledExecutorService scheduledExecutorService = this.c;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdownNow();
                        this.c = null;
                    }
                    ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                    this.c = scheduledExecutorServiceNewScheduledThreadPool;
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new r(this, map, 3), 1L, 1L, TimeUnit.SECONDS);
                }

                private void B() {
                    Init.run(new d(this, 3));
                }

                private void C() {
                    ScheduledExecutorService scheduledExecutorService = this.c;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdownNow();
                        this.c.shutdown();
                    }
                }

                private void PanOrder(Map<String, String> map) {
                    ArrayList<String> labelsFromPanOrder = getLabelsFromPanOrder(k.a(k.d("/config.json")));
                    if (labelsFromPanOrder == null || labelsFromPanOrder.size() <= 0) {
                        labelsFromPanOrder = new ArrayList<>();
                    }
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("云盘排序")).setAdapter(new ArrowAdapter(Init.getConfigActivity(), R.layout.simple_list_item_1, labelsFromPanOrder), null).setPositiveButton("确定", new ArrowConfirm(labelsFromPanOrder)).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.getWindow().setSoftInputMode(8);
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                    currentDialog = alertDialogCreate;
                    ListView listView2 = alertDialogCreate.getListView();
                    listView = listView2;
                    if (listView2 != null) {
                        listView2.setItemsCanFocus(true);
                        listView2.setSelection(0);
                        lastFocusPosition = 0;
                        lastFocusViewId = 1;
                        needRestoreFocus = true;
                        restoreRetryCount = 0;
                        listView2.post(new FocusRestorer());
                    }
                }

                private EditText addInputWithHint(LinearLayout linearLayout, String str) {
                    String str2;
                    TextView textView = new TextView(Init.context());
                    if ("ali".equals(str)) {
                        str2 = "请输入阿里云盘Token";
                    } else if ("quark".equals(str)) {
                        str2 = "请输入夸克网盘Cookie";
                    } else if ("uc".equals(str)) {
                        str2 = "请输入UC网盘Cookie";
                    } else if ("bili".equals(str)) {
                        str2 = "请输入哔哩哔哩Cookie";
                    } else {
                        str2 = "请输入" + str + "授权信息";
                    }
                    textView.setText(str2);
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.bottomMargin = I.c(10);
                    linearLayout.addView(textView, layoutParams);
                    EditText editText = new EditText(Init.context());
                    editText.setHintTextColor(-3355444);
                    editText.setHint(str2);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.setMargins(I.c(16), 0, I.c(16), 0);
                    layoutParams2.bottomMargin = I.c(10);
                    layoutParams2.gravity = 17;
                    linearLayout.addView(editText, layoutParams2);
                    return editText;
                }

                private void aliQuality(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("阿里云盘画质"));
                    String[] strArr = {"阿里原画", "阿里普画", "阿里原画|阿里普画", "阿里普画|阿里原画"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("aliQuality");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new com.github.catvod.spider.merge.p026a.b()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void aliThread(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("阿里云盘线程"));
                    String[] strArr = {"4", "8", "16", "32", "64", "128", "256"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("aliThread");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new b0()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                public static /* synthetic */ void b(G g, Map map) {
                    g.C();
                    Init.execute(new r(g, map, 0));
                }

                private void backup(Map<String, String> map) {
                    Activity configActivity = Init.getConfigActivity();
                    AlertDialog.Builder builder = new AlertDialog.Builder(Init.getConfigActivity());
                    builder.setCustomTitle(createTitleView("数据备份"));
                    LinearLayout linearLayout = new LinearLayout(configActivity);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    int iC = I.c(24);
                    int iC2 = I.c(20);
                    linearLayout.setPadding(iC, iC2, iC, iC2);
                    TextView textView = new TextView(configActivity);
                    textView.setText("✦ 电视端恢复数据步骤：\n1. 保持手机和电视在同一局域网内\n2. 打开电视端软件\n3. 点击\"推送\"\n4. 用手机浏览器扫描二维码\n5. 上传压缩包");
                    textView.setGravity(0);
                    textView.setTextSize(14.0f);
                    textView.setTextColor(getButtonTextColor());
                    textView.setLineSpacing(1.5f, 1.5f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = I.c(16);
                    linearLayout.addView(textView, layoutParams);
                    TextView textView2 = new TextView(configActivity);
                    textView2.setText("⚠ 本功能为本地备份，备份文件在设备根目录。");
                    textView2.setGravity(17);
                    textView2.setTextColor(-16750849);
                    textView2.setTextSize(13.0f);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-1510145);
                    gradientDrawable.setCornerRadius(8.0f);
                    textView2.setBackground(gradientDrawable);
                    int iC3 = I.c(12);
                    textView2.setPadding(iC3, iC3, iC3, iC3);
                    linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
                    AlertDialog alertDialogCreate = builder.setView(linearLayout).setCancelable(true).create();
                    alertDialogCreate.setButton(-3, "删除备份", new DeleteBackup(Init.getConfigActivity()));
                    alertDialogCreate.setButton(-1, "本地备份", new LocalBackup(Init.getConfigActivity()));
                    alertDialogCreate.setCanceledOnTouchOutside(true);
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    alertDialogCreate.getButton(-3).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                    this.a = alertDialogCreate;
                }

                private void baiduQuality(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("百度网盘画质"));
                    String[] strArr = {"百度原画", "百度无限"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("baiduQuality");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new e()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void baiduThread(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("百度网盘线程"));
                    String[] strArr = {"4", "8", "16", "32", "64", "128", "256"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("baiduThread");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new e0()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private JSONObject buildAliQrInfo(JSONObject jSONObject) throws JSONException {
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://passport.aliyundrive.com/newlogin/qrcode/generate.do?appName=aliyun_drive&fromSite=52&appName=aliyun_drive&appEntrance=web&isMobile=false&lang=zh_CN&returnUrl=&bizParams=&_bx-v=2.2.3", null);
                    com.github.catvod.spider.merge.p029d.d dVarC = com.github.catvod.spider.merge.p029d.d.g(strL).b().c();
                    SpiderDebug.log(dVarC.toString());
                    jSONObject.put("url", dVarC.a());
                    jSONObject.put("token", new JSONObject(dVarC.d()));
                    jSONObject.put("json", strL);
                    return jSONObject;
                }

                private JSONObject buildBaiduQrInfo(JSONObject jSONObject) {
                    j.o();
                    return jSONObject;
                }

                private JSONObject buildBiliQrInfo(JSONObject jSONObject) throws JSONException {
                    HashMap map = new HashMap();
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    com.github.catvod.spider.merge.p031f.b bVarA = com.github.catvod.spider.merge.p031f.e.b(com.github.catvod.spider.merge.p036k.b.l("https://passport.bilibili.com/x/passport-login/web/qrcode/generate?source=main-mini", map)).a();
                    jSONObject.put("url", bVarA.q());
                    jSONObject.put("token", bVarA.l());
                    return jSONObject;
                }

                private JSONObject buildCloudQrInfo(JSONObject jSONObject) throws JSONException {
                    if (l.k()) {
                        jSONObject.put("url", l.c().j());
                    }
                    return jSONObject;
                }

                private JSONObject buildGuangyaQrInfo(JSONObject jSONObject) throws JSONException {
                    HashMap map = new HashMap();
                    map.put("accept", "application/json, text/plain, */*");
                    map.put("accept-language", "zh_CN");
                    map.put("user-agent", "GuangShanYun/1.1.3 versionCode/1011 Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.7339.41 Electron/38.0.0 Safari/537.36");
                    map.put("content-type", "application/json; charset=utf-8");
                    map.put("accept-encoding", "gzip");
                    map.put("x-device-name", "PC-Windows");
                    map.put("x-device-model", "Windows");
                    map.put("x-provider-name", "None");
                    map.put("x-platform-version", "0");
                    map.put("x-client-id", "aMe_SVSlkrbQXpUT");
                    map.put("x-protocol-version", "301");
                    map.put("x-net-work-type", "None");
                    map.put("x-os-version", "10.0.26200");
                    map.put("x-sdk-version", "0.2.1");
                    map.put("x-client-version", "");
                    map.put("traceparent", Gb.genTraceparent());
                    String lowerCase = Gb.b("a0A0b1B2c1C3d2D1e3E2f4F3g5G7h4H6i5Ij4J9k5K6l6Lm7M7n8N8o9Op0PqQrRsStTuUv9VwWxXy8YzZ").toLowerCase();
                    com.github.catvod.spider.merge.p027b.G.r().f = lowerCase;
                    map.put("x-device-id", lowerCase);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("scope", "user");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("scene", "pc_login");
                    jSONObject2.put("meta", jSONObject3);
                    jSONObject2.put("client_id", "aMe_SVSlkrbQXpUT");
                    JSONObject jSONObject4 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://account.guangyapan.com/v1/auth/device/code", jSONObject2.toString(), map).a());
                    jSONObject.put("url", jSONObject4.optString("verification_uri_complete"));
                    jSONObject.put("token", jSONObject4.optString("device_code"));
                    return jSONObject;
                }

                private JSONObject buildQuarkQrInfo(JSONObject jSONObject) throws JSONException {
                    HashMap map = new HashMap();
                    map.put("Accept", "application/json, text/plain, */*");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) quark-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                    String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://uop.quark.cn/cas/ajax/getTokenForQrcodeLogin?client_id=532&v=1.2", map)).optJSONObject("data").optJSONObject("members").optString("token");
                    jSONObject.put("url", "https://su.quark.cn/4_eMHBJ?token=" + strOptString + "&client_id=532&ssb=weblogin&uc_param_str=&uc_biz_str=S%3Acustom%7COPT%3ASAREA%400%7COPT%3AIMMERSIVE%401%7COPT%3ABACK_BTN_STYLE%400");
                    jSONObject.put("token", strOptString);
                    return jSONObject;
                }

                private JSONObject buildUcQrInfo(JSONObject jSONObject) throws JSONException {
                    HashMap map = new HashMap();
                    map.put("Accept", "application/json, text/plain, */*");
                    map.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) uc-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                    String strOptString = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.open.uc.cn/cas/ajax/getTokenForQrcodeLogin?pr=UCBrowser&fr=pc&sys=win32&client_id=529&v=1.2&request_id=" + String.valueOf(System.currentTimeMillis()), map)).optJSONObject("data").optJSONObject("members").optString("token");
                    jSONObject.put("url", "https://su.uc.cn/4_fzMj2?uc_param_str=dsdnfrpfbivesscpgimibtbmnijblauputogpintnwktprchmt&token=" + strOptString + "&client_id=529&uc_biz_str=S%3Acustom%7CC%3Atitlebar_fix");
                    jSONObject.put("token", strOptString);
                    return jSONObject;
                }

                private JSONObject buildXunleiQrInfo(JSONObject jSONObject) throws JSONException {
                    HashMap map = new HashMap();
                    map.put("User-Agent", X.a());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("client_id", "XW-G4v1H72tgfJym");
                    jSONObject2.put("scope", "");
                    JSONObject jSONObject3 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://xluser-ssl.xunlei.com/v1/auth/device/code", jSONObject2.toString(), map).a());
                    jSONObject.put("url", jSONObject3.optString("verification_uri_complete"));
                    jSONObject.put("token", jSONObject3.optString("device_code"));
                    return jSONObject;
                }

                public static /* synthetic */ void c(G g, EditText editText, EditText editText2) {
                    g.getClass();
                    g.u("cloud189", editText.getText().toString() + "|" + editText2.getText().toString() + "|Y");
                }

                public static View createTitleView(String str) {
                    LinearLayout linearLayout = new LinearLayout(Init.getConfigActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setPadding(0, r(16), 0, 0);
                    TextView textView = new TextView(Init.getConfigActivity());
                    textView.setText(str);
                    textView.setTextSize(24.0f);
                    textView.setGravity(1);
                    textView.setTextColor(getButtonTextColor());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = r(12);
                    linearLayout.addView(textView, layoutParams);
                    View view = new View(Init.getConfigActivity());
                    view.setBackgroundColor(-1512723);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, r(2));
                    layoutParams2.gravity = 1;
                    int iR = r(24);
                    layoutParams2.leftMargin = iR;
                    layoutParams2.rightMargin = iR;
                    linearLayout.addView(view, layoutParams2);
                    return linearLayout;
                }

                public static void d(G g, Map map) {
                    Runnable sVar;
                    String str;
                    String str2;
                    JSONObject jSONObject;
                    g.getClass();
                    String str3 = (String) map.get("site");
                    int i = 2;
                    try {
                        try {
                            if ("quark".equals(str3)) {
                                str = "com.quark.browser";
                                str2 = "com.ucpro.MainActivity";
                                Activity configActivity = Init.getConfigActivity();
                                if (configActivity == null) {
                                    throw new IllegalStateException("config activity is null");
                                }
                                try {
                                    configActivity.getPackageManager().getPackageInfo("com.quark.browser", 0);
                                } catch (PackageManager.NameNotFoundException unused) {
                                    str = "com.quark.clouddrive";
                                }
                                jSONObject = new JSONObject((String) map.get("url"));
                            } else if ("uc".equals(str3)) {
                                str = "com.UCMobile";
                                str2 = "com.UCMobile.main.UCMobile";
                                jSONObject = new JSONObject((String) map.get("url"));
                            } else if ("xunlei".equals(str3)) {
                                str = "com.xunlei.downloadprovider";
                                str2 = "com.xunlei.downloadprovider.launch.LaunchActivity2";
                                jSONObject = new JSONObject((String) map.get("url"));
                            } else if ("guangya".equals(str3)) {
                                str = "com.guangshanyun.pan";
                                str2 = "com.guangshanyun.pan.launch.LaunchActivity$Default";
                                jSONObject = new JSONObject((String) map.get("url"));
                            } else {
                                if (!"bili".equals(str3)) {
                                    throw new IllegalArgumentException("unknown site");
                                }
                                str = "tv.danmaku.bili";
                                str2 = "tv.danmaku.bili.ui.intent.IntentHandlerActivity";
                                jSONObject = new JSONObject((String) map.get("url"));
                            }
                            String strOptString = jSONObject.optString("url");
                            Activity configActivity2 = Init.getConfigActivity();
                            if (configActivity2 == null) {
                                throw new IllegalStateException("config activity is null");
                            }
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setClassName(str, str2);
                            intent.setData(Uri.parse(strOptString));
                            configActivity2.startActivity(intent);
                            sVar = new q(g, map, i);
                            Init.execute(sVar);
                        } catch (Throwable th) {
                            Init.execute(new p(g, map, 1));
                            throw th;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        map.put("push", "");
                        map.put("flag", g.r(str3));
                        map.put("button", "1");
                        Init.execute(new r(g, map, i));
                        sVar = new s(g, map, i);
                    }
                }

                public static void danmuColor(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("弹幕颜色"));
                    String[] strArr = {"默认", "彩色"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("danmuColor");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new i()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    Window window2 = alertDialogCreate.getWindow();
                    if (window2 != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(r(24));
                        window2.setBackgroundDrawable(gradientDrawable2);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                public static void danmuSearch(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("弹幕搜索按钮"));
                    String[] strArr = {"开启", "关闭"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("danmuSearch");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new g()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    Window window2 = alertDialogCreate.getWindow();
                    if (window2 != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(r(24));
                        window2.setBackgroundDrawable(gradientDrawable2);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void danmuSetting(Map map) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(Init.getConfigActivity());
                    builder.setCustomTitle(createTitleView("弹幕管理"));
                    builder.setItems(new String[]{"弹幕颜色", "弹幕搜索按钮"}, new com.github.catvod.spider.merge.A.c());
                    builder.setNegativeButton("关闭", new com.github.catvod.spider.merge.A.d());
                    AlertDialog alertDialogCreate = builder.create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    Window window2 = alertDialogCreate.getWindow();
                    if (window2 != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(r(24));
                        window2.setBackgroundDrawable(gradientDrawable2);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-2).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                public static /* synthetic */ void e(G g, Map map, String str) {
                    g.getClass();
                    map.put("push", "");
                    map.put("flag", g.r(str));
                    map.put("button", "1");
                    map.put("input", "");
                    Init.execute(new r(g, map, 1));
                }

                public static /* synthetic */ void f(G g, EditText editText) {
                    g.getClass();
                    g.u("ucMachineCode", editText.getText().toString());
                }

                public static /* synthetic */ void g(G g, String str, EditText editText) {
                    g.getClass();
                    g.u(str, editText.getText().toString());
                }

                public static int getBgColor() {
                    try {
                        if (isXiaomiTV()) {
                            return -13421773;
                        }
                        Activity configActivity = Init.getConfigActivity();
                        return (configActivity == null || (configActivity.getResources().getConfiguration().uiMode & 48) != 32) ? -1 : -13421773;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return -13421773;
                    }
                }

                public static int getButtonTextColor() {
                    try {
                        if (isXiaomiTV()) {
                            return -1;
                        }
                        Activity configActivity = Init.getConfigActivity();
                        return (configActivity == null || (configActivity.getResources().getConfiguration().uiMode & 48) != 32) ? -16777216 : -1;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return -1;
                    }
                }

                private ArrayList<String> getLabelsFromPanOrder(String str) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (str != null && !str.isEmpty()) {
                        try {
                            String strOptString = new JSONObject(str).optString("panOrder", "");
                            if (strOptString.isEmpty()) {
                                return arrayList;
                            }
                            for (String str2 : strOptString.split(",")) {
                                String strTrim = str2.trim();
                                if (!strTrim.isEmpty()) {
                                    arrayList.add(strTrim);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (arrayList.size() == 0) {
                        arrayList.add("百度");
                        arrayList.add("夸克");
                        arrayList.add("UC");
                        arrayList.add("天翼");
                        arrayList.add("123");
                        arrayList.add("阿里");
                        arrayList.add("移动");
                    }
                    return arrayList;
                }

                private static void handleAli(G g, Map map) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject((String) map.get("url")).optJSONObject("token");
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObjectOptJSONObject.optString(next));
                    }
                    com.github.catvod.spider.merge.p029d.d dVarC = com.github.catvod.spider.merge.p029d.d.g(com.github.catvod.spider.merge.p036k.b.i(map2)).b().c();
                    if (dVarC.f()) {
                        g.u((String) map.get("site"), dVarC.e());
                    }
                }

                private static void handleBaidu(G g) {
                    if (j.t()) {
                        I.i("百度网盘授权成功");
                        g.B();
                    }
                }

                private static void handleBili(G g, Map map) {
                    String strOptString = new JSONObject((String) map.get("url")).optString("token");
                    HashMap map2 = new HashMap();
                    map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map2.put("Accept", "application/json, text/plain, */*");
                    List listHeaders = com.github.catvod.spider.merge.p036k.b.d("https://passport.bilibili.com/x/passport-login/web/qrcode/poll?qrcode_key=" + strOptString + "&source=main_mini", map2).headers("set-cookie");
                    StringBuilder sb = new StringBuilder();
                    Iterator it = listHeaders.iterator();
                    while (it.hasNext()) {
                        String str = ((String) it.next()).split(";")[0];
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(str);
                            sb.append("; ");
                        }
                    }
                    String string = sb.toString();
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    g.u((String) map.get("site"), string);
                }

                private static void handleCloud(G g) {
                    if (l.u()) {
                        I.i("天翼云盘授权成功");
                        g.B();
                    }
                }

                private static void handleGuangya(G g, Map map) throws JSONException {
                    String strOptString = new JSONObject((String) map.get("url")).optString("token");
                    HashMap map2 = new HashMap();
                    map2.put("accept", "application/json, text/plain, */*");
                    map2.put("accept-language", "zh_CN");
                    map2.put("user-agent", "GuangShanYun/1.1.3 versionCode/1011 Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.7339.41 Electron/38.0.0 Safari/537.36");
                    map2.put("content-type", "application/json; charset=utf-8");
                    map2.put("accept-encoding", "gzip");
                    map2.put("x-device-name", "PC-Windows");
                    map2.put("x-device-model", "Windows");
                    map2.put("x-provider-name", "None");
                    map2.put("x-platform-version", "0");
                    map2.put("x-client-id", "aMe_SVSlkrbQXpUT");
                    map2.put("x-protocol-version", "301");
                    map2.put("x-net-work-type", "None");
                    map2.put("x-os-version", "10.0.26200");
                    map2.put("x-sdk-version", "0.2.1");
                    map2.put("x-client-version", "");
                    map2.put("traceparent", Gb.genTraceparent());
                    String lowerCase = com.github.catvod.spider.merge.p027b.G.r().f;
                    if (lowerCase == null || lowerCase.isEmpty()) {
                        lowerCase = Gb.b("a0A0b1B2c1C3d2D1e3E2f4F3g5G7h4H6i5Ij4J9k5K6l6Lm7M7n8N8o9Op0PqQrRsStTuUv9VwWxXy8YzZ").toLowerCase();
                        com.github.catvod.spider.merge.p027b.G.r().f = lowerCase;
                    }
                    map2.put("x-device-id", lowerCase);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("client_id", "aMe_SVSlkrbQXpUT");
                    jSONObject.put("device_code", strOptString);
                    jSONObject.put("grant_type", "urn:ietf:params:oauth:grant-type:device_code");
                    JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://account.guangyapan.com/v1/auth/token", jSONObject.toString(), map2).a());
                    if (jSONObject2.has("access_token")) {
                        g.u((String) map.get("site"), jSONObject2.toString());
                    }
                }

                private static void handleQuark(G g, Map map) {
                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://uop.quark.cn/cas/ajax/getServiceTicketByQrcodeToken?client_id=532&v=1.2&token=" + new JSONObject((String) map.get("url")).optString("token"), null);
                    SpiderDebug.log(strL);
                    JSONObject jSONObject = new JSONObject(strL);
                    if ("ok".equals(jSONObject.optString("message"))) {
                        String strOptString = jSONObject.optJSONObject("data").optJSONObject("members").optString("service_ticket");
                        HashMap map2 = new HashMap();
                        map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        map2.put("Accept", "application/json, text/plain, */*");
                        map2.put("Referer", "https://pan.quark.cn/");
                        String str = "";
                        for (String str2 : com.github.catvod.spider.merge.p036k.b.d("https://pan.quark.cn/account/info?st=" + strOptString + "&lw=scan", map2).headers("set-cookie")) {
                            if (str2.contains("__pus=")) {
                                str = str + str2.split(";")[0] + ";";
                            }
                        }
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        g.u((String) map.get("site"), str);
                    }
                }

                private boolean handleSpecialSite(String str, Map map) {
                    if ("cloud123".equals(str)) {
                        x(map);
                        return true;
                    }
                    if ("cloud189".equals(str)) {
                        y(map);
                        return true;
                    }
                    if ("189tip".equals(str)) {
                        m26189tip(map);
                        return true;
                    }
                    if ("quarktip".equals(str)) {
                        quarktip(map);
                        return true;
                    }
                    if ("uctip".equals(str)) {
                        uctip(map);
                        return true;
                    }
                    if ("newaliyun".equals(str)) {
                        newaliyun(map);
                        return true;
                    }
                    if ("newquark".equals(str)) {
                        newquark(map);
                        return true;
                    }
                    if ("newuc".equals(str)) {
                        newuc(map);
                        return true;
                    }
                    if ("newbaidu".equals(str)) {
                        newbaidu(map);
                        return true;
                    }
                    if ("newxunlei".equals(str)) {
                        newxunlei(map);
                        return true;
                    }
                    if ("newguangya".equals(str)) {
                        newguangya(map);
                        return true;
                    }
                    if ("new189".equals(str)) {
                        new189(map);
                        return true;
                    }
                    if ("new123".equals(str)) {
                        new123(map);
                        return true;
                    }
                    if ("newbili".equals(str)) {
                        newbili(map);
                        return true;
                    }
                    if ("baidu".equals(str)) {
                        v(map);
                        return true;
                    }
                    if ("homePage".equals(str)) {
                        homePage(map);
                        return true;
                    }
                    if ("danmuSetting".equals(str)) {
                        danmuSetting(map);
                        return true;
                    }
                    if ("panOrder".equals(str)) {
                        PanOrder(map);
                        return true;
                    }
                    if ("pansou".equals(str)) {
                        pansou(map);
                        return true;
                    }
                    if ("panView".equals(str)) {
                        panView(map);
                        return true;
                    }
                    if ("proxyMode".equals(str)) {
                        proxyMode(map);
                        return true;
                    }
                    if ("backup".equals(str)) {
                        backup(map);
                        return true;
                    }
                    if ("update".equals(str)) {
                        update(map);
                        return true;
                    }
                    if ("aliThread".equals(str)) {
                        aliThread(map);
                        return true;
                    }
                    if ("quarkThread".equals(str)) {
                        quarkThread(map);
                        return true;
                    }
                    if ("ucThread".equals(str)) {
                        ucThread(map);
                        return true;
                    }
                    if ("baiduThread".equals(str)) {
                        baiduThread(map);
                        return true;
                    }
                    if ("xunleiThread".equals(str)) {
                        xunleiThread(map);
                        return true;
                    }
                    if ("aliQuality".equals(str)) {
                        aliQuality(map);
                        return true;
                    }
                    if ("quarkQuality".equals(str)) {
                        quarkQuality(map);
                        return true;
                    }
                    if ("ucQuality".equals(str)) {
                        ucQuality(map);
                        return true;
                    }
                    if ("baiduQuality".equals(str)) {
                        baiduQuality(map);
                        return true;
                    }
                    if (!"123Quality".equals(str)) {
                        return false;
                    }
                    m25123Quality(map);
                    return true;
                }

                private static void handleUc(G g, Map map) {
                    String strOptString = new JSONObject((String) map.get("url")).optString("token");
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    HashMap map2 = new HashMap();
                    map2.put("client_id", "381");
                    map2.put("v", "1.2");
                    map2.put("request_id", strValueOf);
                    map2.put("token", strOptString);
                    HashMap map3 = new HashMap();
                    map3.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    map3.put("Accept", "application/json, text/plain, */*");
                    map3.put("Referer", "https://broccoli.uc.cn/");
                    JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.g("https://api.open.uc.cn/cas/ajax/getServiceTicketByQrcodeToken?__dt=18884&__t=" + strValueOf, map2, map3).a());
                    if ("ok".equals(jSONObject.optString("message"))) {
                        String str = "";
                        for (String str2 : com.github.catvod.spider.merge.p036k.b.d("https://drive.uc.cn/account/info?st=" + jSONObject.optJSONObject("data").optJSONObject("members").optString("service_ticket"), map3).headers("set-cookie")) {
                            if (str2.contains("__pus=")) {
                                str = str + str2.split(";")[0] + ";";
                            }
                        }
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        g.u((String) map.get("site"), str);
                    }
                }

                private static void handleXunlei(G g, Map map) throws JSONException {
                    String strOptString = new JSONObject((String) map.get("url")).optString("token");
                    HashMap map2 = new HashMap();
                    map2.put("User-Agent", X.a());
                    map2.put("Content-Type", "application/json; charset=utf-8");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("client_id", "Xp6vsxz_7IYVw2BB");
                    jSONObject.put("device_code", strOptString);
                    jSONObject.put("grant_type", "urn:ietf:params:oauth:grant-type:device_code");
                    JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://xluser-ssl.xunlei.com/v1/auth/token", jSONObject.toString(), map2).a());
                    if (jSONObject2.has("access_token")) {
                        g.u((String) map.get("site"), jSONObject2.toString());
                    }
                }

                private void homePage(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("主页分类"));
                    String[] strArr = {"猜你喜欢", "热门电影", "热播剧集", "热门动漫", "热播综艺", "电影筛选", "电视筛选", "电影榜单", "电视剧榜单"};
                    String strA = k.a(k.d("/config.json"));
                    boolean[] zArr = new boolean[9];
                    for (int i = 0; i < 9; i++) {
                        zArr[i] = true;
                    }
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("homePage");
                            if (!TextUtils.isEmpty(strOptString)) {
                                List listAsList = Arrays.asList(strOptString.split(","));
                                for (int i2 = 0; i2 < strArr.length; i2++) {
                                    if (listAsList.contains(strArr[i2])) {
                                        zArr[i2] = true;
                                    } else {
                                        zArr[i2] = false;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    HomePageOption homePageOption = new HomePageOption(9);
                    homePageOption.setInitialSelection(zArr);
                    AlertDialog alertDialogCreate = customTitle.setMultiChoiceItems(strArr, zArr, homePageOption).setPositiveButton("确定", new h(homePageOption)).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogHeight(alertDialogCreate);
                    limitDialogWidthAuto(alertDialogCreate);
                }

                public static void i(G g) {
                    g.getClass();
                    try {
                        AlertDialog alertDialog = g.a;
                        if (alertDialog != null) {
                            alertDialog.dismiss();
                        }
                        ScheduledExecutorService scheduledExecutorService = g.c;
                        if (scheduledExecutorService != null) {
                            scheduledExecutorService.shutdown();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public static boolean isXiaomiTV() {
                    String str = Build.MANUFACTURER;
                    return str.equalsIgnoreCase("Xiaomi") || str.equalsIgnoreCase("Redmi");
                }

                public static /* synthetic */ void j(G g, Map map) {
                    g.C();
                    map.put("push", "1");
                    map.put("flag", g.r(""));
                    map.put("button", "1");
                    g.w(map);
                }

                public static void k(G g, Map map) {
                    try {
                        String str = (String) map.get("site");
                        if ("ali".equals(str)) {
                            handleAli(g, map);
                            return;
                        }
                        if ("quark".equals(str)) {
                            handleQuark(g, map);
                            return;
                        }
                        if ("uc".equals(str)) {
                            handleUc(g, map);
                            return;
                        }
                        if ("xunlei".equals(str)) {
                            handleXunlei(g, map);
                            return;
                        }
                        if ("guangya".equals(str)) {
                            handleGuangya(g, map);
                            return;
                        }
                        if ("bili".equals(str)) {
                            handleBili(g, map);
                        } else if ("cloud".equals(str)) {
                            handleCloud(g);
                        } else if ("baidu".equals(str)) {
                            handleBaidu(g);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public static void limitDialogHeight(AlertDialog alertDialog) {
                    Window window;
                    if (alertDialog == null || (alertDialog.getContext().getResources().getConfiguration().uiMode & 15) != 4 || (window = alertDialog.getWindow()) == null) {
                        return;
                    }
                    int i = (alertDialog.getContext().getResources().getDisplayMetrics().heightPixels * 4) / 5;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.height = i;
                    window.setAttributes(attributes);
                }

                public static void limitDialogWidthAuto(AlertDialog alertDialog) {
                    Window window;
                    if (alertDialog == null || (window = alertDialog.getWindow()) == null) {
                        return;
                    }
                    new Handler().postDelayed(new Runnable(alertDialog) { // from class: com.github.catvod.spider.merge.m.G.2
                        private final AlertDialog val$dialog;

                        {
                            this.val$dialog = alertDialog;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            ListView listView2 = this.val$dialog.getListView();
                            if (listView2 != null) {
                                int buttonTextColor = G.getButtonTextColor();
                                for (int i = 0; i < listView2.getChildCount(); i++) {
                                    if (listView2.getChildAt(i) instanceof TextView) {
                                        ((TextView) listView2.getChildAt(i)).setTextColor(buttonTextColor);
                                    }
                                }
                            }
                        }
                    }, 100L);
                    int i = alertDialog.getContext().getResources().getDisplayMetrics().widthPixels;
                    int i2 = ((alertDialog.getContext().getResources().getConfiguration().uiMode & 15) == 4 || alertDialog.getContext().getResources().getConfiguration().orientation == 2) ? (i * 1) / 2 : (i * 17) / 20;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.width = i2;
                    window.setAttributes(attributes);
                }

                public static /* synthetic */ void m(G g, EditText editText, EditText editText2) {
                    g.getClass();
                    g.u("cloud123", editText.getText().toString() + "|" + editText2.getText().toString() + "|Y");
                }

                private void new123(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 123个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.62
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShow123RegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.63
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String strJ = m.a().j();
                                if (TextUtils.isEmpty(strJ)) {
                                    final String str = "获取失败：账号未登录或Token已失效";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.63.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str);
                                        }
                                    });
                                    return;
                                }
                                HashMap map2 = new HashMap();
                                map2.put("Authorization", "Bearer " + strJ);
                                map2.put("platform", "web");
                                map2.put("user-agent", "Dart/2.19(dart:io)-openlist");
                                map2.put("referer", "https://yun.123pan.com/");
                                map2.put("origin", "https://yun.123pan.com");
                                JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://open-api.123pan.com/api/v1/user/info", map2));
                                if (jSONObject.optInt("code") != 0) {
                                    final String str2 = "获取失败：账号未登录或Token已失效";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.63.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str2);
                                        }
                                    });
                                    return;
                                }
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                if (jSONObjectOptJSONObject == null) {
                                    final String str3 = "获取失败：返回数据为空";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.63.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str3);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = jSONObjectOptJSONObject.optString("nickname");
                                long jOptLong = jSONObjectOptJSONObject.optLong("spaceUsed");
                                long jOptLong2 = jSONObjectOptJSONObject.optLong("spacePermanent");
                                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("vip");
                                String strE = jOptLong == 0 ? "0 B" : I.e(jOptLong);
                                String strE2 = jOptLong2 == 0 ? "0 B" : I.e(jOptLong2);
                                StringBuilder sb = new StringBuilder();
                                sb.append("👤 用户：");
                                sb.append(strOptString);
                                sb.append("\n\n");
                                sb.append("🏷️ 会员类型：");
                                sb.append(zOptBoolean ? "VIP会员" : "普通用户");
                                sb.append("\n\n");
                                sb.append("💾 存储空间：");
                                sb.append(strE);
                                sb.append(" / ");
                                sb.append(strE2);
                                sb.append("\n\n");
                                sb.append(zOptBoolean ? "✅ 会员有效" : "⚠️ 未开通会员");
                                final String string = sb.toString();
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.63.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(string);
                                    }
                                });
                            } catch (Throwable th) {
                                th.printStackTrace();
                                TextView textView3 = textView2;
                                final String str4 = "获取失败：" + th.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.63.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str4);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void new189(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 天翼个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.52
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShow189RegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53
                        @Override // java.lang.Runnable
                        public void run() {
                            int i = 0;
                            while (true) {
                                try {
                                    String strM16k = l.c().m16k();
                                    if (TextUtils.isEmpty(strM16k)) {
                                        final String str = "获取失败：账号未登录或Cookie已失效";
                                        textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                textView2.setText(str);
                                            }
                                        });
                                        return;
                                    }
                                    HashMap map2 = new HashMap();
                                    map2.put("Referer", "https://cloud.189.cn/");
                                    map2.put("accept", "application/json;charset=UTF-8");
                                    map2.put("Cookie", strM16k);
                                    map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                                    String strL = com.github.catvod.spider.merge.p036k.b.l("https://cloud.189.cn/api/portal/getUserSizeInfo.action", map2);
                                    JSONObject jSONObject = new JSONObject(strL);
                                    String strOptString = jSONObject.optString("errorCode");
                                    if (TextUtils.isEmpty(strOptString)) {
                                        JSONObject jSONObject2 = new JSONObject(strL);
                                        if (jSONObject2.optInt("res_code") != 0) {
                                            TextView textView3 = textView2;
                                            final String str2 = "获取信息失败：" + jSONObject2.optString("res_message");
                                            textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    textView2.setText(str2);
                                                }
                                            });
                                            return;
                                        }
                                        String strOptString2 = jSONObject2.optString("account");
                                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("cloudCapacityInfo");
                                        long jOptLong = 0;
                                        long jOptLong2 = 0;
                                        if (jSONObjectOptJSONObject != null) {
                                            jOptLong = jSONObjectOptJSONObject.optLong("usedSize", 0L);
                                            jOptLong2 = jSONObjectOptJSONObject.optLong("totalSize", 0L);
                                        }
                                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("familyCapacityInfo");
                                        String strE = I.e(jOptLong);
                                        if (TextUtils.isEmpty(strE)) {
                                            strE = "0 B";
                                        }
                                        String strE2 = I.e(jOptLong2);
                                        if (TextUtils.isEmpty(strE2)) {
                                            strE2 = "0 B";
                                        }
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("👤 账号：");
                                        sb.append(strOptString2);
                                        sb.append("\n\n");
                                        sb.append("☁️ 个人云空间：");
                                        sb.append(strE);
                                        sb.append(" / ");
                                        sb.append(strE2);
                                        if (jSONObjectOptJSONObject2 != null) {
                                            sb.append("\n\n");
                                            sb.append("🏠 家庭云空间：");
                                            String strE3 = I.e(jSONObjectOptJSONObject2.optLong("usedSize", 0L));
                                            if (TextUtils.isEmpty(strE3)) {
                                                strE3 = "0 B";
                                            }
                                            sb.append(strE3);
                                            sb.append(" / ");
                                            String strE4 = I.e(jSONObjectOptJSONObject2.optLong("totalSize", 0L));
                                            if (TextUtils.isEmpty(strE4)) {
                                                strE4 = "0 B";
                                            }
                                            sb.append(strE4);
                                        }
                                        sb.append("\n");
                                        final String string = sb.toString();
                                        textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                textView2.setText(string);
                                            }
                                        });
                                        return;
                                    }
                                    if (!"InvalidSessionKey".equals(strOptString)) {
                                        TextView textView4 = textView2;
                                        final String str3 = "获取信息失败：" + jSONObject.optString("errorMsg");
                                        textView4.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                textView2.setText(str3);
                                            }
                                        });
                                        return;
                                    }
                                    if (i >= 1) {
                                        final String str4 = "获取失败：账号未登录或Cookie已失效";
                                        textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                textView2.setText(str4);
                                            }
                                        });
                                        return;
                                    } else {
                                        i++;
                                        l.t();
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    TextView textView5 = textView2;
                                    final String str5 = "获取失败：" + e.getMessage();
                                    textView5.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.53.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str5);
                                        }
                                    });
                                    return;
                                }
                            }
                        }
                    })).start();
                }

                private void newaliyun(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 阿里个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.12
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShowAliyunRegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.13

                        /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.G$13$1, reason: invalid class name */
                        class AnonymousClass1 implements Runnable {
                            final /* synthetic */ String val$text;

                            AnonymousClass1(String str) {
                                this.val$text = str;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                textView2.setText(this.val$text);
                            }
                        }

                        private boolean tryFetchUserInfo() {
                            String str;
                            try {
                                HashMap map2 = new HashMap();
                                map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                                map2.put("Referer", "https://www.aliyundrive.com/");
                                map2.put("authorization", com.github.catvod.spider.merge.p027b.i.d().g().c().a());
                                map2.put("X-Canary", "client=Android,app=adrive,version=v4.3.1");
                                JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://user.aliyundrive.com/v2/user/get", "{}", map2).a());
                                String strOptString = jSONObject.optString("nick_name");
                                String strOptString2 = jSONObject.optString("vip_identity");
                                JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("https://api.aliyundrive.com/v2/databox/get_personal_info", "{}", map2).a());
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("personal_rights_info");
                                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("personal_space_info");
                                if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
                                    return false;
                                }
                                jSONObjectOptJSONObject.optString("name");
                                long jOptLong = jSONObjectOptJSONObject2.optLong("used_size");
                                long jOptLong2 = jSONObjectOptJSONObject2.optLong("total_size");
                                String strE = jOptLong != 0 ? I.e(jOptLong) : "0 B";
                                String strE2 = jOptLong2 != 0 ? I.e(jOptLong2) : "0 B";
                                StringBuilder sb = new StringBuilder();
                                sb.append("👤 用户：");
                                sb.append(strOptString);
                                sb.append("\n\n");
                                sb.append("👑️ 会员类型：");
                                if (strOptString2.equals("vip")) {
                                    str = "VIP会员";
                                } else {
                                    str = strOptString2.equals("svip") ? "超级会员" : "普通用户";
                                }
                                sb.append(str);
                                sb.append("\n\n");
                                sb.append("💾 存储空间：");
                                sb.append(strE);
                                sb.append(" / ");
                                sb.append(strE2);
                                sb.append("\n");
                                textView2.post(new AnonymousClass1(sb.toString()));
                                return true;
                            } catch (Exception e) {
                                return false;
                            }
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (tryFetchUserInfo()) {
                                    return;
                                }
                                if (com.github.catvod.spider.merge.p027b.i.d().t()) {
                                    tryFetchUserInfo();
                                } else {
                                    textView2.post(new AnonymousClass1("获取失败：账号未登录或Token已失效"));
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                TextView textView3 = textView2;
                                final String str = "获取失败：" + e.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.13.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void newbaidu(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 百度个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.42
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShowBaiduRegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.43
                        @Override // java.lang.Runnable
                        public void run() {
                            String strE;
                            String strE2;
                            String strA;
                            try {
                                String strJ = j.f().j();
                                HashMap map2 = new HashMap();
                                map2.put("Referer", "https://pan.baidu.com/");
                                map2.put("Cookie", strJ);
                                map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                                JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/rest/2.0/xpan/nas?method=uinfo", map2));
                                if (jSONObject.optInt("errno") != 0) {
                                    final String str = "获取失败：账号未登录或Cookie已失效";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.43.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = jSONObject.optString("netdisk_name");
                                if (TextUtils.isEmpty(strOptString)) {
                                    strOptString = jSONObject.optString("baidu_name");
                                }
                                int iOptInt = jSONObject.optInt("vip_type");
                                HashMap map3 = new HashMap();
                                map3.put("Referer", "https://pan.baidu.com/");
                                map3.put("Cookie", strJ);
                                map3.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                                JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pan.baidu.com/api/quota?checkfree=1&checkexpire=1", map3));
                                if (jSONObject2.optInt("errno") != 0) {
                                    strE = "容量信息获取失败";
                                    strE2 = "N/A";
                                } else {
                                    long jOptLong = jSONObject2.optLong("used");
                                    long jOptLong2 = jSONObject2.optLong("total");
                                    strE = jOptLong == 0 ? "0 B" : I.e(jOptLong);
                                    strE2 = jOptLong2 == 0 ? "0 B" : I.e(jOptLong2);
                                }
                                if (iOptInt == 0) {
                                    strA = "普通用户";
                                } else if (iOptInt == 1) {
                                    strA = "VIP会员";
                                } else {
                                    strA = iOptInt == 2 ? "超级会员" : I.a("会员类型(", iOptInt);
                                }
                                final String str2 = "👤 用户：" + strOptString + "\n\n👑️ 会员类型：" + strA + "\n\n💾 存储空间：" + strE + " / " + strE2 + "\n";
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.43.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str2);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                TextView textView3 = textView2;
                                final String str3 = "获取失败：" + e.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.43.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str3);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void newbili(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 哔哩哔哩个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73
                        @Override // java.lang.Runnable
                        public void run() {
                            String str;
                            try {
                                String strA = k.a(k.b("/bili_cookie.txt"));
                                if (TextUtils.isEmpty(strA)) {
                                    final String str2 = "获取失败：Cookie为空，请先登录";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str2);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = new JSONObject(strA).optString("cookie");
                                if (TextUtils.isEmpty(strOptString)) {
                                    final String str3 = "获取失败：Cookie字段为空";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str3);
                                        }
                                    });
                                    return;
                                }
                                HashMap map2 = new HashMap();
                                map2.put("Referer", "https://www.bilibili.com/");
                                map2.put("Cookie", strOptString);
                                map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                                JSONObject jSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://api.bilibili.com/x/web-interface/nav", map2));
                                if (jSONObject.optInt("code") != 0) {
                                    TextView textView3 = textView2;
                                    final String str4 = "获取信息失败：" + jSONObject.optString("message");
                                    textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str4);
                                        }
                                    });
                                    return;
                                }
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                if (jSONObjectOptJSONObject == null) {
                                    final String str5 = "获取失败：数据为空";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str5);
                                        }
                                    });
                                    return;
                                }
                                if (!jSONObjectOptJSONObject.optBoolean("isLogin")) {
                                    final String str6 = "获取失败：未登录状态";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str6);
                                        }
                                    });
                                    return;
                                }
                                String strOptString2 = jSONObjectOptJSONObject.optString("uname");
                                long jOptLong = jSONObjectOptJSONObject.optLong("mid");
                                int iOptInt = jSONObjectOptJSONObject.optInt("money");
                                jSONObjectOptJSONObject.optInt("moral");
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("level_info");
                                int iOptInt2 = 0;
                                int iOptInt3 = 0;
                                int iOptInt4 = 0;
                                if (jSONObjectOptJSONObject2 != null) {
                                    iOptInt2 = jSONObjectOptJSONObject2.optInt("current_level");
                                    iOptInt3 = jSONObjectOptJSONObject2.optInt("current_exp");
                                    iOptInt4 = jSONObjectOptJSONObject2.optInt("next_exp");
                                }
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("vip");
                                int iOptInt5 = 0;
                                int iOptInt6 = 0;
                                long jOptLong2 = 0;
                                if (jSONObjectOptJSONObject3 != null) {
                                    iOptInt5 = jSONObjectOptJSONObject3.optInt("status");
                                    iOptInt6 = jSONObjectOptJSONObject3.optInt("type");
                                    jOptLong2 = jSONObjectOptJSONObject3.optLong("due_date");
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append("👤 用户名：");
                                sb.append(strOptString2);
                                sb.append("\n\n");
                                sb.append("🎭 UID：");
                                sb.append(jOptLong);
                                sb.append("\n\n");
                                sb.append("💎 等级：");
                                sb.append(iOptInt2);
                                sb.append("\n\n");
                                sb.append("📊 经验：");
                                sb.append(iOptInt3);
                                sb.append(" / ");
                                sb.append(iOptInt4);
                                sb.append("\n\n");
                                sb.append("💰 硬币：");
                                sb.append(iOptInt);
                                sb.append("\n\n");
                                if (iOptInt5 > 0) {
                                    sb.append("👑 大会员：");
                                    if (iOptInt6 == 2) {
                                        str = "年度大会员";
                                    } else {
                                        str = iOptInt6 == 1 ? "月度大会员" : "已开通";
                                    }
                                    sb.append(str);
                                    sb.append("\n\n");
                                    sb.append("⏰ 到期时间：");
                                    if (jOptLong2 == 0) {
                                        sb.append("永久");
                                    } else {
                                        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jOptLong2)));
                                    }
                                } else {
                                    sb.append("👑 大会员：未开通");
                                }
                                final String string = sb.toString();
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(string);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                TextView textView4 = textView2;
                                final String str7 = "获取失败：" + e.getMessage();
                                textView4.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.73.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str7);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void newguangya(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 光鸭个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.92
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShowGuangyaRegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.93
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String strJ = com.github.catvod.spider.merge.p027b.G.r().j();
                                if (TextUtils.isEmpty(strJ)) {
                                    final String str = "未登录光鸭账号，请先登录";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.93.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str);
                                        }
                                    });
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject(strJ);
                                String str2 = jSONObject.optString("token_type") + " " + jSONObject.optString("access_token");
                                HashMap map2 = new HashMap();
                                map2.put("Authorization", str2);
                                map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                                JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://account.guangyapan.com/v1/user/me", map2));
                                if (!TextUtils.isEmpty(jSONObject2.optString("error"))) {
                                    final String str3 = "获取失败：token已失效或账号异常";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.93.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str3);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = jSONObject2.optString("sub");
                                String strOptString2 = jSONObject2.optString("name");
                                String strOptString3 = jSONObject2.optString("phone_number");
                                String strOptString4 = jSONObject2.optString("created_at");
                                String strOptString5 = jSONObject2.optString("password_updated_at");
                                if (strOptString4 != null) {
                                    strOptString4 = strOptString4.replace("T", " ").replaceAll("\\..*Z", "");
                                }
                                if (strOptString5 != null) {
                                    strOptString5 = strOptString5.replace("T", " ").replaceAll("\\..*Z", "");
                                }
                                final String str4 = "👤 用户：" + strOptString2 + "\n\n🆔 ID：" + strOptString + "\n\n📱 手机：" + strOptString3 + "\n\n📅 注册时间：" + strOptString4 + "\n\n🔑 密码更新：" + strOptString5;
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.93.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str4);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                TextView textView3 = textView2;
                                final String str5 = "获取失败：" + e.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.93.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str5);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void newquark(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 夸克个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册（送1T空间）");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.22
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShowQuarkRegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.23
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String strNickname = w.e().nickname();
                                String strJ = w.e().j();
                                HashMap map2 = new HashMap();
                                map2.put("Referer", "https://pan.quark.cn/");
                                map2.put("Cookie", strJ);
                                map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) quark-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                                JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://drive-pc.quark.cn/1/clouddrive/member?pr=ucpro&fr=pc&fetch_subscribe=true&_ch=home&fetch_identity=true", map2)).optJSONObject("data");
                                if (jSONObjectOptJSONObject == null) {
                                    final String str = "获取失败：账号未登录或Cookie已失效";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.23.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = jSONObjectOptJSONObject.optString("member_type");
                                long jOptLong = jSONObjectOptJSONObject.optLong("use_capacity");
                                long jOptLong2 = jSONObjectOptJSONObject.optLong("total_capacity");
                                long jOptLong3 = jSONObjectOptJSONObject.optLong("super_vip_exp_at");
                                String strE = jOptLong == 0 ? "0 B" : I.e(jOptLong);
                                String strE2 = jOptLong2 == 0 ? "0 B" : I.e(jOptLong2);
                                String str2 = jOptLong3 == 0 ? "已过期" : new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date(jOptLong3));
                                StringBuilder sb = new StringBuilder();
                                sb.append("👤 用户：");
                                sb.append(strNickname);
                                sb.append("\n\n");
                                sb.append("👑 会员：");
                                sb.append(strOptString);
                                sb.append("\n\n");
                                sb.append("⏳ 到期时间：");
                                sb.append(str2);
                                sb.append("\n\n");
                                sb.append("💾 已用空间：");
                                sb.append(strE);
                                sb.append(" / ");
                                sb.append(strE2);
                                sb.append("\n\n");
                                String strA = k.a(k.b("/quark_token.txt"));
                                sb.append((strA == null || strA.length() == 0) ? "🖥️ 夸克TV Token：未登录" : "🖥️ 夸克TV Token：已登录");
                                final String string = sb.toString();
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.23.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(string);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                TextView textView3 = textView2;
                                final String str3 = "获取失败：" + e.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.23.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str3);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void newuc(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 UC个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册（送1T空间）");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.32
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShowUCRegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.33
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                String strNickname = B.c().nickname();
                                String strM12j = B.c().m12j();
                                HashMap map2 = new HashMap();
                                map2.put("Referer", "https://drive.uc.cn/");
                                map2.put("Cookie", strM12j);
                                map2.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) uc-cloud-drive/2.5.20 Chrome/100.0.4896.160 Electron/18.3.5.4-b478491100 Safari/537.36 Channel/pckk_other_ch");
                                JSONObject jSONObjectOptJSONObject = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://pc-api.uc.cn/1/clouddrive/member?pr=UCBrowser&fr=pc&fetch_subscribe=true&_ch=home", map2)).optJSONObject("data");
                                if (jSONObjectOptJSONObject == null) {
                                    final String str = "获取失败：账号未登录或Cookie已失效";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.33.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = jSONObjectOptJSONObject.optString("member_type");
                                long jOptLong = jSONObjectOptJSONObject.optLong("use_capacity");
                                long jOptLong2 = jSONObjectOptJSONObject.optLong("total_capacity");
                                long jOptLong3 = jSONObjectOptJSONObject.optLong("super_vip_exp_at");
                                String strE = jOptLong == 0 ? "0 B" : I.e(jOptLong);
                                String strE2 = jOptLong2 == 0 ? "0 B" : I.e(jOptLong2);
                                String str2 = jOptLong3 == 0 ? "已过期" : new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date(jOptLong3));
                                StringBuilder sb = new StringBuilder();
                                sb.append("👤 用户：");
                                sb.append(strNickname);
                                sb.append("\n\n");
                                sb.append("👑 会员：");
                                sb.append(strOptString);
                                sb.append("\n\n");
                                sb.append("⏳ 到期时间：");
                                sb.append(str2);
                                sb.append("\n\n");
                                sb.append("💾 已用空间：");
                                sb.append(strE);
                                sb.append(" / ");
                                sb.append(strE2);
                                sb.append("\n\n");
                                String strA = k.a(k.b("/uc_token.txt"));
                                sb.append((strA == null || strA.length() == 0) ? "🖥️ UC TV Token：未登录" : "🖥️ UC TV Token：已登录");
                                final String string = sb.toString();
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.33.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(string);
                                    }
                                });
                            } catch (Throwable th) {
                                th.printStackTrace();
                                TextView textView3 = textView2;
                                final String str3 = "获取失败：" + th.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.33.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str3);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                private void newxunlei(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("👤 迅雷个人中心");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(20.0f);
                    textView.setTypeface(null, 1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(7);
                    linearLayout.addView(textView, layoutParams);
                    final TextView textView2 = new TextView(Init.context());
                    textView2.setText("加载中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(getButtonTextColor());
                    textView2.setTextSize(14.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = I.c(20);
                    layoutParams2.bottomMargin = I.c(20);
                    linearLayout.addView(textView2, layoutParams2);
                    Button button = new Button(Init.context());
                    button.setText("新用户注册（送1T空间）");
                    button.setTextColor(-1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(I.c(40));
                    gradientDrawable.setColor(-14059009);
                    button.setBackground(gradientDrawable);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.82
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            G.this.dismissAlertDialog();
                            G.this.callShowXunleiRegisterDialog();
                        }
                    });
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, I.c(45));
                    int iC2 = I.c(40);
                    layoutParams3.leftMargin = iC2;
                    layoutParams3.rightMargin = iC2;
                    layoutParams3.gravity = 17;
                    linearLayout.addView(button, layoutParams3);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(I.c(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                        limitDialogWidthAuto(alertDialogShow);
                    }
                    this.a = alertDialogShow;
                    new Thread(new SafeRunnable(this, textView2, new Runnable() { // from class: com.github.catvod.spider.merge.m.G.83
                        @Override // java.lang.Runnable
                        public void run() {
                            String str;
                            JSONObject jSONObjectOptJSONObject;
                            StringBuilder sb;
                            String str2;
                            try {
                                String strJ = X.m().j();
                                if (TextUtils.isEmpty(strJ)) {
                                    final String str3 = "未登录迅雷账号，请先登录";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.83.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str3);
                                        }
                                    });
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject(strJ);
                                String str4 = jSONObject.optString("token_type") + " " + jSONObject.optString("access_token");
                                HashMap map2 = new HashMap();
                                map2.put("Authorization", str4);
                                map2.put("User-Agent", X.a());
                                JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l("https://xluser-ssl.xunlei.com/v1/user/me", map2));
                                if (!TextUtils.isEmpty(jSONObject2.optString("error"))) {
                                    final String str5 = "获取失败：token已失效或账号异常";
                                    textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.83.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            textView2.setText(str5);
                                        }
                                    });
                                    return;
                                }
                                String strOptString = jSONObject2.optString("name");
                                String strOptString2 = jSONObject2.optString("email");
                                String strOptString3 = jSONObject2.optString("phone_number");
                                String strOptString4 = jSONObject2.optString("sub");
                                String strOptString5 = jSONObject2.optString("gender");
                                if ("male".equals(strOptString5)) {
                                    str = "👨 男";
                                } else {
                                    str = "female".equals(strOptString5) ? "👩 女" : "❓ 未知";
                                }
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("vip_info");
                                String string = "普通用户";
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                                    int iOptInt = jSONObjectOptJSONObject.optInt("is_vip");
                                    int iOptInt2 = jSONObjectOptJSONObject.optInt("level");
                                    if (iOptInt == 1) {
                                        sb = new StringBuilder();
                                        str2 = "💎 VIP会员 Lv.";
                                    } else {
                                        sb = new StringBuilder();
                                        str2 = "⭐ 普通用户 Lv.";
                                    }
                                    sb.append(str2);
                                    sb.append(iOptInt2);
                                    string = sb.toString();
                                }
                                final String str6 = "👤 用户：" + strOptString + "\n\n🆔 ID：" + strOptString4 + "\n\n👤 性别：" + str + "\n\n📧 邮箱：" + strOptString2 + "\n\n📱 手机：" + strOptString3 + "\n\n👑 会员：" + string;
                                textView2.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.83.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str6);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                TextView textView3 = textView2;
                                final String str7 = "获取失败：" + e.getMessage();
                                textView3.post(new Runnable() { // from class: com.github.catvod.spider.merge.m.G.83.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        textView2.setText(str7);
                                    }
                                });
                            }
                        }
                    })).start();
                }

                public static /* synthetic */ void o(G g, Map map) {
                    g.C();
                    map.put("button", "0");
                    map.put("input", "1");
                    g.w(map);
                }

                public static /* synthetic */ void p(G g, Map map, String str) {
                    g.getClass();
                    map.put("push", "");
                    map.put("flag", g.r(str));
                    map.put("button", "1");
                    Init.execute(new q(g, map, 1));
                }

                private void panView(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("云盘搜索视图"));
                    String[] strArr = {"文件夹视图", "文件列表视图"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("panView");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new com.github.catvod.spider.merge.A.f()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void pansou(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("盘搜域名"));
                    String[] strArr = {"https://so.252035.xyz", "https://pansou.app"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("pansouUrl");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new com.github.catvod.spider.merge.A.j()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void proxyMode(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    int iC = I.c(20);
                    int iC2 = I.c(12);
                    linearLayout.setPadding(iC, iC2, iC, iC2);
                    TextView textView = new TextView(Init.context());
                    textView.setText("多线程状态");
                    textView.setGravity(17);
                    textView.setTextColor(-125269880);
                    textView.setTextSize(22.0f);
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = I.c(8);
                    linearLayout.addView(textView, layoutParams);
                    LinearLayout linearLayout2 = new LinearLayout(Init.context());
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    TextView textView2 = new TextView(Init.context());
                    textView2.setText("Go: 检测中...");
                    textView2.setGravity(17);
                    textView2.setTextColor(-125269880);
                    textView2.setTextSize(14.0f);
                    textView2.setTypeface(Typeface.defaultFromStyle(0));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
                    layoutParams2.weight = 1.0f;
                    layoutParams2.rightMargin = I.c(20);
                    linearLayout2.addView(textView2, layoutParams2);
                    View view = new View(Init.context());
                    view.setBackgroundColor(-3355444);
                    linearLayout2.addView(view, new LinearLayout.LayoutParams(1, I.c(32)));
                    TextView textView3 = new TextView(Init.context());
                    textView3.setText("Java: 检测中...");
                    textView3.setGravity(17);
                    textView3.setTextColor(-125269880);
                    textView3.setTextSize(14.0f);
                    textView3.setTypeface(Typeface.defaultFromStyle(0));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
                    layoutParams3.weight = 1.0f;
                    layoutParams3.leftMargin = I.c(20);
                    linearLayout2.addView(textView3, layoutParams3);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams4.bottomMargin = I.c(16);
                    linearLayout.addView(linearLayout2, layoutParams4);
                    String[] strArr = {"🐹 Go多线程（高性能）", "☕ Java多线程（稳定）"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("proxyMode");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].contains(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("选择代理引擎")).setView(linearLayout).setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new k()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                    new Thread(new b(textView2, textView3)).start();
                }

                public static G q() {
                    return a.a;
                }

                private void quarkQuality(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("夸克网盘画质"));
                    String[] strArr = {"夸克原画", "夸克普画", "夸克无限", "夸克原画|夸克普画", "夸克普画|夸克原画"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("quarkQuality");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new com.github.catvod.spider.merge.p026a.c()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void quarkThread(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("夸克网盘线程"));
                    String[] strArr = {"4", "8", "16", "32", "64", "128", "256"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("quarkThread");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new c0()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void quarktip(Map<String, String> map) {
                    Activity configActivity = Init.getConfigActivity();
                    AlertDialog.Builder builder = new AlertDialog.Builder(Init.getConfigActivity());
                    builder.setCustomTitle(createTitleView(map.get("flag")));
                    LinearLayout linearLayout = new LinearLayout(configActivity);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    int iC = I.c(24);
                    int iC2 = I.c(20);
                    linearLayout.setPadding(iC, iC2, iC, iC2);
                    TextView textView = new TextView(configActivity);
                    textView.setText("✦ 夸克原画\n4K画质，超级会员不限速，非会员建议观看10G以内视频\n\n✦ 夸克普画\n转码画质，超级会员4K，非会员标清\n\n✦ 夸克普画(授权夸克TV Token)\n转码4K画质，不限速\n\n✦ 夸克无限\n4K画质，不转存，超级会员不限速，非会员建议观看30G以内视频");
                    textView.setGravity(0);
                    textView.setTextSize(14.0f);
                    textView.setTextColor(getButtonTextColor());
                    textView.setLineSpacing(1.5f, 1.5f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = I.c(16);
                    linearLayout.addView(textView, layoutParams);
                    TextView textView2 = new TextView(configActivity);
                    textView2.setText("⚠ 夸克网盘会自动创建临时缓存文件夹 Quarktemp，文件夹内的文件会定时清空，请不要存放任何文件！");
                    textView2.setGravity(17);
                    textView2.setTextColor(-3857889);
                    textView2.setTextSize(13.0f);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-202522);
                    gradientDrawable.setCornerRadius(8.0f);
                    textView2.setBackground(gradientDrawable);
                    int iC3 = I.c(12);
                    textView2.setPadding(iC3, iC3, iC3, iC3);
                    linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
                    TextView textView3 = new TextView(configActivity);
                    textView3.setText("✓ 我知道了");
                    textView3.setGravity(17);
                    textView3.setTextColor(-15043608);
                    textView3.setTextSize(16.0f);
                    textView3.setOnClickListener(new AnonymousClass8());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.topMargin = I.c(24);
                    layoutParams2.gravity = 1;
                    linearLayout.addView(textView3, layoutParams2);
                    AlertDialog alertDialogShow = builder.setView(linearLayout).setCancelable(true).show();
                    Init.execute(new q(this, map, 0));
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                    this.a = alertDialogShow;
                }

                public static int r(int i) {
                    return Math.round(i * Init.getConfigActivity().getResources().getDisplayMetrics().density);
                }

                private String r(String str) {
                    if ("ali".equals(str)) {
                        return "请使用阿里云盘扫描二维码";
                    }
                    if ("quark".equals(str)) {
                        return "请使用夸克浏览器扫描二维码";
                    }
                    if ("uc".equals(str)) {
                        return "请使用UC浏览器扫描二维码";
                    }
                    if ("xunlei".equals(str)) {
                        return "请使用迅雷扫描二维码";
                    }
                    if ("guangya".equals(str)) {
                        return "请使用光鸭云盘扫描二维码";
                    }
                    if ("bili".equals(str)) {
                        return "请使用哔哩哔哩扫描二维码";
                    }
                    return ("cloud189".equals(str) || "cloud".equals(str)) ? "请使用天翼云盘扫描二维码" : "请使用浏览器扫描二维码";
                }

                public static void restartApp() {
                    try {
                        new Handler(Looper.getMainLooper()).postDelayed(new HH$1(Init.context()), 500L);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                private JSONObject s(String str) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (str.equals("ali")) {
                            return buildAliQrInfo(jSONObject);
                        }
                        if (str.equals("quark")) {
                            return buildQuarkQrInfo(jSONObject);
                        }
                        if (str.equals("uc")) {
                            return buildUcQrInfo(jSONObject);
                        }
                        if (str.equals("bili")) {
                            return buildBiliQrInfo(jSONObject);
                        }
                        if (str.equals("xunlei")) {
                            return buildXunleiQrInfo(jSONObject);
                        }
                        if (str.equals("guangya")) {
                            return buildGuangyaQrInfo(jSONObject);
                        }
                        if (str.equals("cloud")) {
                            return buildCloudQrInfo(jSONObject);
                        }
                        return str.equals("baidu") ? buildBaiduQrInfo(jSONObject) : new JSONObject();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return new JSONObject();
                    }
                }

                private void show123RegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册123云盘✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://www.123pan.com");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private void show189RegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册天翼云盘✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://h5.cloud.189.cn");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private void showAliyunRegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册阿里云盘✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://www.alipan.com");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                /* JADX WARN: Code duplicated, block: B:49:0x0189 A[Catch: Exception -> 0x020a, TryCatch #0 {Exception -> 0x020a, blocks: (B:4:0x0009, B:6:0x001f, B:8:0x003b, B:11:0x0099, B:13:0x00a1, B:15:0x00ac, B:16:0x00b0, B:18:0x00c1, B:20:0x00c9, B:34:0x012e, B:36:0x0145, B:40:0x0159, B:42:0x0161, B:44:0x0169, B:46:0x0171, B:47:0x017c, B:35:0x0139, B:22:0x00d1, B:24:0x00e1, B:26:0x00eb, B:27:0x0108, B:29:0x0112, B:30:0x0119, B:32:0x0124, B:50:0x019e, B:52:0x01b5, B:53:0x01d2, B:55:0x01dc, B:56:0x01e3, B:58:0x01ea, B:59:0x01f1, B:61:0x01f8, B:62:0x01ff, B:49:0x0189, B:5:0x000c), top: B:66:0x0007 }] */
                private void showAuthDialog(final Map map, final String str, String str2, boolean z, boolean z2, boolean z3) {
                    try {
                        String strOptString = z3 ? this.b : new JSONObject((String) map.get("url")).optString("url");
                        LinearLayout linearLayout = new LinearLayout(Init.context());
                        linearLayout.setOrientation(1);
                        linearLayout.setGravity(17);
                        linearLayout.setBackgroundColor(getBgColor());
                        if (z) {
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams.topMargin = I.c(20);
                            TextView textView = new TextView(Init.context());
                            textView.setText(str2);
                            textView.setTextSize(18.0f);
                            textView.setGravity(17);
                            textView.setTextColor(getButtonTextColor());
                            linearLayout.addView(textView, layoutParams);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams2.topMargin = I.c(10);
                            ImageView imageView = new ImageView(Init.context());
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setImageBitmap(m.a(strOptString));
                            linearLayout.addView(imageView, layoutParams2);
                            Init.execute(new p(this, map, 0));
                        }
                        final EditText editTextAddInputWithHint = null;
                        if (z2) {
                            if ("cloud".equals(str)) {
                                map.put("flag", "请输入天翼云盘账号密码");
                                y(map);
                                return;
                            }
                            editTextAddInputWithHint = addInputWithHint(linearLayout, str);
                        }
                        AlertDialog.Builder view = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout);
                        if (z) {
                            if (!"xunlei".equals(str) && !"guangya".equals(str)) {
                                AlertDialog.Builder positiveButton = z3 ? view.setPositiveButton("扫码授权", new o(this, map, str, 0)) : view.setPositiveButton("远程输入", new x(this, map, 0));
                                if ((Init.context().getPackageManager().hasSystemFeature("android.hardware.type.television") ? false : true) && !"ali".equals(str) && !"cloud123".equals(str) && !"cloud".equals(str)) {
                                    positiveButton = positiveButton.setNeutralButton("APP授权", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.A
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            G.b(this.a, map);
                                        }
                                    });
                                }
                                view = positiveButton.setNegativeButton("手动输入", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.B
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        G.o(this.a, map);
                                    }
                                });
                                if (z2) {
                                    final EditText editText = null;
                                    view = view.setNeutralButton("扫码授权", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.F
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            G.e(this.a, map, str);
                                        }
                                    }).setNegativeButton("确定", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.z
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            final G g = this.a;
                                            final EditText editText2 = editTextAddInputWithHint;
                                            final String str3 = str;
                                            EditText editText3 = editText;
                                            g.getClass();
                                            if (editText2 != null && !TextUtils.isEmpty(editText2.getText().toString())) {
                                                Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.m.w
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        G.g(g, str3, editText2);
                                                    }
                                                });
                                            }
                                            if (editText3 == null || TextUtils.isEmpty(editText3.getText().toString())) {
                                                return;
                                            }
                                            Init.execute(new r(g, editText3, 4));
                                        }
                                    });
                                }
                            } else {
                                if (Init.context().getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                                    AlertDialog alertDialogShow = view.show();
                                    Window window = alertDialogShow.getWindow();
                                    if (window != null) {
                                        GradientDrawable gradientDrawable = new GradientDrawable();
                                        gradientDrawable.setShape(0);
                                        gradientDrawable.setColor(getBgColor());
                                        gradientDrawable.setCornerRadius(r(24));
                                        window.setBackgroundDrawable(gradientDrawable);
                                    }
                                    limitDialogWidthAuto(alertDialogShow);
                                    Button button = alertDialogShow.getButton(-1);
                                    if (button != null) {
                                        button.setTextColor(getButtonTextColor());
                                    }
                                    this.a = alertDialogShow;
                                    alertDialogShow.setOnCancelListener(new H0(this));
                                    return;
                                }
                                view.setNeutralButton("APP授权", (DialogInterface.OnClickListener) null);
                            }
                        } else if (z2) {
                            final EditText editText2 = null;
                            view = view.setNeutralButton("扫码授权", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.F
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    G.e(this.a, map, str);
                                }
                            }).setNegativeButton("确定", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.z
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    final G g = this.a;
                                    final EditText editText3 = editTextAddInputWithHint;
                                    final String str3 = str;
                                    EditText editText4 = editText2;
                                    g.getClass();
                                    if (editText3 != null && !TextUtils.isEmpty(editText3.getText().toString())) {
                                        Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.m.w
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                G.g(g, str3, editText3);
                                            }
                                        });
                                    }
                                    if (editText4 == null || TextUtils.isEmpty(editText4.getText().toString())) {
                                        return;
                                    }
                                    Init.execute(new r(g, editText4, 4));
                                }
                            });
                        }
                        AlertDialog alertDialogShow2 = view.show();
                        alertDialogShow2.getButton(-3).setOnClickListener(new AuthClickListener(this, map));
                        Window window2 = alertDialogShow2.getWindow();
                        if (window2 != null) {
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(0);
                            gradientDrawable2.setColor(getBgColor());
                            gradientDrawable2.setCornerRadius(r(24));
                            window2.setBackgroundDrawable(gradientDrawable2);
                        }
                        limitDialogWidthAuto(alertDialogShow2);
                        Button button2 = alertDialogShow2.getButton(-1);
                        if (button2 != null) {
                            button2.setTextColor(getButtonTextColor());
                        }
                        Button button3 = alertDialogShow2.getButton(-2);
                        if (button3 != null) {
                            button3.setTextColor(getButtonTextColor());
                        }
                        Button button4 = alertDialogShow2.getButton(-3);
                        if (button4 != null) {
                            button4.setTextColor(getButtonTextColor());
                        }
                        this.a = alertDialogShow2;
                        alertDialogShow2.setOnCancelListener(new H0(this));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                private void showBaiduRegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册百度网盘✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://pan.baidu.com");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private void showGuangyaRegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册光鸭云盘✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://app.guangyapan.com/pan");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private void showQuarkRegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册夸克网盘✨\n✨新用户注册赠送1T空间✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://pan.quark.cn/s/990a458d3170");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private void showUCRegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册UC网盘✨\n✨新用户注册赠送1T空间✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://drive.uc.cn/s/58d64373f76e4");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private void showXunleiRegisterDialog() {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText("✨扫码下载APP注册迅雷云盘✨\n✨新用户注册赠送1T空间✨");
                    textView.setGravity(17);
                    textView.setTextColor(getButtonTextColor());
                    textView.setTextSize(18.0f);
                    textView.setTypeface(null, 1);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    ImageView imageView = new ImageView(Init.context());
                    Bitmap bitmapA = m.a("https://pan.xunlei.com/s/VP5xvLiv7MJJvY0KFSrCJXzSA1");
                    if (bitmapA != null) {
                        imageView.setImageBitmap(bitmapA);
                    }
                    int iC2 = I.c(200);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams.topMargin = I.c(20);
                    layoutParams.gravity = 17;
                    linearLayout.addView(imageView, layoutParams);
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                }

                private String u(String str, String str2) {
                    String str3;
                    String str4;
                    try {
                        if ("ali".equals(str)) {
                            if (com.github.catvod.spider.merge.p027b.i.d().t(str2)) {
                                I.i("阿里云盘授权成功");
                            }
                        } else if ("quark".equals(str)) {
                            if (w.e().v(str2)) {
                                I.i("夸克网盘授权成功");
                                new Thread(aa.a).start();
                            }
                        } else if ("uc".equals(str)) {
                            if (B.c().t(str2)) {
                                I.i("UC网盘授权成功");
                                new Thread(ab.b).start();
                            }
                        } else if ("xunlei".equals(str)) {
                            if (X.m().t(str2)) {
                                I.i("迅雷云盘授权成功");
                                new Thread(ad.d).start();
                            }
                        } else if ("guangya".equals(str)) {
                            if (com.github.catvod.spider.merge.p027b.G.r().t(str2)) {
                                I.i("光鸭云盘授权成功");
                            }
                        } else if ("bili".equals(str)) {
                            if (AmuBiliV2.refreshUser(str2)) {
                                I.i("哔哩哔哩授权成功");
                            }
                        } else {
                            if ("cloud123".equals(str)) {
                                String[] strArrSplit = str2.split("\\|");
                                if (m.a().j(strArrSplit[0], strArrSplit[1])) {
                                    str4 = "123云盘登录成功";
                                } else {
                                    str4 = "123云盘登录失败:" + m.a().f();
                                }
                                if (strArrSplit.length == 3) {
                                    I.i(str4);
                                }
                                B();
                                return str4;
                            }
                            if ("cloud189".equals(str)) {
                                String[] strArrSplit2 = str2.split("\\|");
                                if (l.c().b(strArrSplit2[0], strArrSplit2[1])) {
                                    str3 = "天翼云盘登录成功";
                                } else {
                                    str3 = "天翼云盘登录失败:" + l.c().i();
                                }
                                if (strArrSplit2.length == 3) {
                                    I.i(str3);
                                }
                                B();
                                return str3;
                            }
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        B();
                        throw th;
                    }
                    B();
                    return "推送成功,请在设备上查看";
                }

                private void ucQuality(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("UC网盘画质"));
                    String[] strArr = {"UC原画", "UC普画", "UC无限", "UC原画|UC普画", "UC普画|UC原画"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("ucQuality");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new com.github.catvod.spider.merge.p026a.d()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void ucThread(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("UC网盘线程"));
                    String[] strArr = {"自动", "4", "8", "16", "32", "64", "128", "256"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("ucThread");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new d0()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void uctip(Map<String, String> map) {
                    Activity configActivity = Init.getConfigActivity();
                    AlertDialog.Builder builder = new AlertDialog.Builder(Init.getConfigActivity());
                    builder.setCustomTitle(createTitleView(map.get("flag")));
                    LinearLayout linearLayout = new LinearLayout(configActivity);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    int iC = I.c(24);
                    int iC2 = I.c(20);
                    linearLayout.setPadding(iC, iC2, iC, iC2);
                    TextView textView = new TextView(configActivity);
                    textView.setText("✦ UC原画\n4K画质，超级会员不限速，非会员建议观看5G以内的视频\n\n✦ UC普画\n转码画质，超级会员4K，非会员标清\n\n✦ UC普画(授权UC TV Token)\n转码4K画质，不限速\n\n✦ UC无限\n4K画质，不转存，不限速");
                    textView.setGravity(0);
                    textView.setTextSize(14.0f);
                    textView.setTextColor(getButtonTextColor());
                    textView.setLineSpacing(1.5f, 1.5f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.bottomMargin = I.c(16);
                    linearLayout.addView(textView, layoutParams);
                    TextView textView2 = new TextView(configActivity);
                    textView2.setText("⚠ UC网盘会自动创建临时缓存文件夹 UCtemp，文件夹内的文件会定时清空，请不要存放任何文件！");
                    textView2.setGravity(17);
                    textView2.setTextColor(-3857889);
                    textView2.setTextSize(13.0f);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-202522);
                    gradientDrawable.setCornerRadius(8.0f);
                    textView2.setBackground(gradientDrawable);
                    int iC3 = I.c(12);
                    textView2.setPadding(iC3, iC3, iC3, iC3);
                    linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
                    TextView textView3 = new TextView(configActivity);
                    textView3.setText("✓ 我知道了");
                    textView3.setGravity(17);
                    textView3.setTextColor(-15043608);
                    textView3.setTextSize(16.0f);
                    textView3.setOnClickListener(new AnonymousClass8());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.topMargin = I.c(24);
                    layoutParams2.gravity = 1;
                    linearLayout.addView(textView3, layoutParams2);
                    AlertDialog alertDialogShow = builder.setView(linearLayout).setCancelable(true).show();
                    Init.execute(new q(this, map, 0));
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setColor(getBgColor());
                        gradientDrawable2.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable2);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                    this.a = alertDialogShow;
                }

                private void update(Map<String, String> map) {
                    Activity configActivity = Init.getConfigActivity();
                    String str = "开启".equals(new JsonParser().parse(k.a(k.d("/config.json"))).getAsJsonObject().get("update").getAsString()) ? "当前状态：已开启" : "当前状态：已关闭";
                    AlertDialog.Builder builder = new AlertDialog.Builder(configActivity);
                    builder.setCustomTitle(createTitleView("检查更新"));
                    TextView textView = new TextView(configActivity);
                    textView.setText(str);
                    textView.setGravity(17);
                    textView.setTextSize(16.0f);
                    textView.setTextColor(getButtonTextColor());
                    textView.setPadding(r(40), r(24), r(40), r(24));
                    AlertDialog alertDialogCreate = builder.setView(textView).setPositiveButton("开启", new UpdateListener(true)).setNegativeButton("关闭", new UpdateListener(false)).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    alertDialogCreate.getButton(-2).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void v(Map<String, String> map) {
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    int iC = I.c(20);
                    linearLayout.setPadding(iC, iC, iC, iC);
                    TextView textView = new TextView(Init.context());
                    textView.setText(map.get("flag"));
                    textView.setGravity(17);
                    textView.setTextSize(18.0f);
                    textView.setTextColor(getButtonTextColor());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.bottomMargin = I.c(10);
                    linearLayout.addView(textView, layoutParams);
                    int iC2 = I.c(Init.context().getPackageManager().hasSystemFeature("android.hardware.type.television") ? 260 : 200);
                    ImageView imageView = new ImageView(Init.context());
                    imageView.setPadding(30, 30, 30, 30);
                    imageView.setBackgroundColor(-1);
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    imageView.setImageBitmap(j.f().n());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iC2, iC2);
                    layoutParams2.gravity = 17;
                    linearLayout.addView(imageView, layoutParams2);
                    Init.execute(new q(this, map, 0));
                    AlertDialog alertDialogShow = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout).setCancelable(true).show();
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                    this.a = alertDialogShow;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w(Map<String, String> map) {
                    try {
                        String str = map.get("site");
                        if (handleSpecialSite(str, map)) {
                            return;
                        }
                        showAuthDialog(map, str, map.get("flag"), !"0".equals(map.get("button")), !TextUtils.isEmpty(map.get("input")), !TextUtils.isEmpty(map.get("push")));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                private void x(final Map<String, String> map) {
                    final EditText editText = new EditText(Init.context());
                    editText.setHintTextColor(-3355444);
                    editText.setHint("请输入123云盘账号");
                    final EditText editText2 = new EditText(Init.context());
                    editText2.setInputType(145);
                    editText2.setHintTextColor(-3355444);
                    editText2.setHint("请输入123云盘密码");
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    linearLayout.setPadding(0, 0, 0, 0);
                    String str = map.get("model");
                    String str2 = map.get("flag");
                    if (TextUtils.isEmpty(str)) {
                        TextView textView = new TextView(Init.context());
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "请输入123云盘账号密码";
                        }
                        textView.setText(str2);
                        textView.setGravity(17);
                        textView.setTextSize(18.0f);
                        textView.setTextColor(getButtonTextColor());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = I.c(20);
                        layoutParams.bottomMargin = I.c(10);
                        linearLayout.addView(textView, layoutParams);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                        int iC = I.c(16);
                        layoutParams2.setMargins(iC, 0, iC, 0);
                        layoutParams2.bottomMargin = I.c(10);
                        linearLayout.addView(editText, layoutParams2);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                        int iC2 = I.c(16);
                        layoutParams3.setMargins(iC2, 0, iC2, 0);
                        linearLayout.addView(editText2, layoutParams3);
                    } else {
                        TextView textView2 = new TextView(Init.context());
                        textView2.setText("请使用浏览器扫描二维码");
                        textView2.setGravity(17);
                        textView2.setTextColor(getButtonTextColor());
                        textView2.setTextSize(18.0f);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams4.topMargin = I.c(20);
                        layoutParams4.bottomMargin = I.c(10);
                        linearLayout.addView(textView2, layoutParams4);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams5.gravity = 17;
                        ImageView imageView = new ImageView(Init.context());
                        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        imageView.setImageBitmap(m.a(this.b));
                        linearLayout.addView(imageView, layoutParams5);
                    }
                    AlertDialog.Builder view = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout);
                    AlertDialog alertDialogShow = (TextUtils.isEmpty(str) ? view.setNeutralButton("远程输入", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.C

                        /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.C$1, reason: invalid class name */
                        public final /* synthetic */ class AnonymousClass1 implements DialogInterface.OnClickListener {
                            public final /* synthetic */ G a;
                            public final /* synthetic */ Map b;

                            public /* synthetic */ AnonymousClass1(G g, Map map) {
                                this.a = g;
                                this.b = map;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                G g = this.a;
                                Map map = this.b;
                                g.getClass();
                                map.put("model", "1");
                                Init.execute(new A(g, map, 1));
                            }
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            G g = this.a;
                            Map map2 = map;
                            g.getClass();
                            map2.put("model", "1");
                            map2.put("flag", "请使用浏览器扫描二维码");
                            Init.execute(new A(g, map2, 1));
                        }
                    }).setNegativeButton("登录", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.y
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            final G g = this.a;
                            final EditText editText3 = editText;
                            final EditText editText4 = editText2;
                            g.getClass();
                            Init.execute(new Runnable() { // from class: com.github.catvod.spider.merge.m.v
                                @Override // java.lang.Runnable
                                public final void run() {
                                    G.m(g, editText3, editText4);
                                }
                            });
                        }
                    }) : view.setNeutralButton("手动输入", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.D
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            G g = this.a;
                            Map map2 = map;
                            g.getClass();
                            map2.put("model", "");
                            map2.put("flag", "请输入123云盘账号密码");
                            Init.execute(new s(g, map2, 1));
                        }
                    })).show();
                    Button button = alertDialogShow.getButton(-3);
                    if (button != null) {
                        button.setTextColor(getButtonTextColor());
                    }
                    Button button2 = alertDialogShow.getButton(-2);
                    if (button2 != null) {
                        button2.setTextColor(getButtonTextColor());
                    }
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                    this.a = alertDialogShow;
                }

                private void xunleiThread(Map<String, String> map) {
                    AlertDialog.Builder customTitle = new AlertDialog.Builder(Init.getConfigActivity()).setCustomTitle(createTitleView("迅雷云盘线程"));
                    String[] strArr = {"4", "6", "8", "10", "12", "14", "16"};
                    int i = 0;
                    String strA = k.a(k.d("/config.json"));
                    if (!TextUtils.isEmpty(strA)) {
                        try {
                            String strOptString = new JSONObject(strA).optString("xunleiThread");
                            for (int i2 = 0; i2 < strArr.length; i2++) {
                                if (strArr[i2].equals(strOptString)) {
                                    i = i2;
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AlertDialog alertDialogCreate = customTitle.setSingleChoiceItems(strArr, i, new Option()).setPositiveButton("确定", new g0()).create();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    alertDialogCreate.show();
                    alertDialogCreate.getButton(-1).setTextColor(getButtonTextColor());
                    limitDialogWidthAuto(alertDialogCreate);
                }

                private void y(final Map<String, String> map) {
                    EditText editText = new EditText(Init.context());
                    editText.setHintTextColor(-3355444);
                    editText.setHint("请输入天翼云盘账号");
                    EditText editText2 = new EditText(Init.context());
                    editText2.setInputType(145);
                    editText2.setHintTextColor(-3355444);
                    editText2.setHint("请输入天翼云盘密码");
                    LinearLayout linearLayout = new LinearLayout(Init.context());
                    int i = 1;
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(17);
                    linearLayout.setBackgroundColor(getBgColor());
                    linearLayout.setPadding(0, 0, 0, 0);
                    String str = map.get("model");
                    String str2 = map.get("flag");
                    if (TextUtils.isEmpty(str)) {
                        TextView textView = new TextView(Init.context());
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "请输入天翼云盘账号密码";
                        }
                        textView.setText(str2);
                        textView.setGravity(17);
                        textView.setTextSize(18.0f);
                        textView.setTextColor(getButtonTextColor());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = I.c(20);
                        layoutParams.bottomMargin = I.c(10);
                        linearLayout.addView(textView, layoutParams);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                        int iC = I.c(16);
                        layoutParams2.setMargins(iC, 0, iC, 0);
                        layoutParams2.bottomMargin = I.c(10);
                        linearLayout.addView(editText, layoutParams2);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                        int iC2 = I.c(16);
                        layoutParams3.setMargins(iC2, 0, iC2, 0);
                        linearLayout.addView(editText2, layoutParams3);
                    } else {
                        TextView textView2 = new TextView(Init.context());
                        textView2.setText("请使用浏览器扫描二维码");
                        textView2.setGravity(17);
                        textView2.setTextColor(getButtonTextColor());
                        textView2.setTextSize(18.0f);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams4.topMargin = I.c(20);
                        layoutParams4.bottomMargin = I.c(10);
                        linearLayout.addView(textView2, layoutParams4);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams5.gravity = 17;
                        ImageView imageView = new ImageView(Init.context());
                        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        imageView.setImageBitmap(m.a(this.b));
                        linearLayout.addView(imageView, layoutParams5);
                    }
                    AlertDialog.Builder view = new AlertDialog.Builder(Init.getConfigActivity()).setView(linearLayout);
                    AlertDialog alertDialogShow = (TextUtils.isEmpty(str) ? view.setNeutralButton("远程输入", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.E
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            G g = this.a;
                            Map map2 = map;
                            g.getClass();
                            map2.put("model", "1");
                            map2.put("flag", "请使用浏览器扫描二维码");
                            Init.execute(new t(g, map2, 0));
                        }
                    }).setPositiveButton("登录", new o(this, editText, editText2, i)).setNegativeButton("扫码授权", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.7
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            HashMap map2 = new HashMap();
                            map2.put("site", "cloud");
                            map2.put("push", "");
                            map2.put("flag", "请使用天翼云盘扫描二维码");
                            map2.put("button", "1");
                            Init.execute(new q(G.this, map2, 1));
                            dialogInterface.dismiss();
                        }
                    }) : view.setNeutralButton("手动输入", new x(this, map, i)).setNegativeButton("扫码授权", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.merge.m.G.7
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            HashMap map2 = new HashMap();
                            map2.put("site", "cloud");
                            map2.put("push", "");
                            map2.put("flag", "请使用天翼云盘扫描二维码");
                            map2.put("button", "1");
                            Init.execute(new q(G.this, map2, 1));
                            dialogInterface.dismiss();
                        }
                    })).show();
                    Button button = alertDialogShow.getButton(-1);
                    if (button != null) {
                        button.setTextColor(getButtonTextColor());
                    }
                    Button button2 = alertDialogShow.getButton(-2);
                    if (button2 != null) {
                        button2.setTextColor(getButtonTextColor());
                    }
                    Button button3 = alertDialogShow.getButton(-3);
                    if (button3 != null) {
                        button3.setTextColor(getButtonTextColor());
                    }
                    Window window = alertDialogShow.getWindow();
                    if (window != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(getBgColor());
                        gradientDrawable.setCornerRadius(r(24));
                        window.setBackgroundDrawable(gradientDrawable);
                    }
                    limitDialogWidthAuto(alertDialogShow);
                    this.a = alertDialogShow;
                }

                void callShow123RegisterDialog() {
                    show123RegisterDialog();
                }

                void callShow189RegisterDialog() {
                    show189RegisterDialog();
                }

                void callShowAliyunRegisterDialog() {
                    showAliyunRegisterDialog();
                }

                void callShowBaiduRegisterDialog() {
                    showBaiduRegisterDialog();
                }

                void callShowGuangyaRegisterDialog() {
                    showGuangyaRegisterDialog();
                }

                void callShowQuarkRegisterDialog() {
                    showQuarkRegisterDialog();
                }

                void callShowUCRegisterDialog() {
                    showUCRegisterDialog();
                }

                void callShowXunleiRegisterDialog() {
                    showXunleiRegisterDialog();
                }

                void dismissAlertDialog() {
                    AlertDialog alertDialog = this.a;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                }

                public final Object[] t(Map<String, String> map) {
                    try {
                        return "push".equals(map.get("operate")) ? new Object[]{200, "text/plain; charset=utf-8", new ByteArrayInputStream(u(map.get("site"), map.get("token")).getBytes("UTF-8"))} : new Object[]{200, "text/html; charset=utf-8", new ByteArrayInputStream("<!DOCTYPE html> <html lang=\"zh-cmn-Hans\"> <head> <meta charset=\"UTF-8\"> <meta name=\"viewport\" content=\"width=device-width,initial-scale=1,user-scalable=0,viewport-fit-cover\"> <title></title> <style> body { display: flex; flex-direction: column; align-items: center; justify-content: center; min-height: 100vh; margin: 0; font-family: Arial, sans-serif } .container { width: 90%; max-width: 500px; display: flex; flex-direction: column; align-items: center } .title { font-size: 1.2em; margin-bottom: 30px; text-align: center } .title span { color: red; font-weight: bold } .input-wrapper { width: 100%; margin-bottom: 15px } .input-wrapper textarea { width: 100%; height: 100px; box-sizing: border-box; padding: 10px; font-size: 1em; resize: none } .select-container { width: 100%; margin-bottom: 15px } .select-container select { width: 100%; height: 42px; box-sizing: border-box; padding: 0 10px; font-size: 1em; text-align: center; text-align-last: center } .button { width: 100%; height: 42px; box-sizing: border-box; font-size: 1em; margin-bottom: 10px; cursor: pointer } .button.push { background-color: #4CAF50; color: white; border: none } .button.clear { background-color: #f44336; color: white; border: none } .account-wrapper { width: 100%; margin-bottom: 15px; display: none } .account-wrapper input { width: 100%; height: 42px; margin-bottom: 10px; padding: 0 10px; box-sizing: border-box; font-size: 1em } </style> </head> <body> <div class=\"container\"> <div class=\"title\"><span></span></div> <div class=\"select-container\"><select id=\"push_type\"> <option value=\"\">请选择需要操作的云盘</option> <option value=\"uc\">UC Cookie</option> <option value=\"quark\">夸克Cookie</option> <option value=\"ali\">阿里Token</option> <option value=\"bili\">哔哩Cookie</option> <option value=\"cloud189\">天翼云盘登录</option> <option value=\"cloud123\">123云盘登录</option> </select></div><!--原有textarea容器--> <div class=\"input-wrapper\"><textarea id=\"token\" placeholder=\"请输入需要推送的Cookie或Token\"></textarea></div> <!--新增账号密码容器--> <div class=\"account-wrapper\"><input type=\"text\" id=\"account\" placeholder=\"云盘账号\"><input type=\"text\" id=\"password\" placeholder=\"云盘密码\"></div><button class=\"button push\" onclick=\"push()\">推送</button><button class=\"button clear\" onclick=\"clearInput()\">清除</button> </div> <script> document.addEventListener('DOMContentLoaded', function() { const tokenWrapper = document.querySelector('.input-wrapper'); const accountWrapper = document.querySelector('.account-wrapper'); tokenWrapper.style.display = 'none'; accountWrapper.style.display = 'none'; document.getElementById('push_type').addEventListener('change', function() { const is123 = this.value === 'cloud123' || this.value === 'cloud189' ; const hasValue = this.value !== ''; tokenWrapper.style.display = hasValue && !is123 ? 'block' : 'none'; accountWrapper.style.display = is123 ? 'block' : 'none' }) }); function push() { const pushType = document.getElementById('push_type').value; let apiUrl = '/proxy?do=push&site=' + pushType + '&operate=push'; let token = ''; if (pushType === 'cloud123' || pushType === 'cloud189' ) { const account = encodeURIComponent(document.getElementById('account').value); const password = encodeURIComponent(document.getElementById('password').value); token = account + '|' + password; } else { token = encodeURIComponent(document.getElementById('token').value); } apiUrl += '&token=' + token; const xhr = new XMLHttpRequest(); xhr.open('GET', apiUrl, true); xhr.onreadystatechange = function() { if (xhr.readyState === XMLHttpRequest.DONE) { alert(xhr.status === 200 ? xhr.responseText : '请求失败') } }; xhr.send() } function clearInput() { document.getElementById('token').value = ''; document.getElementById('account').value = ''; document.getElementById('password').value = '' } </script> </body> </html>".getBytes("UTF-8"))};
                    } catch (Exception unused) {
                        return new Object[]{200, "text/html; charset=utf-8", new ByteArrayInputStream("ok".getBytes())};
                    }
                }

                public final void z(Map<String, String> map) {
                    try {
                        map.put("url", s(map.get("site")).toString());
                        Init.run(new s(this, map, 0));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
