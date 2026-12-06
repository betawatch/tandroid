// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class whb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ whb(kjb kjbVar, boolean z, byte b) {
        this.a = b;
        this.b = kjbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.S = null;
                kjbVar.e = false;
                kjbVar.p(z);
                break;
            case 1:
                kjbVar.d(z);
                break;
            default:
                if (!z) {
                    kjbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
