// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh6 b;
    public final /* synthetic */ go5 c;

    public /* synthetic */ vg6(lh6 lh6Var, go5 go5Var, byte b) {
        this.a = b;
        this.b = lh6Var;
        this.c = go5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lh6 lh6Var = this.b;
                go5 go5Var = this.c;
                if (lh6Var.H != null && lh6Var.getParentActivity() != null) {
                    try {
                        ((vn2) go5Var).y();
                        ((lcf) a.j()).initializeMaps(a.b);
                        ((vn2) lh6Var.H).p(new yw(lh6Var, (byte) 9));
                        lh6Var.x0 = true;
                        if (lh6Var.y0) {
                            ((vn2) lh6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                lh6 lh6Var2 = this.b;
                go5 go5Var2 = this.c;
                try {
                    ((vn2) go5Var2).y();
                } catch (Exception unused) {
                }
                ul.e3(new vg6(lh6Var2, go5Var2, (byte) 0));
                break;
        }
    }
}
