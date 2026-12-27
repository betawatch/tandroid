// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yca implements View.OnClickListener {
    public final /* synthetic */ zc a;

    public yca(zc zcVar) {
        this.a = zcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zca zcaVar = (zca) this.a.d;
        for (int i = 0; i < zcaVar.e.size(); i++) {
            hh7 hh7Var = (hh7) zcaVar.e.get(i);
            boolean z = zcaVar.L;
            int i2 = aee.w0;
            if (z) {
                gk4.I(k5.a(i2).a).g(hh7Var.I0());
            } else {
                gk4.I(k5.a(i2).a).a0(hh7Var.I0(), hh7Var, 0, 0);
                bx3.q(zcaVar.d).y();
            }
        }
        zcaVar.d(true);
    }
}
