// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xv8 implements lgb {
    public final /* synthetic */ ProfileActivity a;

    public xv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // lgb
    public final pgb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) gl.S1(profileActivity.l2(), 0.0f, profileActivity.l2));
        av8 av8Var = profileActivity.f0;
        boolean c0 = ae2.c0(profileActivity.F2);
        if (av8Var == null || av8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) av8Var.getParent()).getScaleX();
        float f = av8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        ngb ngbVar = new ngb(av8Var, (byte) 0);
        float[] fArr = new float[2];
        av8Var.getRootView().getLocationOnScreen(new int[2]);
        gl.q1(av8Var, (ViewGroup) av8Var.getRootView(), fArr);
        float f3 = (av8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (av8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        ngbVar.c.set(f3, f4, f3 + f, f + f4);
        ngbVar.e = av8Var.getImageReceiver();
        ngbVar.b = f2;
        return ngbVar;
    }

    @Override // lgb
    public final void c(long j, nva nvaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.M2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.c2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new c96(profileActivity, (byte) 15));
        }
        gl.e3(nvaVar, 30L);
    }
}
