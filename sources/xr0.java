// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xr0 extends View {
    public final RectF H;
    public final RectF I;
    public final v61 J;
    public final RectF K;
    public final RectF L;
    public final v61 M;
    public final long N;
    public boolean O;
    public final hn P;
    public boolean Q;
    public final hn R;
    public boolean S;
    public final hn T;
    public final y2c U;
    public final y2c V;
    public final re3 W;
    public final Paint a;
    public y2c a0;
    public final Paint b;
    public Drawable b0;
    public final Paint c;
    public Drawable c0;
    private final Path d;
    public RenderNode d0;
    public final Paint e;
    public final a00 e0;
    private final Path f;
    public Runnable f0;
    public Runnable g0;
    public final RectF h;
    public Runnable h0;
    public Object i0;
    public WebView j0;
    public int k0;
    public final RectF n;
    public final v61 r;
    public final RectF s;
    public final RectF w;
    public final v61 x;
    public final RectF y;

    public xr0(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Path();
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Path path = new Path();
        this.f = path;
        this.h = new RectF();
        this.n = new RectF();
        this.r = new v61((View) null);
        this.s = new RectF();
        this.w = new RectF();
        this.x = new v61(this);
        this.y = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new v61(this);
        this.K = new RectF();
        this.L = new RectF();
        this.M = new v61(this);
        i83 i83Var = i83.h;
        this.P = new hn(this, 0L, 320L, i83Var);
        this.Q = true;
        this.R = new hn(this, 0L, 420L, i83Var);
        this.S = false;
        this.T = new hn(this, 0L, 420L, i83Var);
        this.W = new re3((byte) 12);
        this.e0 = new a00(this, (byte) 23);
        this.N = System.currentTimeMillis();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.U = new y2c(on6.M0(2131753050, null), 13.0f, cm.o());
        this.V = new y2c(on6.M0(2131753049, null), 13.0f, cm.o());
        paint2.setPathEffect(new CornerPathEffect(cm.M(1.0f)));
        path.rewind();
        path.moveTo(-cm.O(1.33f), cm.O(0.16f));
        path.lineTo(-cm.O(1.33f), -cm.O(3.5f));
        path.lineTo(cm.O(1.33f), -cm.O(3.5f));
        path.lineTo(cm.O(1.33f), cm.O(0.16f));
        path.lineTo(cm.O(3.5f), cm.O(0.16f));
        path.lineTo(0.0f, cm.O(3.5f));
        path.lineTo(-cm.O(3.5f), cm.O(0.16f));
        path.close();
    }

    public final v61 a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.r : this.M : this.J : this.x;
    }

    public final int b(MotionEvent motionEvent) {
        if (this.w.contains(motionEvent.getX(), motionEvent.getY())) {
            return 1;
        }
        if (this.I.contains(motionEvent.getX(), motionEvent.getY())) {
            return 2;
        }
        return this.L.contains(motionEvent.getX(), motionEvent.getY()) ? 3 : 0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        float f2;
        float f3;
        WebView webView;
        super.onDraw(canvas);
        Paint paint = this.b;
        paint.setColor(-1);
        Paint paint2 = this.c;
        paint2.setColor(-1);
        paint2.setStrokeWidth(cm.M(2.0f));
        this.d.rewind();
        float width = getWidth();
        RectF rectF = this.h;
        float M2 = (width - rectF.right) - cm.M(79.66f);
        float M3 = rectF.top + cm.M(8.0f);
        float width2 = (getWidth() - rectF.right) - cm.M(8.0f);
        float M4 = rectF.top + cm.M(38.0f);
        RectF rectF2 = this.y;
        rectF2.set(M2, M3, width2, M4);
        float f4 = rectF2.left;
        float f5 = rectF2.top;
        float centerX = rectF2.centerX();
        float f6 = rectF2.bottom;
        RectF rectF3 = this.H;
        rectF3.set(f4, f5, centerX, f6);
        this.I.set(rectF3.left - cm.M(8.0f), rectF3.top - cm.M(8.0f), rectF3.right, rectF3.bottom + cm.M(8.0f));
        float centerX2 = rectF2.centerX();
        float f7 = rectF2.top;
        float f8 = rectF2.right;
        float f9 = rectF2.bottom;
        RectF rectF4 = this.K;
        rectF4.set(centerX2, f7, f8, f9);
        this.L.set(rectF4.left, rectF4.top - cm.M(8.0f), rectF4.right + cm.M(8.0f), rectF4.bottom + cm.M(8.0f));
        Path path = this.d;
        float M5 = cm.M(15.0f);
        float M6 = cm.M(15.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, M5, M6, direction);
        float d = this.P.d(this.O);
        float d2 = this.R.d(this.Q);
        float M7 = (rectF2.left - cm.M(18.0f)) - (rectF.left + cm.M(38.0f));
        y2c y2cVar = this.a0;
        if (y2cVar == null) {
            f = 38.0f;
            M = 0.0f;
        } else {
            f = 38.0f;
            M = y2cVar.c + cm.M(this.b0 != null ? 30.0f : 12.0f);
        }
        float min = Math.min(M7, M);
        float U1 = cm.U1(cm.U1(this.V.c, this.U.c, d) + cm.M(12.0f), min, d2);
        float M8 = rectF.left + cm.M(8.0f);
        float M9 = rectF.top + cm.M(8.0f);
        float M10 = rectF.left + cm.M(f) + U1;
        float M11 = rectF.top + cm.M(f);
        RectF rectF5 = this.n;
        rectF5.set(M8, M9, M10, M11);
        float f10 = rectF5.left;
        float f11 = rectF5.bottom;
        RectF rectF6 = this.s;
        rectF6.set(f10, rectF5.top, cm.M(30.0f) + f10, f11);
        RectF rectF7 = this.w;
        rectF7.set(rectF6);
        rectF7.right = cm.U1(rectF5.right, rectF6.left + cm.M(30.0f), d2);
        rectF7.inset(-cm.M(8.0f), -cm.M(8.0f));
        this.d.addRoundRect(rectF5, cm.M(15.0f), cm.M(15.0f), direction);
        Object obj = this.i0;
        Paint paint3 = this.a;
        if (obj == null || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || !((webView = this.j0) == null || webView.getLayerType() == 2)) {
            paint3.setColor(j6c.p1(0.35f, -16777216));
            canvas.drawPath(this.d, paint3);
        } else {
            if (this.d0 == null) {
                RenderNode renderNode = new RenderNode("bot_fullscreen_blur");
                this.d0 = renderNode;
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(cm.M(18.0f), cm.M(18.0f), Shader.TileMode.CLAMP));
            }
            RenderNode f12 = pn0.f(this.i0);
            this.d0.setPosition(0, 0, y40.d(16.0f, f12.getWidth(), 1), Math.max(1, (int) Math.min(rectF.top + cm.M(46.0f), f12.getHeight())));
            RecordingCanvas beginRecording = this.d0.beginRecording();
            beginRecording.translate(-cm.M(8.0f), 0.0f);
            beginRecording.drawRenderNode(f12);
            this.d0.endRecording();
            canvas.save();
            canvas.clipPath(this.d);
            canvas.save();
            canvas.translate(cm.M(8.0f), 0.0f);
            canvas.drawRenderNode(this.d0);
            canvas.restore();
            paint3.setColor(j6c.p1(0.22f, -16777216));
            canvas.drawPaint(paint3);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(rectF6.centerX(), rectF6.centerY());
        v61 v61Var = this.x;
        float a = v61Var.a(0.1f);
        canvas.scale(a, a);
        canvas.translate((-cm.M(6.5f)) * d, 0.0f);
        float U12 = cm.U1(cm.M(4.66f), cm.M(5.5f), d);
        float f13 = -U12;
        canvas.drawLine(cm.U1(f13, 0.0f, d), cm.U1(f13, 0.0f, d), U12, U12, paint2);
        canvas.drawLine(cm.U1(f13, 0.0f, d), cm.U1(U12, 0.0f, d), U12, f13, paint2);
        if (d > 0.0f) {
            canvas.drawLine(0.0f, 0.0f, cm.M(11.6f) * d, 0.0f, paint2);
        }
        canvas.restore();
        Canvas canvas2 = canvas;
        canvas2.saveLayerAlpha((rectF5.left + cm.M(30.0f)) - cm.M(10.0f), rectF5.top, rectF5.right, rectF5.bottom, v18.d4, 31);
        if (d2 <= 0.0f || this.a0 == null) {
            f2 = d2;
            f3 = 1.0f;
        } else {
            canvas2.save();
            canvas2.translate(le9.e(1.0f, d2, min, rectF5.left + cm.M(30.0f)), rectF5.centerY());
            y2c y2cVar2 = this.a0;
            y2cVar2.p = ((rectF5.right - cm.M(this.b0 != null ? 30.0f : 12.0f)) - (rectF5.left + cm.M(30.0f))) + 2.0f;
            f3 = 1.0f;
            y2cVar2.c(0.0f, 0.0f, d2, -1, canvas);
            f2 = d2;
            canvas2 = canvas;
            canvas2.translate(this.a0.j() + cm.M(5.0f), 0.0f);
            int M12 = cm.M(16.0f);
            Drawable drawable = this.b0;
            if (drawable != null) {
                drawable.setBounds(0, (-M12) / 2, M12, M12 / 2);
                this.b0.setAlpha((int) (75.0f * f2));
                this.b0.draw(canvas2);
            }
            Drawable drawable2 = this.c0;
            if (drawable2 != null) {
                drawable2.setBounds(0, (-M12) / 2, M12, M12 / 2);
                this.c0.setAlpha((int) (255.0f * f2));
                this.c0.draw(canvas2);
            }
            RectF rectF8 = cm.P;
            rectF8.set((rectF5.left + cm.M(30.0f)) - cm.M(10.0f), rectF5.top, rectF5.left + cm.M(30.0f), rectF5.bottom);
            this.W.n(canvas2, rectF8, 2, 1.0f);
            canvas2.restore();
        }
        if (f2 < f3) {
            canvas2.save();
            float a2 = v61Var.a(0.1f);
            canvas2.scale(a2, a2, rectF6.centerX(), rectF6.centerY());
            float f14 = f3 - d;
            if (f14 > 0.0f) {
                this.V.c(((rectF6.left + cm.M(30.0f)) - (cm.M(12.0f) * d)) + (cm.M(32.0f) * f2), rectF6.centerY(), (f3 - f2) * f14, -1, canvas);
            }
            if (d > 0.0f) {
                this.U.c((cm.M(12.0f) * f14) + rectF6.left + cm.M(30.0f) + (cm.M(32.0f) * f2), rectF6.centerY(), (f3 - f2) * d, -1, canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        canvas2.restore();
        canvas2.save();
        canvas2.translate(rectF3.centerX() + cm.M(2.0f), rectF3.centerY());
        float a3 = this.J.a(0.1f);
        canvas2.scale(a3, a3);
        float M13 = cm.M(6.0f);
        float M14 = cm.M(3.0f);
        float f15 = -M14;
        canvas2.drawLine(-M13, f15, 0.0f, M14, paint2);
        canvas.drawLine(0.0f, M14, M13, f15, paint2);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF4.centerX() + cm.M(f3), rectF4.centerY());
        float a4 = this.M.a(0.1f);
        canvas.scale(a4, a4);
        canvas.drawCircle(0.0f, -cm.M(5.0f), cm.M(1.66f), paint);
        canvas.drawCircle(0.0f, 0.0f, cm.M(1.66f), paint);
        canvas.drawCircle(0.0f, cm.M(5.0f), cm.M(1.66f), paint);
        float d3 = this.T.d(this.S);
        if (d3 > 0.0f) {
            canvas.translate(-cm.O(8.166f), cm.O(3.5f));
            float f16 = (d3 * 0.5f) + 0.5f;
            canvas.scale(f16, f16);
            int p1 = j6c.p1(0.4f, -1);
            Paint paint4 = this.e;
            paint4.setColor(p1);
            canvas.drawPath(this.f, paint4);
            float currentTimeMillis = ((System.currentTimeMillis() - this.N) % 450) / 450.0f;
            float f17 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-cm.M(5.0f), cm.U1(-cm.O(3.5f), cm.O(3.5f), currentTimeMillis), cm.M(5.0f), cm.U1(-cm.O(3.5f), cm.O(3.5f), f17));
            paint4.setColor(j6c.p1(f3, -1));
            canvas.drawPath(this.f, paint4);
            canvas.restore();
            if (f17 > f3) {
                canvas.save();
                canvas.clipRect(-cm.M(5.0f), cm.U1(-cm.O(3.5f), cm.O(3.5f), 0.0f), cm.M(5.0f), cm.U1(-cm.O(3.5f), cm.O(3.5f), f17 - f3));
                paint4.setColor(j6c.p1(f3, -1));
                canvas.drawPath(this.f, paint4);
                canvas.restore();
            }
            invalidate();
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        if (motionEvent.getAction() == 0) {
            a(this.k0).c(false);
            int b = b(motionEvent);
            this.k0 = b;
            a(b).c(true);
        } else if (motionEvent.getAction() == 2) {
            if (b(motionEvent) != this.k0) {
                this.k0 = 0;
                a(0).c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            int i = this.k0;
            if (i == 1 && (runnable3 = this.f0) != null) {
                runnable3.run();
            } else if (i == 2 && (runnable2 = this.g0) != null) {
                runnable2.run();
            } else if (i == 3 && (runnable = this.h0) != null) {
                runnable.run();
            }
            a(this.k0).c(false);
            this.k0 = 0;
        } else if (motionEvent.getAction() == 3) {
            a(this.k0).c(false);
            this.k0 = 0;
        }
        return this.k0 != 0;
    }

    public void setBack(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setDownloading(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        invalidate();
    }

    public void setInsets(RectF rectF) {
        this.h.set(rectF);
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.f0 = runnable;
    }

    public void setOnCollapseClickListener(Runnable runnable) {
        this.g0 = runnable;
    }

    public void setOnMenuClickListener(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setParentRenderNode(Object obj) {
        this.i0 = obj;
    }

    public void setWebView(WebView webView) {
        this.j0 = webView;
    }

    public void setInsets(Rect rect) {
        this.h.set(rect);
    }
}
