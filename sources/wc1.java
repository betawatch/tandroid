// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class wc1 extends au9 {
    public final /* synthetic */ yc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc1(yc1 yc1Var, Context context) {
        super(context);
        this.G = yc1Var;
    }

    @Override // au9
    public final void c() {
        ol.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        yc1 yc1Var = this.G;
        if (yc1Var.O1) {
            yc1Var.z(true, false);
        }
    }
}
