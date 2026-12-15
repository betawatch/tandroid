// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ xmc c;

    public /* synthetic */ wp3(xmc xmcVar, String str) {
        this.c = xmcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xmc xmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                xmcVar.a(str);
                break;
            default:
                bm.f3(new wz8((Object) xmcVar, (Object) v79.c(str, bm.M(240.0f), q74.c, 0.75f, null), (byte) 20));
                break;
        }
    }

    public /* synthetic */ wp3(String str, xmc xmcVar) {
        this.b = str;
        this.c = xmcVar;
    }
}
