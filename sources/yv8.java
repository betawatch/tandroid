// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yv8 implements mgb {
    public final /* synthetic */ ProfileActivity a;

    public yv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // mgb
    public final qgb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) gl.S1(profileActivity.m2(), 0.0f, profileActivity.l2));
        bv8 bv8Var = profileActivity.f0;
        boolean c0 = ae2.c0(profileActivity.F2);
        if (bv8Var == null || bv8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) bv8Var.getParent()).getScaleX();
        float f = bv8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        ogb ogbVar = new ogb(bv8Var, (byte) 0);
        float[] fArr = new float[2];
        bv8Var.getRootView().getLocationOnScreen(new int[2]);
        gl.q1(bv8Var, (ViewGroup) bv8Var.getRootView(), fArr);
        float f3 = (bv8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (bv8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        ogbVar.c.set(f3, f4, f3 + f, f + f4);
        ogbVar.e = bv8Var.getImageReceiver();
        ogbVar.b = f2;
        return ogbVar;
    }

    @Override // mgb
    public final void c(long j, ova ovaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new b96(profileActivity, (byte) 15));
        }
        gl.e3(ovaVar, 30L);
    }
}
