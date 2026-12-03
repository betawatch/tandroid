// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtb b;

    public /* synthetic */ xn4(wtb wtbVar, byte b) {
        this.a = b;
        this.b = wtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wtb wtbVar = this.b;
        switch (b) {
            case 0:
                es7.e().k(es7.w4, wtbVar, Boolean.TRUE, null, -1);
                break;
            default:
                wtbVar.r();
                break;
        }
    }
}
