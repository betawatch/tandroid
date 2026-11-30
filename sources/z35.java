// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ggc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ z35(ggc ggcVar, Exception exc, byte b) {
        this.a = b;
        this.b = ggcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                ggcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                ggcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                ggcVar.a(null, exc.getMessage());
                break;
            default:
                ggcVar.a(null, exc.getMessage());
                break;
        }
    }
}
