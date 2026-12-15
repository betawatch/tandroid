// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yqa extends nsa {
    public final /* synthetic */ qsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqa(qsa qsaVar, Context context) {
        super(qsaVar, context, 0, false);
        this.H = qsaVar;
    }

    @Override // nsa, ig9
    public final void f() {
        super.f();
        qsa qsaVar = this.H;
        kra R = qsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            qsaVar.g0.f();
        }
        if (R != null) {
            fqa fqaVar = R.w;
            ufb ufbVar = this.s;
            fqaVar.e(ufbVar != null && (ufbVar.k() || (qsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
