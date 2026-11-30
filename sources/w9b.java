// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9b b;

    public /* synthetic */ w9b(y9b y9bVar, byte b) {
        this.a = b;
        this.b = y9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y9b y9bVar = this.b;
        switch (b) {
            case 0:
                y9bVar.e();
                break;
            default:
                y9bVar.b();
                break;
        }
    }
}
