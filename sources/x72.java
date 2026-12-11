// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x72 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x72(v82 v82Var, int i, byte b) {
        this.a = b;
        this.b = v82Var;
        this.c = i;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.v0(i, (qo8) obj);
                break;
            default:
                v82Var.v0(i, new vo8((String) obj));
                break;
        }
    }
}
