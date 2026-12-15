// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vqa extends ksa {
    public final /* synthetic */ qsa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqa(qsa qsaVar, Context context) {
        super(qsaVar, context);
        this.h = qsaVar;
    }

    @Override // ig9
    public final void f() {
        super.f();
        qsa qsaVar = this.h;
        kra R = qsaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        qsaVar.L.f();
    }
}
