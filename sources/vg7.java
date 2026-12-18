// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vg7 extends ug7 {
    public final /* synthetic */ byte y3;
    public final /* synthetic */ yg7 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public vg7(yg7 yg7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.z3 = yg7Var;
        this.y3 = i2;
    }

    @Override // ug7
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.y3 == 2) {
            this.z3.b(this);
        }
    }

    @Override // ug7
    public final boolean u5() {
        if (this.z3.k) {
            return false;
        }
        return super.u5();
    }
}
