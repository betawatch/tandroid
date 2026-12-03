// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x1a extends ca9 {
    public final /* synthetic */ y1a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1a(y1a y1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, rtb rtbVar) {
        super(null, i, view, tL_reactionCount, true, rtbVar);
        this.g0 = y1aVar;
    }

    @Override // ca9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // ca9
    public final boolean h() {
        return !e();
    }

    @Override // ca9
    public final int i() {
        return 18;
    }

    @Override // ca9
    public final void r(float f) {
        int i = this.h;
        y1a y1aVar = this.g0;
        boolean z = y1aVar.e;
        z1a z1aVar = y1aVar.s;
        this.M = lo2.f(f, i, wtb.v0(z ? wtb.wk : wtb.mb, z1aVar.c));
        int f2 = lo2.f(f, this.f, y1aVar.e ? wtb.v0(wtb.tk, z1aVar.c) : 0);
        this.N = f2;
        this.M = wtb.v(f2, this.M);
        this.O = lo2.f(f, this.g, y1aVar.e ? 1526726655 : wtb.v0(wtb.nb, z1aVar.c));
    }
}
