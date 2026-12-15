// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wd9 extends vd9 {
    public final /* synthetic */ yd9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd9(yd9 yd9Var, vd9 vd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(vd9Var, yd9Var.l, yd9Var.w, reactionCount, z, yd9Var.y);
        this.g0 = yd9Var;
    }

    @Override // vd9
    public final float j() {
        return this.g0.a;
    }

    @Override // vd9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // vd9
    public final xha l() {
        return this.g0.K;
    }

    @Override // vd9
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override // vd9
    public final boolean n() {
        yd9 yd9Var = this.g0;
        int f1 = yd9Var.x.f1();
        long d1 = yd9Var.x.d1();
        td9 td9Var = td9.B;
        if (td9Var == null) {
            return false;
        }
        int i = td9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = td9Var.o;
        return ((j != 0 && d1 == j) || f1 == td9Var.n) && td9Var.p.equals(this.r);
    }

    @Override // vd9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
