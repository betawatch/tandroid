// default package

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wd5 implements bg5 {
    public final /* synthetic */ sf5 a;

    public wd5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        boolean z = Q instanceof ProfileActivity;
        sf5 sf5Var = this.a;
        if (z && ((ProfileActivity) Q).a() == groupCallMessage.fromId) {
            sf5Var.dismiss();
            return;
        }
        int A0 = sf5Var.A0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == wkc.h(sf5Var.j1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (A0 > 0 && A0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        Q.presentFragment(profileActivity, false, z2);
        sf5Var.dismiss();
    }
}
