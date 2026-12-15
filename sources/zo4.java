// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zo4 {
    public final jq4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public zo4(jq4 jq4Var) {
        this.a = jq4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            jq4 jq4Var = this.a;
            if (z || this.c || this.d || !this.e) {
                hq4 hq4Var = jq4Var.b;
                if (hq4Var.e()) {
                    hq4Var.G = true;
                    hq4Var.x.start();
                    hq4Var.D.setEmpty();
                    return;
                }
                return;
            }
            View view = jq4Var.a;
            wp4 wp4Var = jq4Var.l;
            view.removeOnLayoutChangeListener(wp4Var);
            jq4Var.a.addOnLayoutChangeListener(wp4Var);
            jq4Var.c();
            this.g = System.currentTimeMillis();
        }
    }
}
