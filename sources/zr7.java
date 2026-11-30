// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ zr7(ls7 ls7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ls7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ls7Var.G = j2;
                ls7Var.H = j;
                break;
            default:
                ls7Var.i(j2, j);
                break;
        }
    }
}
