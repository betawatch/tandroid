// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yd8 extends bi9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ he8 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yd8(he8 he8Var, Context context, k0c k0cVar, int i) {
        super(context, k0cVar);
        this.g3 = he8Var;
        this.f3 = i;
    }

    @Override // bi9
    public final Integer d1(int i) {
        he8 he8Var = this.g3;
        if ((i < he8Var.c0 || i >= he8Var.d0) && (i < he8Var.e0 || i >= he8Var.f0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        he8 he8Var = this.g3;
        ne8 ne8Var = he8Var.F;
        if (!he8Var.H || ne8Var == null || he8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(ne8Var.getLeft() + he8Var.G.getLeft(), he8Var.G.getTop());
        ne8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        he8 he8Var = this.g3;
        he8Var.h();
        if (he8Var.L != null) {
            if (he8Var.K == null || !he8Var.b()) {
                return;
            }
            he8Var.K.q(false);
            return;
        }
        oe8 oe8Var = he8Var.q0;
        r8b r8bVar = this.f3 ? oe8Var.c : oe8Var.b;
        if (r8bVar == null || !he8Var.b()) {
            return;
        }
        r8bVar.a();
    }
}
