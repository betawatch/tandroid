// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xl4 {
    public final in4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public xl4(in4 in4Var) {
        this.a = in4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            in4 in4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                gn4 gn4Var = in4Var.b;
                if (gn4Var.e()) {
                    gn4Var.G = true;
                    gn4Var.x.start();
                    gn4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = in4Var.a;
            xk0 xk0Var = in4Var.l;
            view.removeOnLayoutChangeListener(xk0Var);
            in4Var.a.addOnLayoutChangeListener(xk0Var);
            in4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
