// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zq9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new zq9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((ar9) view).g((vl0) sgcVar.H, (yq9) sgcVar.I);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new ar9(i, iwbVar, context);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
