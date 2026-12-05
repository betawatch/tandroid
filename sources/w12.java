// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w12 extends pw3 {
    public final /* synthetic */ w22 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w12(w22 w22Var, Context context, f22 f22Var, hvb hvbVar) {
        super(context, f22Var, null, 1, true, hvbVar);
        this.d0 = w22Var;
    }

    @Override // pw3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override // pw3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof bw1) {
            bw1.E6(menu, ((bw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.d0;
        w12 w12Var = w22Var.Y1;
        if (!w22Var.A2) {
            if (motionEvent.getX() <= w12Var.getEditText().getLeft() || motionEvent.getX() >= w12Var.getEditText().getRight() || motionEvent.getY() <= w12Var.getEditText().getTop() || motionEvent.getY() >= w12Var.getEditText().getBottom()) {
                w22Var.A0(w12Var.getEditText(), false);
            } else {
                w22Var.A0(w12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override // pw3
    public final void r() {
        this.d0.i1();
    }

    @Override // pw3
    public final void t(int i, int i2) {
        w22 w22Var = this.d0;
        w22Var.w1();
        if (w22Var.h1) {
            w22Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // pw3
    public final void x() {
        this.d0.q3 = true;
    }
}
