// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb1 implements dv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vb1(zn7 zn7Var, yn7 yn7Var) {
        this.a = (byte) 1;
        this.b = zn7Var;
    }

    @Override // dv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                zn7 zn7Var = (zn7) obj4;
                zn7.h.set(zn7Var, null);
                zn7Var.f(null);
                break;
            default:
                ((v9a) obj4).b();
                break;
        }
        return gfcVar;
    }

    public /* synthetic */ vb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
