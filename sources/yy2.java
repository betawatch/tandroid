// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yy2 extends x99 {
    public final k25 a = new k25(2);
    public final /* synthetic */ kqb b;
    public final /* synthetic */ az2 c;

    public yy2(az2 az2Var, kqb kqbVar) {
        this.c = az2Var;
        this.b = kqbVar;
    }

    @Override // x99
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        az2 az2Var = this.c;
        int max = Math.max(0, gl.M(80.0f) + ((int) az2Var.b2.getTranslationY()) + ((int) az2Var.S1.f));
        int v0 = pqb.v0(pqb.h5, this.b);
        k25 k25Var = this.a;
        k25Var.b(v0);
        k25Var.setBounds(0, max, recyclerView.getWidth(), gl.M(8.0f) + max);
        k25Var.draw(canvas);
        az2Var.Z0();
        az2Var.a1();
    }
}
