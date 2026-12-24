// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class xw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ xw6(uz6 uz6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = j;
        this.d = j2;
        this.e = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.e;
        long j = this.d;
        long j2 = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            case 1:
                uz6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            default:
                uz6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
        }
    }
}
