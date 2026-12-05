// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vw8 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ vw8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pl.v1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pl.v1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.A3(m, 0.0f);
                }
                usa usaVar = profileActivity.U0;
                if (usaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    usaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                wx8 wx8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                wx8Var.getClass();
                break;
        }
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ok5 ok5Var = profileActivity.X;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                profileActivity.G1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.a2(false);
                }
                wx8 wx8Var = profileActivity.O;
                wx8Var.setPinnedToTop(wx8Var.getY() <= 0.0f);
                profileActivity.J3();
                break;
        }
    }
}
