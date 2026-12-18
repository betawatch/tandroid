// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xs2 extends zs2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bt2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xs2(bt2 bt2Var, byte b) {
        super(bt2Var);
        this.f = b;
        this.h = bt2Var;
    }

    @Override // zs2
    public final Object a(int i) {
        byte b = this.f;
        bt2 bt2Var = this.h;
        switch (b) {
            case 0:
                return bt2Var.g(i);
            case 1:
                return new at2(bt2Var, i);
            default:
                return bt2Var.l(i);
        }
    }
}
