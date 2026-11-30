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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vnc extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ wnc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnc(wnc wncVar, Context context) {
        super(context);
        this.f = wncVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new xi((byte) 22));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wnc wncVar = this.f;
        apc apcVar = wncVar.r;
        apc apcVar2 = wncVar.s;
        apcVar.setPivotX(apcVar2.getMeasuredWidth());
        apcVar.setPivotY(apcVar2.getMeasuredHeight());
        apcVar.setTranslationX((1.0f / getScaleX()) * (-gl.M(4.0f)) * wncVar.w);
        apcVar.setTranslationY((1.0f / getScaleY()) * (-gl.M(4.0f)) * wncVar.w);
        apcVar.setRoundCorners((1.0f / getScaleY()) * gl.M(8.0f) * wncVar.w);
        apcVar.setScaleX(((1.0f - wncVar.w) * 0.6f) + 0.4f);
        apcVar.setScaleY(((1.0f - wncVar.w) * 0.6f) + 0.4f);
        apcVar.setAlpha(Math.min(1.0f, 1.0f - wncVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = gl.M(16.0f);
        this.c = gl.M(16.0f);
        this.d = gl.M(60.0f);
        this.e = gl.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wnc wncVar = this.f;
        if (wnc.T || wnc.U == null) {
            return false;
        }
        gl.r(wncVar.O);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    wnc wncVar2 = this.f;
                    float f = rawX - wncVar2.J;
                    float f2 = rawY - wncVar2.K;
                    if (!wncVar2.L) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            wncVar2 = this.f;
                            wncVar2.L = true;
                            wncVar2.J = rawX;
                            wncVar2.K = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (wncVar2.L) {
                        WindowManager.LayoutParams layoutParams = wncVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        wncVar2.J = rawX;
                        wncVar2.K = rawY;
                        gl.O3(wncVar2.c, wncVar2.a, layoutParams);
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
                        enc.n((Activity) context, this.f.N);
                    }
                }
                this.f.L = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = gl.q;
                int i = point.x;
                int i2 = point.y + wnc.W;
                float f5 = this.d;
                float f6 = this.e;
                wnc wncVar3 = this.f;
                float left = wncVar3.b.getLeft() + wncVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                wnc wncVar4 = this.f;
                float top = wncVar4.b.getTop() + wncVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.P = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    wnc wncVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(wncVar5.d.x, f7 - wncVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    wnc wncVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(wncVar6.d.x, (i - wncVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.Q);
                    this.f.P.playTogether(ofFloat2);
                }
                if (top < f5) {
                    wnc wncVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(wncVar7.d.y, f5 - wncVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    wnc wncVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(wncVar8.d.y, (i2 - wncVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.R);
                    this.f.P.playTogether(ofFloat4);
                }
                this.f.P.setDuration(150L).setInterpolator(t43.f);
                this.f.P.start();
            }
            this.f.L = false;
            wnc.U.getClass();
            return true;
        }
        wnc wncVar9 = this.f;
        wncVar9.J = rawX;
        wncVar9.K = rawY;
        wncVar9.M = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.P;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
