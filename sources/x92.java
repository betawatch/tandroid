// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x92 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x92(va2 va2Var, int i, byte b) {
        this.a = b;
        this.b = va2Var;
        this.c = i;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.w0(i, (ay8) obj);
                break;
            default:
                va2Var.w0(i, new fy8((String) obj));
                break;
        }
    }
}
