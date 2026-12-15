// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class y2a extends a3a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // a3a
    public final String b() {
        return tlc.r(this.b);
    }

    @Override // a3a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != glc.h(glc.t0).e()) {
            eVar.presentFragment(ProfileActivity.b3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // a3a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((ayb) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
    }
}
