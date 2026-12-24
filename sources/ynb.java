// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ynb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qob b;

    public /* synthetic */ ynb(qob qobVar, byte b) {
        this.a = b;
        this.b = qobVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qob qobVar = this.b;
        switch (b) {
            case 0:
                qobVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar.l();
                eob eobVar = qobVar.s;
                if (eobVar != null) {
                    eobVar.invalidate();
                }
                eh6 eh6Var = qobVar.B0;
                if (eh6Var != null) {
                    eh6Var.F((1.0f - qobVar.W) * qobVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar.V = floatValue;
                fob fobVar = qobVar.w;
                if (fobVar != null && floatValue > 0.6f && pp5.c && fobVar.a) {
                    fobVar.a(false);
                }
                eh6 eh6Var2 = qobVar.B0;
                if (eh6Var2 != null) {
                    eh6Var2.F((1.0f - qobVar.W) * qobVar.V);
                }
                qobVar.l();
                eob eobVar2 = qobVar.s;
                if (eobVar2 != null) {
                    eobVar2.invalidate();
                    break;
                }
                break;
            case 2:
                qobVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar.e0 = Utilities.i(qobVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                gob gobVar = qobVar.o0;
                vg8 currentPeerView = gobVar == null ? null : gobVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                qobVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qobVar.w.invalidate();
                break;
        }
    }
}
