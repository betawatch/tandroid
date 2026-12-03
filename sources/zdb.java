// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
