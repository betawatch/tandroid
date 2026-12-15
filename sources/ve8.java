// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ve8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dkb b;

    public /* synthetic */ ve8(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                dkbVar.dismiss();
                break;
            case 1:
                dkbVar.dismiss();
                break;
            default:
                dkbVar.onBackPressed();
                break;
        }
    }
}
