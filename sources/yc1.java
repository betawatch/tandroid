// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yc1 extends qs9 {
    public final /* synthetic */ ad1 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc1(ad1 ad1Var, Context context) {
        super(context);
        this.J = ad1Var;
    }

    @Override // qs9
    public final void c() {
        pm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        ad1 ad1Var = this.J;
        if (ad1Var.R1) {
            ad1Var.z(true, false);
        }
    }
}
