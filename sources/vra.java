// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vra implements tj5 {
    public final /* synthetic */ kua a;

    public vra(kua kuaVar) {
        this.a = kuaVar;
    }

    @Override // tj5
    public final void a(uj5 uj5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        uj5Var.presentFragment(new zv1(bundle), true);
        zsa zsaVar = this.a.F;
        e eVar = zsaVar.r.h1;
        if (zsaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(zsaVar.n, true);
            zsaVar.n = 0;
        }
        zsaVar.d.clear();
        zsaVar.e = false;
        zsaVar.h = false;
        zsaVar.E(0L);
        TLRPC.User Z1 = eVar.getMessagesController().Z1(Long.valueOf(zsaVar.F()));
        if (Z1 != null) {
            eVar.getMessagesController().h3(Z1, eVar.getClassGuid(), true, null);
        }
    }
}
