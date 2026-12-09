// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class x1a extends z1a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // z1a
    public final String b() {
        return bkc.r(this.b);
    }

    @Override // z1a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != njc.h(njc.t0).e()) {
            eVar.presentFragment(ProfileActivity.a3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // z1a
    public final void d(ImageReceiver imageReceiver) {
        zc0 zc0Var = new zc0((iwb) null);
        TLRPC.User user = this.b;
        zc0Var.q(user);
        imageReceiver.U(user, zc0Var, null);
    }
}
