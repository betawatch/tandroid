// default package

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zu9 extends FrameLayout {
    public final kqc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final wk7 e;
    public final /* synthetic */ av9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu9(av9 av9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = av9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new wk7(this, (byte) 23);
        setBackgroundColor(-16777216);
        n91 n91Var = new n91(launchActivity);
        addView(n91Var, rwe.c(-1.0f, -1));
        kqc kqcVar = new kqc(launchActivity, false, false, false, false);
        this.a = kqcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        jqc jqcVar = kqcVar.d;
        jqcVar.setScalingType(scalingType);
        kqcVar.b0 = (byte) 0;
        jqcVar.setRotateTextureWithScreen(true);
        jqcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = kqcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(kqcVar, rwe.c(-1.0f, -1));
        ed2 c = av9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c == null || sharedInstance == null || sharedInstance.getChat() == null) {
            return;
        }
        sharedInstance.getAccount();
        n91Var.a(sharedInstance.getChat());
    }

    public final void a() {
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        kqc kqcVar = this.a;
        kqcVar.animate().cancel();
        tn8.s(kqcVar.animate(), a ? 1.0f : 0.0f, 200L);
    }
}
