// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yeb b;
    public final /* synthetic */ long c;

    public /* synthetic */ xeb(yeb yebVar, long j, byte b) {
        this.a = b;
        this.b = yebVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.q.c0(yebVar.b, yebVar.c, this.c, true, true, yebVar.n);
                break;
            default:
                yebVar.q.c0(yebVar.b, yebVar.c, this.c, true, true, yebVar.n);
                break;
        }
    }
}
