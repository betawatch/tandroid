// default package

import android.graphics.RectF;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz8 implements tm7, bw2 {
    public final /* synthetic */ ProfileActivity a;
    public final /* synthetic */ k2d b;

    public /* synthetic */ zz8(ProfileActivity profileActivity, k2d k2dVar) {
        this.a = profileActivity;
        this.b = k2dVar;
    }

    @Override // bw2
    public final void b() {
        RectF rectF = ProfileActivity.o7;
        this.a.d3(this.b);
    }

    @Override // tm7
    public final void n(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (((fragmentStack == null || fragmentStack.size() < 2) ? null : (e) oq1.n(2, fragmentStack)) instanceof yv1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).a0(fragmentStack.size() - 2);
            }
        }
        profileActivity.Q1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(ex7.L2, Long.valueOf(profileActivity.l1), this.b, profileActivity.I2, Boolean.valueOf(z));
    }
}
