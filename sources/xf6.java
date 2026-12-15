// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class xf6 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new xf6());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((yf6) view).set((dg6) zhcVar.H);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        yf6 yf6Var = new yf6(i, context, false);
        yf6Var.setLayoutParams(new ng9(-2, -2));
        return yf6Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.H == zhcVar2.H;
    }
}
