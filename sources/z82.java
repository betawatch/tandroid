// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z82 implements CameraView.CameraViewDelegate {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public z82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        ImageView imageView = chatAttachAlertPhotoLayout.G0;
        ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
        g92 g92Var = chatAttachAlertPhotoLayout.h0;
        if (g92Var == null || g92Var.getCameraSession() == null) {
            return;
        }
        String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
        String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
        if (currentFlashMode == null || nextFlashMode == null) {
            return;
        }
        if (currentFlashMode.equals(nextFlashMode)) {
            for (int i = 0; i < 2; i++) {
                imageViewArr[i].setVisibility(4);
                imageViewArr[i].setAlpha(0.0f);
                imageViewArr[i].setTranslationY(0.0f);
            }
        } else {
            ChatAttachAlertPhotoLayout.N0(imageViewArr[0], chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode());
            int i2 = 0;
            while (i2 < 2) {
                imageViewArr[i2].setVisibility(i2 == 0 ? 0 : 4);
                imageViewArr[i2].setAlpha((i2 == 0 && chatAttachAlertPhotoLayout.q0) ? 1.0f : 0.0f);
                imageViewArr[i2].setTranslationY(0.0f);
                i2++;
            }
        }
        imageView.setImageResource(chatAttachAlertPhotoLayout.h0.isFrontface() ? R.drawable.camera_revert1 : R.drawable.camera_revert2);
        imageView.setVisibility(chatAttachAlertPhotoLayout.h0.hasFrontFaceCamera() ? 0 : 4);
        if (chatAttachAlertPhotoLayout.q0) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        chatAttachAlertPhotoLayout.g0 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.h0, (Property<g92, Float>) View.ALPHA, 0.0f, 1.0f));
        chatAttachAlertPhotoLayout.g0.setDuration(180L);
        chatAttachAlertPhotoLayout.g0.addListener(new p01(this, (byte) 21));
        chatAttachAlertPhotoLayout.g0.start();
    }
}
