// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd1 implements s15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yd1(wx7 wx7Var, vx7 vx7Var) {
        this.a = (byte) 1;
        this.b = wx7Var;
    }

    @Override // s15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                wx7 wx7Var = (wx7) obj4;
                wx7.h.set(wx7Var, null);
                wx7Var.f(null);
                break;
            default:
                ((xma) obj4).b();
                break;
        }
        return nucVar;
    }

    public /* synthetic */ yd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
