// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zec b;
    public final /* synthetic */ String c;

    public /* synthetic */ w5c(zec zecVar, String str, byte b) {
        this.a = b;
        this.b = zecVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                zecVar.a(str, Boolean.FALSE);
                break;
            case 1:
                zecVar.a(null, str);
                break;
            case 2:
                zecVar.a(null, str);
                break;
            default:
                zecVar.a(null, str);
                break;
        }
    }
}
