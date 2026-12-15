// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zqa extends pw1 {
    public final /* synthetic */ tsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(tsa tsaVar, Context context, ir5 ir5Var, Bundle bundle) {
        super(context, ir5Var, bundle);
        this.f = tsaVar;
    }

    @Override // pw1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
