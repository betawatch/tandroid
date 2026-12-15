// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;
    public final /* synthetic */ ot7 c;

    public /* synthetic */ xs7(nt7 nt7Var, ot7 ot7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = ot7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot7 ot7Var = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.z0(ot7Var.g);
                break;
            case 1:
                nt7Var.z0(ot7Var.h);
                break;
            case 2:
                nt7Var.z0(ot7Var.d);
                break;
            default:
                nt7Var.getClass();
                if (!ot7Var.j) {
                    ot7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        it7 it7Var = nt7Var.b[i].g;
                        if (it7Var != null) {
                            it7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
