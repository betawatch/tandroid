// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zw8 extends wz8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw8(ProfileActivity profileActivity, Context context, long j, a aVar, pw8 pw8Var, yw8 yw8Var, sz8 sz8Var, oz8 oz8Var) {
        super(context, j, aVar, pw8Var, yw8Var, sz8Var, oz8Var);
        this.t1 = profileActivity;
    }

    @Override // wz8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
