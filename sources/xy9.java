// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xy9 extends FrameLayout {
    public final puc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final ic7 e;
    public final /* synthetic */ yy9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy9(yy9 yy9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = yy9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new ic7(this, (byte) 24);
        setBackgroundColor(-16777216);
        wa1 wa1Var = new wa1(launchActivity);
        addView(wa1Var, b1f.c(-1.0f, -1));
        puc pucVar = new puc(launchActivity, false, false, false, false);
        this.a = pucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ouc oucVar = pucVar.d;
        oucVar.setScalingType(scalingType);
        pucVar.b0 = (byte) 0;
        oucVar.setRotateTextureWithScreen(true);
        oucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = pucVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(pucVar, b1f.c(-1.0f, -1));
        te2 c = yy9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        wa1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        puc pucVar = this.a;
        pucVar.animate().cancel();
        zr8.s(pucVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}
