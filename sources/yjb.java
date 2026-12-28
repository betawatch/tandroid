// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkb b;

    public /* synthetic */ yjb(qkb qkbVar, byte b) {
        this.a = b;
        this.b = qkbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qkb qkbVar = this.b;
        switch (b) {
            case 0:
                qkbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.l();
                ekb ekbVar = qkbVar.s;
                if (ekbVar != null) {
                    ekbVar.invalidate();
                }
                sg6 sg6Var = qkbVar.E0;
                if (sg6Var != null) {
                    sg6Var.F((1.0f - qkbVar.Z) * qkbVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.Y = floatValue;
                fkb fkbVar = qkbVar.w;
                if (fkbVar != null && floatValue > 0.6f && fp5.c && fkbVar.a) {
                    fkbVar.a(false);
                }
                sg6 sg6Var2 = qkbVar.E0;
                if (sg6Var2 != null) {
                    sg6Var2.F((1.0f - qkbVar.Z) * qkbVar.Y);
                }
                qkbVar.l();
                ekb ekbVar2 = qkbVar.s;
                if (ekbVar2 != null) {
                    ekbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                qkbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.h0 = Utilities.i(qkbVar.d0 / nm.M(200.0f), 1.0f, 0.0f);
                gkb gkbVar = qkbVar.r0;
                bf8 currentPeerView = gkbVar == null ? null : gkbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                qkbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.w.invalidate();
                break;
        }
    }
}
