// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w4a implements View.OnClickListener {
    public final /* synthetic */ wy0 a;

    public w4a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        x4a x4aVar = (x4a) this.a.d;
        for (int i = 0; i < x4aVar.e.size(); i++) {
            ab7 ab7Var = (ab7) x4aVar.e.get(i);
            boolean z = x4aVar.I;
            int i2 = dlc.t0;
            if (z) {
                wf4.H(k5.a(i2).a).g(ab7Var.F0());
            } else {
                wf4.H(k5.a(i2).a).Z(ab7Var.F0(), ab7Var, 0, 0);
                kt3.q(x4aVar.d).y();
            }
        }
        x4aVar.d(true);
    }
}
