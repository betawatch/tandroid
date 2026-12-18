// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ygc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ khc b;
    public final /* synthetic */ long c;

    public /* synthetic */ ygc(khc khcVar, long j, byte b) {
        this.a = b;
        this.b = khcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        khc khcVar = this.b;
        switch (b) {
            case 0:
                khcVar.c.put(j, 0);
                khcVar.getNotificationCenter().k(v18.v5, Long.valueOf(j), Boolean.FALSE);
                break;
            default:
                khcVar.n(0, j, false);
                break;
        }
    }
}
