// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vt4 {
    public final fv4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public vt4(fv4 fv4Var) {
        this.a = fv4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            fv4 fv4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                dv4 dv4Var = fv4Var.b;
                if (dv4Var.e()) {
                    dv4Var.G = true;
                    dv4Var.x.start();
                    dv4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = fv4Var.a;
            su4 su4Var = fv4Var.l;
            view.removeOnLayoutChangeListener(su4Var);
            fv4Var.a.addOnLayoutChangeListener(su4Var);
            fv4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
