// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t04 b;

    public /* synthetic */ zx0(t04 t04Var, byte b) {
        this.a = b;
        this.b = t04Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        t04 t04Var = this.b;
        switch (b) {
            case 0:
                cn.x1(t04Var);
                cn.h3((Runnable) obj, 80L);
                break;
            default:
                t04Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
