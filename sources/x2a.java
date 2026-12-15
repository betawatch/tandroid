// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class x2a extends z2a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // z2a
    public final String b() {
        return rlc.r(this.b);
    }

    @Override // z2a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != dlc.h(dlc.t0).e()) {
            eVar.presentFragment(ProfileActivity.b3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // z2a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((yxb) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
    }
}
