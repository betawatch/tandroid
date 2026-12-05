// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vx8 implements sib {
    public final /* synthetic */ ProfileActivity a;

    public vx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // sib
    public final wib a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) pl.T1(profileActivity.m2(), 0.0f, profileActivity.l2));
        yw8 yw8Var = profileActivity.f0;
        boolean c0 = ne2.c0(profileActivity.F2);
        if (yw8Var == null || yw8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) yw8Var.getParent()).getScaleX();
        float f = yw8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        uib uibVar = new uib(yw8Var, (byte) 0);
        float[] fArr = new float[2];
        yw8Var.getRootView().getLocationOnScreen(new int[2]);
        pl.r1(yw8Var, (ViewGroup) yw8Var.getRootView(), fArr);
        float f3 = (yw8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (yw8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        uibVar.c.set(f3, f4, f3 + f, f + f4);
        uibVar.e = yw8Var.getImageReceiver();
        uibVar.b = f2;
        return uibVar;
    }

    @Override // sib
    public final void b(long j, uxa uxaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new ha6(profileActivity, (byte) 16));
        }
        pl.f3(uxaVar, 30L);
    }
}
