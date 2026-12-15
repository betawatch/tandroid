// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class vcd extends bdd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public sw5[] d;
    public sw5 e;
    public edd f;
    public sw5 g;
    public int h;

    public vcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private sw5 u(int i2, boolean z) {
        sw5 sw5Var = sw5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                sw5Var = sw5.a(sw5Var, v(i3, z));
            }
        }
        return sw5Var;
    }

    private sw5 w() {
        edd eddVar = this.f;
        return eddVar != null ? eddVar.a.i() : sw5.e;
    }

    private sw5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            gfc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!i) {
            z();
        }
        Method method = j;
        if (method != null && k != null && l != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) l.get(m.get(invoke));
                if (rect != null) {
                    return sw5.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void z() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public void A(sw5 sw5Var) {
        this.g = sw5Var;
    }

    @Override // bdd
    public void d(View view) {
        sw5 x = x(view);
        if (x == null) {
            x = sw5.e;
        }
        A(x);
    }

    @Override // bdd
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        vcd vcdVar = (vcd) obj;
        return Objects.equals(this.g, vcdVar.g) && B(this.h, vcdVar.h);
    }

    @Override // bdd
    public sw5 f(int i2) {
        return u(i2, false);
    }

    @Override // bdd
    public sw5 g(int i2) {
        return u(i2, true);
    }

    @Override // bdd
    public final sw5 k() {
        sw5 sw5Var = this.e;
        if (sw5Var != null) {
            return sw5Var;
        }
        WindowInsets windowInsets = this.c;
        sw5 b = sw5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // bdd
    public edd m(int i2, int i3, int i4, int i5) {
        edd h = edd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        ucd tcdVar = i6 >= 34 ? new tcd(h) : i6 >= 30 ? new scd(h) : i6 >= 29 ? new rcd(h) : new qcd(h);
        tcdVar.h(edd.e(k(), i2, i3, i4, i5));
        tcdVar.f(edd.e(i(), i2, i3, i4, i5));
        return tcdVar.b();
    }

    @Override // bdd
    public boolean o() {
        return this.c.isRound();
    }

    @Override // bdd
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // bdd
    public void q(sw5[] sw5VarArr) {
        this.d = sw5VarArr;
    }

    @Override // bdd
    public void r(edd eddVar) {
        this.f = eddVar;
    }

    @Override // bdd
    public void t(int i2) {
        this.h = i2;
    }

    public sw5 v(int i2, boolean z) {
        sw5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        sw5 sw5Var = sw5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    sw5[] sw5VarArr = this.d;
                    i3 = sw5VarArr != null ? sw5VarArr[cef.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    sw5 k2 = k();
                    sw5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return sw5.b(0, 0, 0, i9);
                    }
                    sw5 sw5Var2 = this.g;
                    if (sw5Var2 != null && !sw5Var2.equals(sw5Var) && (i4 = this.g.d) > w.d) {
                        return sw5.b(0, 0, 0, i4);
                    }
                } else {
                    if (i2 == 16) {
                        return j();
                    }
                    if (i2 == 32) {
                        return h();
                    }
                    if (i2 == 64) {
                        return l();
                    }
                    if (i2 == 128) {
                        edd eddVar = this.f;
                        zr3 e = eddVar != null ? eddVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = gp.n(e.a);
                                i6 = gp.p(e.a);
                                i7 = gp.o(e.a);
                                i8 = gp.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return sw5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    sw5 w2 = w();
                    sw5 i10 = i();
                    return sw5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    sw5 k3 = k();
                    edd eddVar2 = this.f;
                    i3 = eddVar2 != null ? eddVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return sw5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return sw5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return sw5.b(0, k().b, 0, 0);
            }
        }
        return sw5Var;
    }

    public boolean y(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !v(i2, false).equals(sw5.e);
    }
}
