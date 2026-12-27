// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w04 extends j94 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ b14 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w04(b14 b14Var, e eVar, boolean z, Context context, boolean z2, boolean z3, krd krdVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, krdVar, false, z4);
        this.a3 = b14Var;
    }

    @Override // j94, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        b14 b14Var = this.a3;
        int i = b14Var.O;
        if (i == 2 || i == 3) {
            b14Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // j94, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        b14 b14Var = this.a3;
        if (b14Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && b14Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                g19.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = b14Var.y;
            this.X2 = i6;
        }
    }
}
