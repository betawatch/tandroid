// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public class y34 extends d01 implements a38 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final v24 m1;
    public final w24 n1;
    public final zt1 o1;
    public final x34 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public j35 v1;
    public float w1;
    public mhe x1;
    public t61 y1;
    public rhe z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y34(krd krdVar, Context context, boolean z, boolean z2) {
        super(1, krdVar, context, true);
        byte b = 1;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new v24();
        this.n1 = new w24();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        E(ord.u0(ord.b5, krdVar));
        this.u1 = this.I0;
        this.w = true;
        byte b2 = 0;
        w0(false);
        this.b = new y24(this, context);
        zt1 zt1Var = new zt1((byte) 2, context, this);
        this.o1 = zt1Var;
        zt1Var.b = z ? 0 : B1;
        zt1Var.setAdapter(new x24(this, z, context));
        this.b.addView(zt1Var, tzg.e(-1, -1, 87));
        new ka6(this.b, false, new u24(this, b2));
        if (!z) {
            x34 x34Var = new x34(context);
            this.p1 = x34Var;
            x34Var.K = new u24(this, b);
            x34Var.J = zt1Var.b;
            x34Var.invalidate();
            this.b.addView(x34Var, tzg.e(-1, -2, 87));
        }
        e38.f(this.a).b(this, e38.z0);
        e38.f(this.a).b(this, e38.D0);
        boolean z3 = mk4.j;
        if (!z) {
            q57.e0(this.a).E(5);
            q57.e0(this.a).z();
            q57.e0(this.a).Z0(true, true, false, 0);
        }
        q57.e0(this.a).E(0);
        q57.e0(this.a).Z0(false, true, false, 0);
        q57.e0(this.a).Z0(false, true, false, 2);
        q57.e0(this.a).Z0(false, true, false, 7);
    }

    public boolean A0(Integer num) {
        return num.intValue() != 6;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        r34 r34Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof n34) {
                r34 r34Var2 = ((n34) view).f;
                if (r34Var2 != null) {
                    an.x1(r34Var2.e);
                }
            } else if ((view instanceof h34) && (r34Var = ((h34) view).d) != null) {
                an.x1(r34Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new f53((Object) this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void E0() {
        ArrayList arrayList = this.A1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w34 w34Var = (w34) obj;
            boolean A0 = w34Var.f.A0(6);
            ArrayList arrayList2 = w34Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((s34) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (A0 != (i2 >= 0)) {
                if (A0) {
                    arrayList2.add(size2, new t34(w34Var, 6, R.drawable.filled_widget_captions, qo6.M0(2131743893, null)));
                } else {
                    arrayList2.remove(i2);
                }
                w34Var.requestLayout();
                w34Var.invalidate();
            }
        }
    }

    public final void F0(rhe rheVar) {
        this.z1 = rheVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof n34) {
                m34 m34Var = ((n34) view).c;
                if (m34Var.L == null) {
                    m34Var.D(null);
                }
            }
        }
    }

    @Override // d01
    public final int K() {
        return this.b.getMeasuredHeight() <= 0 ? an.q.y : (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.z0;
        int i4 = e38.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof n34) {
                    n34 n34Var = (n34) view;
                    if (i == i4 || ((n34Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (n34Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        m34 m34Var = n34Var.c;
                        if (m34Var.L == null) {
                            m34Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        e38.f(this.a).n(this, e38.z0);
        e38.f(this.a).n(this, e38.D0);
        C0();
        super.dismiss();
        boolean z = mk4.j;
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.u1 || (u0 = ord.u0(ord.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.u1 = u0;
            u0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01
    public final boolean z() {
        return this.o1.getTranslationY() >= ((float) ((int) this.q1));
    }

    public boolean z0(Integer num) {
        return true;
    }
}
