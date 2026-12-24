// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class w51 {
    public static w51 x;
    public int a;
    public int b;
    public j41 c;
    public g9b d;
    public final a51 e;
    public final m41 f;
    public final e g;
    public final FrameLayout h;
    public final Runnable i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public s41 q;
    public z41 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public w51(e eVar, FrameLayout frameLayout, a51 a51Var, int i) {
        this.i = new l41(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = a51Var;
        this.o = !(a51Var instanceof b51);
        this.f = new m41(this, a51Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, s41 s41Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, s41Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        w51 w51Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                w51Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof a51) {
                w51Var = ((a51) childAt).bulletin;
                break;
            }
            i++;
        }
        if (w51Var != null) {
            w51Var.c(0L, pq7.f1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        w51 w51Var = x;
        if (w51Var != null) {
            w51Var.b();
        }
    }

    public static w51 f(FrameLayout frameLayout, a51 a51Var, int i) {
        return frameLayout == null ? new t41() : new w51(null, frameLayout, a51Var, i);
    }

    public static w51 g(e eVar, a51 a51Var, int i) {
        if (eVar == null) {
            return new t41();
        }
        if (eVar instanceof yx1) {
            rt4 rt4Var = a51.IN_OUT_OFFSET_Y;
            a51Var.e(-2, 1);
        } else if (eVar instanceof gq3) {
            rt4 rt4Var2 = a51.IN_OUT_OFFSET_Y;
            a51Var.e(-1, 0);
        }
        return new w51(eVar, eVar.getBulletinLayoutContainer(), a51Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, pq7.f1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        a51 a51Var = this.e;
        if (a51Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = m4d.a;
        byte b2 = 1;
        if (a51Var.isLaidOut() || this.u) {
            a51Var.removeCallbacks(this.i);
            if (z) {
                a51Var.transitionRunningExit = true;
                a51Var.delegate = this.q;
                a51Var.invalidate();
                if (j >= 0 && !this.l) {
                    w41 w41Var = new w41();
                    w41Var.a = j;
                    this.r = w41Var;
                } else if (a51Var != null && this.r == null) {
                    this.r = a51Var.createTransition();
                }
                z41 z41Var = this.r;
                Objects.requireNonNull(a51Var);
                z41Var.p(a51Var, new k41(a51Var, b), new l41(this, b), new gy(this, (byte) 2));
                return;
            }
        }
        s41 s41Var = this.q;
        if (s41Var != null && !a51Var.top) {
            s41Var.b(0.0f);
            this.q.c(this);
        }
        a51Var.onExitTransitionStart();
        a51Var.onExitTransitionEnd();
        a51Var.onHide();
        if (this.h != null) {
            cn.g3(new l41(this, b2));
        }
        a51Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        a51 a51Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (a51Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            a51Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            a51Var.postDelayed(runnable, i);
        }
    }

    public w51 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, j41] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        a51 a51Var = this.e;
        a51Var.setTop(z);
        CharSequence accessibilityText = a51Var.getAccessibilityText();
        if (accessibilityText != null) {
            cn.k2(accessibilityText);
        }
        ViewParent parent = a51Var.getParent();
        m41 m41Var = this.f;
        if (parent != m41Var) {
            w5c.h("Layout has incorrect parent");
            return;
        }
        w51 w51Var = x;
        if (w51Var != null) {
            w51Var.b();
        }
        x = this;
        a51Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: j41
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                w51 w51Var2 = w51.this;
                s41 s41Var = w51Var2.q;
                if ((s41Var == null || s41Var.a()) && !z) {
                    s41 s41Var2 = w51Var2.q;
                    int e = s41Var2 != null ? s41Var2.e(w51Var2.a) : 0;
                    int i9 = w51Var2.p;
                    if (i9 != e) {
                        g9b g9bVar = w51Var2.d;
                        if (g9bVar == null || !g9bVar.f) {
                            g9b g9bVar2 = new g9b(new tt4(i9));
                            h9b h9bVar = new h9b();
                            h9bVar.i = e;
                            h9bVar.b(900.0f);
                            h9bVar.a(1.0f);
                            g9bVar2.m = h9bVar;
                            w51Var2.d = g9bVar2;
                            byte b = 1;
                            g9bVar2.b(new a40(w51Var2, b));
                            w51Var2.d.a(new dz0(w51Var2, b));
                        } else {
                            g9bVar.m.i = e;
                        }
                        w51Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        a51Var.addOnLayoutChangeListener(new n41(this, z));
        if (!this.u) {
            a51Var.addOnAttachStateChangeListener(new ke(this, (byte) 4));
        }
        frameLayout.addView(m41Var);
    }

    public final void l() {
        a51 a51Var = this.e;
        if (a51Var != null) {
            a51Var.updatePosition();
        }
    }

    public w51() {
        this.i = new l41(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
