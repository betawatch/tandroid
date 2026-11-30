// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wma extends vma {
    public final /* synthetic */ xma H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wma(xma xmaVar, Context context, int i) {
        super(xmaVar.e, context, i, false);
        this.H = xmaVar;
    }

    @Override // vma, xa9
    public final void f() {
        super.f();
        xma xmaVar = this.H;
        yma ymaVar = xmaVar.e;
        int i = xmaVar.a;
        int[] iArr = yma.t2;
        tla P = ymaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            xmaVar.d.f();
        }
        if (P != null) {
            pka pkaVar = P.w;
            s9b s9bVar = this.s;
            pkaVar.e(s9bVar != null && (s9bVar.k() || (ymaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
