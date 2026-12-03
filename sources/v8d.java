// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class v8d extends b9d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public fu5[] d;
    public fu5 e;
    public e9d f;
    public fu5 g;
    public int h;

    public v8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private fu5 u(int i2, boolean z) {
        fu5 fu5Var = fu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                fu5Var = fu5.a(fu5Var, v(i3, z));
            }
        }
        return fu5Var;
    }

    private fu5 w() {
        e9d e9dVar = this.f;
        return e9dVar != null ? e9dVar.a.i() : fu5.e;
    }

    private fu5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            rkc.e("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return fu5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(fu5 fu5Var) {
        this.g = fu5Var;
    }

    @Override // b9d
    public void d(View view) {
        fu5 x = x(view);
        if (x == null) {
            x = fu5.e;
        }
        A(x);
    }

    @Override // b9d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        v8d v8dVar = (v8d) obj;
        return Objects.equals(this.g, v8dVar.g) && B(this.h, v8dVar.h);
    }

    @Override // b9d
    public fu5 f(int i2) {
        return u(i2, false);
    }

    @Override // b9d
    public fu5 g(int i2) {
        return u(i2, true);
    }

    @Override // b9d
    public final fu5 k() {
        fu5 fu5Var = this.e;
        if (fu5Var != null) {
            return fu5Var;
        }
        WindowInsets windowInsets = this.c;
        fu5 b = fu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // b9d
    public e9d m(int i2, int i3, int i4, int i5) {
        e9d h = e9d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        u8d t8dVar = i6 >= 34 ? new t8d(h) : i6 >= 30 ? new s8d(h) : i6 >= 29 ? new r8d(h) : new q8d(h);
        t8dVar.g(e9d.e(k(), i2, i3, i4, i5));
        t8dVar.e(e9d.e(i(), i2, i3, i4, i5));
        return t8dVar.b();
    }

    @Override // b9d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // b9d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // b9d
    public void q(fu5[] fu5VarArr) {
        this.d = fu5VarArr;
    }

    @Override // b9d
    public void r(e9d e9dVar) {
        this.f = e9dVar;
    }

    @Override // b9d
    public void t(int i2) {
        this.h = i2;
    }

    public fu5 v(int i2, boolean z) {
        fu5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        fu5 fu5Var = fu5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    fu5[] fu5VarArr = this.d;
                    i3 = fu5VarArr != null ? fu5VarArr[x9f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    fu5 k2 = k();
                    fu5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return fu5.b(0, 0, 0, i9);
                    }
                    fu5 fu5Var2 = this.g;
                    if (fu5Var2 != null && !fu5Var2.equals(fu5Var) && (i4 = this.g.d) > w.d) {
                        return fu5.b(0, 0, 0, i4);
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
                        e9d e9dVar = this.f;
                        dr3 e = e9dVar != null ? e9dVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = so.n(e.a);
                                i6 = so.p(e.a);
                                i7 = so.o(e.a);
                                i8 = so.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return fu5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    fu5 w2 = w();
                    fu5 i10 = i();
                    return fu5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    fu5 k3 = k();
                    e9d e9dVar2 = this.f;
                    i3 = e9dVar2 != null ? e9dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return fu5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return fu5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return fu5.b(0, k().b, 0, 0);
            }
        }
        return fu5Var;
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
        return !v(i2, false).equals(fu5.e);
    }
}
