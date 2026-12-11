// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y12 extends vw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ b32 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(b32 b32Var, Context context, k22 k22Var, ewb ewbVar) {
        super(context, k22Var, null, 1, true, ewbVar);
        this.h0 = b32Var;
    }

    @Override // vw3
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            hw3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new el(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(r63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // vw3
    public final void f() {
        super/*gz*/.dismiss();
    }

    @Override // vw3
    public final void g() {
        super.g();
        y44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.h0.T.e);
        }
    }

    @Override // vw3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.h0.k1;
        if (eVar instanceof hw1) {
            hw1.F6(menu, ((hw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.h0;
        y12 y12Var = b32Var.N1;
        if (!b32Var.A2) {
            if (motionEvent.getX() <= y12Var.getEditText().getLeft() || motionEvent.getX() >= y12Var.getEditText().getRight() || motionEvent.getY() <= y12Var.getEditText().getTop() || motionEvent.getY() >= y12Var.getEditText().getBottom()) {
                b32Var.A0(y12Var.getEditText(), false);
            } else {
                b32Var.A0(y12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h0.l1();
    }

    @Override // vw3
    public final void r() {
        this.h0.i1();
    }

    @Override // vw3
    public final void t(int i, int i2) {
        b32 b32Var = this.h0;
        v12 v12Var = b32Var.M1;
        boolean z = false;
        if (TextUtils.isEmpty(getEditText().getText())) {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.d0 = false;
        } else {
            this.d0 = true;
            this.e0 = getEditText().getMeasuredHeight();
            this.f0 = getEditText().getScrollY();
            invalidate();
        }
        if (!b32Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            b32Var.Z0(z);
        }
        b32Var.a3 = v12Var.getTop() + b32Var.o3.a + b32Var.Z2;
        v12Var.invalidate();
        b32Var.l1();
    }

    @Override // vw3
    public final void x() {
        this.h0.q3 = true;
    }
}
