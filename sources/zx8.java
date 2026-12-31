// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zx8 extends wf0 implements qo5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public vx8 S;
    public final /* synthetic */ ey8 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx8(ey8 ey8Var, Context context, int i, Paint paint) {
        super(context);
        this.T = ey8Var;
        this.K = pm.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(ey8Var.p1);
    }

    @Override // qo5
    public final void a(vx8 vx8Var) {
        this.S = vx8Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ey8 ey8Var = this.T;
        if (ey8Var.k1) {
            ey8Var.invalidate();
        }
        vx8 vx8Var = this.S;
        if (vx8Var != null) {
            vx8Var.run();
        }
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        ey8 ey8Var = this.T;
        float[] fArr = ey8Var.S0;
        ArrayList arrayList = ey8Var.f1;
        RectF rectF = ey8Var.R0;
        mj8 mj8Var = ey8Var.l1;
        if (mj8Var == null || !mj8Var.n) {
            if (this.L != null) {
                int k = ey8Var.H0.k(this.Q);
                if (ey8Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? s == null || (this.P && (!(s instanceof tn) || ((tn) s).d[4] <= 0)) : ((Float) arrayList.get(k)).floatValue() < 1.0f) {
                    if (this.O < 0) {
                        this.O = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.O;
                        long j2 = this.P ? 250L : 750L;
                        if (currentTimeMillis <= 250 + j2 && currentTimeMillis > j2) {
                            this.L.E = t43.f.getInterpolation((currentTimeMillis - j2) / 250.0f);
                        }
                    }
                    if (ey8Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                } else if (this.M == null) {
                    RadialProgress2 radialProgress2 = this.L;
                    if ((radialProgress2.c ? radialProgress2.j : radialProgress2.i).w < 1.0f) {
                        radialProgress2.n(true, 1.0f);
                        j = 100;
                    }
                    this.N = this.L.E;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setStartDelay(j);
                    this.M.setDuration((long) (this.N * 250.0f));
                    this.M.setInterpolator(t43.f);
                    this.M.addUpdateListener(new gv8(this, (byte) 3));
                    this.M.addListener(new so(this, k, (byte) 7));
                    this.M.start();
                }
                int i = ey8Var.q1;
                Paint paint = this.R;
                if (i == 0 && ey8Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == ey8Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = ey8Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    ey8Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = ey8Var.q1;
                        fArr[i2 + 4] = ey8Var.r1;
                    }
                    ey8Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(ey8Var.Q0, paint);
                }
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.L;
            if (radialProgress22 == null || radialProgress22.E <= 0.0f) {
                return;
            }
            radialProgress22.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.L != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + (this.T.D0.getOccupyStatusBar() ? pm.m : 0);
            int N = pm.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i5 = this.K;
            int i6 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i5) / 2, qp8.h(i6, i5, 2, currentActionBarHeight), (i + i5) / 2, ((i6 + i5) / 2) + currentActionBarHeight);
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        vx8 vx8Var = this.S;
        if (vx8Var != null) {
            vx8Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        vx8 vx8Var = this.S;
        if (vx8Var != null) {
            vx8Var.run();
        }
    }
}
