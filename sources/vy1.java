// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vy1 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vy1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = chatActivityEnterView;
    }

    public final /* synthetic */ Boolean a(Canvas canvas, View view, long j) {
        return Boolean.valueOf(super.drawChild(canvas, view, j));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        RectF rectF;
        hn0 hn0Var;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.M1) {
                    float f3 = chatActivityEnterView.R1;
                    float f4 = 0.0f;
                    if (f3 > 0.0f) {
                        Paint paint = chatActivityEnterView.Q1;
                        int[] iArr = chatActivityEnterView.U1;
                        int[] iArr2 = chatActivityEnterView.T1;
                        float f5 = 1.0f;
                        float i = Utilities.i(f3 * 1.25f, 1.0f, 0.0f);
                        float i2 = Utilities.i((f3 - 0.18f) * 1.25f, 1.0f, 0.0f);
                        float height = getHeight();
                        float min = Math.min(height - cm.M(44.0f), chatActivityEnterView.g1(this));
                        float width = getWidth() - cm.M(2.5f);
                        gz1 gz1Var = chatActivityEnterView.N0;
                        int i3 = 0;
                        if (gz1Var == null || gz1Var.getVisibility() != 0) {
                            f = 44.0f;
                        } else {
                            f = 44.0f;
                            RectF rectF2 = cm.P;
                            gz1Var.d(rectF2);
                            gz1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f6 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f6 > cm.M(120.0f)) {
                                width = f6 - cm.M(6.0f);
                            }
                        }
                        float f7 = 22.0f;
                        if (chatActivityEnterView.O1 == null && chatActivityEnterView.N1 != null) {
                            dd2 H0 = chatActivityEnterView.H0();
                            zm0 zm0Var = (H0 == null || (hn0Var = H0.r) == null) ? null : hn0Var.w;
                            if (zm0Var != null) {
                                hn0 c = chatActivityEnterView.N1.c(this, zm0Var, false);
                                chatActivityEnterView.O1 = c;
                                c.s(cm.M(22.0f));
                                hn0 c2 = chatActivityEnterView.N1.c(this, zm0Var, false);
                                chatActivityEnterView.P1 = c2;
                                c2.s(cm.M(22.0f));
                            }
                        }
                        while (i3 < 2) {
                            float f8 = i3 == 0 ? i : i2;
                            if (f8 <= f4) {
                                f2 = f7;
                            } else {
                                if (i3 == 0) {
                                    rectF = cm.P;
                                    f2 = f7;
                                    rectF.set(f4, height - cm.M(f), cm.M(f), height);
                                } else {
                                    f2 = f7;
                                    rectF = cm.P;
                                    rectF.set(cm.M(48.0f), min, width, height);
                                }
                                float U1 = cm.U1(0.92f, f5, f8);
                                canvas.save();
                                canvas.scale(U1, U1, rectF.centerX(), height - (cm.M(f) / 2.0f));
                                hn0 hn0Var2 = i3 == 0 ? chatActivityEnterView.O1 : chatActivityEnterView.P1;
                                if (hn0Var2 != null) {
                                    hn0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    hn0Var2.setAlpha((int) (f8 * 255.0f));
                                    hn0Var2.draw(canvas);
                                } else {
                                    paint.setColor(j6c.p1(f8, chatActivityEnterView.L0(j6c.De)));
                                    canvas.drawRoundRect(rectF, cm.M(f2), cm.M(f2), paint);
                                }
                                canvas.restore();
                            }
                            i3++;
                            f7 = f2;
                            f4 = 0.0f;
                            f5 = 1.0f;
                        }
                    }
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                if (motionEvent.getAction() != 10) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    for (int i = 0; i < getChildCount(); i++) {
                        View childAt = getChildAt(i);
                        if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f) {
                            float x2 = childAt.getX() + childAt.getWidth();
                            if (x >= (childAt == this.b.N0 ? x2 - r6.l() : childAt.getX()) && x < x2 && y >= childAt.getY() && y < childAt.getY() + childAt.getHeight()) {
                            }
                        }
                    }
                    return false;
                }
                return super.dispatchHoverEvent(motionEvent);
            default:
                return super.dispatchHoverEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                ex1 ex1Var = chatActivityEnterView.o0;
                return (ex1Var == null || ex1Var.getVisibility() != 0) ? super.dispatchTouchEvent(motionEvent) : chatActivityEnterView.o0.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                float f = ChatActivityEnterView.j9;
                if (!chatActivityEnterView.N || chatActivityEnterView.h9 == 2) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(final Canvas canvas, final View view, final long j) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 1:
                if (view != null && view == chatActivityEnterView.I0) {
                    return chatActivityEnterView.x0(canvas, new qvc() { // from class: wy1
                        @Override // qvc
                        public final Object run() {
                            return vy1.this.a(canvas, view, j);
                        }
                    });
                }
                if (chatActivityEnterView.m6 && view == chatActivityEnterView.i1) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == chatActivityEnterView.N0 && chatActivityEnterView.l0) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 3:
                return !this.b.M1 && super.hasOverlappingRendering();
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                HashMap hashMap = this.b.F0;
                if (!hashMap.isEmpty()) {
                    for (int i5 = 0; i5 < getChildCount(); i5++) {
                        View childAt = getChildAt(i5);
                        Float f = (Float) hashMap.get(childAt);
                        if (f != null) {
                            childAt.setTranslationX(f.floatValue() - childAt.getLeft());
                            childAt.animate().translationX(0.0f).setDuration(150L).setInterpolator(i83.f).start();
                        }
                    }
                    hashMap.clear();
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        i83 i83Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(cm.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                ef4 ef4Var = chatActivityEnterView.W8;
                float f = ef4Var.f;
                if (f > 0.0f) {
                    if (ef4Var.h) {
                        f = ef4Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        ef4Var.d = chatActivityEnterView.I0();
                        ef4Var.e = (byte) 0;
                        i83 i83Var2 = fe2.V;
                        if (chatActivityEnterView.I1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.I1 && (i83Var = chatActivityEnterView.J1) != null) {
                            i83Var2 = i83Var;
                        }
                        ef4Var.c = i83Var2;
                    }
                    ef4Var.a(f2);
                } else {
                    ef4Var.c(max);
                }
                chatActivityEnterView.T();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                setPivotX(i - cm.M(22.0f));
                setPivotY(i2 - cm.M(22.0f));
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                float f = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (!chatActivityEnterView.N || chatActivityEnterView.h9 == 2) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                this.b.I2(true);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
