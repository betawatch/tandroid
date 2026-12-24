// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ zo1(yx1 yx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.ba(j2, j);
                break;
            default:
                yx1Var.z9(j2, j);
                break;
        }
    }
}
