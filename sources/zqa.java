// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zqa extends gw1 {
    public final /* synthetic */ nsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(nsa nsaVar, Context context, lr5 lr5Var, Bundle bundle) {
        super(context, lr5Var, bundle);
        this.f = nsaVar;
    }

    @Override // gw1
    public final void b(boolean z) {
        r7 r7Var = this.f.e0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
