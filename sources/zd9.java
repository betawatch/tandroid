// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zd9 extends yd9 {
    public final /* synthetic */ be9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd9(be9 be9Var, yd9 yd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(yd9Var, be9Var.l, be9Var.w, reactionCount, z, be9Var.y);
        this.g0 = be9Var;
    }

    @Override // yd9
    public final float j() {
        return this.g0.a;
    }

    @Override // yd9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // yd9
    public final aia l() {
        return this.g0.K;
    }

    @Override // yd9
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override // yd9
    public final boolean n() {
        be9 be9Var = this.g0;
        int f1 = be9Var.x.f1();
        long d1 = be9Var.x.d1();
        wd9 wd9Var = wd9.B;
        if (wd9Var == null) {
            return false;
        }
        int i = wd9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = wd9Var.o;
        return ((j != 0 && d1 == j) || f1 == wd9Var.n) && wd9Var.p.equals(this.r);
    }

    @Override // yd9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
