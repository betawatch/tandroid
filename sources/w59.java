// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w59 extends ug6 {
    public final /* synthetic */ ProfileActivity I;

    public w59(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // ug6, nn9
    public final int n0(int i, bl2 bl2Var, zn9 zn9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.J0) {
            int top = m.getTop() - profileActivity.v2();
            if (profileActivity.s2) {
                if (i >= top) {
                    profileActivity.s2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.t2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !cm.D1() && ((!profileActivity.r2 && !cm.R1()) || profileActivity.M0)) {
                    profileActivity.s2 = profileActivity.N2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.R1 || profileActivity.a.T0) {
            return super.n0(i, bl2Var, zn9Var);
        }
        return 0;
    }

    @Override // ug6, nn9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // ug6
    public final void y0(zn9 zn9Var, int[] iArr) {
        super.y0(zn9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.v7;
        iArr[0] = Math.max(i, this.I.t2());
    }
}
