// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class x34 extends d01 implements m28 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final u24 m1;
    public final v24 n1;
    public final yt1 o1;
    public final w34 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public i35 v1;
    public float w1;
    public age x1;
    public s61 y1;
    public fge z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x34(bqd bqdVar, Context context, boolean z, boolean z2) {
        super(1, bqdVar, context, true);
        byte b = 1;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new u24();
        this.n1 = new v24();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        E(fqd.u0(fqd.b5, bqdVar));
        this.u1 = this.I0;
        this.w = true;
        byte b2 = 0;
        w0(false);
        this.b = new x24(this, context);
        yt1 yt1Var = new yt1((byte) 2, context, this);
        this.o1 = yt1Var;
        yt1Var.b = z ? 0 : B1;
        yt1Var.setAdapter(new w24(this, z, context));
        this.b.addView(yt1Var, hyg.e(-1, -1, 87));
        new ia6(this.b, false, new t24(this, b2));
        if (!z) {
            w34 w34Var = new w34(context);
            this.p1 = w34Var;
            w34Var.K = new t24(this, b);
            w34Var.J = yt1Var.b;
            w34Var.invalidate();
            this.b.addView(w34Var, hyg.e(-1, -2, 87));
        }
        q28.f(this.a).b(this, q28.z0);
        q28.f(this.a).b(this, q28.D0);
        boolean z3 = lk4.j;
        if (!z) {
            c57.e0(this.a).E(5);
            c57.e0(this.a).z();
            c57.e0(this.a).Z0(true, true, false, 0);
        }
        c57.e0(this.a).E(0);
        c57.e0(this.a).Z0(false, true, false, 0);
        c57.e0(this.a).Z0(false, true, false, 2);
        c57.e0(this.a).Z0(false, true, false, 7);
    }

    public boolean A0(Integer num) {
        return num.intValue() != 6;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        q34 q34Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof m34) {
                q34 q34Var2 = ((m34) view).f;
                if (q34Var2 != null) {
                    an.x1(q34Var2.e);
                }
            } else if ((view instanceof g34) && (q34Var = ((g34) view).d) != null) {
                an.x1(q34Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new e53((Object) this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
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
            v34 v34Var = (v34) obj;
            boolean A0 = v34Var.f.A0(6);
            ArrayList arrayList2 = v34Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((r34) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new s34(v34Var, 6, R.drawable.filled_widget_captions, oo6.M0(2131743893, null)));
                } else {
                    arrayList2.remove(i2);
                }
                v34Var.requestLayout();
                v34Var.invalidate();
            }
        }
    }

    public final void F0(fge fgeVar) {
        this.z1 = fgeVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof m34) {
                l34 l34Var = ((m34) view).c;
                if (l34Var.L == null) {
                    l34Var.D(null);
                }
            }
        }
    }

    @Override // d01
    public final int K() {
        return this.b.getMeasuredHeight() <= 0 ? an.q.y : (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.z0;
        int i4 = q28.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof m34) {
                    m34 m34Var = (m34) view;
                    if (i == i4 || ((m34Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (m34Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        l34 l34Var = m34Var.c;
                        if (l34Var.L == null) {
                            l34Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        q28.f(this.a).n(this, q28.z0);
        q28.f(this.a).n(this, q28.D0);
        C0();
        super.dismiss();
        boolean z = lk4.j;
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.u1 || (u0 = fqd.u0(fqd.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.u1 = u0;
            u0(u0);
        } catch (Exception e) {
            lk4.g(e, true);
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
