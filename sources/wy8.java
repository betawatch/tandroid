// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wy8 extends ag9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ wy8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    nm.x1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    nm.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.X3(m, 0.0f);
                }
                tta ttaVar = profileActivity.X0;
                if (ttaVar != null) {
                    boolean z = i != 0;
                    profileActivity.C1 = z;
                    ttaVar.setEnabled((z || profileActivity.t2) ? false : true);
                }
                my8 my8Var = profileActivity.R;
                boolean z2 = profileActivity.a.M1;
                my8Var.getClass();
                break;
        }
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ym5 ym5Var = profileActivity.a0;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.G4 - 8) {
                    profileActivity.n2(false);
                }
                my8 my8Var = profileActivity.R;
                my8Var.setPinnedToTop(my8Var.getY() <= 0.0f);
                profileActivity.g4();
                break;
        }
    }
}
