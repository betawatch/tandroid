// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ feb b;

    public /* synthetic */ zdb(feb febVar, byte b) {
        this.a = b;
        this.b = febVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        feb febVar = this.b;
        switch (b) {
            case 0:
                febVar.b();
                break;
            case 1:
                ol.d3(new zdb(febVar, (byte) 0));
                break;
            case 2:
                febVar.dismiss();
                break;
            default:
                bn9 bn9Var = febVar.I;
                if (bn9Var != null) {
                    bn9Var.a(null);
                    febVar.I = null;
                }
                febVar.dismiss();
                break;
        }
    }
}
