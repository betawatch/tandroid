// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wh1 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new wh1());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        xh1 xh1Var = (xh1) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        xh1Var.setText(charSequence);
        xh1Var.r.setText(charSequence2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new xh1(context, iwbVar);
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
