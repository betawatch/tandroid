// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zmc implements fe, vmc, st7, fqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pnc b;

    public /* synthetic */ zmc(pnc pncVar, byte b) {
        this.a = b;
        this.b = pncVar;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        WindowInsets g = t5dVar.g();
        pnc pncVar = this.b;
        pncVar.r0 = g;
        ((FrameLayout.LayoutParams) pncVar.j0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pncVar.f0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pncVar.I.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pncVar.J.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pncVar.L.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(56.0f);
        ((FrameLayout.LayoutParams) pncVar.Y.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(135.0f);
        ((FrameLayout.LayoutParams) pncVar.O.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(17.0f);
        ((FrameLayout.LayoutParams) pncVar.E.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(93.0f);
        ((FrameLayout.LayoutParams) pncVar.P.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pncVar.S.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(118.0f);
        ((FrameLayout.LayoutParams) pncVar.R.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(380.0f);
        ((FrameLayout.LayoutParams) pncVar.a0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pncVar.M0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        pncVar.Z.setInsets(pncVar.r0);
        pncVar.a0.setInsets(pncVar.r0);
        pncVar.s.requestLayout();
        jnc jncVar = pncVar.o0;
        if (jncVar != null) {
            jncVar.setBottomPadding(pncVar.r0.getSystemWindowInsetBottom());
        }
        return t5d.b;
    }

    @Override // fqc
    public final void c(gqc gqcVar) {
        byte b = this.a;
        pnc pncVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (pncVar.w0.isTouchExplorationEnabled()) {
                        gqcVar.announceForAccessibility(nd6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    pncVar.q0 = pncVar.p0;
                    pncVar.y();
                    break;
                }
                break;
            default:
                hm.r(pncVar.S0);
                pncVar.R0 = false;
                if (pncVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    pncVar.t();
                    break;
                } else {
                    pncVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, op7.m1);
                    break;
                }
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        this.b.u0.b();
    }
}
