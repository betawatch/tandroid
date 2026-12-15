// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bgb b;

    public /* synthetic */ zfb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bgb bgbVar = this.b;
        switch (b) {
            case 0:
                bgbVar.e();
                break;
            default:
                bgbVar.b();
                break;
        }
    }
}
