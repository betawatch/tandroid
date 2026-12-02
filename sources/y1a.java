// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y1a extends da9 {
    public final /* synthetic */ z1a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1a(z1a z1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, stb stbVar) {
        super(null, i, view, tL_reactionCount, true, stbVar);
        this.g0 = z1aVar;
    }

    @Override // da9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // da9
    public final boolean h() {
        return !e();
    }

    @Override // da9
    public final int i() {
        return 18;
    }

    @Override // da9
    public final void r(float f) {
        int i = this.h;
        z1a z1aVar = this.g0;
        boolean z = z1aVar.e;
        a2a a2aVar = z1aVar.s;
        this.M = lo2.f(f, i, xtb.v0(z ? xtb.wk : xtb.mb, a2aVar.c));
        int f2 = lo2.f(f, this.f, z1aVar.e ? xtb.v0(xtb.tk, a2aVar.c) : 0);
        this.N = f2;
        this.M = xtb.v(f2, this.M);
        this.O = lo2.f(f, this.g, z1aVar.e ? 1526726655 : xtb.v0(xtb.nb, a2aVar.c));
    }
}
