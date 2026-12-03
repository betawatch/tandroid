// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class v87 extends u87 {
    public final /* synthetic */ byte u3;
    public final /* synthetic */ y87 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v87(y87 y87Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.v3 = y87Var;
        this.u3 = i2;
    }

    @Override // u87
    public final void n0(TLRPC.User user) {
        super.n0(user);
        if (this.u3 == 2) {
            this.v3.b(this);
        }
    }

    @Override // u87
    public final boolean o5() {
        if (this.v3.k) {
            return false;
        }
        return super.o5();
    }
}
