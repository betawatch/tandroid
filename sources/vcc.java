// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ vcc(bb7 bb7Var, long j, String str, byte b) {
        this.a = b;
        this.b = bb7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        bb7 bb7Var = this.b;
        switch (b) {
            case 0:
                sv7 f = sv7.f(bb7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(sv7.C1, bb7Var, valueOf, str, bool, bool);
                break;
            default:
                cdc.h(bb7Var, j, str);
                break;
        }
    }
}
