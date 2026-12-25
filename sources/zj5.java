// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zj5 extends e14 {
    public final /* synthetic */ ul5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj5(ul5 ul5Var, LaunchActivity launchActivity, bl5 bl5Var, e eVar, z6c z6cVar) {
        super(launchActivity, bl5Var, eVar, 5, true, z6cVar);
        this.g0 = ul5Var;
    }

    @Override // e14
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ul5 ul5Var = this.g0;
        ul5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - ul5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // e14
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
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
        gg4 gg4Var = this.g0.p5;
        if (gg4Var.f == 0.0f) {
            gg4Var.c(getMeasuredHeight());
        } else {
            gg4Var.a(getMeasuredHeight());
        }
    }

    @Override // e14
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        qpd qpdVar = this.g0.v3;
        if (max > 0) {
            qpdVar.g(max);
        } else {
            qpdVar.i(false);
        }
    }
}
