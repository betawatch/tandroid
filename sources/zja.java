// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
