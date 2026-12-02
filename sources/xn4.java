// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
