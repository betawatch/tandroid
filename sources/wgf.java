// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wgf implements re, tgf, c08, ekf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhf b;

    public /* synthetic */ wgf(lhf lhfVar, byte b) {
        this.a = b;
        this.b = lhfVar;
    }

    @Override // ekf
    public final void b(fkf fkfVar) {
        byte b = this.a;
        lhf lhfVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (lhfVar.z0.isTouchExplorationEnabled()) {
                        fkfVar.announceForAccessibility(ki6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    break;
                }
                break;
            default:
                nm.r(lhfVar.V0);
                lhfVar.U0 = false;
                if (lhfVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    lhfVar.t();
                    break;
                } else {
                    lhfVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, yv7.m1);
                    break;
                }
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        WindowInsets g = g0gVar.g();
        lhf lhfVar = this.b;
        lhfVar.u0 = g;
        ((FrameLayout.LayoutParams) lhfVar.m0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) lhfVar.i0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) lhfVar.L.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) lhfVar.M.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) lhfVar.O.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(56.0f);
        ((FrameLayout.LayoutParams) lhfVar.b0.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(135.0f);
        ((FrameLayout.LayoutParams) lhfVar.R.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(17.0f);
        ((FrameLayout.LayoutParams) lhfVar.H.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(93.0f);
        ((FrameLayout.LayoutParams) lhfVar.S.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) lhfVar.V.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(118.0f);
        ((FrameLayout.LayoutParams) lhfVar.U.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(380.0f);
        ((FrameLayout.LayoutParams) lhfVar.d0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) lhfVar.P0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        lhfVar.c0.setInsets(lhfVar.u0);
        lhfVar.d0.setInsets(lhfVar.u0);
        lhfVar.s.requestLayout();
        hhf hhfVar = lhfVar.r0;
        if (hhfVar != null) {
            hhfVar.setBottomPadding(lhfVar.u0.getSystemWindowInsetBottom());
        }
        return g0g.b;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.b.x0.b();
    }
}
