// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e51 b;

    public /* synthetic */ x41(e51 e51Var, byte b) {
        this.a = b;
        this.b = e51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e51 e51Var = this.b;
        switch (b) {
            case 0:
                e51Var.j0();
                break;
            case 1:
                e51Var.n0();
                break;
            default:
                x41 x41Var = e51Var.e;
                ol.r(x41Var);
                ol.e3(x41Var, 5000L);
                break;
        }
    }
}
