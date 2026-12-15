// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wb7 implements uf9 {
    public final /* synthetic */ zb7 a;

    public wb7(zb7 zb7Var) {
        this.a = zb7Var;
    }

    @Override // uf9
    public final void c(int i, View view) {
        zb7 zb7Var = this.a;
        if (zb7Var.a != 1 || zb7Var.r.f.size() <= 1) {
            return;
        }
        int f1 = ((db7) zb7Var.r.f.get(i)).f1();
        boolean z = zb7Var.r.g.get(f1, false);
        boolean z2 = !z;
        if (zb7Var.r.g.size() == 1 && z) {
            return;
        }
        fb7 fb7Var = zb7Var.r;
        if (z) {
            fb7Var.g.delete(f1);
        } else {
            fb7Var.g.put(f1, z2);
        }
        if (view instanceof yd2) {
            ((yd2) view).q3(z2, z2, true);
        }
        zb7Var.l(true);
    }
}
