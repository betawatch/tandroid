// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x12 extends zx3 {
    public final /* synthetic */ v22 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x12(v22 v22Var, Context context, f22 f22Var, wie wieVar) {
        super(context, f22Var, null, 1, true, wieVar);
        this.g0 = v22Var;
    }

    @Override // zx3
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override // zx3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof yv1) {
            yv1.M6(menu, ((yv1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v22 v22Var = this.g0;
        x12 x12Var = v22Var.b2;
        if (!v22Var.D2) {
            if (motionEvent.getX() <= x12Var.getEditText().getLeft() || motionEvent.getX() >= x12Var.getEditText().getRight() || motionEvent.getY() <= x12Var.getEditText().getTop() || motionEvent.getY() >= x12Var.getEditText().getBottom()) {
                v22Var.A0(x12Var.getEditText(), false);
            } else {
                v22Var.A0(x12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override // zx3
    public final void r() {
        this.g0.i1();
    }

    @Override // zx3
    public final void t(int i, int i2) {
        v22 v22Var = this.g0;
        v22Var.w1();
        if (v22Var.k1) {
            v22Var.Z0(i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim()));
        }
    }

    @Override // zx3
    public final void x() {
        this.g0.t3 = true;
    }
}
