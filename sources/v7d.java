// default package

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class v7d extends b8d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public lt5[] d;
    public lt5 e;
    public e8d f;
    public lt5 g;
    public int h;

    public v7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private lt5 u(int i2, boolean z) {
        lt5 lt5Var = lt5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                lt5Var = lt5.a(lt5Var, v(i3, z));
            }
        }
        return lt5Var;
    }

    private lt5 w() {
        e8d e8dVar = this.f;
        return e8dVar != null ? e8dVar.a.i() : lt5.e;
    }

    private lt5 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            kic.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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
                    return lt5.b(rect.left, rect.top, rect.right, rect.bottom);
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

    public void A(lt5 lt5Var) {
        this.g = lt5Var;
    }

    @Override // b8d
    public void d(View view) {
        lt5 x = x(view);
        if (x == null) {
            x = lt5.e;
        }
        A(x);
    }

    @Override // b8d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        v7d v7dVar = (v7d) obj;
        return Objects.equals(this.g, v7dVar.g) && B(this.h, v7dVar.h);
    }

    @Override // b8d
    public lt5 f(int i2) {
        return u(i2, false);
    }

    @Override // b8d
    public lt5 g(int i2) {
        return u(i2, true);
    }

    @Override // b8d
    public final lt5 k() {
        lt5 lt5Var = this.e;
        if (lt5Var != null) {
            return lt5Var;
        }
        WindowInsets windowInsets = this.c;
        lt5 b = lt5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // b8d
    public e8d m(int i2, int i3, int i4, int i5) {
        e8d h = e8d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        u7d t7dVar = i6 >= 34 ? new t7d(h) : i6 >= 30 ? new s7d(h) : i6 >= 29 ? new r7d(h) : new q7d(h);
        t7dVar.g(e8d.e(k(), i2, i3, i4, i5));
        t7dVar.e(e8d.e(i(), i2, i3, i4, i5));
        return t7dVar.b();
    }

    @Override // b8d
    public boolean o() {
        return this.c.isRound();
    }

    @Override // b8d
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // b8d
    public void q(lt5[] lt5VarArr) {
        this.d = lt5VarArr;
    }

    @Override // b8d
    public void r(e8d e8dVar) {
        this.f = e8dVar;
    }

    @Override // b8d
    public void t(int i2) {
        this.h = i2;
    }

    public lt5 v(int i2, boolean z) {
        lt5 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        lt5 lt5Var = lt5.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    lt5[] lt5VarArr = this.d;
                    i3 = lt5VarArr != null ? lt5VarArr[w8f.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    lt5 k2 = k();
                    lt5 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return lt5.b(0, 0, 0, i9);
                    }
                    lt5 lt5Var2 = this.g;
                    if (lt5Var2 != null && !lt5Var2.equals(lt5Var) && (i4 = this.g.d) > w.d) {
                        return lt5.b(0, 0, 0, i4);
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
                        e8d e8dVar = this.f;
                        jq3 e = e8dVar != null ? e8dVar.a.e() : e();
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
                            return lt5.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    lt5 w2 = w();
                    lt5 i10 = i();
                    return lt5.b(Math.max(w2.a, i10.a), 0, Math.max(w2.c, i10.c), Math.max(w2.d, i10.d));
                }
                if ((this.h & 2) == 0) {
                    lt5 k3 = k();
                    e8d e8dVar2 = this.f;
                    i3 = e8dVar2 != null ? e8dVar2.a.i() : null;
                    int i11 = k3.d;
                    if (i3 != null) {
                        i11 = Math.min(i11, i3.d);
                    }
                    return lt5.b(k3.a, 0, k3.c, i11);
                }
            }
        } else {
            if (z) {
                return lt5.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return lt5.b(0, k().b, 0, 0);
            }
        }
        return lt5Var;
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
        return !v(i2, false).equals(lt5.e);
    }
}
