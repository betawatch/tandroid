// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ pic c;

    public /* synthetic */ yo3(pic picVar, String str) {
        this.c = picVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pic picVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                picVar.a(str);
                break;
            default:
                ol.d3(new r49(picVar, a49.c(str, ol.M(240.0f), t64.c, 0.75f, null), (byte) 6));
                break;
        }
    }

    public /* synthetic */ yo3(String str, pic picVar) {
        this.b = str;
        this.c = picVar;
    }
}
