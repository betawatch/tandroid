// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v87 b;

    public /* synthetic */ zw9(v87 v87Var, byte b) {
        this.a = b;
        this.b = v87Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                ((iz9) v87Var.b).i.post(new yy9(v87Var, exc, (byte) 0));
                break;
            default:
                ((iz9) v87Var.b).i.post(new yy9(v87Var, exc, (byte) 1));
                break;
        }
    }
}
