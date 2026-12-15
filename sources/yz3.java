// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class yz3 extends vy0 implements kv7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final vy3 j1;
    public final wy3 k1;
    public final rs1 l1;
    public final xz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ey4 s1;
    public float t1;
    public mmc u1;
    public i51 v1;
    public rmc w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz3(rxb rxbVar, Context context, boolean z, boolean z2) {
        super(1, rxbVar, context, true);
        byte b = 1;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new vy3();
        this.k1 = new wy3();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        H(vxb.u0(vxb.b5, rxbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new yy3(this, context);
        rs1 rs1Var = new rs1((byte) 2, context, this);
        this.l1 = rs1Var;
        rs1Var.b = z ? 0 : y1;
        rs1Var.setAdapter(new xy3(this, z, context));
        this.b.addView(rs1Var, x2f.e(-1, -1, 87));
        new b46(this.b, false, new uy3(this, b2));
        if (!z) {
            xz3 xz3Var = new xz3(context);
            this.m1 = xz3Var;
            xz3Var.H = new uy3(this, b);
            xz3Var.G = rs1Var.b;
            xz3Var.invalidate();
            this.b.addView(xz3Var, x2f.e(-1, -2, 87));
        }
        ov7.f(this.a).b(this, ov7.z0);
        ov7.f(this.a).b(this, ov7.D0);
        boolean z3 = zf4.j;
        if (!z) {
            my6.d0(this.a).D(5);
            my6.d0(this.a).y();
            my6.d0(this.a).Y0(true, true, false, 0);
        }
        my6.d0(this.a).D(0);
        my6.d0(this.a).Y0(false, true, false, 0);
        my6.d0(this.a).Y0(false, true, false, 2);
        my6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // vy0
    public final boolean A() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        rz3 rz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof nz3) {
                rz3 rz3Var2 = ((nz3) view).f;
                if (rz3Var2 != null) {
                    bm.w1(rz3Var2.e);
                }
            } else if ((view instanceof hz3) && (rz3Var = ((hz3) view).d) != null) {
                bm.w1(rz3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new f33((Object) this, i, (byte) 5))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void D0() {
        ArrayList arrayList = this.x1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wz3 wz3Var = (wz3) obj;
            boolean z0 = wz3Var.f.z0(6);
            ArrayList arrayList2 = wz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((sz3) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (z0 != (i2 >= 0)) {
                if (z0) {
                    arrayList2.add(size2, new tz3(wz3Var, 6, R.drawable.filled_widget_captions, fi6.M0(2131744000, null)));
                } else {
                    arrayList2.remove(i2);
                }
                wz3Var.requestLayout();
                wz3Var.invalidate();
            }
        }
    }

    public final void E0(rmc rmcVar) {
        this.w1 = rmcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof nz3) {
                mz3 mz3Var = ((nz3) view).c;
                if (mz3Var.I == null) {
                    mz3Var.D(null);
                }
            }
        }
    }

    @Override // vy0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? bm.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.z0;
        int i4 = ov7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof nz3) {
                    nz3 nz3Var = (nz3) view;
                    if (i == i4 || ((nz3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (nz3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        mz3 mz3Var = nz3Var.c;
                        if (mz3Var.I == null) {
                            mz3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        ov7.f(this.a).n(this, ov7.z0);
        ov7.f(this.a).n(this, ov7.D0);
        B0();
        super.dismiss();
        boolean z = zf4.j;
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (u0 = vxb.u0(vxb.b5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.r1 = u0;
            t0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}
