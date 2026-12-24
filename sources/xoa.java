// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xoa extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xoa(tpa tpaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tpaVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tpa tpaVar = this.b;
                qm0 qm0Var = tpaVar.N2;
                qm0Var.setBounds(0, (int) tpaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                qm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, tpaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                tpa tpaVar = this.b;
                xoa xoaVar = tpaVar.i1;
                float f = tpaVar.m2;
                if (f != 0.0f && f != xoaVar.getTop() + tpaVar.m2) {
                    ValueAnimator valueAnimator = tpaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = tpaVar.m2 - (xoaVar.getTop() + tpaVar.l2);
                    tpaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    tpaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new bca(this, (byte) 6));
                    tpaVar.n2.setInterpolator(a73.f);
                    tpaVar.n2.setDuration(200L);
                    tpaVar.n2.start();
                    tpaVar.m2 = 0.0f;
                }
                tpaVar.J1[1].setTranslationY((-(xoaVar.getMeasuredHeight() - bm.M(48.0f))) + tpaVar.l2 + tpaVar.k2 + ((1.0f - getAlpha()) * (xoaVar.getMeasuredHeight() - bm.M(48.0f))));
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
                accessibilityNodeInfo.setText(wi6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
