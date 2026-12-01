// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wgb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ wgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.l();
                chb chbVar = ohbVar.s;
                if (chbVar != null) {
                    chbVar.invalidate();
                }
                cd6 cd6Var = ohbVar.B0;
                if (cd6Var != null) {
                    cd6Var.F((1.0f - ohbVar.W) * ohbVar.V);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.V = floatValue;
                dhb dhbVar = ohbVar.w;
                if (dhbVar != null && floatValue > 0.6f && sl5.c && dhbVar.a) {
                    dhbVar.a(false);
                }
                cd6 cd6Var2 = ohbVar.B0;
                if (cd6Var2 != null) {
                    cd6Var2.F((1.0f - ohbVar.W) * ohbVar.V);
                }
                ohbVar.l();
                chb chbVar2 = ohbVar.s;
                if (chbVar2 != null) {
                    chbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                ohbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.e0 = Utilities.i(ohbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                ehb ehbVar = ohbVar.o0;
                ya8 currentPeerView = ehbVar == null ? null : ehbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                ohbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.w.invalidate();
                break;
        }
    }
}
