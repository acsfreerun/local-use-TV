            package com.github.catvod.spider;

            import android.app.Activity;
            import android.app.Application;
            import android.app.Dialog;
            import android.content.Context;
            import android.content.ContextWrapper;
            import android.graphics.Typeface;
            import android.graphics.drawable.ColorDrawable;
            import android.graphics.drawable.GradientDrawable;
            import android.os.Bundle;
            import android.view.View;
            import android.view.Window;
            import android.view.WindowManager;
            import android.widget.TextView;
            import android.widget.Toast;
            import java.util.Calendar;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class EasyTip implements Runnable, Application.ActivityLifecycleCallbacks {
                private static boolean registered;
                private static Context sCtx;
                private Dialog dialog;
                private View view;

                private EasyTip() {
                }

                private static boolean canShow(Context context) {
                    try {
                        return today() != context.getSharedPreferences("easytip", 0).getInt("day", 0);
                    } catch (Throwable th) {
                        return true;
                    }
                }

                private static void markDone(Context context) {
                    try {
                        context.getSharedPreferences("easytip", 0).edit().putInt("day", today()).commit();
                    } catch (Throwable th) {
                    }
                }

                public static void show(Context context) {
                    try {
                        if (registered) {
                            return;
                        }
                        registered = true;
                        sCtx = context;
                        EasyTip easyTip = new EasyTip();
                        Init.post(easyTip);
                        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(easyTip);
                    } catch (Throwable th) {
                    }
                }

                private static void tip(Activity activity) {
                    if (activity != null) {
                        try {
                            if (!canShow(activity) || activity.isFinishing()) {
                                return;
                            }
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(1000.0f);
                            TextView textView = new TextView(activity);
                            textView.setText("Easy提醒：本接口免费");
                            textView.setGravity(17);
                            textView.setTextSize(18.0f);
                            textView.setTextColor(-16777216);
                            textView.setTypeface(Typeface.DEFAULT_BOLD);
                            textView.setMaxLines(1);
                            textView.setIncludeFontPadding(false);
                            textView.setPadding(14, 8, 14, 8);
                            textView.setBackground(gradientDrawable);
                            textView.measure(0, 0);
                            int measuredWidth = textView.getMeasuredWidth();
                            int measuredHeight = textView.getMeasuredHeight();
                            Dialog dialog = new Dialog(activity);
                            dialog.requestWindowFeature(1);
                            dialog.setCancelable(false);
                            dialog.setContentView(textView);
                            dialog.show();
                            markDone(activity);
                            Window window = dialog.getWindow();
                            View decorView = null;
                            if (window != null) {
                                window.setBackgroundDrawable(new ColorDrawable(0));
                                window.setLayout(measuredWidth, measuredHeight);
                                window.addFlags(40);
                                window.clearFlags(2);
                                window.setGravity(17);
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                attributes.y = (activity.getResources().getDisplayMetrics().heightPixels * 22) / 100;
                                window.setAttributes(attributes);
                                decorView = window.getDecorView();
                            }
                            dialog.setCanceledOnTouchOutside(false);
                            if (decorView != null) {
                                decorView.setAlpha(0.0f);
                                decorView.animate().alpha(1.0f).setDuration(250L).start();
                            }
                            EasyTip easyTip = new EasyTip();
                            easyTip.dialog = dialog;
                            easyTip.view = decorView;
                            Init.run(easyTip, 3250);
                        } catch (Throwable th) {
                            try {
                                Context context = sCtx;
                                if (context != null) {
                                    Toast.makeText(context, "Easy提醒：本接口免费", 1).show();
                                }
                            } catch (Throwable th2) {
                            }
                        }
                    }
                }

                private static int today() {
                    try {
                        Calendar calendar = Calendar.getInstance();
                        return (calendar.get(1) * 10000) + ((calendar.get(2) + 1) * 100) + calendar.get(5);
                    } catch (Throwable th) {
                        return 0;
                    }
                }

                private static Activity unwrap(Context context) {
                    int i = 0;
                    for (Context baseContext = context; baseContext != null && i < 8; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                        try {
                            i++;
                            if (!(baseContext instanceof Activity)) {
                                return (Activity) baseContext;
                            }
                            if (!(baseContext instanceof ContextWrapper)) {
                                return null;
                            }
                        } catch (Throwable th) {
                            return null;
                        }
                    }
                    return null;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    try {
                        tip(activity);
                    } catch (Throwable th) {
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    try {
                        tip(activity);
                    } catch (Throwable th) {
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Dialog dialog = this.dialog;
                        if (dialog == null) {
                            Activity activityUnwrap = unwrap(sCtx);
                            if (activityUnwrap != null) {
                                activityUnwrap = Init.getActivity();
                            }
                            tip(activityUnwrap);
                            return;
                        }
                        if (dialog.isShowing()) {
                            View view = this.view;
                            if (view == null) {
                                dialog.dismiss();
                                return;
                            }
                            EasyTip easyTip = new EasyTip();
                            easyTip.dialog = dialog;
                            view.animate().alpha(0.0f).setDuration(250L).withEndAction(easyTip).start();
                        }
                    } catch (Throwable th) {
                        try {
                            Dialog dialog2 = this.dialog;
                            if (dialog2 == null || !dialog2.isShowing()) {
                                return;
                            }
                            dialog2.dismiss();
                        } catch (Throwable th2) {
                        }
                    }
                }
            }
