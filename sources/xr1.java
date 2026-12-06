// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xr1 extends y92 {
    public final /* synthetic */ gw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr1(gw1 gw1Var, Context context, gw1 gw1Var2, boolean z, nvb nvbVar) {
        super(context, gw1Var2, z, nvbVar);
        this.B0 = gw1Var;
    }

    @Override // y92
    public final boolean a() {
        boolean z;
        gw1 gw1Var = this.B0;
        if (gw1Var.ob || gw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) gw1Var).inBubbleMode;
        if (z || gw1Var.k0 == null || gw1Var.H3) {
            return false;
        }
        return !gw1Var.j8() || gw1Var.x4;
    }

    @Override // y92
    public final boolean d() {
        gw1 gw1Var = this.B0;
        TLRPC.User user = gw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            gw1Var.showDialog(new sq2(gw1Var, gw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        gw1Var.showDialog(new sq2(gw1Var, gw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // y92
    public final void f() {
        gw1 gw1Var = this.B0;
        gw1Var.Ba(gw1Var.i8() ? "" : null);
    }

    @Override // y92
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
