// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao0 b;

    public /* synthetic */ wn0(ao0 ao0Var, byte b) {
        this.a = b;
        this.b = ao0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ao0 ao0Var = this.b;
        switch (b) {
            case 0:
                ao0Var.dismiss();
                break;
            default:
                ao0Var.onBackPressed();
                break;
        }
    }
}
