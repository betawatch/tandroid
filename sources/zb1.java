// default package

import android.content.Context;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class zb1 extends hs9 {
    public final /* synthetic */ bc1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb1(bc1 bc1Var, Context context) {
        super(context);
        this.G = bc1Var;
    }

    @Override // hs9
    public final void c() {
        hl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bc1 bc1Var = this.G;
        if (bc1Var.O1) {
            bc1Var.z(true, false);
        }
    }
}
