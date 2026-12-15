// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ypa implements fj5 {
    public final /* synthetic */ qsa a;

    public ypa(qsa qsaVar) {
        this.a = qsaVar;
    }

    @Override // fj5
    public final void a(gj5 gj5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        gj5Var.presentFragment(new gw1(bundle), true);
        dra draVar = this.a.S;
        e eVar = draVar.r.y1;
        if (draVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(draVar.n, true);
            draVar.n = 0;
        }
        draVar.d.clear();
        draVar.e = false;
        draVar.h = false;
        draVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(draVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
