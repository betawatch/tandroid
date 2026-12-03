// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpc implements md, wpc, lw7, ftc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqc b;

    public /* synthetic */ zpc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override // ftc
    public final void c(gtc gtcVar) {
        byte b = this.a;
        qqc qqcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    ol.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (qqcVar.w0.isTouchExplorationEnabled()) {
                        gtcVar.announceForAccessibility(pf6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    break;
                }
                break;
            default:
                ol.r(qqcVar.S0);
                qqcVar.R0 = false;
                if (qqcVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    qqcVar.t();
                    break;
                } else {
                    qqcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, es7.m1);
                    break;
                }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.b.u0.b();
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        WindowInsets g = e9dVar.g();
        qqc qqcVar = this.b;
        qqcVar.r0 = g;
        ((FrameLayout.LayoutParams) qqcVar.j0.getLayoutParams()).bottomMargin = qqcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) qqcVar.f0.getLayoutParams()).bottomMargin = qqcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) qqcVar.I.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) qqcVar.J.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) qqcVar.L.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop() + ol.M(56.0f);
        ((FrameLayout.LayoutParams) qqcVar.Y.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop() + ol.M(135.0f);
        ((FrameLayout.LayoutParams) qqcVar.O.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop() + ol.M(17.0f);
        ((FrameLayout.LayoutParams) qqcVar.E.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop() + ol.M(93.0f);
        ((FrameLayout.LayoutParams) qqcVar.P.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) qqcVar.S.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop() + ol.M(118.0f);
        ((FrameLayout.LayoutParams) qqcVar.R.getLayoutParams()).topMargin = qqcVar.r0.getSystemWindowInsetTop() + ol.M(380.0f);
        ((FrameLayout.LayoutParams) qqcVar.a0.getLayoutParams()).bottomMargin = qqcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) qqcVar.M0.getLayoutParams()).bottomMargin = qqcVar.r0.getSystemWindowInsetBottom();
        qqcVar.Z.setInsets(qqcVar.r0);
        qqcVar.a0.setInsets(qqcVar.r0);
        qqcVar.s.requestLayout();
        kqc kqcVar = qqcVar.o0;
        if (kqcVar != null) {
            kqcVar.setBottomPadding(qqcVar.r0.getSystemWindowInsetBottom());
        }
        return e9d.b;
    }
}
