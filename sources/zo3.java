// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qic c;

    public /* synthetic */ zo3(qic qicVar, String str) {
        this.c = qicVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                qicVar.a(str);
                break;
            default:
                pl.e3(new s49(qicVar, b49.c(str, pl.M(240.0f), u64.c, 0.75f, null), (byte) 6));
                break;
        }
    }

    public /* synthetic */ zo3(String str, qic qicVar) {
        this.b = str;
        this.c = qicVar;
    }
}
