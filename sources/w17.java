// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class w17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n27 b;

    public /* synthetic */ w17(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                n27Var.m0(new w17(n27Var, (byte) 1));
                break;
            default:
                n27Var.p0();
                break;
        }
    }
}
