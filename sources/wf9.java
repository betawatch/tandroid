// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wf9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ xf9 e;

    public wf9(xf9 xf9Var, View view, int i, float f, float f2) {
        this.e = xf9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u06 u06Var = this.e.b;
        eg9 eg9Var = (eg9) u06Var.b;
        if (this == eg9Var.R1) {
            eg9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            eg9Var.r1(view, 0.0f, 0.0f, false);
            if (((eg9) u06Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                eg9 eg9Var2 = (eg9) u06Var.b;
                sf9 sf9Var = eg9Var2.U0;
                if (sf9Var != null) {
                    sf9Var.c(i, view);
                    return;
                }
                tf9 tf9Var = eg9Var2.V0;
                if (tf9Var != null) {
                    tf9Var.g(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
