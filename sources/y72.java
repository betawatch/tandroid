// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y72 implements y1b {
    public File a;
    public boolean b;
    public final /* synthetic */ f6c c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public y72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, f6c f6cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = f6cVar;
        this.d = frameLayout;
    }

    public final void a() {
        l82 l82Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (l82Var = chatAttachAlertPhotoLayout.h0) == null || l82Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == z1b.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(z1b.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                cyb.v(null, 2131749244, new d51(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = d42Var.n1;
            File r0 = cm.r0(null, (eVar instanceof zw1) && ((zw1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((d42Var.n1 instanceof zw1) || d42Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new w72(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
