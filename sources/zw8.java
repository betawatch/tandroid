// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zw8 extends l96 {
    public final /* synthetic */ ProfileActivity I;

    public zw8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // l96, pe9
    public final int n0(int i, ij2 ij2Var, bf9 bf9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.n2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !ul.C1() && ((!profileActivity.o2 && !ul.Q1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, ij2Var, bf9Var);
        }
        return 0;
    }

    @Override // l96, pe9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // l96
    public final void y0(bf9 bf9Var, int[] iArr) {
        super.y0(bf9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.s7;
        iArr[0] = Math.max(i, this.I.l2());
    }
}
