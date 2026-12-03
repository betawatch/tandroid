// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qic c;

    public /* synthetic */ yo3(qic qicVar, String str) {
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
                ol.d3(new s49(qicVar, b49.c(str, ol.M(240.0f), t64.c, 0.75f, null), (byte) 6));
                break;
        }
    }

    public /* synthetic */ yo3(String str, qic qicVar) {
        this.b = str;
        this.c = qicVar;
    }
}
