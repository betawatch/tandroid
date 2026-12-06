// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yua b;

    public /* synthetic */ wua(yua yuaVar, byte b) {
        this.a = b;
        this.b = yuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yua yuaVar = this.b;
        switch (b) {
            case 0:
                yuaVar.W0 = false;
                if (!yuaVar.Z0 && yuaVar.X0) {
                    yuaVar.y(true);
                    break;
                }
                break;
            case 1:
                yuaVar.W0 = false;
                break;
            case 2:
                yuaVar.Z0 = false;
                if (!yuaVar.W0 && yuaVar.X0) {
                    yuaVar.y(true);
                    break;
                }
                break;
            default:
                yuaVar.Z0 = false;
                break;
        }
    }
}
