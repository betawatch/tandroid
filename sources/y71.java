// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ k9a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ z71 e;

    public /* synthetic */ y71(boolean[] zArr, k9a k9aVar, long[] jArr, z71 z71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = k9aVar;
        this.d = jArr;
        this.e = z71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.g3(new y71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                z71 z71Var = this.e;
                if (j <= 0) {
                    z71Var.dismiss();
                    break;
                } else {
                    bm.h3(new ys0(z71Var, (byte) 16), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
