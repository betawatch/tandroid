// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wi5 extends yz3 {
    public final /* synthetic */ rk5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi5(rk5 rk5Var, LaunchActivity launchActivity, xj5 xj5Var, e eVar, f6c f6cVar) {
        super(launchActivity, xj5Var, eVar, 5, true, f6cVar);
        this.g0 = rk5Var;
    }

    @Override // yz3
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        rk5 rk5Var = this.g0;
        rk5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - rk5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // yz3
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ef4 ef4Var = this.g0.p5;
        if (ef4Var.f == 0.0f) {
            ef4Var.c(getMeasuredHeight());
        } else {
            ef4Var.a(getMeasuredHeight());
        }
    }

    @Override // yz3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        kod kodVar = this.g0.v3;
        if (max > 0) {
            kodVar.g(max);
        } else {
            kodVar.i(false);
        }
    }
}
