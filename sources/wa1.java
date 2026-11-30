// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wa1 implements ht4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wa1(hl7 hl7Var, gl7 gl7Var) {
        this.a = (byte) 1;
        this.b = hl7Var;
    }

    @Override // ht4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                hl7 hl7Var = (hl7) obj4;
                hl7.h.set(hl7Var, null);
                hl7Var.f(null);
                break;
            default:
                ((v6a) obj4).b();
                break;
        }
        return xbcVar;
    }

    public /* synthetic */ wa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
