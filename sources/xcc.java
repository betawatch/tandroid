// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ xcc(db7 db7Var, long j, String str, byte b) {
        this.a = b;
        this.b = db7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        db7 db7Var = this.b;
        switch (b) {
            case 0:
                uv7 f = uv7.f(db7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(uv7.C1, db7Var, valueOf, str, bool, bool);
                break;
            default:
                edc.h(db7Var, j, str);
                break;
        }
    }
}
