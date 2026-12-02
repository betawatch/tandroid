// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca6 b;

    public /* synthetic */ y96(ca6 ca6Var, byte b) {
        this.a = b;
        this.b = ca6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                ca6Var.b();
                break;
            default:
                ca6Var.c();
                break;
        }
    }
}
