// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wy8 implements olb {
    public final /* synthetic */ ProfileActivity a;

    public wy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // olb
    public final slb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
        iz8 iz8Var = profileActivity.f0;
        boolean c0 = bf2.c0(profileActivity.F2);
        if (iz8Var == null || iz8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) iz8Var.getParent()).getScaleX();
        float f = iz8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        qlb qlbVar = new qlb(iz8Var, (byte) 0);
        float[] fArr = new float[2];
        iz8Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(iz8Var, (ViewGroup) iz8Var.getRootView(), fArr);
        float f3 = (iz8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (iz8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        qlbVar.c.set(f3, f4, f3 + f, f + f4);
        qlbVar.e = iz8Var.getImageReceiver();
        qlbVar.b = f2;
        return qlbVar;
    }

    @Override // olb
    public final void b(long j, h0b h0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new qc6(profileActivity, (byte) 16));
        }
        bm.g3(h0bVar, 30L);
    }
}
