// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl3 b;

    public /* synthetic */ zk6(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new zk6(wl3Var, (byte) 1));
                break;
            default:
                wl3Var.a("CANCELLED");
                break;
        }
    }
}
