// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zr1 extends m95 {
    public boolean S;
    public final /* synthetic */ bw1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(bw1 bw1Var, boolean z) {
        super(z);
        this.T = bw1Var;
    }

    @Override // m95
    public final boolean A1(View view) {
        if (view instanceof ld2) {
            return !((ld2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override // zc9
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override // zc9
    public final int I() {
        return this.S ? (int) this.T.R9 : E();
    }

    @Override // zc9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.R9) - B()) : super.J();
    }

    @Override // u86
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override // l95, u86, zc9
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        wr1 wr1Var;
        ku1 ku1Var;
        bw1 bw1Var = this.T;
        int i = bw1Var.yb;
        if (i != 0 && bw1Var.zb != Integer.MIN_VALUE && (wr1Var = bw1Var.A0) != null && (ku1Var = bw1Var.D0) != null && !ku1Var.O && !wr1Var.W1) {
            s87 s87Var = (s87) bw1Var.G6[0].get(i);
            int indexOf = s87Var != null ? bw1Var.M6.indexOf(s87Var) : -1;
            if (indexOf >= 0) {
                int i2 = bw1Var.D0.K + indexOf;
                int paddingTop = bw1Var.zb - bw1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                t86 t86Var = this.B;
                if (t86Var != null) {
                    t86Var.a = -1;
                }
            }
        }
        boolean z = d21.a;
        try {
            super.a0(dj2Var, ld9Var);
        } catch (Exception e) {
            ue4.g(e, true);
            ol.d3(new ap1(this, (byte) 7));
        }
    }

    @Override // u86
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override // u86, zc9
    public final int j(ld9 ld9Var) {
        this.S = true;
        int A0 = A0(ld9Var);
        this.S = false;
        return A0;
    }

    @Override // l95, u86, zc9
    public final int k(ld9 ld9Var) {
        this.S = true;
        int B0 = B0(ld9Var);
        this.S = false;
        return B0;
    }

    @Override // l95, u86, zc9
    public final int l(ld9 ld9Var) {
        this.S = true;
        int C0 = C0(ld9Var);
        this.S = false;
        return C0;
    }

    @Override // l95, u86, zc9
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        bw1 bw1Var = this.T;
        if (i < 0) {
            float f2 = bw1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                bw1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    bw1Var.ma = 0.0f;
                    bw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = bw1Var.A0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = bw1Var.A0.getChildAt(i4);
            float f4 = bw1Var.R9;
            bw1Var.A0.getClass();
            if (RecyclerView.S(childAt) == (bw1Var.pb ? 0 : bw1Var.D0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, dj2Var, ld9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, dj2Var, ld9Var);
        }
        if (!bw1Var.wd.f) {
            SparseArray[] sparseArrayArr = bw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || (bw1Var.x4 && !lhc.w(bw1Var.f))) && (i3 = bw1Var.g4) != 3 && i3 != 9 && i3 != 1 && bw1Var.A0.getScrollState() == 1)) {
                wr1 wr1Var = bw1Var.A0;
                if (!wr1Var.W1 && !wr1Var.c2 && !bw1Var.b8()) {
                    if (bw1Var.ma == 0.0f && bw1Var.oa != null) {
                        ArrayList arrayList = bw1Var.Ub;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = bw1Var.x4;
                            qe2 qe2Var = bw1Var.oa;
                            if (z3) {
                                qe2Var.h();
                            } else {
                                qe2Var.f();
                            }
                        } else {
                            bw1Var.oa.g((TLRPC.Chat) bw1Var.Ub.get(0));
                        }
                    }
                    Animator animator = bw1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        bw1Var.pa.cancel();
                    }
                    float f5 = bw1Var.ma;
                    float M = ol.M(110.0f);
                    float f6 = bw1Var.ma;
                    if (f5 < M) {
                        float M2 = f6 / ol.M(110.0f);
                        f = (M2 * 0.45f) + ((1.0f - M2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < ol.M(160.0f)) {
                            float M3 = (bw1Var.ma - ol.M(110.0f)) / ol.M(50.0f);
                            f = (M3 * 0.05f) + ((1.0f - M3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    bw1Var.ma += f7;
                    int i5 = (int) f7;
                    aa9 aa9Var = aa9.B;
                    if (aa9Var != null) {
                        aa9Var.r -= i5;
                        if (i5 != 0) {
                            aa9Var.u = true;
                        }
                    }
                    bw1Var.A0.invalidate();
                }
            }
        }
        float f8 = bw1Var.ma;
        wr1 wr1Var2 = bw1Var.A0;
        if (f8 == 0.0f) {
            wr1Var2.setOverScrollMode(0);
        } else {
            wr1Var2.setOverScrollMode(2);
        }
        if (bw1Var.oa != null) {
            cn0 cn0Var = bw1Var.ud;
            if (bw1Var.ma > 0.0f && bw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            cn0Var.a(z2, true);
        }
        return i2;
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        this.T.Ra = false;
        w86 w86Var = new w86(recyclerView.getContext(), 0);
        w86Var.a = i;
        v0(w86Var);
    }

    @Override // l95, u86, zc9
    public final boolean x0() {
        return true;
    }

    @Override // m95
    public final boolean z1(int i) {
        int i2;
        s87 s87Var;
        n87 u7;
        byte b;
        bw1 bw1Var = this.T;
        ku1 ku1Var = bw1Var.D0;
        int i3 = ku1Var.K;
        if (i >= i3 && i < ku1Var.L && (i2 = i - i3) >= 0 && i2 < ku1Var.G().size() && (u7 = bw1Var.u7((s87Var = (s87) bw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            k87 d = u7.d(s87Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    k87 k87Var = (k87) arrayList.get(i4);
                    if (k87Var != d) {
                        byte b2 = k87Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && k87Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
