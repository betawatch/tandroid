// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
