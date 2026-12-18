// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;
    public final /* synthetic */ qz7 c;

    public /* synthetic */ zy7(pz7 pz7Var, qz7 qz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
        this.c = qz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz7 qz7Var = this.c;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.G0(qz7Var.g);
                break;
            case 1:
                pz7Var.G0(qz7Var.h);
                break;
            case 2:
                pz7Var.G0(qz7Var.d);
                break;
            default:
                pz7Var.getClass();
                if (!qz7Var.j) {
                    qz7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        kz7 kz7Var = pz7Var.b[i].g;
                        if (kz7Var != null) {
                            kz7Var.k3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
