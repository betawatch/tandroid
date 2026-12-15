// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yd5 extends jx3 {
    public final /* synthetic */ sf5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(sf5 sf5Var, LaunchActivity launchActivity, ze5 ze5Var, e eVar, rxb rxbVar) {
        super(launchActivity, ze5Var, eVar, 5, true, rxbVar);
        this.d0 = sf5Var;
    }

    @Override // jx3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        sf5 sf5Var = this.d0;
        sf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - sf5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // jx3
    public final void g() {
        super.g();
        m54 emojiView = getEmojiView();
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
        ob4 ob4Var = this.d0.m5;
        if (ob4Var.f == 0.0f) {
            ob4Var.c(getMeasuredHeight());
        } else {
            ob4Var.a(getMeasuredHeight());
        }
    }

    @Override // jx3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        mdd mddVar = this.d0.s3;
        if (max > 0) {
            mddVar.g(max);
        } else {
            mddVar.i(false);
        }
    }
}
