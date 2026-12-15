// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wqa extends pw1 {
    public final /* synthetic */ qsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqa(qsa qsaVar, Context context, fr5 fr5Var, Bundle bundle) {
        super(context, fr5Var, bundle);
        this.f = qsaVar;
    }

    @Override // pw1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
