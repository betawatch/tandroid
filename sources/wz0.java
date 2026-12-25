// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4b b;

    public /* synthetic */ wz0(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e4b e4bVar = this.b;
        switch (b) {
            case 0:
                e4bVar.a(true);
                break;
            case 1:
                e4bVar.a(true);
                break;
            case 2:
                e4bVar.a(true);
                break;
            case 3:
                if (!e4bVar.L && e4bVar.c0) {
                    e4bVar.e();
                    break;
                }
                break;
            default:
                e4bVar.a(true);
                break;
        }
    }
}
