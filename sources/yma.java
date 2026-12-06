// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ yma(oqa oqaVar, boolean z, byte b) {
        this.a = b;
        this.b = oqaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    oqaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    oqaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
