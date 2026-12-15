// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zb4 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new zb4());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ac4 ac4Var = (ac4) view;
        ac4Var.a((TLRPC.StickerSetCovered) gicVar.H, z, gicVar.u, false);
        ac4Var.f.a(gicVar.u, false);
        ac4Var.setAddOnClickListener(gicVar.E);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ac4(context, yxbVar);
    }
}
