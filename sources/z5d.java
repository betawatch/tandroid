// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z5d extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ a6d f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5d(a6d a6dVar, Context context) {
        super(context);
        this.f = a6dVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new tj((byte) 20));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a6d a6dVar = this.f;
        e7d e7dVar = a6dVar.r;
        e7d e7dVar2 = a6dVar.s;
        e7dVar.setPivotX(e7dVar2.getMeasuredWidth());
        e7dVar.setPivotY(e7dVar2.getMeasuredHeight());
        e7dVar.setTranslationX((1.0f / getScaleX()) * (-cm.M(4.0f)) * a6dVar.w);
        e7dVar.setTranslationY((1.0f / getScaleY()) * (-cm.M(4.0f)) * a6dVar.w);
        e7dVar.setRoundCorners((1.0f / getScaleY()) * cm.M(8.0f) * a6dVar.w);
        e7dVar.setScaleX(((1.0f - a6dVar.w) * 0.6f) + 0.4f);
        e7dVar.setScaleY(((1.0f - a6dVar.w) * 0.6f) + 0.4f);
        e7dVar.setAlpha(Math.min(1.0f, 1.0f - a6dVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = cm.M(16.0f);
        this.c = cm.M(16.0f);
        this.d = cm.M(60.0f);
        this.e = cm.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a6d a6dVar = this.f;
        if (a6d.W || a6d.X == null) {
            return false;
        }
        cm.r(a6dVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    a6d a6dVar2 = this.f;
                    float f = rawX - a6dVar2.M;
                    float f2 = rawY - a6dVar2.N;
                    if (!a6dVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            a6dVar2 = this.f;
                            a6dVar2.O = true;
                            a6dVar2.M = rawX;
                            a6dVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (a6dVar2.O) {
                        WindowManager.LayoutParams layoutParams = a6dVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        a6dVar2.M = rawX;
                        a6dVar2.N = rawY;
                        cm.Q3(a6dVar2.c, a6dVar2.a, layoutParams);
                        return true;
                    }
                }
            }
            AnimatorSet animatorSet = this.f.S;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (motionEvent.getAction() == 1 && !this.f.O && System.currentTimeMillis() - this.f.P < 150) {
                Context context = getContext();
                if (context instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context.startActivity(intent);
                    } else {
                        i5d.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = cm.q;
                int i = point.x;
                int i2 = point.y + a6d.Z;
                float f5 = this.d;
                float f6 = this.e;
                a6d a6dVar3 = this.f;
                float left = a6dVar3.b.getLeft() + a6dVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                a6d a6dVar4 = this.f;
                float top = a6dVar4.b.getTop() + a6dVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    a6d a6dVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(a6dVar5.d.x, f7 - a6dVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    a6d a6dVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(a6dVar6.d.x, (i - a6dVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    a6d a6dVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(a6dVar7.d.y, f5 - a6dVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    a6d a6dVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(a6dVar8.d.y, (i2 - a6dVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(i83.f);
                this.f.S.start();
            }
            this.f.O = false;
            a6d.X.getClass();
            return true;
        }
        a6d a6dVar9 = this.f;
        a6dVar9.M = rawX;
        a6dVar9.N = rawY;
        a6dVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
