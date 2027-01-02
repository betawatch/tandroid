// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class w31 {
    public static w31 x;
    public int a;
    public int b;
    public l21 c;
    public eoa d;
    public final c31 e;
    public final o21 f;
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
    public u21 q;
    public b31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public w31(e eVar, FrameLayout frameLayout, c31 c31Var, int i) {
        this.i = new n21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = c31Var;
        this.o = !(c31Var instanceof d31);
        this.f = new o21(this, c31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, u21 u21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, u21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        w31 w31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                w31Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof c31) {
                w31Var = ((c31) childAt).bulletin;
                break;
            }
            i++;
        }
        if (w31Var != null) {
            w31Var.c(0L, rd7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        w31 w31Var = x;
        if (w31Var != null) {
            w31Var.b();
        }
    }

    public static w31 f(FrameLayout frameLayout, c31 c31Var, int i) {
        return frameLayout == null ? new v21() : new w31(null, frameLayout, c31Var, i);
    }

    public static w31 g(e eVar, c31 c31Var, int i) {
        if (eVar == null) {
            return new v21();
        }
        if (eVar instanceof ku1) {
            hl4 hl4Var = c31.IN_OUT_OFFSET_Y;
            c31Var.e(-2, 1);
        } else if (eVar instanceof dk3) {
            hl4 hl4Var2 = c31.IN_OUT_OFFSET_Y;
            c31Var.e(-1, 0);
        }
        return new w31(eVar, eVar.getBulletinLayoutContainer(), c31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, rd7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        c31 c31Var = this.e;
        if (c31Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = eqf.a;
        byte b2 = 1;
        if (c31Var.isLaidOut() || this.u) {
            c31Var.removeCallbacks(this.i);
            if (z) {
                c31Var.transitionRunningExit = true;
                c31Var.delegate = this.q;
                c31Var.invalidate();
                if (j >= 0 && !this.l) {
                    y21 y21Var = new y21();
                    y21Var.a = j;
                    this.r = y21Var;
                } else if (c31Var != null && this.r == null) {
                    this.r = c31Var.createTransition();
                }
                b31 b31Var = this.r;
                Objects.requireNonNull(c31Var);
                b31Var.E(c31Var, new m21(c31Var, b), new n21(this, b), new lx(this, (byte) 2));
                return;
            }
        }
        u21 u21Var = this.q;
        if (u21Var != null && !c31Var.top) {
            u21Var.b(0.0f);
            this.q.c(this);
        }
        c31Var.onExitTransitionStart();
        c31Var.onExitTransitionEnd();
        c31Var.onHide();
        if (this.h != null) {
            pm.h3(new n21(this, b2));
        }
        c31Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        c31 c31Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (c31Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            c31Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            c31Var.postDelayed(runnable, i);
        }
    }

    public w31 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, l21] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        c31 c31Var = this.e;
        c31Var.setTop(z);
        CharSequence accessibilityText = c31Var.getAccessibilityText();
        if (accessibilityText != null) {
            pm.k2(accessibilityText);
        }
        ViewParent parent = c31Var.getParent();
        o21 o21Var = this.f;
        if (parent != o21Var) {
            fce.b("Layout has incorrect parent");
            return;
        }
        w31 w31Var = x;
        if (w31Var != null) {
            w31Var.b();
        }
        x = this;
        c31Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: l21
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                w31 w31Var2 = w31.this;
                u21 u21Var = w31Var2.q;
                if ((u21Var == null || u21Var.a()) && !z) {
                    u21 u21Var2 = w31Var2.q;
                    int e = u21Var2 != null ? u21Var2.e(w31Var2.a) : 0;
                    int i9 = w31Var2.p;
                    if (i9 != e) {
                        eoa eoaVar = w31Var2.d;
                        if (eoaVar == null || !eoaVar.f) {
                            eoa eoaVar2 = new eoa(new jl4(i9));
                            foa foaVar = new foa();
                            foaVar.i = e;
                            foaVar.b(900.0f);
                            foaVar.a(1.0f);
                            eoaVar2.m = foaVar;
                            w31Var2.d = eoaVar2;
                            byte b = 1;
                            eoaVar2.b(new d30(w31Var2, b));
                            w31Var2.d.a(new jx0(w31Var2, b));
                        } else {
                            eoaVar.m.i = e;
                        }
                        w31Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        c31Var.addOnLayoutChangeListener(new p21(this, z));
        if (!this.u) {
            c31Var.addOnAttachStateChangeListener(new ie(this, (byte) 4));
        }
        frameLayout.addView(o21Var);
    }

    public final void l() {
        c31 c31Var = this.e;
        if (c31Var != null) {
            c31Var.updatePosition();
        }
    }

    public w31() {
        this.i = new n21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
