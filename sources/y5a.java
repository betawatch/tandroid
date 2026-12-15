// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y5a extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ vl3 c;

    public /* synthetic */ y5a(vl3 vl3Var, om3 om3Var, byte b) {
        this.a = b;
        this.c = vl3Var;
        this.b = om3Var;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xl3 xl3Var;
        int i3;
        dg9 dg9Var;
        byte b = this.a;
        vl3 vl3Var = this.c;
        switch (b) {
            case 0:
                vl3Var.r0.W();
                vl3Var.T();
                break;
            case 1:
                vl3Var.y0.X();
                vl3Var.T();
                break;
            case 2:
                c6a c6aVar = vl3Var.e0;
                nb6 nb6Var = vl3Var.f0;
                int K0 = nb6Var.K0();
                int M0 = nb6Var.M0();
                int abs = Math.abs(nb6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((c6aVar.V.a() != 0 && !c6aVar.Y) || !c6aVar.X) && (M0 == b2 - 1 || ((xl3Var = c6aVar.V) != null && xl3Var.a() != 0 && (i3 = c6aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    c6aVar.P();
                }
                vl3Var.T();
                break;
            default:
                e6a e6aVar = vl3Var.m0;
                if (e6aVar.b0 && !e6aVar.Z && !TextUtils.isEmpty(e6aVar.e0) && (dg9Var = e6aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < dg9Var.getChildCount()) {
                            if (!(dg9Var.getChildAt(i4) instanceof qo4)) {
                                i4++;
                            } else if (e6aVar.b0 && !e6aVar.Z && !TextUtils.isEmpty(e6aVar.e0)) {
                                e6aVar.W(true);
                            }
                        }
                    }
                }
                vl3Var.T();
                break;
        }
    }
}
