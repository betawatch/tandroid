// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zp2 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new zp2());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        long j = becVar.C;
        ((aq2) view).a((int) j, (int) (j >>> 32), becVar.k, becVar.m, becVar.o, becVar.r);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new aq2(rtbVar, context, false);
    }
}
