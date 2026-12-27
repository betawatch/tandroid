// default package

import android.graphics.RectF;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w59 implements ds7, ry2 {
    public final /* synthetic */ ProfileActivity a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ w59(ProfileActivity profileActivity, TLRPC.User user) {
        this.a = profileActivity;
        this.b = user;
    }

    @Override // ry2
    public final void b() {
        RectF rectF = ProfileActivity.o7;
        this.a.d3(this.b);
    }

    @Override // ds7
    public final void p(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (((fragmentStack == null || fragmentStack.size() < 2) ? null : (e) wr1.n(2, fragmentStack)) instanceof qx1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).a0(fragmentStack.size() - 2);
            }
        }
        profileActivity.Q1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(q28.L2, Long.valueOf(profileActivity.l1), this.b, profileActivity.I2, Boolean.valueOf(z));
    }
}
