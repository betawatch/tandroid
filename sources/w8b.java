// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8b b;

    public /* synthetic */ w8b(y8b y8bVar, byte b) {
        this.a = b;
        this.b = y8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                y8bVar.e();
                break;
            default:
                y8bVar.b();
                break;
        }
    }
}
