// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xq2 extends zq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ br2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xq2(br2 br2Var, byte b) {
        super(br2Var);
        this.f = b;
        this.h = br2Var;
    }

    @Override // zq2
    public final Object a(int i) {
        byte b = this.f;
        br2 br2Var = this.h;
        switch (b) {
            case 0:
                return br2Var.g(i);
            case 1:
                return new ar2(br2Var, i);
            default:
                return br2Var.l(i);
        }
    }
}
