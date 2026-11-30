// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gea b;

    public /* synthetic */ vda(gea geaVar, byte b) {
        this.a = b;
        this.b = geaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gea geaVar = this.b;
        switch (b) {
            case 0:
                geaVar.a0();
                break;
            case 1:
                n01.u(geaVar.getParentActivity(), sc6.M0(2131752111, null));
                break;
            default:
                geaVar.c.g3.O(true);
                break;
        }
    }
}
