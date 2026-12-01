// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z78 extends tb9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ j88 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z78(j88 j88Var, Context context, ysb ysbVar, int i) {
        super(context, ysbVar);
        this.g3 = j88Var;
        this.f3 = i;
    }

    @Override // tb9
    public final Integer a1(int i) {
        j88 j88Var = this.g3;
        if ((i < j88Var.c0 || i >= j88Var.d0) && (i < j88Var.e0 || i >= j88Var.f0)) {
            return super.a1(i);
        }
        return 0;
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        j88 j88Var = this.g3;
        p88 p88Var = j88Var.F;
        if (!j88Var.H || p88Var == null || j88Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(p88Var.getLeft() + j88Var.G.getLeft(), j88Var.G.getTop());
        p88Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j88 j88Var = this.g3;
        j88Var.h();
        if (j88Var.L != null) {
            if (j88Var.K == null || !j88Var.b()) {
                return;
            }
            j88Var.K.o(false);
            return;
        }
        q88 q88Var = j88Var.q0;
        z1b z1bVar = this.f3 ? q88Var.c : q88Var.b;
        if (z1bVar == null || !j88Var.b()) {
            return;
        }
        z1bVar.a();
    }
}
