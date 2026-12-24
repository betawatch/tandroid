// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yoa extends nx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ tpa h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yoa(tpa tpaVar, Context context, fpa fpaVar, k0c k0cVar) {
        super(context, fpaVar, null, 1, true, k0cVar);
        this.h0 = tpaVar;
    }

    @Override // nx3
    public final void c() {
        this.h0.P0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            zw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new bca(editText, (byte) 7));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(a73.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // nx3
    public final void g() {
        super.g();
        n54 emojiView = getEmojiView();
        tpa tpaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.w2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(tpaVar.x2.d);
        }
        FrameLayout frameLayout = tpaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        xoa xoaVar = tpaVar.i1;
        if (xoaVar != null) {
            xoaVar.bringToFront();
        }
        xoa xoaVar2 = tpaVar.l1;
        if (xoaVar2 != null) {
            xoaVar2.bringToFront();
        }
    }

    @Override // nx3
    public final void t(int i, int i2) {
        tpa tpaVar = this.h0;
        xoa xoaVar = tpaVar.i1;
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
        tpaVar.m2 = xoaVar.getTop() + tpaVar.l2;
        xoaVar.invalidate();
    }
}
