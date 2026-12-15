// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vy8 implements llb {
    public final /* synthetic */ ProfileActivity a;

    public vy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // llb
    public final plb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
        hz8 hz8Var = profileActivity.f0;
        boolean c0 = bf2.c0(profileActivity.F2);
        if (hz8Var == null || hz8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) hz8Var.getParent()).getScaleX();
        float f = hz8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        nlb nlbVar = new nlb(hz8Var, (byte) 0);
        float[] fArr = new float[2];
        hz8Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(hz8Var, (ViewGroup) hz8Var.getRootView(), fArr);
        float f3 = (hz8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (hz8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        nlbVar.c.set(f3, f4, f3 + f, f + f4);
        nlbVar.e = hz8Var.getImageReceiver();
        nlbVar.b = f2;
        return nlbVar;
    }

    @Override // llb
    public final void b(long j, g0b g0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new pc6(profileActivity, (byte) 16));
        }
        bm.g3(g0bVar, 30L);
    }
}
