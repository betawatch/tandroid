// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xd9 extends wd9 {
    public final /* synthetic */ zd9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd9(zd9 zd9Var, wd9 wd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(wd9Var, zd9Var.l, zd9Var.w, reactionCount, z, zd9Var.y);
        this.g0 = zd9Var;
    }

    @Override // wd9
    public final float j() {
        return this.g0.a;
    }

    @Override // wd9
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // wd9
    public final yha l() {
        return this.g0.K;
    }

    @Override // wd9
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override // wd9
    public final boolean n() {
        zd9 zd9Var = this.g0;
        int f1 = zd9Var.x.f1();
        long d1 = zd9Var.x.d1();
        ud9 ud9Var = ud9.B;
        if (ud9Var == null) {
            return false;
        }
        int i = ud9Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = ud9Var.o;
        return ((j != 0 && d1 == j) || f1 == ud9Var.n) && ud9Var.p.equals(this.r);
    }

    @Override // wd9
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
