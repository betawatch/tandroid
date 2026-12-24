// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ w82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                i92 i92Var = chatAttachAlertPhotoLayout.h0;
                imageView.setImageResource((i92Var == null || !i92Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                i92 i92Var2 = chatAttachAlertPhotoLayout.h0;
                if (i92Var2 != null) {
                    i92Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.k0();
                }
                i92 i92Var3 = chatAttachAlertPhotoLayout.h0;
                if (i92Var3 != null) {
                    i92Var3.setSystemUiVisibility(1028);
                }
                x82 x82Var = chatAttachAlertPhotoLayout.T;
                if (x82Var != null) {
                    x82Var.invalidate();
                    break;
                }
                break;
            default:
                urd urdVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                x82 x82Var2 = chatAttachAlertPhotoLayout.T;
                if (x82Var2 != null) {
                    x82Var2.invalidate();
                }
                i92 i92Var4 = chatAttachAlertPhotoLayout.h0;
                if (i92Var4 != null) {
                    i92Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                me meVar = chatAttachAlertPhotoLayout.y0;
                if (meVar != null) {
                    meVar.setVisibility(8);
                }
                if (urdVar != null) {
                    urdVar.setVisibility(8);
                    urdVar.setTag(null);
                }
                x82 x82Var3 = chatAttachAlertPhotoLayout.N;
                if (x82Var3 != null) {
                    x82Var3.setVisibility(8);
                }
                i92 i92Var5 = chatAttachAlertPhotoLayout.h0;
                if (i92Var5 != null) {
                    i92Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
