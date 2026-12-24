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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xyc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ yyc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xyc(yyc yycVar, Context context) {
        super(context);
        this.f = yycVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yyc yycVar = this.f;
        c0d c0dVar = yycVar.r;
        c0d c0dVar2 = yycVar.s;
        c0dVar.setPivotX(c0dVar2.getMeasuredWidth());
        c0dVar.setPivotY(c0dVar2.getMeasuredHeight());
        c0dVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * yycVar.w);
        c0dVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * yycVar.w);
        c0dVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * yycVar.w);
        c0dVar.setScaleX(((1.0f - yycVar.w) * 0.6f) + 0.4f);
        c0dVar.setScaleY(((1.0f - yycVar.w) * 0.6f) + 0.4f);
        c0dVar.setAlpha(Math.min(1.0f, 1.0f - yycVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = bm.M(16.0f);
        this.c = bm.M(16.0f);
        this.d = bm.M(60.0f);
        this.e = bm.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yyc yycVar = this.f;
        if (yyc.T || yyc.U == null) {
            return false;
        }
        bm.r(yycVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    yyc yycVar2 = this.f;
                    float f = rawX - yycVar2.J;
                    float f2 = rawY - yycVar2.K;
                    if (!yycVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            yycVar2 = this.f;
                            yycVar2.L = true;
                            yycVar2.J = rawX;
                            yycVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (yycVar2.L) {
                        WindowManager.LayoutParams layoutParams = yycVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        yycVar2.J = rawX;
                        yycVar2.K = rawY;
                        bm.R3(yycVar2.c, yycVar2.a, layoutParams);
                        return true;
                    }
                }
            }
            AnimatorSet animatorSet = this.f.P;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (motionEvent.getAction() == 1 && !this.f.L && System.currentTimeMillis() - this.f.M < 150) {
                Context context = getContext();
                if (context instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context.startActivity(intent);
                    } else {
                        hyc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = bm.q;
                int i = point.x;
                int i2 = point.y + yyc.W;
                float f5 = this.d;
                float f6 = this.e;
                yyc yycVar3 = this.f;
                float left = yycVar3.b.getLeft() + yycVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                yyc yycVar4 = this.f;
                float top = yycVar4.b.getTop() + yycVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    yyc yycVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(yycVar5.d.x, f7 - yycVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    yyc yycVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yycVar6.d.x, (i - yycVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    yyc yycVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(yycVar7.d.y, f5 - yycVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    yyc yycVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(yycVar8.d.y, (i2 - yycVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(a73.f);
                this.f.P.start();
            }
            this.f.L = false;
            yyc.U.getClass();
            return true;
        }
        yyc yycVar9 = this.f;
        yycVar9.J = rawX;
        yycVar9.K = rawY;
        yycVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
