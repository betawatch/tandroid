// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wx8 extends pa6 {
    public final /* synthetic */ ProfileActivity I;

    public wx8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // pa6, kf9
    public final int n0(int i, mj2 mj2Var, wf9 wf9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.o2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !am.D1() && ((!profileActivity.o2 && !am.R1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, mj2Var, wf9Var);
        }
        return 0;
    }

    @Override // pa6, kf9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // pa6
    public final void y0(wf9 wf9Var, int[] iArr) {
        super.y0(wf9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.s7;
        iArr[0] = Math.max(i, this.I.m2());
    }
}
