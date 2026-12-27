// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z79 extends bxa {
    public final /* synthetic */ ProfileActivity T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z79(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = profileActivity;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            an.i3(new g49(this, fv6Var, i, (byte) 17), 250L);
        }
    }
}
