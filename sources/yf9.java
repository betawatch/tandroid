// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yf9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ zf9 e;

    public yf9(zf9 zf9Var, View view, int i, float f, float f2) {
        this.e = zf9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w06 w06Var = this.e.b;
        gg9 gg9Var = (gg9) w06Var.b;
        if (this == gg9Var.R1) {
            gg9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            gg9Var.r1(view, 0.0f, 0.0f, false);
            if (((gg9) w06Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                gg9 gg9Var2 = (gg9) w06Var.b;
                uf9 uf9Var = gg9Var2.U0;
                if (uf9Var != null) {
                    uf9Var.c(i, view);
                    return;
                }
                vf9 vf9Var = gg9Var2.V0;
                if (vf9Var != null) {
                    vf9Var.g(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
