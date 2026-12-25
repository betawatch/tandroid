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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y6d extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ z6d f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6d(z6d z6dVar, Context context) {
        super(context);
        this.f = z6dVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new tk((byte) 20));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z6d z6dVar = this.f;
        f8d f8dVar = z6dVar.r;
        f8d f8dVar2 = z6dVar.s;
        f8dVar.setPivotX(f8dVar2.getMeasuredWidth());
        f8dVar.setPivotY(f8dVar2.getMeasuredHeight());
        f8dVar.setTranslationX((1.0f / getScaleX()) * (-cn.M(4.0f)) * z6dVar.w);
        f8dVar.setTranslationY((1.0f / getScaleY()) * (-cn.M(4.0f)) * z6dVar.w);
        f8dVar.setRoundCorners((1.0f / getScaleY()) * cn.M(8.0f) * z6dVar.w);
        f8dVar.setScaleX(((1.0f - z6dVar.w) * 0.6f) + 0.4f);
        f8dVar.setScaleY(((1.0f - z6dVar.w) * 0.6f) + 0.4f);
        f8dVar.setAlpha(Math.min(1.0f, 1.0f - z6dVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = cn.M(16.0f);
        this.c = cn.M(16.0f);
        this.d = cn.M(60.0f);
        this.e = cn.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z6d z6dVar = this.f;
        if (z6d.W || z6d.X == null) {
            return false;
        }
        cn.r(z6dVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    z6d z6dVar2 = this.f;
                    float f = rawX - z6dVar2.M;
                    float f2 = rawY - z6dVar2.N;
                    if (!z6dVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            z6dVar2 = this.f;
                            z6dVar2.O = true;
                            z6dVar2.M = rawX;
                            z6dVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (z6dVar2.O) {
                        WindowManager.LayoutParams layoutParams = z6dVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        z6dVar2.M = rawX;
                        z6dVar2.N = rawY;
                        cn.R3(z6dVar2.c, z6dVar2.a, layoutParams);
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
                        h6d.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = cn.q;
                int i = point.x;
                int i2 = point.y + z6d.Z;
                float f5 = this.d;
                float f6 = this.e;
                z6d z6dVar3 = this.f;
                float left = z6dVar3.b.getLeft() + z6dVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                z6d z6dVar4 = this.f;
                float top = z6dVar4.b.getTop() + z6dVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    z6d z6dVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(z6dVar5.d.x, f7 - z6dVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    z6d z6dVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(z6dVar6.d.x, (i - z6dVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    z6d z6dVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(z6dVar7.d.y, f5 - z6dVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    z6d z6dVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(z6dVar8.d.y, (i2 - z6dVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(k93.f);
                this.f.S.start();
            }
            this.f.O = false;
            z6d.X.getClass();
            return true;
        }
        z6d z6dVar9 = this.f;
        z6dVar9.M = rawX;
        z6dVar9.N = rawY;
        z6dVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
