// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vi6(dj6 dj6Var, int i, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new vi6(dj6Var, i, (byte) 1));
                break;
            case 1:
                dj6Var.z(i);
                break;
            default:
                dj6Var.f.f[i].D(1.0f);
                break;
        }
    }
}
