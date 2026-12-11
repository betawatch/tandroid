// default package

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wc5 implements qy0 {
    public final /* synthetic */ xe5 a;

    public wc5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // qy0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        xe5 xe5Var = this.a;
        if (xe5Var.v3 == 6) {
            SharedPreferences e1 = li7.e1();
            if (e1.getBoolean("reminderhint", false)) {
                return;
            }
            e1.edit().putBoolean("reminderhint", true).commit();
            if (xe5Var.c2 == null) {
                yl5 yl5Var = new yl5(xe5Var.getContext(), 8);
                xe5Var.c2 = yl5Var;
                yl5Var.setAlpha(0.0f);
                xe5Var.c2.setVisibility(4);
                xe5Var.c2.setShowingDuration(4000L);
                xe5Var.b.addView(xe5Var.c2, b1f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                xe5Var.c2.setText(jh6.M0(2131743009, null));
                xe5Var.c2.b();
            }
            xe5Var.c2.setExtraTranslationY(-am.m);
            xe5Var.c2.c(xe5Var.r1);
        }
    }

    @Override // qy0
    public final boolean b() {
        return true;
    }
}
