// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ pu c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ z71 e;

    public /* synthetic */ y71(boolean[] zArr, pu puVar, long[] jArr, z71 z71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = puVar;
        this.d = jArr;
        this.e = z71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new y71(this.b, this.c, this.d, this.e, (byte) 1));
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
                    bm.g3(new ct0(z71Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
