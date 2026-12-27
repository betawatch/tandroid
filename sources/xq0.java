// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq0 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr0 b;

    public /* synthetic */ xq0(fr0 fr0Var, byte b) {
        this.a = b;
        this.b = fr0Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        fr0 fr0Var = this.b;
        switch (b) {
            case 0:
                fr0Var.Y = (tj1) obj;
                break;
            default:
                an.h3(new y20(fr0Var, (goc) obj, (byte) 17));
                break;
        }
    }
}
