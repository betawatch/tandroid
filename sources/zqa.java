// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zqa extends osa {
    public final /* synthetic */ rsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(rsa rsaVar, Context context) {
        super(rsaVar, context, 0, false);
        this.H = rsaVar;
    }

    @Override // osa, jg9
    public final void f() {
        super.f();
        rsa rsaVar = this.H;
        lra R = rsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            rsaVar.g0.f();
        }
        if (R != null) {
            gqa gqaVar = R.w;
            vfb vfbVar = this.s;
            gqaVar.e(vfbVar != null && (vfbVar.k() || (rsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
