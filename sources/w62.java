// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ w62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                h72 h72Var = chatAttachAlertPhotoLayout.e0;
                imageView.setImageResource((h72Var == null || !h72Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.y0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.p0 = false;
                h72 h72Var2 = chatAttachAlertPhotoLayout.e0;
                if (h72Var2 != null) {
                    h72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.e0();
                }
                h72 h72Var3 = chatAttachAlertPhotoLayout.e0;
                if (h72Var3 != null) {
                    h72Var3.setSystemUiVisibility(1028);
                }
                x62 x62Var = chatAttachAlertPhotoLayout.Q;
                if (x62Var != null) {
                    x62Var.invalidate();
                    break;
                }
                break;
            default:
                dcd dcdVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                x62 x62Var2 = chatAttachAlertPhotoLayout.Q;
                if (x62Var2 != null) {
                    x62Var2.invalidate();
                }
                h72 h72Var4 = chatAttachAlertPhotoLayout.e0;
                if (h72Var4 != null) {
                    h72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                ld ldVar = chatAttachAlertPhotoLayout.v0;
                if (ldVar != null) {
                    ldVar.setVisibility(8);
                }
                if (dcdVar != null) {
                    dcdVar.setVisibility(8);
                    dcdVar.setTag(null);
                }
                x62 x62Var3 = chatAttachAlertPhotoLayout.K;
                if (x62Var3 != null) {
                    x62Var3.setVisibility(8);
                }
                h72 h72Var5 = chatAttachAlertPhotoLayout.e0;
                if (h72Var5 != null) {
                    h72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
