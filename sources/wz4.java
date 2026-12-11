// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g05 b;

    public /* synthetic */ wz4(g05 g05Var, byte b) {
        this.a = b;
        this.b = g05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                g05Var.m1 = false;
                break;
            default:
                Object obj = g05.N1;
                if (!g05Var.I && g05Var.I1 > 0) {
                    ValueAnimator valueAnimator = g05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new o54((Object) g05Var, g05Var.I1, (Object) new int[1], (byte) 1));
                    g05Var.M1.setDuration(250L);
                    g05Var.M1.setInterpolator(jb.w);
                    g05Var.M1.start();
                    break;
                }
                break;
        }
    }
}
