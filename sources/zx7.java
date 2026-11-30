// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ zx7(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                py7 py7Var = ndbVar.Y1;
                if (py7Var != null) {
                    py7Var.J0();
                    break;
                }
                break;
            default:
                ndbVar.o2.q1.setVisibility(8);
                break;
        }
    }
}
