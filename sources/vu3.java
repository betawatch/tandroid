// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vu3 extends d24 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ zu3 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu3(zu3 zu3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, ave aveVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, aveVar, false, z4);
        this.a3 = zu3Var;
    }

    @Override // d24, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zu3 zu3Var = this.a3;
        int i = zu3Var.O;
        if (i == 2 || i == 3) {
            zu3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // d24, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        zu3 zu3Var = this.a3;
        if (zu3Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && zu3Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                qm8.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = zu3Var.y;
            this.X2 = i6;
        }
    }
}
