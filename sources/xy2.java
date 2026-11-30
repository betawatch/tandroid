// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy2 implements ur4, qu7 {
    public final /* synthetic */ cz2 a;

    public /* synthetic */ xy2(cz2 cz2Var) {
        this.a = cz2Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        WindowInsets g = a7dVar.g();
        cz2 cz2Var = this.a;
        cz2Var.r0(g);
        cz2Var.T1.a(a7dVar.a.f(8).d > 0, true);
        return a7d.b;
    }

    @Override // ur4
    public final void a(int i) {
        int min = Math.min(i, hl.M(144.0f));
        if (i > 0) {
            min -= hl.M(8.0f);
        }
        cz2 cz2Var = this.a;
        if (cz2Var.g2 != min) {
            cz2Var.g2 = min;
            cz2Var.S1.a(min);
            cz2Var.c2.postOnAnimation(new fe2(cz2Var, (byte) 18));
        }
    }
}
