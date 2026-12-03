// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class wc1 extends zt9 {
    public final /* synthetic */ yc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc1(yc1 yc1Var, Context context) {
        super(context);
        this.G = yc1Var;
    }

    @Override // zt9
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
