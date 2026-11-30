// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w68 extends ra9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ g78 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w68(g78 g78Var, Context context, trb trbVar, int i) {
        super(context, trbVar);
        this.g3 = g78Var;
        this.f3 = i;
    }

    @Override // ra9
    public final Integer Z0(int i) {
        g78 g78Var = this.g3;
        if ((i < g78Var.c0 || i >= g78Var.d0) && (i < g78Var.e0 || i >= g78Var.f0)) {
            return super.Z0(i);
        }
        return 0;
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        g78 g78Var = this.g3;
        m78 m78Var = g78Var.F;
        if (!g78Var.H || m78Var == null || g78Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(m78Var.getLeft() + g78Var.G.getLeft(), g78Var.G.getTop());
        m78Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g78 g78Var = this.g3;
        g78Var.h();
        if (g78Var.L != null) {
            if (g78Var.K == null || !g78Var.b()) {
                return;
            }
            g78Var.K.o(false);
            return;
        }
        n78 n78Var = g78Var.q0;
        v0b v0bVar = this.f3 ? n78Var.c : n78Var.b;
        if (v0bVar == null || !g78Var.b()) {
            return;
        }
        v0bVar.a();
    }
}
