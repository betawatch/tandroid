// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ long c;

    public /* synthetic */ ve(ngc ngcVar, long j, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(Long.valueOf(j));
                break;
            default:
                ngcVar.a(Long.valueOf(j));
                break;
        }
    }
}
