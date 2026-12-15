// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wr9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new wr9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((xr9) view).g((wl0) zhcVar.H, (vr9) zhcVar.I);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new xr9(i, rxbVar, context);
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
