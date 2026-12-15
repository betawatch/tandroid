// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yo4 {
    public final iq4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public yo4(iq4 iq4Var) {
        this.a = iq4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            iq4 iq4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                gq4 gq4Var = iq4Var.b;
                if (gq4Var.e()) {
                    gq4Var.G = true;
                    gq4Var.x.start();
                    gq4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = iq4Var.a;
            vp4 vp4Var = iq4Var.l;
            view.removeOnLayoutChangeListener(vp4Var);
            iq4Var.a.addOnLayoutChangeListener(vp4Var);
            iq4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
