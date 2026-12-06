// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce b;

    public /* synthetic */ zd(ce ceVar, byte b) {
        this.a = b;
        this.b = ceVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ce ceVar = this.b;
        switch (b) {
            case 0:
                DialogInterface.OnShowListener onShowListener = ceVar.y1;
                if (onShowListener != null) {
                    onShowListener.onShow(ceVar);
                    break;
                }
                break;
            default:
                ceVar.w().removeView(ceVar.v1);
                DialogInterface.OnDismissListener onDismissListener = ceVar.z1;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ceVar);
                    break;
                }
                break;
        }
    }
}
