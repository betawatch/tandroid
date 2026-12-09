// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x3a implements View.OnClickListener {
    public final /* synthetic */ wy0 a;

    public x3a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y3a y3aVar = (y3a) this.a.d;
        for (int i = 0; i < y3aVar.e.size(); i++) {
            pa7 pa7Var = (pa7) y3aVar.e.get(i);
            boolean z = y3aVar.I;
            int i2 = njc.t0;
            if (z) {
                hf4.H(k5.a(i2).a).g(pa7Var.F0());
            } else {
                hf4.H(k5.a(i2).a).Z(pa7Var.F0(), pa7Var, 0, 0);
                ws3.q(y3aVar.d).y();
            }
        }
        y3aVar.d(true);
    }
}
