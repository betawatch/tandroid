// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vgb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    public /* synthetic */ vgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.l();
                bhb bhbVar = nhbVar.s;
                if (bhbVar != null) {
                    bhbVar.invalidate();
                }
                dd6 dd6Var = nhbVar.B0;
                if (dd6Var != null) {
                    dd6Var.F((1.0f - nhbVar.W) * nhbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.V = floatValue;
                chb chbVar = nhbVar.w;
                if (chbVar != null && floatValue > 0.6f && tl5.c && chbVar.a) {
                    chbVar.a(false);
                }
                dd6 dd6Var2 = nhbVar.B0;
                if (dd6Var2 != null) {
                    dd6Var2.F((1.0f - nhbVar.W) * nhbVar.V);
                }
                nhbVar.l();
                bhb bhbVar2 = nhbVar.s;
                if (bhbVar2 != null) {
                    bhbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                nhbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.e0 = Utilities.i(nhbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                dhb dhbVar = nhbVar.o0;
                xa8 currentPeerView = dhbVar == null ? null : dhbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                nhbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.w.invalidate();
                break;
        }
    }
}
