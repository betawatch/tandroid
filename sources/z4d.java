// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class z4d extends f5d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public lr5[] d;
    public lr5 e;
    public i5d f;
    public lr5 g;
    public int h;

    public z4d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private lr5 u(int i2, boolean z) {
        lr5 lr5Var = lr5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                lr5Var = lr5.a(lr5Var, v(i3, z));
            }
        }
        return lr5Var;
    }

    private lr5 w() {
        i5d i5dVar = this.f;
        return i5dVar != null ? i5dVar.a.i() : lr5.e;
    }

    private lr5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            n1d.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return lr5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(lr5 lr5Var) {
        this.g = lr5Var;
    }

    @Override // f5d
    public void d(View view) {
        lr5 x = x(view);
        if (x == null) {
            x = lr5.e;
        }
        A(x);
    }

    @Override // f5d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        z4d z4dVar = (z4d) obj;
        return Objects.equals(this.g, z4dVar.g) && B(this.h, z4dVar.h);
    }

    @Override // f5d
    public lr5 f(int i2) {
        return u(i2, false);
    }

    @Override // f5d
    public lr5 g(int i2) {
        return u(i2, true);
    }

    @Override // f5d
    public final lr5 k() {
        lr5 lr5Var = this.e;
        if (lr5Var != null) {
            return lr5Var;
        }
        WindowInsets windowInsets = this.c;
        lr5 b = lr5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // f5d
    public i5d m(int i2, int i3, int i4, int i5) {
        i5d h = i5d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        y4d x4dVar = i6 >= 34 ? new x4d(h) : i6 >= 30 ? new w4d(h) : i6 >= 29 ? new v4d(h) : new u4d(h);
        x4dVar.g(i5d.e(k(), i2, i3, i4, i5));
        x4dVar.e(i5d.e(i(), i2, i3, i4, i5));
        return x4dVar.b();
    }

    @Override // f5d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // f5d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // f5d
    public void q(lr5[] lr5VarArr) {
        this.d = lr5VarArr;
    }

    @Override // f5d
    public void r(i5d i5dVar) {
        this.f = i5dVar;
    }

    @Override // f5d
    public void t(int i2) {
        this.h = i2;
    }

    public lr5 v(int i2, boolean z) {
        lr5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        lr5 lr5Var = lr5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    lr5[] lr5VarArr = this.d;
                    i3 = lr5VarArr != null ? lr5VarArr[z5f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    lr5 k2 = k();
                    lr5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return lr5.b(0, 0, 0, i9);
                    }
                    lr5 lr5Var2 = this.g;
                    if (lr5Var2 != null && !lr5Var2.equals(lr5Var) && (i4 = this.g.d) > w.d) {
                        return lr5.b(0, 0, 0, i4);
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
                        i5d i5dVar = this.f;
                        mp3 e = i5dVar != null ? i5dVar.a.e() : e();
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
                            return lr5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    lr5 w2 = w();
                    lr5 i10 = i();
                    return lr5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    lr5 k3 = k();
                    i5d i5dVar2 = this.f;
                    i3 = i5dVar2 != null ? i5dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return lr5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return lr5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return lr5.b(0, k().b, 0, 0);
            }
        }
        return lr5Var;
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
        return !v(i2, false).equals(lr5.e);
    }
}
