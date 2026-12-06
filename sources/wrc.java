// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wrc implements td, trc, by7, bvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ msc b;

    public /* synthetic */ wrc(msc mscVar, byte b) {
        this.a = b;
        this.b = mscVar;
    }

    @Override // bvc
    public final void c(cvc cvcVar) {
        byte b = this.a;
        msc mscVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    ul.r(mscVar.S0);
                    mscVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (mscVar.w0.isTouchExplorationEnabled()) {
                        cvcVar.announceForAccessibility(fg6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    mscVar.q0 = mscVar.p0;
                    mscVar.y();
                    break;
                }
                break;
            default:
                ul.r(mscVar.S0);
                mscVar.R0 = false;
                if (mscVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    mscVar.t();
                    break;
                } else {
                    mscVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, yt7.m1);
                    break;
                }
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.b.u0.b();
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        WindowInsets g = zadVar.g();
        msc mscVar = this.b;
        mscVar.r0 = g;
        ((FrameLayout.LayoutParams) mscVar.j0.getLayoutParams()).bottomMargin = mscVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) mscVar.f0.getLayoutParams()).bottomMargin = mscVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) mscVar.I.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) mscVar.J.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) mscVar.L.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop() + ul.M(56.0f);
        ((FrameLayout.LayoutParams) mscVar.Y.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop() + ul.M(135.0f);
        ((FrameLayout.LayoutParams) mscVar.O.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop() + ul.M(17.0f);
        ((FrameLayout.LayoutParams) mscVar.E.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop() + ul.M(93.0f);
        ((FrameLayout.LayoutParams) mscVar.P.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) mscVar.S.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop() + ul.M(118.0f);
        ((FrameLayout.LayoutParams) mscVar.R.getLayoutParams()).topMargin = mscVar.r0.getSystemWindowInsetTop() + ul.M(380.0f);
        ((FrameLayout.LayoutParams) mscVar.a0.getLayoutParams()).bottomMargin = mscVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) mscVar.M0.getLayoutParams()).bottomMargin = mscVar.r0.getSystemWindowInsetBottom();
        mscVar.Z.setInsets(mscVar.r0);
        mscVar.a0.setInsets(mscVar.r0);
        mscVar.s.requestLayout();
        gsc gscVar = mscVar.o0;
        if (gscVar != null) {
            gscVar.setBottomPadding(mscVar.r0.getSystemWindowInsetBottom());
        }
        return zad.b;
    }
}
