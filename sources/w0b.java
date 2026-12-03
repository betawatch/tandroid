// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class w0b extends View implements otb {
    public v0b a;
    public final opa b;
    public int c;
    public an9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0b(Context context) {
        super(context);
        int i = lka.o() == 2 ? ds7.d3 : lka.o() == 1 ? 100 : 50;
        this.b = new opa((Object) this, (byte) 3);
        this.e = true;
        this.a = new v0b(i);
        a();
    }

    public void a() {
        v0b v0bVar = this.a;
        v0bVar.N = 100;
        v0bVar.L = true;
        v0bVar.G = true;
        v0bVar.J = true;
        v0bVar.H = true;
        v0bVar.r = (byte) 4;
        v0bVar.w = 0.98f;
        v0bVar.v = 0.98f;
        v0bVar.u = 0.98f;
        v0bVar.c();
    }

    public final void b(float f) {
        float f2 = f < 60.0f ? 5.0f : f < 180.0f ? 9.0f : 15.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        cja cjaVar = new cja(this, (byte) 9);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(cjaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(cjaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return ol.M(140.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        an9 an9Var = new an9(this, (byte) 9);
        this.d = an9Var;
        fc6.a(an9Var);
        boolean e = fc6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        an9 an9Var = this.d;
        if (an9Var == null || (hashSet = fc6.n) == null) {
            return;
        }
        hashSet.remove(an9Var);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.e) {
            if (this.f != null) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ds7.d4, 31);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            this.a.d(canvas2);
            if (this.f != null) {
                canvas2.save();
                this.n.reset();
                this.n.postTranslate(0.0f, (getHeight() + 1) - ol.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - ol.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, ol.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), ol.M(12.0f), this.f);
                canvas2.restore();
                canvas2.restore();
            }
            if (this.a.g) {
                return;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), ol.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-ol.M(15.0f), -ol.M(15.0f), ol.M(15.0f) + getMeasuredWidth(), ol.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        v0b v0bVar = this.a;
        if (z == v0bVar.g) {
            return;
        }
        v0bVar.g = z;
        if (z) {
            v0bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            u0b u0bVar = (u0b) this.a.n.get(i);
            u0bVar.a = (System.currentTimeMillis() - this.a.Q) + u0bVar.a;
        }
        invalidate();
    }

    @Override // otb
    public final void updateColors() {
        opa opaVar = this.b;
        removeCallbacks(opaVar);
        postDelayed(opaVar, 150L);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
