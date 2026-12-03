// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class y1a extends ea9 {
    public final /* synthetic */ z1a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1a(z1a z1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, stb stbVar) {
        super(null, i, view, tL_reactionCount, true, stbVar);
        this.g0 = z1aVar;
    }

    @Override // ea9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // ea9
    public final boolean h() {
        return !e();
    }

    @Override // ea9
    public final int i() {
        return 18;
    }

    @Override // ea9
    public final void r(float f) {
        int i = this.h;
        z1a z1aVar = this.g0;
        boolean z = z1aVar.e;
        a2a a2aVar = z1aVar.s;
        this.M = mo2.f(f, i, wtb.v0(z ? wtb.wk : wtb.mb, a2aVar.c));
        int f2 = mo2.f(f, this.f, z1aVar.e ? wtb.v0(wtb.tk, a2aVar.c) : 0);
        this.N = f2;
        this.M = wtb.v(f2, this.M);
        this.O = mo2.f(f, this.g, z1aVar.e ? 1526726655 : wtb.v0(wtb.nb, a2aVar.c));
    }
}
