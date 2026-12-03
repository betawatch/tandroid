// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ypc implements md, vpc, kw7, etc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pqc b;

    public /* synthetic */ ypc(pqc pqcVar, byte b) {
        this.a = b;
        this.b = pqcVar;
    }

    @Override // etc
    public final void c(ftc ftcVar) {
        byte b = this.a;
        pqc pqcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    ol.r(pqcVar.S0);
                    pqcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (pqcVar.w0.isTouchExplorationEnabled()) {
                        ftcVar.announceForAccessibility(of6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    pqcVar.q0 = pqcVar.p0;
                    pqcVar.y();
                    break;
                }
                break;
            default:
                ol.r(pqcVar.S0);
                pqcVar.R0 = false;
                if (pqcVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    pqcVar.t();
                    break;
                } else {
                    pqcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, ds7.m1);
                    break;
                }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.b.u0.b();
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        WindowInsets g = d9dVar.g();
        pqc pqcVar = this.b;
        pqcVar.r0 = g;
        ((FrameLayout.LayoutParams) pqcVar.j0.getLayoutParams()).bottomMargin = pqcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pqcVar.f0.getLayoutParams()).bottomMargin = pqcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pqcVar.I.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pqcVar.J.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pqcVar.L.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop() + ol.M(56.0f);
        ((FrameLayout.LayoutParams) pqcVar.Y.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop() + ol.M(135.0f);
        ((FrameLayout.LayoutParams) pqcVar.O.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop() + ol.M(17.0f);
        ((FrameLayout.LayoutParams) pqcVar.E.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop() + ol.M(93.0f);
        ((FrameLayout.LayoutParams) pqcVar.P.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pqcVar.S.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop() + ol.M(118.0f);
        ((FrameLayout.LayoutParams) pqcVar.R.getLayoutParams()).topMargin = pqcVar.r0.getSystemWindowInsetTop() + ol.M(380.0f);
        ((FrameLayout.LayoutParams) pqcVar.a0.getLayoutParams()).bottomMargin = pqcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pqcVar.M0.getLayoutParams()).bottomMargin = pqcVar.r0.getSystemWindowInsetBottom();
        pqcVar.Z.setInsets(pqcVar.r0);
        pqcVar.a0.setInsets(pqcVar.r0);
        pqcVar.s.requestLayout();
        jqc jqcVar = pqcVar.o0;
        if (jqcVar != null) {
            jqcVar.setBottomPadding(pqcVar.r0.getSystemWindowInsetBottom());
        }
        return d9d.b;
    }
}
