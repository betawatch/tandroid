// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yn6(fo6 fo6Var, int i, byte b) {
        this.a = b;
        this.b = fo6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fo6 fo6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new yn6(fo6Var, i, (byte) 1));
                break;
            case 1:
                fo6Var.A(i);
                break;
            default:
                fo6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
