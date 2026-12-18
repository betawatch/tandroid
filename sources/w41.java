// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class w41 {
    public static w41 x;
    public int a;
    public int b;
    public j31 c;
    public j7b d;
    public final a41 e;
    public final m31 f;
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
    public s31 q;
    public z31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public w41(e eVar, FrameLayout frameLayout, a41 a41Var, int i) {
        this.i = new l31(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = a41Var;
        this.o = !(a41Var instanceof b41);
        this.f = new m31(this, a41Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, s31 s31Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, s31Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        w41 w41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                w41Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof a41) {
                w41Var = ((a41) childAt).bulletin;
                break;
            }
            i++;
        }
        if (w41Var != null) {
            w41Var.c(0L, ep7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        w41 w41Var = x;
        if (w41Var != null) {
            w41Var.b();
        }
    }

    public static w41 f(FrameLayout frameLayout, a41 a41Var, int i) {
        return frameLayout == null ? new t31() : new w41(null, frameLayout, a41Var, i);
    }

    public static w41 g(e eVar, a41 a41Var, int i) {
        if (eVar == null) {
            return new t31();
        }
        if (eVar instanceof zw1) {
            ls4 ls4Var = a41.IN_OUT_OFFSET_Y;
            a41Var.e(-2, 1);
        } else if (eVar instanceof bp3) {
            ls4 ls4Var2 = a41.IN_OUT_OFFSET_Y;
            a41Var.e(-1, 0);
        }
        return new w41(eVar, eVar.getBulletinLayoutContainer(), a41Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, ep7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        a41 a41Var = this.e;
        if (a41Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = c2d.a;
        byte b2 = 1;
        if (a41Var.isLaidOut() || this.u) {
            a41Var.removeCallbacks(this.i);
            if (z) {
                a41Var.transitionRunningExit = true;
                a41Var.delegate = this.q;
                a41Var.invalidate();
                if (j >= 0 && !this.l) {
                    w31 w31Var = new w31();
                    w31Var.a = j;
                    this.r = w31Var;
                } else if (a41Var != null && this.r == null) {
                    this.r = a41Var.createTransition();
                }
                z31 z31Var = this.r;
                Objects.requireNonNull(a41Var);
                z31Var.C0(a41Var, new k31(a41Var, b), new l31(this, b), new fx(this, (byte) 2));
                return;
            }
        }
        s31 s31Var = this.q;
        if (s31Var != null && !a41Var.top) {
            s31Var.b(0.0f);
            this.q.c(this);
        }
        a41Var.onExitTransitionStart();
        a41Var.onExitTransitionEnd();
        a41Var.onHide();
        if (this.h != null) {
            cm.f3(new l31(this, b2));
        }
        a41Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        a41 a41Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (a41Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            a41Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            a41Var.postDelayed(runnable, i);
        }
    }

    public w41 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, j31] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        a41 a41Var = this.e;
        a41Var.setTop(z);
        CharSequence accessibilityText = a41Var.getAccessibilityText();
        if (accessibilityText != null) {
            cm.j2(accessibilityText);
        }
        ViewParent parent = a41Var.getParent();
        m31 m31Var = this.f;
        if (parent != m31Var) {
            wzb.b("Layout has incorrect parent");
            return;
        }
        w41 w41Var = x;
        if (w41Var != null) {
            w41Var.b();
        }
        x = this;
        a41Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: j31
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                w41 w41Var2 = w41.this;
                s31 s31Var = w41Var2.q;
                if ((s31Var == null || s31Var.a()) && !z) {
                    s31 s31Var2 = w41Var2.q;
                    int e = s31Var2 != null ? s31Var2.e(w41Var2.a) : 0;
                    int i9 = w41Var2.p;
                    if (i9 != e) {
                        j7b j7bVar = w41Var2.d;
                        if (j7bVar == null || !j7bVar.f) {
                            j7b j7bVar2 = new j7b(new ns4(i9));
                            k7b k7bVar = new k7b();
                            k7bVar.i = e;
                            k7bVar.b(900.0f);
                            k7bVar.a(1.0f);
                            j7bVar2.m = k7bVar;
                            w41Var2.d = j7bVar2;
                            byte b = 1;
                            j7bVar2.b(new z20(w41Var2, b));
                            w41Var2.d.a(new ey0(w41Var2, b));
                        } else {
                            j7bVar.m.i = e;
                        }
                        w41Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        a41Var.addOnLayoutChangeListener(new n31(this, z));
        if (!this.u) {
            a41Var.addOnAttachStateChangeListener(new jd(this, (byte) 4));
        }
        frameLayout.addView(m31Var);
    }

    public final void l() {
        a41 a41Var = this.e;
        if (a41Var != null) {
            a41Var.updatePosition();
        }
    }

    public w41() {
        this.i = new l31(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
