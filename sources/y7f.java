// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class y7f extends e8f {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public r26[] d;
    public r26 e;
    public h8f f;
    public r26 g;
    public int h;

    public y7f(h8f h8fVar, WindowInsets windowInsets) {
        super(h8fVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private r26 u(int i2, boolean z) {
        r26 r26Var = r26.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                r26Var = r26.a(r26Var, v(i3, z));
            }
        }
        return r26Var;
    }

    private r26 w() {
        h8f h8fVar = this.f;
        return h8fVar != null ? h8fVar.a.i() : r26.e;
    }

    private r26 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            j4f.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return r26.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(r26 r26Var) {
        this.g = r26Var;
    }

    @Override // e8f
    public void d(View view) {
        r26 x = x(view);
        if (x == null) {
            x = r26.e;
        }
        A(x);
    }

    @Override // e8f
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        y7f y7fVar = (y7f) obj;
        return Objects.equals(this.g, y7fVar.g) && B(this.h, y7fVar.h);
    }

    @Override // e8f
    public r26 f(int i2) {
        return u(i2, false);
    }

    @Override // e8f
    public r26 g(int i2) {
        return u(i2, true);
    }

    @Override // e8f
    public final r26 k() {
        r26 r26Var = this.e;
        if (r26Var != null) {
            return r26Var;
        }
        WindowInsets windowInsets = this.c;
        r26 b = r26.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // e8f
    public h8f m(int i2, int i3, int i4, int i5) {
        h8f h = h8f.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        x7f w7fVar = i6 >= 34 ? new w7f(h) : i6 >= 30 ? new v7f(h) : i6 >= 29 ? new u7f(h) : new t7f(h);
        w7fVar.h(h8f.e(k(), i2, i3, i4, i5));
        w7fVar.f(h8f.e(i(), i2, i3, i4, i5));
        return w7fVar.b();
    }

    @Override // e8f
    public boolean o() {
        return this.c.isRound();
    }

    @Override // e8f
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // e8f
    public void q(r26[] r26VarArr) {
        this.d = r26VarArr;
    }

    @Override // e8f
    public void r(h8f h8fVar) {
        this.f = h8fVar;
    }

    @Override // e8f
    public void t(int i2) {
        this.h = i2;
    }

    public r26 v(int i2, boolean z) {
        r26 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        r26 r26Var = r26.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    r26[] r26VarArr = this.d;
                    i3 = r26VarArr != null ? r26VarArr[x9h.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    r26 k2 = k();
                    r26 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return r26.b(0, 0, 0, i9);
                    }
                    r26 r26Var2 = this.g;
                    if (r26Var2 != null && !r26Var2.equals(r26Var) && (i4 = this.g.d) > w.d) {
                        return r26.b(0, 0, 0, i4);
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
                        h8f h8fVar = this.f;
                        rv3 e = h8fVar != null ? h8fVar.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int n = fq.n(e.a);
                                i6 = fq.p(e.a);
                                i7 = fq.o(e.a);
                                i8 = fq.m(e.a);
                                i5 = n;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return r26.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    r26 w2 = w();
                    r26 i10 = i();
                    return r26.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    r26 k3 = k();
                    h8f h8fVar2 = this.f;
                    i3 = h8fVar2 != null ? h8fVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return r26.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return r26.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return r26.b(0, k().b, 0, 0);
            }
        }
        return r26Var;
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
        return !v(i2, false).equals(r26.e);
    }
}
