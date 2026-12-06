// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class vzb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e0c b;

    public /* synthetic */ vzb(e0c e0cVar, byte b) {
        this.a = b;
        this.b = e0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e0c e0cVar = this.b;
        switch (b) {
            case 0:
                c0c c0cVar = e0cVar.N;
                if (c0cVar != null) {
                    long j = c0cVar.a;
                    if (j > 0) {
                        e0cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                yzb yzbVar = e0cVar.a;
                if (yzbVar != null) {
                    yzbVar.R1();
                    break;
                }
                break;
            default:
                yzb yzbVar2 = e0cVar.a;
                if (yzbVar2 != null) {
                    yzbVar2.U();
                    break;
                }
                break;
        }
    }
}
