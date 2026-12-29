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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zlf extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final /* synthetic */ amf f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlf(amf amfVar, Context context) {
        super(context);
        this.f = amfVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new hk((byte) 25));
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        amf amfVar = this.f;
        enf enfVar = amfVar.r;
        enf enfVar2 = amfVar.s;
        enfVar.setPivotX(enfVar2.getMeasuredWidth());
        enfVar.setPivotY(enfVar2.getMeasuredHeight());
        enfVar.setTranslationX((1.0f / getScaleX()) * (-nm.M(4.0f)) * amfVar.w);
        enfVar.setTranslationY((1.0f / getScaleY()) * (-nm.M(4.0f)) * amfVar.w);
        enfVar.setRoundCorners((1.0f / getScaleY()) * nm.M(8.0f) * amfVar.w);
        enfVar.setScaleX(((1.0f - amfVar.w) * 0.6f) + 0.4f);
        enfVar.setScaleY(((1.0f - amfVar.w) * 0.6f) + 0.4f);
        enfVar.setAlpha(Math.min(1.0f, 1.0f - amfVar.w));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = nm.M(16.0f);
        this.c = nm.M(16.0f);
        this.d = nm.M(60.0f);
        this.e = nm.M(16.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        if (r4 != 3) goto L61;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        amf amfVar = this.f;
        if (amf.W || amf.X == null) {
            return false;
        }
        nm.r(amfVar.R);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ViewParent parent = getParent();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    amf amfVar2 = this.f;
                    float f = rawX - amfVar2.M;
                    float f2 = rawY - amfVar2.N;
                    if (!amfVar2.O) {
                        float f3 = (f2 * f2) + (f * f);
                        float f4 = this.a;
                        if (f3 > f4 * f4) {
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            amfVar2 = this.f;
                            amfVar2.O = true;
                            amfVar2.M = rawX;
                            amfVar2.N = rawY;
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                    }
                    if (amfVar2.O) {
                        WindowManager.LayoutParams layoutParams = amfVar2.d;
                        layoutParams.x = (int) (layoutParams.x + f);
                        layoutParams.y = (int) (layoutParams.y + f2);
                        amfVar2.M = rawX;
                        amfVar2.N = rawY;
                        nm.S3(amfVar2.c, amfVar2.a, layoutParams);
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
                        jlf.n((Activity) context, this.f.Q);
                    }
                }
                this.f.O = false;
                return false;
            }
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                Point point = nm.q;
                int i = point.x;
                int i2 = point.y + amf.Z;
                float f5 = this.d;
                float f6 = this.e;
                amf amfVar3 = this.f;
                float left = amfVar3.b.getLeft() + amfVar3.d.x;
                float measuredWidth = this.f.b.getMeasuredWidth() + left;
                amf amfVar4 = this.f;
                float top = amfVar4.b.getTop() + amfVar4.d.y;
                float measuredHeight = this.f.b.getMeasuredHeight() + top;
                this.f.S = new AnimatorSet();
                float f7 = this.b;
                if (left < f7) {
                    amf amfVar5 = this.f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(amfVar5.d.x, f7 - amfVar5.b.getLeft());
                    ofFloat.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat);
                } else if (measuredWidth > i - this.c) {
                    amf amfVar6 = this.f;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(amfVar6.d.x, (i - amfVar6.b.getRight()) - this.c);
                    ofFloat2.addUpdateListener(this.f.T);
                    this.f.S.playTogether(ofFloat2);
                }
                if (top < f5) {
                    amf amfVar7 = this.f;
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(amfVar7.d.y, f5 - amfVar7.b.getTop());
                    ofFloat3.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat3);
                } else if (measuredHeight > i2 - f6) {
                    amf amfVar8 = this.f;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(amfVar8.d.y, (i2 - amfVar8.b.getMeasuredHeight()) - f6);
                    ofFloat4.addUpdateListener(this.f.U);
                    this.f.S.playTogether(ofFloat4);
                }
                this.f.S.setDuration(150L).setInterpolator(i63.f);
                this.f.S.start();
            }
            this.f.O = false;
            amf.X.getClass();
            return true;
        }
        amf amfVar9 = this.f;
        amfVar9.M = rawX;
        amfVar9.N = rawY;
        amfVar9.P = System.currentTimeMillis();
        AnimatorSet animatorSet2 = this.f.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        return true;
    }
}
