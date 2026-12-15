// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xma extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ una b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xma(una unaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = unaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                una unaVar = this.b;
                rm0 rm0Var = unaVar.N2;
                rm0Var.setBounds(0, (int) unaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                rm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, unaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                una unaVar = this.b;
                xma xmaVar = unaVar.i1;
                float f = unaVar.m2;
                if (f != 0.0f && f != xmaVar.getTop() + unaVar.m2) {
                    ValueAnimator valueAnimator = unaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = unaVar.m2 - (xmaVar.getTop() + unaVar.l2);
                    unaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    unaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new eaa(this, (byte) 6));
                    unaVar.n2.setInterpolator(f73.f);
                    unaVar.n2.setDuration(200L);
                    unaVar.n2.start();
                    unaVar.m2 = 0.0f;
                }
                unaVar.J1[1].setTranslationY((-(xmaVar.getMeasuredHeight() - bm.M(48.0f))) + unaVar.l2 + unaVar.k2 + ((1.0f - getAlpha()) * (xmaVar.getMeasuredHeight() - bm.M(48.0f))));
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ii6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                if (i != 0) {
                    this.b.J1[1].setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
