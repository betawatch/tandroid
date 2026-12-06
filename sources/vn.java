// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vn(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                qy0 qy0Var = (qy0) this.c;
                AnimatorSet animatorSet = qy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        long cameraFlipElapsedMs;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((zn) obj).u(i);
                break;
            case 1:
                ay0 ay0Var = (ay0) obj;
                Paint paint = ay0Var.R;
                paint.setColor(i);
                ay0Var.F();
                ay0Var.f.invalidate();
                uw uwVar = ay0Var.Z0;
                if (uwVar != null) {
                    uwVar.b(ul.B(paint.getColor()) <= 0.721f, false);
                    ay0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ay0Var.K();
                break;
            case 2:
                qy0 qy0Var = (qy0) obj;
                AnimatorSet animatorSet = qy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    DialogInterface.OnClickListener onClickListener = qy0Var.K;
                    if (onClickListener != null) {
                        onClickListener.onClick(qy0Var, i);
                    }
                    ul.e3(new ys0(this, (byte) 6));
                }
                yt7.e().k(yt7.m1, 512);
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                kua kuaVar = chatActivityEnterView.b2;
                chatActivityEnterView.p4 = false;
                chatActivityEnterView.q4 = null;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    if (chatActivityEnterView.H7 == null) {
                        tz1Var.getLayoutParams().height = i;
                    }
                    chatActivityEnterView.V0.setLayerType(0, null);
                }
                if (kuaVar != null) {
                    kuaVar.requestLayout();
                    kuaVar.setForeground(null);
                    kuaVar.setWillNotDraw(false);
                }
                if (chatActivityEnterView.o3 && chatActivityEnterView.T0()) {
                    chatActivityEnterView.h2(0, chatActivityEnterView.U2, true, true);
                }
                tw1 tw1Var = chatActivityEnterView.s0;
                if (tw1Var != null) {
                    tw1Var.run();
                    chatActivityEnterView.s0 = null;
                }
                chatActivityEnterView.z4.e();
                break;
            case 4:
                r rVar = (r) obj;
                if (i == rVar.v0) {
                    rVar.y.setRotationY(0.0f);
                    rVar.t0 = true;
                    rVar.e0 = null;
                    StringBuilder sb = new StringBuilder("RoundVideo camera flip visual animation completed: elapsedMs=");
                    cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                    sb.append(cameraFlipElapsedMs);
                    if4.b(sb.toString());
                    rVar.q();
                    break;
                }
                break;
            case 5:
                ((LaunchActivity) obj).D0(i);
                break;
            case 6:
                cv8 cv8Var = (cv8) obj;
                cv8Var.y = -1;
                cv8Var.w = i;
                cv8Var.s = 0.0f;
                cv8Var.V = null;
                cv8Var.e();
                break;
            case 7:
                b09 b09Var = (b09) obj;
                b09Var.I = null;
                b09Var.Q.e1.delete(i);
                break;
            case 8:
                gd9 gd9Var = (gd9) ((e52) obj).d;
                gd9Var.b.remove(i);
                gd9Var.d = true;
                gd9Var.a.invalidate();
                break;
            case 9:
                lq9 lq9Var = (lq9) obj;
                lq9Var.a0 = i;
                lq9Var.b0 = 0.0f;
                lq9Var.requestLayout();
                lq9Var.invalidate();
                break;
            case 10:
                tr9 tr9Var = (tr9) obj;
                tr9Var.d0 = i;
                tr9Var.e0 = 0.0f;
                View view = tr9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                qoa qoaVar = (qoa) obj;
                qoaVar.e.U1.remove(i);
                qoaVar.a.invalidate();
                break;
        }
    }
}
