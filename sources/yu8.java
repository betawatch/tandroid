// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yu8 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ yu8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    gl.u1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.A3(m, 0.0f);
                }
                sqa sqaVar = profileActivity.U0;
                if (sqaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    sqaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                zv8 zv8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                zv8Var.getClass();
                break;
        }
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                kj5 kj5Var = profileActivity.X;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                profileActivity.G1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.a2(false);
                }
                zv8 zv8Var = profileActivity.O;
                zv8Var.setPinnedToTop(zv8Var.getY() <= 0.0f);
                profileActivity.J3();
                break;
        }
    }
}
