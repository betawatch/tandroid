// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wsf implements te, tsf, vu7, awf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ktf b;

    public /* synthetic */ wsf(ktf ktfVar, byte b) {
        this.a = b;
        this.b = ktfVar;
    }

    @Override // awf
    public final void b(bwf bwfVar) {
        byte b = this.a;
        ktf ktfVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    pm.r(ktfVar.V0);
                    ktfVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (ktfVar.z0.isTouchExplorationEnabled()) {
                        bwfVar.announceForAccessibility(md6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    ktfVar.t0 = ktfVar.s0;
                    ktfVar.y();
                    break;
                }
                break;
            default:
                pm.r(ktfVar.V0);
                ktfVar.U0 = false;
                if (ktfVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    ktfVar.t();
                    break;
                } else {
                    ktfVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, jq7.m1);
                    break;
                }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.b.x0.b();
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        WindowInsets g = mbgVar.g();
        ktf ktfVar = this.b;
        ktfVar.u0 = g;
        ((FrameLayout.LayoutParams) ktfVar.m0.getLayoutParams()).bottomMargin = ktfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) ktfVar.i0.getLayoutParams()).bottomMargin = ktfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) ktfVar.L.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) ktfVar.M.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) ktfVar.O.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop() + pm.M(56.0f);
        ((FrameLayout.LayoutParams) ktfVar.b0.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop() + pm.M(135.0f);
        ((FrameLayout.LayoutParams) ktfVar.R.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop() + pm.M(17.0f);
        ((FrameLayout.LayoutParams) ktfVar.H.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop() + pm.M(93.0f);
        ((FrameLayout.LayoutParams) ktfVar.S.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) ktfVar.V.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop() + pm.M(118.0f);
        ((FrameLayout.LayoutParams) ktfVar.U.getLayoutParams()).topMargin = ktfVar.u0.getSystemWindowInsetTop() + pm.M(380.0f);
        ((FrameLayout.LayoutParams) ktfVar.d0.getLayoutParams()).bottomMargin = ktfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) ktfVar.P0.getLayoutParams()).bottomMargin = ktfVar.u0.getSystemWindowInsetBottom();
        ktfVar.c0.setInsets(ktfVar.u0);
        ktfVar.d0.setInsets(ktfVar.u0);
        ktfVar.s.requestLayout();
        gtf gtfVar = ktfVar.r0;
        if (gtfVar != null) {
            gtfVar.setBottomPadding(ktfVar.u0.getSystemWindowInsetBottom());
        }
        return mbg.b;
    }
}
