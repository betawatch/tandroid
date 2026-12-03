// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x16 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh8 b;

    public /* synthetic */ x16(kh8 kh8Var, byte b) {
        this.a = b;
        this.b = kh8Var;
    }

    @Override // mv2
    public final void accept(Object obj) {
        byte b = this.a;
        kh8 kh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kh8Var.o0(num);
                break;
            default:
                kh8Var.n0(num);
                break;
        }
    }
}
