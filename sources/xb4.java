// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xb4 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new xb4());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        yb4 yb4Var = (yb4) view;
        yb4Var.a((TLRPC.StickerSetCovered) zhcVar.H, z, zhcVar.u, false);
        yb4Var.f.a(zhcVar.u, false);
        yb4Var.setAddOnClickListener(zhcVar.E);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new yb4(context, rxbVar);
    }
}
