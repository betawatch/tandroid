// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yt1 extends bi5 {
    public boolean S;
    public final /* synthetic */ yx1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(yx1 yx1Var, boolean z) {
        super(z);
        this.T = yx1Var;
    }

    @Override // bi5
    public final boolean A1(View view) {
        if (view instanceof eg2) {
            return !((eg2) view).getMessageObject().a4();
        }
        return false;
    }

    @Override // gp9
    public final int F() {
        if (this.S) {
            return (int) this.T.X9;
        }
        return 0;
    }

    @Override // gp9
    public final int I() {
        return this.S ? (int) this.T.X9 : E();
    }

    @Override // gp9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.X9) - B()) : super.J();
    }

    @Override // di6
    public final int W0() {
        return (int) this.T.X9;
    }

    @Override // ai5, di6, gp9
    public final void a0(em2 em2Var, sp9 sp9Var) {
        vt1 vt1Var;
        gw1 gw1Var;
        yx1 yx1Var = this.T;
        int i = yx1Var.Mb;
        if (i != 0 && yx1Var.Nb != Integer.MIN_VALUE && (vt1Var = yx1Var.E0) != null && (gw1Var = yx1Var.H0) != null && !gw1Var.R && !vt1Var.Z1) {
            fi7 fi7Var = (fi7) yx1Var.K6[0].get(i);
            int indexOf = fi7Var != null ? yx1Var.Q6.indexOf(fi7Var) : -1;
            if (indexOf >= 0) {
                int i2 = yx1Var.H0.N + indexOf;
                int paddingTop = yx1Var.Nb - yx1Var.E0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                ci6 ci6Var = this.B;
                if (ci6Var != null) {
                    ci6Var.a = -1;
                }
            }
        }
        boolean z = g41.a;
        try {
            super.a0(em2Var, sp9Var);
        } catch (Exception e) {
            tk4.g(e, true);
            cn.g3(new zq1(this, (byte) 8));
        }
    }

    @Override // di6
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.X9);
        }
        super.h1(i, i2, z);
    }

    @Override // di6, gp9
    public final int j(sp9 sp9Var) {
        this.S = true;
        int A0 = A0(sp9Var);
        this.S = false;
        return A0;
    }

    @Override // ai5, di6, gp9
    public final int k(sp9 sp9Var) {
        this.S = true;
        int B0 = B0(sp9Var);
        this.S = false;
        return B0;
    }

    @Override // ai5, di6, gp9
    public final int l(sp9 sp9Var) {
        this.S = true;
        int C0 = C0(sp9Var);
        this.S = false;
        return C0;
    }

    @Override // ai5, di6, gp9
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        yx1 yx1Var = this.T;
        if (i < 0) {
            float f2 = yx1Var.va;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                yx1Var.va = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    yx1Var.va = 0.0f;
                    yx1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = yx1Var.E0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = yx1Var.E0.getChildAt(i4);
            float f4 = yx1Var.X9;
            yx1Var.E0.getClass();
            if (RecyclerView.U(childAt) == (yx1Var.yb ? 0 : yx1Var.H0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, em2Var, sp9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, em2Var, sp9Var);
        }
        if (!yx1Var.Md.f) {
            SparseArray[] sparseArrayArr = yx1Var.s6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((hh2.T(yx1Var.e) && !yx1Var.e.megagroup) || (yx1Var.B4 && !uwc.w(yx1Var.f))) && (i3 = yx1Var.k4) != 3 && i3 != 9 && i3 != 1 && yx1Var.E0.getScrollState() == 1)) {
                vt1 vt1Var = yx1Var.E0;
                if (!vt1Var.Z1 && !vt1Var.f2 && !yx1Var.i8()) {
                    if (yx1Var.va == 0.0f && yx1Var.xa != null) {
                        ArrayList arrayList = yx1Var.ic;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = yx1Var.B4;
                            nh2 nh2Var = yx1Var.xa;
                            if (z3) {
                                nh2Var.h();
                            } else {
                                nh2Var.f();
                            }
                        } else {
                            yx1Var.xa.g((TLRPC.Chat) yx1Var.ic.get(0));
                        }
                    }
                    Animator animator = yx1Var.ya;
                    if (animator != null) {
                        animator.removeAllListeners();
                        yx1Var.ya.cancel();
                    }
                    float f5 = yx1Var.va;
                    float M = cn.M(110.0f);
                    float f6 = yx1Var.va;
                    if (f5 < M) {
                        float M2 = f6 / cn.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < cn.M(160.0f)) {
                            float M3 = (yx1Var.va - cn.M(110.0f)) / cn.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    yx1Var.va += f7;
                    int i5 = (int) f7;
                    lm9 lm9Var = lm9.B;
                    if (lm9Var != null) {
                        lm9Var.r -= i5;
                        if (i5 != 0) {
                            lm9Var.u = true;
                        }
                    }
                    yx1Var.E0.invalidate();
                }
            }
        }
        float f8 = yx1Var.va;
        vt1 vt1Var2 = yx1Var.E0;
        if (f8 == 0.0f) {
            vt1Var2.setOverScrollMode(0);
        } else {
            vt1Var2.setOverScrollMode(2);
        }
        if (yx1Var.xa != null) {
            fp0 fp0Var = yx1Var.Kd;
            if (yx1Var.va > 0.0f && yx1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            fp0Var.a(z2, true);
        }
        return i2;
    }

    @Override // gp9
    public final void u0(RecyclerView recyclerView, sp9 sp9Var, int i) {
        this.T.ab = false;
        fi6 fi6Var = new fi6(recyclerView.getContext(), 0);
        fi6Var.a = i;
        v0(fi6Var);
    }

    @Override // ai5, di6, gp9
    public final boolean x0() {
        return true;
    }

    @Override // bi5
    public final boolean z1(int i) {
        int i2;
        fi7 fi7Var;
        ai7 A7;
        byte b;
        yx1 yx1Var = this.T;
        gw1 gw1Var = yx1Var.H0;
        int i3 = gw1Var.N;
        if (i >= i3 && i < gw1Var.O && (i2 = i - i3) >= 0 && i2 < gw1Var.G().size() && (A7 = yx1Var.A7((fi7Var = (fi7) yx1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = A7.e;
            xh7 e = A7.e(fi7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    xh7 xh7Var = (xh7) arrayList.get(i4);
                    if (xh7Var != e) {
                        byte b2 = xh7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && xh7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
