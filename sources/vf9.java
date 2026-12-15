// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vf9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ wf9 e;

    public vf9(wf9 wf9Var, View view, int i, float f, float f2) {
        this.e = wf9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t06 t06Var = this.e.b;
        dg9 dg9Var = (dg9) t06Var.b;
        if (this == dg9Var.R1) {
            dg9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            dg9Var.r1(view, 0.0f, 0.0f, false);
            if (((dg9) t06Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                dg9 dg9Var2 = (dg9) t06Var.b;
                rf9 rf9Var = dg9Var2.U0;
                if (rf9Var != null) {
                    rf9Var.c(i, view);
                    return;
                }
                sf9 sf9Var = dg9Var2.V0;
                if (sf9Var != null) {
                    sf9Var.g(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
