// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ zac(pa7 pa7Var, long j, String str, byte b) {
        this.a = b;
        this.b = pa7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        pa7 pa7Var = this.b;
        switch (b) {
            case 0:
                dv7 f = dv7.f(pa7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(dv7.C1, pa7Var, valueOf, str, bool, bool);
                break;
            default:
                gbc.h(pa7Var, j, str);
                break;
        }
    }
}
