// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ya7 extends xa7 {
    public final /* synthetic */ byte C3;
    public final /* synthetic */ bb7 D3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ya7(bb7 bb7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.D3 = bb7Var;
        this.C3 = i2;
    }

    @Override // xa7
    public final boolean C5() {
        if (this.D3.k) {
            return false;
        }
        return super.C5();
    }

    @Override // xa7
    public final void o0(qzc qzcVar) {
        super.o0(qzcVar);
        if (this.C3 == 2) {
            this.D3.b(this);
        }
    }
}
