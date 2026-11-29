// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y58 extends u99 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ i68 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public y58(i68 i68Var, Context context, wqb wqbVar, int i) {
        super(context, wqbVar);
        this.g3 = i68Var;
        this.f3 = i;
    }

    @Override // u99
    public final Integer Y0(int i) {
        i68 i68Var = this.g3;
        if ((i < i68Var.c0 || i >= i68Var.d0) && (i < i68Var.e0 || i >= i68Var.f0)) {
            return super.Y0(i);
        }
        return 0;
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        i68 i68Var = this.g3;
        o68 o68Var = i68Var.F;
        if (!i68Var.H || o68Var == null || i68Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(o68Var.getLeft() + i68Var.G.getLeft(), i68Var.G.getTop());
        o68Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i68 i68Var = this.g3;
        i68Var.h();
        if (i68Var.L != null) {
            if (i68Var.K == null || !i68Var.b()) {
                return;
            }
            i68Var.K.o(false);
            return;
        }
        p68 p68Var = i68Var.q0;
        vza vzaVar = this.f3 ? p68Var.c : p68Var.b;
        if (vzaVar == null || !i68Var.b()) {
            return;
        }
        vzaVar.a();
    }
}
