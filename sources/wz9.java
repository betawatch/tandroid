// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wz9 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;
    public final /* synthetic */ hk3 c;

    public /* synthetic */ wz9(hk3 hk3Var, bl3 bl3Var, byte b) {
        this.a = b;
        this.c = hk3Var;
        this.b = bl3Var;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hm.t1(bl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    hm.t1(bl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    hm.t1(bl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    hm.t1(bl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jk3 jk3Var;
        int i3;
        u99 u99Var;
        byte b = this.a;
        hk3 hk3Var = this.c;
        switch (b) {
            case 0:
                hk3Var.r0.W();
                hk3Var.U();
                break;
            case 1:
                hk3Var.y0.X();
                hk3Var.U();
                break;
            case 2:
                a0a a0aVar = hk3Var.e0;
                v66 v66Var = hk3Var.f0;
                int K0 = v66Var.K0();
                int M0 = v66Var.M0();
                int abs = Math.abs(v66Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((a0aVar.V.a() != 0 && !a0aVar.Y) || !a0aVar.X) && (M0 == b2 - 1 || ((jk3Var = a0aVar.V) != null && jk3Var.a() != 0 && (i3 = a0aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    a0aVar.P();
                }
                hk3Var.U();
                break;
            default:
                c0a c0aVar = hk3Var.m0;
                if (c0aVar.b0 && !c0aVar.Z && !TextUtils.isEmpty(c0aVar.e0) && (u99Var = c0aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < u99Var.getChildCount()) {
                            if (!(u99Var.getChildAt(i4) instanceof xl4)) {
                                i4++;
                            } else if (c0aVar.b0 && !c0aVar.Z && !TextUtils.isEmpty(c0aVar.e0)) {
                                c0aVar.W(true);
                            }
                        }
                    }
                }
                hk3Var.U();
                break;
        }
    }
}
