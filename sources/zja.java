// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bka b;

    public /* synthetic */ zja(bka bkaVar, byte b) {
        this.a = b;
        this.b = bkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        bka bkaVar = this.b;
        switch (b) {
            case 0:
                bkaVar.post(new zja(bkaVar, b2));
                break;
            default:
                bkaVar.c0.N0 = true;
                bkaVar.I.clear();
                bkaVar.J.clear();
                bkaVar.K.clear();
                bkaVar.invalidate();
                break;
        }
    }
}
