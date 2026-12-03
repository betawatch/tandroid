// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zr1 extends n95 {
    public boolean S;
    public final /* synthetic */ bw1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(bw1 bw1Var, boolean z) {
        super(z);
        this.T = bw1Var;
    }

    @Override // n95
    public final boolean A1(View view) {
        if (view instanceof ld2) {
            return !((ld2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override // ad9
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override // ad9
    public final int I() {
        return this.S ? (int) this.T.R9 : E();
    }

    @Override // ad9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.R9) - B()) : super.J();
    }

    @Override // v86
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override // m95, v86, ad9
    public final void a0(dj2 dj2Var, md9 md9Var) {
        wr1 wr1Var;
        ku1 ku1Var;
        bw1 bw1Var = this.T;
        int i = bw1Var.yb;
        if (i != 0 && bw1Var.zb != Integer.MIN_VALUE && (wr1Var = bw1Var.A0) != null && (ku1Var = bw1Var.D0) != null && !ku1Var.O && !wr1Var.W1) {
            t87 t87Var = (t87) bw1Var.G6[0].get(i);
            int indexOf = t87Var != null ? bw1Var.M6.indexOf(t87Var) : -1;
            if (indexOf >= 0) {
                int i2 = bw1Var.D0.K + indexOf;
                int paddingTop = bw1Var.zb - bw1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                u86 u86Var = this.B;
                if (u86Var != null) {
                    u86Var.a = -1;
                }
            }
        }
        boolean z = d21.a;
        try {
            super.a0(dj2Var, md9Var);
        } catch (Exception e) {
            ve4.g(e, true);
            ol.d3(new ap1(this, (byte) 7));
        }
    }

    @Override // v86
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override // v86, ad9
    public final int j(md9 md9Var) {
        this.S = true;
        int A0 = A0(md9Var);
        this.S = false;
        return A0;
    }

    @Override // m95, v86, ad9
    public final int k(md9 md9Var) {
        this.S = true;
        int B0 = B0(md9Var);
        this.S = false;
        return B0;
    }

    @Override // m95, v86, ad9
    public final int l(md9 md9Var) {
        this.S = true;
        int C0 = C0(md9Var);
        this.S = false;
        return C0;
    }

    @Override // m95, v86, ad9
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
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
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, dj2Var, md9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, dj2Var, md9Var);
        }
        if (!bw1Var.wd.f) {
            SparseArray[] sparseArrayArr = bw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || (bw1Var.x4 && !mhc.w(bw1Var.f))) && (i3 = bw1Var.g4) != 3 && i3 != 9 && i3 != 1 && bw1Var.A0.getScrollState() == 1)) {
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
                    ba9 ba9Var = ba9.B;
                    if (ba9Var != null) {
                        ba9Var.r -= i5;
                        if (i5 != 0) {
                            ba9Var.u = true;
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

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        this.T.Ra = false;
        x86 x86Var = new x86(recyclerView.getContext(), 0);
        x86Var.a = i;
        v0(x86Var);
    }

    @Override // m95, v86, ad9
    public final boolean x0() {
        return true;
    }

    @Override // n95
    public final boolean z1(int i) {
        int i2;
        t87 t87Var;
        o87 u7;
        byte b;
        bw1 bw1Var = this.T;
        ku1 ku1Var = bw1Var.D0;
        int i3 = ku1Var.K;
        if (i >= i3 && i < ku1Var.L && (i2 = i - i3) >= 0 && i2 < ku1Var.G().size() && (u7 = bw1Var.u7((t87Var = (t87) bw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            l87 d = u7.d(t87Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    l87 l87Var = (l87) arrayList.get(i4);
                    if (l87Var != d) {
                        byte b2 = l87Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && l87Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
