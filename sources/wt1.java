// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wt1 extends xh5 {
    public boolean S;
    public final /* synthetic */ wx1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt1(wx1 wx1Var, boolean z) {
        super(z);
        this.T = wx1Var;
    }

    @Override // xh5
    public final boolean A1(View view) {
        if (view instanceof dg2) {
            return !((dg2) view).getMessageObject().a4();
        }
        return false;
    }

    @Override // go9
    public final int F() {
        if (this.S) {
            return (int) this.T.X9;
        }
        return 0;
    }

    @Override // go9
    public final int I() {
        return this.S ? (int) this.T.X9 : E();
    }

    @Override // go9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.X9) - B()) : super.J();
    }

    @Override // bi6
    public final int W0() {
        return (int) this.T.X9;
    }

    @Override // wh5, bi6, go9
    public final void a0(cm2 cm2Var, so9 so9Var) {
        tt1 tt1Var;
        ew1 ew1Var;
        wx1 wx1Var = this.T;
        int i = wx1Var.Mb;
        if (i != 0 && wx1Var.Nb != Integer.MIN_VALUE && (tt1Var = wx1Var.E0) != null && (ew1Var = wx1Var.H0) != null && !ew1Var.R && !tt1Var.Z1) {
            qh7 qh7Var = (qh7) wx1Var.K6[0].get(i);
            int indexOf = qh7Var != null ? wx1Var.Q6.indexOf(qh7Var) : -1;
            if (indexOf >= 0) {
                int i2 = wx1Var.H0.N + indexOf;
                int paddingTop = wx1Var.Nb - wx1Var.E0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                ai6 ai6Var = this.B;
                if (ai6Var != null) {
                    ai6Var.a = -1;
                }
            }
        }
        boolean z = e41.a;
        try {
            super.a0(cm2Var, so9Var);
        } catch (Exception e) {
            rk4.g(e, true);
            cn.g3(new xq1(this, (byte) 8));
        }
    }

    @Override // bi6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.X9);
        }
        super.h1(i, i2, z);
    }

    @Override // bi6, go9
    public final int j(so9 so9Var) {
        this.S = true;
        int A0 = A0(so9Var);
        this.S = false;
        return A0;
    }

    @Override // wh5, bi6, go9
    public final int k(so9 so9Var) {
        this.S = true;
        int B0 = B0(so9Var);
        this.S = false;
        return B0;
    }

    @Override // wh5, bi6, go9
    public final int l(so9 so9Var) {
        this.S = true;
        int C0 = C0(so9Var);
        this.S = false;
        return C0;
    }

    @Override // wh5, bi6, go9
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        wx1 wx1Var = this.T;
        if (i < 0) {
            float f2 = wx1Var.va;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                wx1Var.va = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    wx1Var.va = 0.0f;
                    wx1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = wx1Var.E0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = wx1Var.E0.getChildAt(i4);
            float f4 = wx1Var.X9;
            wx1Var.E0.getClass();
            if (RecyclerView.U(childAt) == (wx1Var.yb ? 0 : wx1Var.H0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, cm2Var, so9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, cm2Var, so9Var);
        }
        if (!wx1Var.Md.f) {
            SparseArray[] sparseArrayArr = wx1Var.s6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((fh2.T(wx1Var.e) && !wx1Var.e.megagroup) || (wx1Var.B4 && !lvc.w(wx1Var.f))) && (i3 = wx1Var.k4) != 3 && i3 != 9 && i3 != 1 && wx1Var.E0.getScrollState() == 1)) {
                tt1 tt1Var = wx1Var.E0;
                if (!tt1Var.Z1 && !tt1Var.f2 && !wx1Var.j8()) {
                    if (wx1Var.va == 0.0f && wx1Var.xa != null) {
                        ArrayList arrayList = wx1Var.ic;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = wx1Var.B4;
                            lh2 lh2Var = wx1Var.xa;
                            if (z3) {
                                lh2Var.h();
                            } else {
                                lh2Var.f();
                            }
                        } else {
                            wx1Var.xa.g((TLRPC.Chat) wx1Var.ic.get(0));
                        }
                    }
                    Animator animator = wx1Var.ya;
                    if (animator != null) {
                        animator.removeAllListeners();
                        wx1Var.ya.cancel();
                    }
                    float f5 = wx1Var.va;
                    float M = cn.M(110.0f);
                    float f6 = wx1Var.va;
                    if (f5 < M) {
                        float M2 = f6 / cn.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < cn.M(160.0f)) {
                            float M3 = (wx1Var.va - cn.M(110.0f)) / cn.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    wx1Var.va += f7;
                    int i5 = (int) f7;
                    ll9 ll9Var = ll9.B;
                    if (ll9Var != null) {
                        ll9Var.r -= i5;
                        if (i5 != 0) {
                            ll9Var.u = true;
                        }
                    }
                    wx1Var.E0.invalidate();
                }
            }
        }
        float f8 = wx1Var.va;
        tt1 tt1Var2 = wx1Var.E0;
        if (f8 == 0.0f) {
            tt1Var2.setOverScrollMode(0);
        } else {
            tt1Var2.setOverScrollMode(2);
        }
        if (wx1Var.xa != null) {
            ep0 ep0Var = wx1Var.Kd;
            if (wx1Var.va > 0.0f && wx1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            ep0Var.a(z2, true);
        }
        return i2;
    }

    @Override // go9
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        this.T.ab = false;
        di6 di6Var = new di6(recyclerView.getContext(), 0);
        di6Var.a = i;
        v0(di6Var);
    }

    @Override // wh5, bi6, go9
    public final boolean x0() {
        return true;
    }

    @Override // xh5
    public final boolean z1(int i) {
        int i2;
        qh7 qh7Var;
        lh7 A7;
        byte b;
        wx1 wx1Var = this.T;
        ew1 ew1Var = wx1Var.H0;
        int i3 = ew1Var.N;
        if (i >= i3 && i < ew1Var.O && (i2 = i - i3) >= 0 && i2 < ew1Var.G().size() && (A7 = wx1Var.A7((qh7Var = (qh7) wx1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = A7.e;
            ih7 e = A7.e(qh7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ih7 ih7Var = (ih7) arrayList.get(i4);
                    if (ih7Var != e) {
                        byte b2 = ih7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && ih7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
