// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx4 b;

    public /* synthetic */ yw4(bx4 bx4Var, byte b) {
        this.a = b;
        this.b = bx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx4 bx4Var = this.b;
        switch (b) {
            case 0:
                bx4Var.dismiss();
                break;
            default:
                bx4Var.z0();
                break;
        }
    }
}
