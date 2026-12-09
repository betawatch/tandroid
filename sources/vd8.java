// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kib b;

    public /* synthetic */ vd8(kib kibVar, byte b) {
        this.a = b;
        this.b = kibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                kibVar.dismiss();
                break;
            case 1:
                kibVar.dismiss();
                break;
            default:
                kibVar.onBackPressed();
                break;
        }
    }
}
