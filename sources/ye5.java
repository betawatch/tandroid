// default package

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ye5 extends s19 {
    public final /* synthetic */ byte w1 = 0;
    public final /* synthetic */ uv7 x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(ProfileActivity profileActivity, Context context, long j, a aVar, oy8 oy8Var, yy8 yy8Var, n19 n19Var, j19 j19Var) {
        super(context, j, aVar, oy8Var, yy8Var, n19Var, j19Var);
        this.x1 = profileActivity;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.w1) {
            case 0:
                super.invalidate();
                ((mg5) this.x1).b.invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // s19
    public final void setCustomAvatarProgress(float f) {
        switch (this.w1) {
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.x1;
                profileActivity.C5 = f;
                profileActivity.V1();
                break;
            default:
                super.setCustomAvatarProgress(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(mg5 mg5Var, LaunchActivity launchActivity, a01 a01Var, qx qxVar, xe5 xe5Var) {
        super(launchActivity, a01Var, qxVar, xe5Var);
        this.x1 = mg5Var;
    }
}
