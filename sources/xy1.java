// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xy1 extends View implements xue {
    public LinearGradient H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public in0 a;
    public in0 b;
    public int c;
    public int d;
    public k25 e;
    public int f;
    public int h;
    public final Paint n;
    public LinearGradient r;
    public LinearGradient s;
    public ave w;
    public final Paint x;
    public LinearGradient y;

    public xy1(Context context) {
        super(context);
        this.n = new Paint();
        this.x = new Paint();
    }

    public final void a() {
        this.a.setBounds(0, 0, getMeasuredWidth(), this.c);
        this.b.setBounds(0, getMeasuredHeight() - this.d, getMeasuredWidth(), getMeasuredHeight());
        this.s = null;
        this.r = null;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.f));
    }

    public final LinearGradient b(boolean z) {
        int i = this.h;
        int p = im2.p(i, (Color.alpha(i) << 1) / 3);
        int p2 = im2.p(this.h, 0);
        return z ? new LinearGradient(0.0f, 0.0f, 0.0f, this.c, new int[]{i, p, p2}, new float[]{0.0f, 0.82f, 1.0f}, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, getMeasuredHeight() - this.d, 0.0f, getMeasuredHeight(), new int[]{p2, p, i}, new float[]{0.0f, 0.18f, 1.0f}, Shader.TileMode.CLAMP);
    }

    public final void c(bn0 bn0Var, en0 en0Var) {
        zm0 c = bn0Var.c(this, null, false);
        c.q(en0Var);
        in0 in0Var = new in0(c);
        this.a = in0Var;
        in0Var.b(-pm.M(30.0f), true);
        zm0 c2 = bn0Var.c(this, null, false);
        c2.q(en0Var);
        in0 in0Var2 = new in0(c2);
        this.b = in0Var2;
        in0Var2.b(pm.M(30.0f), true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (eve.h1(this.w)) {
            int u0 = eve.u0(eve.wa, this.w);
            int u02 = eve.u0(eve.xa, this.w);
            int measuredHeight = getMeasuredHeight();
            if (this.y == null || this.J != u0 || this.I != u02 || this.K != this.c || this.L != this.d || this.M != measuredHeight) {
                this.J = u0;
                this.I = u02;
                this.K = this.c;
                this.L = this.d;
                this.M = measuredHeight;
                ave aveVar = this.w;
                if (aveVar != null) {
                    aveVar.a();
                } else {
                    eve.I.o();
                }
                int[] iArr = {im2.p(im2.f(0.04f, im2.p(u0, jq7.d4), -16777216), Color.alpha(u0)), im2.p(im2.f(0.0224f, im2.p(u02, jq7.d4), -16777216), Color.alpha(u02)), im2.p(u02, 0)};
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.y = new LinearGradient(0.0f, 0.0f, 0.0f, Math.max(1, this.c), iArr, new float[]{0.0f, 0.557f, 1.0f}, tileMode);
                this.H = new LinearGradient(0.0f, measuredHeight, 0.0f, measuredHeight - Math.max(1, this.d), iArr, new float[]{0.0f, 0.557f, 1.0f}, tileMode);
            }
            int i = this.c;
            Paint paint2 = this.x;
            if (i > 0 && this.a.K > 0) {
                paint2.setShader(this.y);
                paint2.setAlpha(this.a.K);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), this.c, paint2);
            }
            if (this.d > 0) {
                paint2.setShader(this.H);
                paint2.setAlpha(jq7.d4);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, measuredHeight - this.d, getMeasuredWidth(), measuredHeight, paint2);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            this.a.draw(canvas2);
            this.b.draw(canvas2);
        }
        if (Color.alpha(this.h) != 0) {
            int i2 = this.c;
            Paint paint3 = this.n;
            if (i2 <= 0 || this.a.K <= 0) {
                paint = paint3;
            } else {
                LinearGradient linearGradient = this.r;
                if (linearGradient == null) {
                    linearGradient = b(true);
                    this.r = linearGradient;
                }
                paint3.setShader(linearGradient);
                paint3.setAlpha(this.a.K);
                paint = paint3;
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), this.c, paint);
            }
            if (this.d > 0) {
                LinearGradient linearGradient2 = this.s;
                if (linearGradient2 == null) {
                    linearGradient2 = b(false);
                    this.s = linearGradient2;
                }
                paint.setShader(linearGradient2);
                paint.setAlpha(jq7.d4);
                canvas.drawRect(0.0f, getMeasuredHeight() - this.d, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    public void setFadeHeightBottom(int i) {
        this.b.b(i, true);
    }

    public void setFadeHeightTop(int i) {
        this.a.b(-i, true);
    }

    public void setFadeTopAlpha(int i) {
        in0 in0Var = this.a;
        if (in0Var.K != i) {
            in0Var.K = i;
            invalidate();
        }
    }

    public void setFadeZoneBottom(int i) {
        if (this.d != i) {
            this.d = i;
            a();
            invalidate();
        }
    }

    public void setFadeZoneTop(int i) {
        if (this.c != i) {
            this.c = i;
            a();
            invalidate();
        }
    }

    public void setIgnoreFastWay(boolean z) {
        this.a.J = z;
        this.b.J = z;
    }

    public void setOverlayColor(int i) {
        if (this.h != i) {
            this.h = i;
            this.s = null;
            this.r = null;
            invalidate();
        }
    }

    public void setResourcesProvider(ave aveVar) {
        this.w = aveVar;
    }

    public void setup(bn0 bn0Var) {
        c(bn0Var, null);
    }

    public void setupColorKey(int i) {
        this.f = i;
        if (this.e == null) {
            k25 k25Var = new k25();
            this.e = k25Var;
            k25Var.a(eve.v0(null, i, false));
            k25 k25Var2 = this.e;
            setup(new bn0(k25Var2, k25Var2, k25Var2));
        }
    }

    @Override // xue
    public final void updateColors() {
        int i;
        k25 k25Var = this.e;
        if (k25Var == null || (i = this.f) == -1) {
            return;
        }
        k25Var.a(eve.v0(null, i, false));
        invalidate();
    }
}
