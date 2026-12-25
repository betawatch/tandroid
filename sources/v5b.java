// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x5b b;

    public /* synthetic */ v5b(x5b x5bVar, byte b) {
        this.a = b;
        this.b = x5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                x5bVar.X0 = false;
                if (!x5bVar.a1 && x5bVar.Y0) {
                    x5bVar.y(true);
                    break;
                }
                break;
            case 1:
                x5bVar.X0 = false;
                break;
            case 2:
                x5bVar.a1 = false;
                if (!x5bVar.X0 && x5bVar.Y0) {
                    x5bVar.y(true);
                    break;
                }
                break;
            default:
                x5bVar.a1 = false;
                break;
        }
    }
}
