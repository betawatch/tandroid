// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ wv6(sy6 sy6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = sy6Var;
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
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            case 1:
                sy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
            default:
                sy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                break;
        }
    }
}
