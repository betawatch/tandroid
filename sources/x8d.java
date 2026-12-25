// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c9d b;
    public final /* synthetic */ int c;

    public /* synthetic */ x8d(c9d c9dVar, int i, byte b) {
        this.a = b;
        this.b = c9dVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c9d c9dVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new x8d(c9dVar, i, (byte) 2));
                break;
            case 1:
                cn.g3(new x8d(c9dVar, i, (byte) 3));
                break;
            case 2:
                c9dVar.c(i);
                break;
            default:
                c9dVar.a(i);
                break;
        }
    }
}
