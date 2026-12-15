// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xqa extends pw1 {
    public final /* synthetic */ rsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqa(rsa rsaVar, Context context, gr5 gr5Var, Bundle bundle) {
        super(context, gr5Var, bundle);
        this.f = rsaVar;
    }

    @Override // pw1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
