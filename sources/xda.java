// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xda implements View.OnClickListener {
    public final /* synthetic */ zc a;

    public xda(zc zcVar) {
        this.a = zcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yda ydaVar = (yda) this.a.d;
        for (int i = 0; i < ydaVar.e.size(); i++) {
            vh7 vh7Var = (vh7) ydaVar.e.get(i);
            boolean z = ydaVar.L;
            int i2 = mfe.w0;
            if (z) {
                hk4.I(k5.a(i2).a).g(vh7Var.I0());
            } else {
                hk4.I(k5.a(i2).a).a0(vh7Var.I0(), vh7Var, 0, 0);
                cx3.q(ydaVar.d).y();
            }
        }
        ydaVar.d(true);
    }
}
