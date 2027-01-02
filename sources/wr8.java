// default package

import android.graphics.RectF;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr8 implements yf7, ot2 {
    public final /* synthetic */ ProfileActivity a;
    public final /* synthetic */ w8d b;

    public /* synthetic */ wr8(ProfileActivity profileActivity, w8d w8dVar) {
        this.a = profileActivity;
        this.b = w8dVar;
    }

    @Override // ot2
    public final void c() {
        RectF rectF = ProfileActivity.o7;
        this.a.d3(this.b);
    }

    @Override // yf7
    public final void o(boolean z) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (((fragmentStack == null || fragmentStack.size() < 2) ? null : (e) op1.n(2, fragmentStack)) instanceof ku1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).a0(fragmentStack.size() - 2);
            }
        }
        profileActivity.Q1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(jq7.L2, Long.valueOf(profileActivity.l1), this.b, profileActivity.I2, Boolean.valueOf(z));
    }
}
