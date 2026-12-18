// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yua extends yz3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final /* synthetic */ tva k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yua(tva tvaVar, Context context, fva fvaVar, f6c f6cVar) {
        super(context, fvaVar, null, 1, true, f6cVar);
        this.k0 = tvaVar;
    }

    @Override // yz3
    public final void c() {
        this.k0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            lz3 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new vha(editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(i83.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // yz3
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
        tva tvaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(tvaVar.A2.d);
        }
        FrameLayout frameLayout = tvaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        xua xuaVar = tvaVar.l1;
        if (xuaVar != null) {
            xuaVar.bringToFront();
        }
        xua xuaVar2 = tvaVar.o1;
        if (xuaVar2 != null) {
            xuaVar2.bringToFront();
        }
    }

    @Override // yz3
    public final void t(int i, int i2) {
        tva tvaVar = this.k0;
        xua xuaVar = tvaVar.l1;
        if (TextUtils.isEmpty(getEditText().getText())) {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.g0 = false;
        } else {
            this.g0 = true;
            this.h0 = getEditText().getMeasuredHeight();
            this.i0 = getEditText().getScrollY();
            invalidate();
        }
        tvaVar.p2 = xuaVar.getTop() + tvaVar.o2;
        xuaVar.invalidate();
    }
}
