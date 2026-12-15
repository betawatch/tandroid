// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c68 b;

    public /* synthetic */ z58(c68 c68Var, byte b) {
        this.a = b;
        this.b = c68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.c = null;
                jv8 jv8Var = c68Var.a;
                if (jv8Var != null) {
                    jv8Var.o2();
                    break;
                }
                break;
            default:
                c68Var.b();
                break;
        }
    }
}
