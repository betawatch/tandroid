// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y98 extends td9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ ia8 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public y98(ia8 ia8Var, Context context, hvb hvbVar, int i) {
        super(context, hvbVar);
        this.g3 = ia8Var;
        this.f3 = i;
    }

    @Override // td9
    public final Integer a1(int i) {
        ia8 ia8Var = this.g3;
        if ((i < ia8Var.c0 || i >= ia8Var.d0) && (i < ia8Var.e0 || i >= ia8Var.f0)) {
            return super.a1(i);
        }
        return 0;
    }

    @Override // td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ia8 ia8Var = this.g3;
        oa8 oa8Var = ia8Var.F;
        if (!ia8Var.H || oa8Var == null || ia8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(oa8Var.getLeft() + ia8Var.G.getLeft(), ia8Var.G.getTop());
        oa8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ia8 ia8Var = this.g3;
        ia8Var.h();
        if (ia8Var.L != null) {
            if (ia8Var.K == null || !ia8Var.b()) {
                return;
            }
            ia8Var.K.o(false);
            return;
        }
        pa8 pa8Var = ia8Var.q0;
        f4b f4bVar = this.f3 ? pa8Var.c : pa8Var.b;
        if (f4bVar == null || !ia8Var.b()) {
            return;
        }
        f4bVar.a();
    }
}
