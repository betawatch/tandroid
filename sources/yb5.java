// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yb5 extends tw3 {
    public final /* synthetic */ td5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb5(td5 td5Var, LaunchActivity launchActivity, zc5 zc5Var, e eVar, nvb nvbVar) {
        super(launchActivity, zc5Var, eVar, 5, true, nvbVar);
        this.d0 = td5Var;
    }

    @Override // tw3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        td5 td5Var = this.d0;
        td5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - td5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // tw3
    public final void g() {
        super.g();
        w44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xa4 xa4Var = this.d0.m5;
        if (xa4Var.f == 0.0f) {
            xa4Var.c(getMeasuredHeight());
        } else {
            xa4Var.a(getMeasuredHeight());
        }
    }

    @Override // tw3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        ibd ibdVar = this.d0.s3;
        if (max > 0) {
            ibdVar.g(max);
        } else {
            ibdVar.i(false);
        }
    }
}
