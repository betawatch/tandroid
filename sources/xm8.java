// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtb b;

    public /* synthetic */ xm8(wtb wtbVar, byte b) {
        this.a = b;
        this.b = wtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wtb wtbVar = this.b;
        switch (b) {
            case 0:
                wtbVar.dismiss();
                break;
            case 1:
                wtbVar.dismiss();
                break;
            default:
                wtbVar.onBackPressed();
                break;
        }
    }
}
