// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp0 b;
    public final /* synthetic */ o79 c;

    public /* synthetic */ y79(gp0 gp0Var, o79 o79Var, byte b) {
        this.a = b;
        this.b = gp0Var;
        this.c = o79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o79 o79Var = this.c;
        gp0 gp0Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new y79(gp0Var, o79Var, (byte) 1));
                break;
            default:
                gp0Var.removeView(o79Var);
                break;
        }
    }
}
