// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class woa extends ow1 {
    public final /* synthetic */ oqa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public woa(oqa oqaVar, Context context, fp5 fp5Var, Bundle bundle) {
        super(context, fp5Var, bundle);
        this.f = oqaVar;
    }

    @Override // ow1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
