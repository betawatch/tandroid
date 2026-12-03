// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x12 extends ow3 {
    public final /* synthetic */ x22 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x12(x22 x22Var, Context context, g22 g22Var, stb stbVar) {
        super(context, g22Var, null, 1, true, stbVar);
        this.d0 = x22Var;
    }

    @Override // ow3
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

    @Override // ow3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof cw1) {
            cw1.E6(menu, ((cw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.d0;
        x12 x12Var = x22Var.Y1;
        if (!x22Var.A2) {
            if (motionEvent.getX() <= x12Var.getEditText().getLeft() || motionEvent.getX() >= x12Var.getEditText().getRight() || motionEvent.getY() <= x12Var.getEditText().getTop() || motionEvent.getY() >= x12Var.getEditText().getBottom()) {
                x22Var.A0(x12Var.getEditText(), false);
            } else {
                x22Var.A0(x12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override // ow3
    public final void r() {
        this.d0.i1();
    }

    @Override // ow3
    public final void t(int i, int i2) {
        x22 x22Var = this.d0;
        x22Var.w1();
        if (x22Var.h1) {
            x22Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // ow3
    public final void x() {
        this.d0.q3 = true;
    }
}
