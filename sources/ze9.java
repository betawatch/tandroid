// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ze9 extends ye9 {
    public final /* synthetic */ bf9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze9(bf9 bf9Var, ye9 ye9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ye9Var, bf9Var.l, bf9Var.w, reactionCount, z, bf9Var.y);
        this.g0 = bf9Var;
    }

    @Override // ye9
    public final float j() {
        return this.g0.a;
    }

    @Override // ye9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // ye9
    public final xia l() {
        return this.g0.K;
    }

    @Override // ye9
    public final boolean m() {
        return this.g0.x.c4();
    }

    @Override // ye9
    public final boolean n() {
        bf9 bf9Var = this.g0;
        int j1 = bf9Var.x.j1();
        long h1 = bf9Var.x.h1();
        we9 we9Var = we9.B;
        if (we9Var == null) {
            return false;
        }
        int i = we9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = we9Var.o;
        return ((j != 0 && h1 == j) || j1 == we9Var.n) && we9Var.p.equals(this.r);
    }

    @Override // ye9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
