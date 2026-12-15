// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vlb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nmb b;

    public /* synthetic */ vlb(nmb nmbVar, byte b) {
        this.a = b;
        this.b = nmbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nmb nmbVar = this.b;
        switch (b) {
            case 0:
                nmbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar.l();
                bmb bmbVar = nmbVar.s;
                if (bmbVar != null) {
                    bmbVar.invalidate();
                }
                pg6 pg6Var = nmbVar.B0;
                if (pg6Var != null) {
                    pg6Var.F((1.0f - nmbVar.W) * nmbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar.V = floatValue;
                cmb cmbVar = nmbVar.w;
                if (cmbVar != null && floatValue > 0.6f && bp5.c && cmbVar.a) {
                    cmbVar.a(false);
                }
                pg6 pg6Var2 = nmbVar.B0;
                if (pg6Var2 != null) {
                    pg6Var2.F((1.0f - nmbVar.W) * nmbVar.V);
                }
                nmbVar.l();
                bmb bmbVar2 = nmbVar.s;
                if (bmbVar2 != null) {
                    bmbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                nmbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar.e0 = Utilities.i(nmbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                dmb dmbVar = nmbVar.o0;
                ef8 currentPeerView = dmbVar == null ? null : dmbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                nmbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmbVar.w.invalidate();
                break;
        }
    }
}
