// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zga extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new zga());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((aha) view).set(becVar.A);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.A == becVar2.A;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new aha(context, rtbVar);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }
}
