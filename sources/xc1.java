// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class xc1 extends au9 {
    public final /* synthetic */ zc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc1(zc1 zc1Var, Context context) {
        super(context);
        this.G = zc1Var;
    }

    @Override // au9
    public final void c() {
        pl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        zc1 zc1Var = this.G;
        if (zc1Var.O1) {
            zc1Var.z(true, false);
        }
    }
}
