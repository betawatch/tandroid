// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7c b;

    public /* synthetic */ zt4(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                v28.e().k(v28.C4, c7cVar, Boolean.TRUE, null, -1);
                break;
            default:
                c7cVar.r();
                break;
        }
    }
}
