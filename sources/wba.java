// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wba extends yba {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wba(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // yba
    public final String b() {
        return zfe.r(this.b);
    }

    @Override // yba
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != mfe.h(mfe.w0).e()) {
            eVar.presentFragment(ProfileActivity.m3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // yba
    public final void d(ImageReceiver imageReceiver) {
        je0 je0Var = new je0((krd) null);
        TLRPC.User user = this.b;
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
    }
}
