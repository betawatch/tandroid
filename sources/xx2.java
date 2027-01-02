// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xx2 extends j89 {
    public final j45 a = new j45(2);
    public final /* synthetic */ ave b;
    public final /* synthetic */ zx2 c;

    public xx2(zx2 zx2Var, ave aveVar) {
        this.c = zx2Var;
        this.b = aveVar;
    }

    @Override // j89
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        zx2 zx2Var = this.c;
        int max = Math.max(0, pm.M(80.0f) + ((int) zx2Var.a2.getTranslationY()) + ((int) zx2Var.R1.f));
        int u0 = eve.u0(eve.b5, this.b);
        j45 j45Var = this.a;
        j45Var.b(u0);
        j45Var.setBounds(0, max, recyclerView.getWidth(), pm.M(8.0f) + max);
        j45Var.draw(canvas);
        zx2Var.U0();
        zx2Var.V0();
    }
}
