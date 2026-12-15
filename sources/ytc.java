// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ytc implements vd, vtc, sz7, exc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ouc b;

    public /* synthetic */ ytc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override // exc
    public final void c(fxc fxcVar) {
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(oucVar.S0);
                    oucVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (oucVar.w0.isTouchExplorationEnabled()) {
                        fxcVar.announceForAccessibility(fi6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    oucVar.q0 = oucVar.p0;
                    oucVar.y();
                    break;
                }
                break;
            default:
                bm.r(oucVar.S0);
                oucVar.R0 = false;
                if (oucVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    oucVar.t();
                    break;
                } else {
                    oucVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, ov7.m1);
                    break;
                }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        WindowInsets g = eddVar.g();
        ouc oucVar = this.b;
        oucVar.r0 = g;
        ((FrameLayout.LayoutParams) oucVar.j0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) oucVar.f0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) oucVar.I.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) oucVar.J.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) oucVar.L.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) oucVar.Y.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) oucVar.O.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) oucVar.E.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) oucVar.P.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) oucVar.S.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) oucVar.R.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) oucVar.a0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) oucVar.M0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        oucVar.Z.setInsets(oucVar.r0);
        oucVar.a0.setInsets(oucVar.r0);
        oucVar.s.requestLayout();
        iuc iucVar = oucVar.o0;
        if (iucVar != null) {
            iucVar.setBottomPadding(oucVar.r0.getSystemWindowInsetBottom());
        }
        return edd.b;
    }
}
