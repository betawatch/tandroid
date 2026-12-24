// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class w09 extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ w09(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.x1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    bm.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.N3(m, 0.0f);
                }
                kxa kxaVar = profileActivity.U0;
                if (kxaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    kxaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                o09 o09Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                o09Var.getClass();
                break;
        }
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                in5 in5Var = profileActivity.X;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                profileActivity.L1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.f2(false);
                }
                o09 o09Var = profileActivity.O;
                o09Var.setPinnedToTop(o09Var.getY() <= 0.0f);
                profileActivity.W3();
                break;
        }
    }
}
