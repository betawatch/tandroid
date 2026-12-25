// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z04 extends n94 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ e14 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(e14 e14Var, e eVar, boolean z, Context context, boolean z2, boolean z3, z6c z6cVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, z6cVar, false, z4);
        this.a3 = e14Var;
    }

    @Override // n94, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        e14 e14Var = this.a3;
        int i = e14Var.O;
        if (i == 2 || i == 3) {
            e14Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // n94, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        e14 e14Var = this.a3;
        if (e14Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && e14Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                k09.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = e14Var.y;
            this.X2 = i6;
        }
    }
}
