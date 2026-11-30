// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;

    public /* synthetic */ vm7(cn7 cn7Var, byte b) {
        this.a = b;
        this.b = cn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                gl.u1(cn7Var.l1);
                break;
            default:
                gl.F3(cn7Var.m1.getEditText());
                break;
        }
    }
}
