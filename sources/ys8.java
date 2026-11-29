// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ys8 extends tv8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys8(ProfileActivity profileActivity, Context context, long j, a aVar, os8 os8Var, xs8 xs8Var, pv8 pv8Var, lv8 lv8Var) {
        super(context, j, aVar, os8Var, xs8Var, pv8Var, lv8Var);
        this.t1 = profileActivity;
    }

    @Override // tv8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.y5 = f;
        profileActivity.J1();
    }
}
