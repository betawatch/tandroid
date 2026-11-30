// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xt8 extends tw8 {
    public final /* synthetic */ ProfileActivity t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt8(ProfileActivity profileActivity, Context context, long j, a aVar, nt8 nt8Var, wt8 wt8Var, pw8 pw8Var, lw8 lw8Var) {
        super(context, j, aVar, nt8Var, wt8Var, pw8Var, lw8Var);
        this.t1 = profileActivity;
    }

    @Override // tw8
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
