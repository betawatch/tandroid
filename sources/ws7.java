// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;
    public final /* synthetic */ nt7 c;

    public /* synthetic */ ws7(mt7 mt7Var, nt7 nt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
        this.c = nt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt7 nt7Var = this.c;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.z0(nt7Var.g);
                break;
            case 1:
                mt7Var.z0(nt7Var.h);
                break;
            case 2:
                mt7Var.z0(nt7Var.d);
                break;
            default:
                mt7Var.getClass();
                if (!nt7Var.j) {
                    nt7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        ht7 ht7Var = mt7Var.b[i].g;
                        if (ht7Var != null) {
                            ht7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
