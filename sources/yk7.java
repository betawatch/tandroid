// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yk7 extends t6a {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ oy0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yk7(oy0 oy0Var, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.L = b;
        this.N = oy0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        oy0 oy0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                bl7 bl7Var = (bl7) oy0Var;
                bl7Var.g2 = hl.M(64.0f) + getMeasuredHeight();
                bl7Var.f2.G();
                boolean z2 = this.M;
                boolean z3 = bl7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        ra9 ra9Var = bl7Var.n1;
                        g76 g76Var = new g76(bl7Var.getContext(), 2, 0.6f);
                        g76Var.a = 1;
                        g76Var.p = hl.M(36.0f);
                        ra9Var.getLayoutManager().v0(g76Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                qfc qfcVar = (qfc) oy0Var;
                qfcVar.k2 = hl.M(64.0f) + getMeasuredHeight();
                qfcVar.j2.G();
                boolean z4 = this.M;
                boolean z5 = qfcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        ra9 ra9Var2 = qfcVar.n1;
                        g76 g76Var2 = new g76(qfcVar.getContext(), 2, 0.6f);
                        g76Var2.a = 1;
                        g76Var2.p = hl.M(36.0f);
                        ra9Var2.getLayoutManager().v0(g76Var2);
                        break;
                    }
                }
                break;
        }
    }
}
