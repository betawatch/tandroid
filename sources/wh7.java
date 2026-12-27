// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wh7 extends vh7 {
    public final /* synthetic */ byte C3;
    public final /* synthetic */ zh7 D3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public wh7(zh7 zh7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.D3 = zh7Var;
        this.C3 = i2;
    }

    @Override // vh7
    public final boolean B5() {
        if (this.D3.k) {
            return false;
        }
        return super.B5();
    }

    @Override // vh7
    public final void o0(TLRPC.User user) {
        super.o0(user);
        if (this.C3 == 2) {
            this.D3.b(this);
        }
    }
}
