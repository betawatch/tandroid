// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j65 b;

    public /* synthetic */ z55(j65 j65Var, byte b) {
        this.a = b;
        this.b = j65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j65 j65Var = this.b;
        switch (b) {
            case 0:
                j65Var.p1 = false;
                break;
            default:
                Object obj = j65.Q1;
                if (!j65Var.L && j65Var.L1 > 0) {
                    ValueAnimator valueAnimator = j65Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    j65Var.P1 = ofFloat;
                    ofFloat.addUpdateListener(new fa4((Object) j65Var, j65Var.L1, (Object) new int[1], (byte) 1));
                    j65Var.P1.setDuration(250L);
                    j65Var.P1.setInterpolator(kb.w);
                    j65Var.P1.start();
                    break;
                }
                break;
        }
    }
}
