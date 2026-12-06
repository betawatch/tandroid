// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w72 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ w72(t82 t82Var, int i, byte b) {
        this.a = b;
        this.b = t82Var;
        this.c = i;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.v0(i, (tn8) obj);
                break;
            default:
                t82Var.v0(i, new yn8((String) obj));
                break;
        }
    }
}
