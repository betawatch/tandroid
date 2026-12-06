// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yi4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f9d f9dVar;
        k9d k9dVar;
        switch (this.a) {
            case 0:
                zi4 zi4Var = (zi4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    cj4 cj4Var = zi4Var.K;
                    cj4Var.a = true;
                    cj4Var.b = true;
                }
                if (z2) {
                    zi4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(zi4Var.b0 - currentTimeMillis) > 30) {
                    zi4Var.b0 = currentTimeMillis;
                    zi4Var.e0.run();
                    break;
                }
                break;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (f9dVar = zVar.R) != null && (k9dVar = f9dVar.g) != null && k9dVar.w && !k9dVar.x) {
                    k9dVar.l(z4, z5, z6);
                    break;
                }
                break;
        }
    }
}
