// default package

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nvb b;

    public /* synthetic */ vub(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nvb nvbVar = this.b;
        switch (b) {
            case 0:
                nvbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.l();
                bvb bvbVar = nvbVar.s;
                if (bvbVar != null) {
                    bvbVar.invalidate();
                }
                cn6 cn6Var = nvbVar.E0;
                if (cn6Var != null) {
                    cn6Var.F((1.0f - nvbVar.Z) * nvbVar.Y);
                    break;
                }
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.Y = floatValue;
                cvb cvbVar = nvbVar.w;
                if (cvbVar != null && floatValue > 0.6f && zu5.c && cvbVar.a) {
                    cvbVar.a(false);
                }
                cn6 cn6Var2 = nvbVar.E0;
                if (cn6Var2 != null) {
                    cn6Var2.F((1.0f - nvbVar.Z) * nvbVar.Y);
                }
                nvbVar.l();
                bvb bvbVar2 = nvbVar.s;
                if (bvbVar2 != null) {
                    bvbVar2.invalidate();
                    break;
                }
                break;
            case 2:
                nvbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.h0 = Utilities.i(nvbVar.d0 / cn.M(200.0f), 1.0f, 0.0f);
                dvb dvbVar = nvbVar.r0;
                jm8 currentPeerView = dvbVar == null ? null : dvbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                nvbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.w.invalidate();
                break;
        }
    }
}
