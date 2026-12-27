// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xaa extends zaa {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xaa(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // zaa
    public final String b() {
        return nee.r(this.b);
    }

    @Override // zaa
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != aee.h(aee.w0).e()) {
            eVar.presentFragment(ProfileActivity.m3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // zaa
    public final void d(ImageReceiver imageReceiver) {
        je0 je0Var = new je0((bqd) null);
        TLRPC.User user = this.b;
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
    }
}
