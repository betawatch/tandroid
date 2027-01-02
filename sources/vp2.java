// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vp2 implements o46 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public aq2 b;

    public /* synthetic */ vp2(aq2 aq2Var, byte b) {
        this.a = b;
        this.b = aq2Var;
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        switch (this.a) {
            case 0:
                if (h46Var == h46.ON_STOP) {
                    Window window = this.b.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        peekDecorView.cancelPendingInputEvents();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (h46Var == h46.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    yp2 yp2Var = this.b.r;
                    aq2 aq2Var = yp2Var.d;
                    aq2Var.getWindow().getDecorView().removeCallbacks(yp2Var);
                    aq2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(yp2Var);
                    return;
                }
                return;
            case 2:
                aq2 aq2Var2 = this.b;
                if (aq2Var2.f == null) {
                    xp2 xp2Var = (xp2) aq2Var2.getLastNonConfigurationInstance();
                    if (xp2Var != null) {
                        aq2Var2.f = xp2Var.a;
                    }
                    if (aq2Var2.f == null) {
                        aq2Var2.f = new qqf();
                    }
                }
                aq2Var2.d.b(this);
                return;
            case 3:
                if (h46Var != h46.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                dv7 dv7Var = this.b.n;
                OnBackInvokedDispatcher a = wp2.a((aq2) r46Var);
                dv7Var.getClass();
                a.getClass();
                dv7Var.e = a;
                dv7Var.b(dv7Var.g);
                return;
            default:
                if (h46Var == h46.ON_DESTROY) {
                    if (c == 0) {
                        try {
                            c = (byte) 2;
                            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                            e = declaredField;
                            declaredField.setAccessible(true);
                            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                            f = declaredField2;
                            declaredField2.setAccessible(true);
                            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                            d = declaredField3;
                            declaredField3.setAccessible(true);
                            c = (byte) 1;
                        } catch (NoSuchFieldException unused) {
                        }
                    }
                    if (c == 1) {
                        InputMethodManager inputMethodManager = (InputMethodManager) this.b.getSystemService("input_method");
                        try {
                            Object obj = d.get(inputMethodManager);
                            if (obj != null) {
                                synchronized (obj) {
                                    try {
                                        try {
                                            View view = (View) e.get(inputMethodManager);
                                            if (view != null) {
                                                if (!view.isAttachedToWindow()) {
                                                    try {
                                                        f.set(inputMethodManager, null);
                                                        inputMethodManager.isActive();
                                                    } catch (IllegalAccessException unused2) {
                                                    }
                                                }
                                            }
                                        } catch (IllegalAccessException unused3) {
                                        }
                                    } catch (ClassCastException unused4) {
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (IllegalAccessException unused5) {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vp2() {
        this.a = (byte) 4;
    }
}
