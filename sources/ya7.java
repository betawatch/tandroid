// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ya7 extends xa7 {
    public final /* synthetic */ byte v3;
    public final /* synthetic */ bb7 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ya7(bb7 bb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.w3 = bb7Var;
        this.v3 = i2;
    }

    @Override // xa7
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.v3 == 2) {
            this.w3.b(this);
        }
    }

    @Override // xa7
    public final boolean r5() {
        if (this.w3.k) {
            return false;
        }
        return super.r5();
    }
}
