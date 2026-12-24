// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zba b;

    public /* synthetic */ yba(zba zbaVar, byte b) {
        this.a = b;
        this.b = zbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zba zbaVar = this.b;
        switch (b) {
            case 0:
                zbaVar.dismiss();
                break;
            default:
                zbaVar.b();
                break;
        }
    }
}
