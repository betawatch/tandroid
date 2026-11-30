// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xy9 extends c79 {
    public final /* synthetic */ yy9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy9(yy9 yy9Var, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, kqb kqbVar) {
        super(null, i, view, tL_reactionCount, true, kqbVar);
        this.g0 = yy9Var;
    }

    @Override // c79
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // c79
    public final boolean h() {
        return !e();
    }

    @Override // c79
    public final int i() {
        return 18;
    }

    @Override // c79
    public final void r(float f) {
        int i = this.h;
        yy9 yy9Var = this.g0;
        boolean z = yy9Var.e;
        zy9 zy9Var = yy9Var.s;
        this.M = en2.f(f, i, pqb.v0(z ? pqb.wk : pqb.mb, zy9Var.c));
        int f2 = en2.f(f, this.f, yy9Var.e ? pqb.v0(pqb.tk, zy9Var.c) : 0);
        this.N = f2;
        this.M = pqb.v(f2, this.M);
        this.O = en2.f(f, this.g, yy9Var.e ? 1526726655 : pqb.v0(pqb.nb, zy9Var.c));
    }
}
