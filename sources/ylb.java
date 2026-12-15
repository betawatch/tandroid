// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ylb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmb b;

    public /* synthetic */ ylb(qmb qmbVar, byte b) {
        this.a = b;
        this.b = qmbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qmb qmbVar = this.b;
        switch (b) {
            case 0:
                qmbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.l();
                emb embVar = qmbVar.s;
                if (embVar != null) {
                    embVar.invalidate();
                }
                qg6 qg6Var = qmbVar.B0;
                if (qg6Var != null) {
                    qg6Var.F((1.0f - qmbVar.W) * qmbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.V = floatValue;
                fmb fmbVar = qmbVar.w;
                if (fmbVar != null && floatValue > 0.6f && cp5.c && fmbVar.a) {
                    fmbVar.a(false);
                }
                qg6 qg6Var2 = qmbVar.B0;
                if (qg6Var2 != null) {
                    qg6Var2.F((1.0f - qmbVar.W) * qmbVar.V);
                }
                qmbVar.l();
                emb embVar2 = qmbVar.s;
                if (embVar2 != null) {
                    embVar2.invalidate();
                    break;
                }
                break;
            case 2:
                qmbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.e0 = Utilities.i(qmbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                gmb gmbVar = qmbVar.o0;
                ff8 currentPeerView = gmbVar == null ? null : gmbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                qmbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.w.invalidate();
                break;
        }
    }
}
