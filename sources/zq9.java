// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zq9 extends FrameLayout {
    public final fvf a;
    public boolean b;
    public boolean c;
    public final long d;
    public final wq9 e;
    public final /* synthetic */ ar9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq9(ar9 ar9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = ar9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new wq9(this, (byte) 1);
        setBackgroundColor(-16777216);
        ha1 ha1Var = new ha1(launchActivity);
        addView(ha1Var, f2i.c(-1.0f, -1));
        fvf fvfVar = new fvf(launchActivity, false, false, false, false);
        this.a = fvfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        evf evfVar = fvfVar.d;
        evfVar.setScalingType(scalingType);
        fvfVar.e0 = (byte) 0;
        evfVar.setRotateTextureWithScreen(true);
        evfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = fvfVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(fvfVar, f2i.c(-1.0f, -1));
        jc2 c = ar9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        ha1Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        fvf fvfVar = this.a;
        fvfVar.animate().cancel();
        qm8.t(fvfVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}
