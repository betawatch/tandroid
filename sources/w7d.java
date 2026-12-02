// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class w7d extends c8d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public kt5[] d;
    public kt5 e;
    public f8d f;
    public kt5 g;
    public int h;

    public w7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private kt5 u(int i2, boolean z) {
        kt5 kt5Var = kt5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                kt5Var = kt5.a(kt5Var, v(i3, z));
            }
        }
        return kt5Var;
    }

    private kt5 w() {
        f8d f8dVar = this.f;
        return f8dVar != null ? f8dVar.a.i() : kt5.e;
    }

    private kt5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            nic.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return kt5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(kt5 kt5Var) {
        this.g = kt5Var;
    }

    @Override // c8d
    public void d(View view) {
        kt5 x = x(view);
        if (x == null) {
            x = kt5.e;
        }
        A(x);
    }

    @Override // c8d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        w7d w7dVar = (w7d) obj;
        return Objects.equals(this.g, w7dVar.g) && B(this.h, w7dVar.h);
    }

    @Override // c8d
    public kt5 f(int i2) {
        return u(i2, false);
    }

    @Override // c8d
    public kt5 g(int i2) {
        return u(i2, true);
    }

    @Override // c8d
    public final kt5 k() {
        kt5 kt5Var = this.e;
        if (kt5Var != null) {
            return kt5Var;
        }
        WindowInsets windowInsets = this.c;
        kt5 b = kt5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // c8d
    public f8d m(int i2, int i3, int i4, int i5) {
        f8d h = f8d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        v7d u7dVar = i6 >= 34 ? new u7d(h) : i6 >= 30 ? new t7d(h) : i6 >= 29 ? new s7d(h) : new r7d(h);
        u7dVar.g(f8d.e(k(), i2, i3, i4, i5));
        u7dVar.e(f8d.e(i(), i2, i3, i4, i5));
        return u7dVar.b();
    }

    @Override // c8d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // c8d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // c8d
    public void q(kt5[] kt5VarArr) {
        this.d = kt5VarArr;
    }

    @Override // c8d
    public void r(f8d f8dVar) {
        this.f = f8dVar;
    }

    @Override // c8d
    public void t(int i2) {
        this.h = i2;
    }

    public kt5 v(int i2, boolean z) {
        kt5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        kt5 kt5Var = kt5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    kt5[] kt5VarArr = this.d;
                    i3 = kt5VarArr != null ? kt5VarArr[x8f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    kt5 k2 = k();
                    kt5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return kt5.b(0, 0, 0, i9);
                    }
                    kt5 kt5Var2 = this.g;
                    if (kt5Var2 != null && !kt5Var2.equals(kt5Var) && (i4 = this.g.d) > w.d) {
                        return kt5.b(0, 0, 0, i4);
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
                        f8d f8dVar = this.f;
                        iq3 e = f8dVar != null ? f8dVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = fo.n(e.a);
                                i6 = fo.p(e.a);
                                i7 = fo.o(e.a);
                                i8 = fo.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return kt5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    kt5 w2 = w();
                    kt5 i10 = i();
                    return kt5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    kt5 k3 = k();
                    f8d f8dVar2 = this.f;
                    i3 = f8dVar2 != null ? f8dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return kt5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return kt5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return kt5.b(0, k().b, 0, 0);
            }
        }
        return kt5Var;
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
        return !v(i2, false).equals(kt5.e);
    }
}
