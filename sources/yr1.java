// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yr1 extends aa2 {
    public final /* synthetic */ gw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr1(gw1 gw1Var, Context context, gw1 gw1Var2, boolean z, cyb cybVar) {
        super(context, gw1Var2, z, cybVar);
        this.B0 = gw1Var;
    }

    @Override // aa2
    public final boolean a() {
        boolean z;
        gw1 gw1Var = this.B0;
        if (gw1Var.rb || gw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) gw1Var).inBubbleMode;
        if (z || gw1Var.k0 == null || gw1Var.H3) {
            return false;
        }
        return (!gw1Var.g8() || gw1Var.x4) && !wlc.B(gw1Var.f);
    }

    @Override // aa2
    public final boolean d() {
        gw1 gw1Var = this.B0;
        TLRPC.User user = gw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            gw1Var.showDialog(new ir2(gw1Var, gw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        gw1Var.showDialog(new ir2(gw1Var, gw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // aa2
    public final void f() {
        gw1 gw1Var = this.B0;
        gw1Var.ya(gw1Var.f8() ? "" : null);
    }

    @Override // aa2
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
