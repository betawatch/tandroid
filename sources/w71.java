// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o2a c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ x71 e;

    public /* synthetic */ w71(boolean[] zArr, o2a o2aVar, long[] jArr, x71 x71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = o2aVar;
        this.d = jArr;
        this.e = x71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new w71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                x71 x71Var = this.e;
                if (j <= 0) {
                    x71Var.dismiss();
                    break;
                } else {
                    pm.i3(new ct0(x71Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
