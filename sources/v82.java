// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v82 implements m3b {
    public File a;
    public boolean b;
    public final /* synthetic */ h8c c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public v82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, h8c h8cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = h8cVar;
        this.d = frameLayout;
    }

    public final void a() {
        i92 i92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (i92Var = chatAttachAlertPhotoLayout.h0) == null || i92Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == n3b.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(n3b.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                xyb.v(null, 2131749198, new d61(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = a52Var.n1;
            File r0 = cn.r0(null, (eVar instanceof yx1) && ((yx1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((a52Var.n1 instanceof yx1) || a52Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new t82(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
