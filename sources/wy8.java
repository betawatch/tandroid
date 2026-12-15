// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wy8 extends lb6 {
    public final /* synthetic */ ProfileActivity I;

    public wy8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // lb6, mg9
    public final int n0(int i, yj2 yj2Var, yg9 yg9Var) {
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
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !bm.D1() && ((!profileActivity.o2 && !bm.R1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, yj2Var, yg9Var);
        }
        return 0;
    }

    @Override // lb6, mg9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // lb6
    public final void y0(yg9 yg9Var, int[] iArr) {
        super.y0(yg9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.s7;
        iArr[0] = Math.max(i, this.I.m2());
    }
}
