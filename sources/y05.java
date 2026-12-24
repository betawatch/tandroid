// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i15 b;

    public /* synthetic */ y05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                i15Var.m1 = false;
                break;
            default:
                Object obj = i15.N1;
                if (!i15Var.I && i15Var.I1 > 0) {
                    ValueAnimator valueAnimator = i15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    i15Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new d64((Object) i15Var, i15Var.I1, (Object) new int[1], (byte) 1));
                    i15Var.M1.setDuration(250L);
                    i15Var.M1.setInterpolator(kb.w);
                    i15Var.M1.start();
                    break;
                }
                break;
        }
    }
}
