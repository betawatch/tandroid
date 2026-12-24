// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x7a extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ ul3 c;

    public /* synthetic */ x7a(ul3 ul3Var, om3 om3Var, byte b) {
        this.a = b;
        this.c = ul3Var;
        this.b = om3Var;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.x1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    bm.x1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    bm.x1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    bm.x1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wl3 wl3Var;
        int i3;
        bi9 bi9Var;
        byte b = this.a;
        ul3 ul3Var = this.c;
        switch (b) {
            case 0:
                ul3Var.r0.W();
                ul3Var.T();
                break;
            case 1:
                ul3Var.y0.X();
                ul3Var.T();
                break;
            case 2:
                b8a b8aVar = ul3Var.e0;
                cc6 cc6Var = ul3Var.f0;
                int K0 = cc6Var.K0();
                int M0 = cc6Var.M0();
                int abs = Math.abs(cc6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((b8aVar.V.a() != 0 && !b8aVar.Y) || !b8aVar.X) && (M0 == b2 - 1 || ((wl3Var = b8aVar.V) != null && wl3Var.a() != 0 && (i3 = b8aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    b8aVar.P();
                }
                ul3Var.T();
                break;
            default:
                d8a d8aVar = ul3Var.m0;
                if (d8aVar.b0 && !d8aVar.Z && !TextUtils.isEmpty(d8aVar.e0) && (bi9Var = d8aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < bi9Var.getChildCount()) {
                            if (!(bi9Var.getChildAt(i4) instanceof po4)) {
                                i4++;
                            } else if (d8aVar.b0 && !d8aVar.Z && !TextUtils.isEmpty(d8aVar.e0)) {
                                d8aVar.W(true);
                            }
                        }
                    }
                }
                ul3Var.T();
                break;
        }
    }
}
