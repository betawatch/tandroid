// default package

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zr1 extends n75 {
    public boolean S;
    public final /* synthetic */ zv1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(zv1 zv1Var, boolean z) {
        super(z);
        this.T = zv1Var;
    }

    @Override // n75
    public final boolean A1(View view) {
        if (view instanceof bd2) {
            return !((bd2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override // ia9
    public final int F() {
        if (this.S) {
            return (int) this.T.Q9;
        }
        return 0;
    }

    @Override // ia9
    public final int I() {
        return this.S ? (int) this.T.Q9 : E();
    }

    @Override // ia9
    public final int J() {
        return this.S ? (int) ((this.n - this.T.Q9) - B()) : super.J();
    }

    @Override // v66
    public final int W0() {
        return (int) this.T.Q9;
    }

    @Override // m75, v66, ia9
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        wr1 wr1Var;
        iu1 iu1Var;
        zv1 zv1Var = this.T;
        int i = zv1Var.xb;
        if (i != 0 && zv1Var.yb != Integer.MIN_VALUE && (wr1Var = zv1Var.A0) != null && (iu1Var = zv1Var.D0) != null && !iu1Var.O && !wr1Var.W1) {
            s67 s67Var = (s67) zv1Var.G6[0].get(i);
            int indexOf = s67Var != null ? zv1Var.M6.indexOf(s67Var) : -1;
            if (indexOf >= 0) {
                int i2 = zv1Var.D0.K + indexOf;
                int paddingTop = zv1Var.yb - zv1Var.A0.getPaddingTop();
                this.y = i2;
                this.A = paddingTop;
                this.z = false;
                u66 u66Var = this.B;
                if (u66Var != null) {
                    u66Var.a = -1;
                }
            }
        }
        boolean z = f21.a;
        try {
            super.a0(vi2Var, ua9Var);
        } catch (Exception e) {
            fd4.g(e, true);
            hm.c3(new zo1(this, (byte) 7));
        }
    }

    @Override // v66
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Q9);
        }
        super.h1(i, i2, z);
    }

    @Override // v66, ia9
    public final int j(ua9 ua9Var) {
        this.S = true;
        int A0 = A0(ua9Var);
        this.S = false;
        return A0;
    }

    @Override // m75, v66, ia9
    public final int k(ua9 ua9Var) {
        this.S = true;
        int B0 = B0(ua9Var);
        this.S = false;
        return B0;
    }

    @Override // m75, v66, ia9
    public final int l(ua9 ua9Var) {
        this.S = true;
        int C0 = C0(ua9Var);
        this.S = false;
        return C0;
    }

    @Override // m75, v66, ia9
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        boolean z2 = false;
        zv1 zv1Var = this.T;
        if (i < 0) {
            float f2 = zv1Var.la;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                zv1Var.la = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    zv1Var.la = 0.0f;
                    zv1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = zv1Var.A0.getChildCount();
        int i4 = 0;
        while (true) {
            if (i4 >= childCount) {
                i2 = 0;
                z = false;
                break;
            }
            View childAt = zv1Var.A0.getChildAt(i4);
            float f4 = zv1Var.Q9;
            zv1Var.A0.getClass();
            if (RecyclerView.S(childAt) == (zv1Var.ob ? 0 : zv1Var.D0.b() - 1)) {
                i2 = super.n0(((float) (childAt.getTop() - i)) > f4 ? (int) (childAt.getTop() - f4) : i, vi2Var, ua9Var);
                z = true;
            } else {
                i4++;
            }
        }
        if (!z) {
            i2 = super.n0(i, vi2Var, ua9Var);
        }
        if (!zv1Var.vd.f) {
            SparseArray[] sparseArrayArr = zv1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((de2.T(zv1Var.e) && !zv1Var.e.megagroup) || (zv1Var.x4 && !nec.w(zv1Var.f))) && (i3 = zv1Var.g4) != 3 && i3 != 9 && i3 != 1 && zv1Var.A0.getScrollState() == 1)) {
                wr1 wr1Var = zv1Var.A0;
                if (!wr1Var.W1 && !wr1Var.c2 && !zv1Var.c8()) {
                    if (zv1Var.la == 0.0f && zv1Var.na != null) {
                        ArrayList arrayList = zv1Var.Rb;
                        if (arrayList == null || arrayList.isEmpty()) {
                            boolean z3 = zv1Var.x4;
                            ge2 ge2Var = zv1Var.na;
                            if (z3) {
                                ge2Var.h();
                            } else {
                                ge2Var.f();
                            }
                        } else {
                            zv1Var.na.g((TLRPC.Chat) zv1Var.Rb.get(0));
                        }
                    }
                    Animator animator = zv1Var.oa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        zv1Var.oa.cancel();
                    }
                    float f5 = zv1Var.la;
                    float L = hm.L(110.0f);
                    float f6 = zv1Var.la;
                    if (f5 < L) {
                        float L2 = f6 / hm.L(110.0f);
                        f = (L2 * 0.45f) + ((1.0f - L2) * 0.65f);
                    } else {
                        f = 0.05f;
                        if (f6 < hm.L(160.0f)) {
                            float L3 = (zv1Var.la - hm.L(110.0f)) / hm.L(50.0f);
                            f = (L3 * 0.05f) + ((1.0f - L3) * 0.45f);
                        }
                    }
                    float f7 = i * f;
                    zv1Var.la += f7;
                    int i5 = (int) f7;
                    h79 h79Var = h79.B;
                    if (h79Var != null) {
                        h79Var.r -= i5;
                        if (i5 != 0) {
                            h79Var.u = true;
                        }
                    }
                    zv1Var.A0.invalidate();
                }
            }
        }
        float f8 = zv1Var.la;
        wr1 wr1Var2 = zv1Var.A0;
        if (f8 == 0.0f) {
            wr1Var2.setOverScrollMode(0);
        } else {
            wr1Var2.setOverScrollMode(2);
        }
        if (zv1Var.na != null) {
            fn0 fn0Var = zv1Var.td;
            if (zv1Var.la > 0.0f && zv1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            fn0Var.a(z2, true);
        }
        return i2;
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        this.T.Qa = false;
        x66 x66Var = new x66(recyclerView.getContext(), 0);
        x66Var.a = i;
        v0(x66Var);
    }

    @Override // m75, v66, ia9
    public final boolean x0() {
        return true;
    }

    @Override // n75
    public final boolean z1(int i) {
        int i2;
        s67 s67Var;
        n67 v7;
        byte b;
        zv1 zv1Var = this.T;
        iu1 iu1Var = zv1Var.D0;
        int i3 = iu1Var.K;
        if (i >= i3 && i < iu1Var.L && (i2 = i - i3) >= 0 && i2 < iu1Var.G().size() && (v7 = zv1Var.v7((s67Var = (s67) zv1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = v7.e;
            k67 d = v7.d(s67Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    k67 k67Var = (k67) arrayList.get(i4);
                    if (k67Var != d) {
                        byte b2 = k67Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && k67Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
