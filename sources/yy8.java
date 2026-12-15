// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yy8 implements qlb {
    public final /* synthetic */ ProfileActivity a;

    public yy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // qlb
    public final ulb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
        kz8 kz8Var = profileActivity.f0;
        boolean c0 = bf2.c0(profileActivity.F2);
        if (kz8Var == null || kz8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) kz8Var.getParent()).getScaleX();
        float f = kz8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        slb slbVar = new slb(kz8Var, (byte) 0);
        float[] fArr = new float[2];
        kz8Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(kz8Var, (ViewGroup) kz8Var.getRootView(), fArr);
        float f3 = (kz8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (kz8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        slbVar.c.set(f3, f4, f3 + f, f + f4);
        slbVar.e = kz8Var.getImageReceiver();
        slbVar.b = f2;
        return slbVar;
    }

    @Override // qlb
    public final void b(long j, j0b j0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new sc6(profileActivity, (byte) 16));
        }
        bm.g3(j0bVar, 30L);
    }
}
