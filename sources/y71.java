// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class y71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ f6a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ z71 e;

    public /* synthetic */ y71(boolean[] zArr, f6a f6aVar, long[] jArr, z71 z71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = f6aVar;
        this.d = jArr;
        this.e = z71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                am.f3(new y71(this.b, this.c, this.d, this.e, (byte) 1));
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
                    am.g3(new ct0(z71Var, (byte) 16), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
