// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ cqc c;

    public /* synthetic */ zp3(cqc cqcVar, String str) {
        this.c = cqcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                cqcVar.a(str);
                break;
            default:
                bm.g3(new d09(cqcVar, t99.c(str, bm.M(240.0f), o74.c, 0.75f, null), (byte) 25));
                break;
        }
    }

    public /* synthetic */ zp3(String str, cqc cqcVar) {
        this.b = str;
        this.c = cqcVar;
    }
}
