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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ws0 extends View {
    public final RectF H;
    public final RectF I;
    public final t71 J;
    public final RectF K;
    public final RectF L;
    public final t71 M;
    public final long N;
    public boolean O;
    public final io P;
    public boolean Q;
    public final io R;
    public boolean S;
    public final io T;
    public final t3c U;
    public final t3c V;
    public final z63 W;
    public final Paint a;
    public t3c a0;
    public final Paint b;
    public Drawable b0;
    public final Paint c;
    public Drawable c0;
    private final Path d;
    public RenderNode d0;
    public final Paint e;
    public final h00 e0;
    private final Path f;
    public Runnable f0;
    public Runnable g0;
    public final RectF h;
    public Runnable h0;
    public Object i0;
    public WebView j0;
    public int k0;
    public final RectF n;
    public final t71 r;
    public final RectF s;
    public final RectF w;
    public final t71 x;
    public final RectF y;

    public ws0(Context context) {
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
        this.r = new t71((View) null);
        this.s = new RectF();
        this.w = new RectF();
        this.x = new t71(this);
        this.y = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new t71(this);
        this.K = new RectF();
        this.L = new RectF();
        this.M = new t71(this);
        k93 k93Var = k93.h;
        this.P = new io(this, 0L, 320L, k93Var);
        this.Q = true;
        this.R = new io(this, 0L, 420L, k93Var);
        this.S = false;
        this.T = new io(this, 0L, 420L, k93Var);
        this.W = new z63((byte) 13);
        this.e0 = new h00(this, (byte) 25);
        this.N = System.currentTimeMillis();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.U = new t3c(uo6.M0(2131753018, null), 13.0f, cn.o());
        this.V = new t3c(uo6.M0(2131753017, null), 13.0f, cn.o());
        paint2.setPathEffect(new CornerPathEffect(cn.M(1.0f)));
        path.rewind();
        path.moveTo(-cn.O(1.33f), cn.O(0.16f));
        path.lineTo(-cn.O(1.33f), -cn.O(3.5f));
        path.lineTo(cn.O(1.33f), -cn.O(3.5f));
        path.lineTo(cn.O(1.33f), cn.O(0.16f));
        path.lineTo(cn.O(3.5f), cn.O(0.16f));
        path.lineTo(0.0f, cn.O(3.5f));
        path.lineTo(-cn.O(3.5f), cn.O(0.16f));
        path.close();
    }

    public final t71 a(int i) {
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
        paint2.setStrokeWidth(cn.M(2.0f));
        this.d.rewind();
        float width = getWidth();
        RectF rectF = this.h;
        float M2 = (width - rectF.right) - cn.M(79.66f);
        float M3 = rectF.top + cn.M(8.0f);
        float width2 = (getWidth() - rectF.right) - cn.M(8.0f);
        float M4 = rectF.top + cn.M(38.0f);
        RectF rectF2 = this.y;
        rectF2.set(M2, M3, width2, M4);
        float f4 = rectF2.left;
        float f5 = rectF2.top;
        float centerX = rectF2.centerX();
        float f6 = rectF2.bottom;
        RectF rectF3 = this.H;
        rectF3.set(f4, f5, centerX, f6);
        this.I.set(rectF3.left - cn.M(8.0f), rectF3.top - cn.M(8.0f), rectF3.right, rectF3.bottom + cn.M(8.0f));
        float centerX2 = rectF2.centerX();
        float f7 = rectF2.top;
        float f8 = rectF2.right;
        float f9 = rectF2.bottom;
        RectF rectF4 = this.K;
        rectF4.set(centerX2, f7, f8, f9);
        this.L.set(rectF4.left, rectF4.top - cn.M(8.0f), rectF4.right + cn.M(8.0f), rectF4.bottom + cn.M(8.0f));
        Path path = this.d;
        float M5 = cn.M(15.0f);
        float M6 = cn.M(15.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, M5, M6, direction);
        float e = this.P.e(this.O);
        float e2 = this.R.e(this.Q);
        float M7 = (rectF2.left - cn.M(18.0f)) - (rectF.left + cn.M(38.0f));
        t3c t3cVar = this.a0;
        if (t3cVar == null) {
            f = 38.0f;
            M = 0.0f;
        } else {
            f = 38.0f;
            M = t3cVar.c + cn.M(this.b0 != null ? 30.0f : 12.0f);
        }
        float min = Math.min(M7, M);
        float V1 = cn.V1(cn.V1(this.V.c, this.U.c, e) + cn.M(12.0f), min, e2);
        float M8 = rectF.left + cn.M(8.0f);
        float M9 = rectF.top + cn.M(8.0f);
        float M10 = rectF.left + cn.M(f) + V1;
        float M11 = rectF.top + cn.M(f);
        RectF rectF5 = this.n;
        rectF5.set(M8, M9, M10, M11);
        float f10 = rectF5.left;
        float f11 = rectF5.bottom;
        RectF rectF6 = this.s;
        rectF6.set(f10, rectF5.top, cn.M(30.0f) + f10, f11);
        RectF rectF7 = this.w;
        rectF7.set(rectF6);
        rectF7.right = cn.V1(rectF5.right, rectF6.left + cn.M(30.0f), e2);
        rectF7.inset(-cn.M(8.0f), -cn.M(8.0f));
        this.d.addRoundRect(rectF5, cn.M(15.0f), cn.M(15.0f), direction);
        Object obj = this.i0;
        Paint paint3 = this.a;
        if (obj == null || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || !((webView = this.j0) == null || webView.getLayerType() == 2)) {
            paint3.setColor(d7c.q1(0.35f, -16777216));
            canvas.drawPath(this.d, paint3);
        } else {
            if (this.d0 == null) {
                RenderNode renderNode = new RenderNode("bot_fullscreen_blur");
                this.d0 = renderNode;
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(cn.M(18.0f), cn.M(18.0f), Shader.TileMode.CLAMP));
            }
            RenderNode f12 = oo0.f(this.i0);
            this.d0.setPosition(0, 0, y50.d(16.0f, f12.getWidth(), 1), Math.max(1, (int) Math.min(rectF.top + cn.M(46.0f), f12.getHeight())));
            RecordingCanvas beginRecording = this.d0.beginRecording();
            beginRecording.translate(-cn.M(8.0f), 0.0f);
            beginRecording.drawRenderNode(f12);
            this.d0.endRecording();
            canvas.save();
            canvas.clipPath(this.d);
            canvas.save();
            canvas.translate(cn.M(8.0f), 0.0f);
            canvas.drawRenderNode(this.d0);
            canvas.restore();
            paint3.setColor(d7c.q1(0.22f, -16777216));
            canvas.drawPaint(paint3);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(rectF6.centerX(), rectF6.centerY());
        t71 t71Var = this.x;
        float a = t71Var.a(0.1f);
        canvas.scale(a, a);
        canvas.translate((-cn.M(6.5f)) * e, 0.0f);
        float V12 = cn.V1(cn.M(4.66f), cn.M(5.5f), e);
        float f13 = -V12;
        canvas.drawLine(cn.V1(f13, 0.0f, e), cn.V1(f13, 0.0f, e), V12, V12, paint2);
        canvas.drawLine(cn.V1(f13, 0.0f, e), cn.V1(V12, 0.0f, e), V12, f13, paint2);
        if (e > 0.0f) {
            canvas.drawLine(0.0f, 0.0f, cn.M(11.6f) * e, 0.0f, paint2);
        }
        canvas.restore();
        Canvas canvas2 = canvas;
        canvas2.saveLayerAlpha((rectF5.left + cn.M(30.0f)) - cn.M(10.0f), rectF5.top, rectF5.right, rectF5.bottom, v28.d4, 31);
        if (e2 <= 0.0f || this.a0 == null) {
            f2 = e2;
            f3 = 1.0f;
        } else {
            canvas2.save();
            canvas2.translate(hd9.d(1.0f, e2, min, rectF5.left + cn.M(30.0f)), rectF5.centerY());
            t3c t3cVar2 = this.a0;
            t3cVar2.p = ((rectF5.right - cn.M(this.b0 != null ? 30.0f : 12.0f)) - (rectF5.left + cn.M(30.0f))) + 2.0f;
            f3 = 1.0f;
            t3cVar2.c(0.0f, 0.0f, e2, -1, canvas);
            f2 = e2;
            canvas2 = canvas;
            canvas2.translate(this.a0.j() + cn.M(5.0f), 0.0f);
            int M12 = cn.M(16.0f);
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
            RectF rectF8 = cn.P;
            rectF8.set((rectF5.left + cn.M(30.0f)) - cn.M(10.0f), rectF5.top, rectF5.left + cn.M(30.0f), rectF5.bottom);
            this.W.l(canvas2, rectF8, 2, 1.0f);
            canvas2.restore();
        }
        if (f2 < f3) {
            canvas2.save();
            float a2 = t71Var.a(0.1f);
            canvas2.scale(a2, a2, rectF6.centerX(), rectF6.centerY());
            float f14 = f3 - e;
            if (f14 > 0.0f) {
                this.V.c(((rectF6.left + cn.M(30.0f)) - (cn.M(12.0f) * e)) + (cn.M(32.0f) * f2), rectF6.centerY(), (f3 - f2) * f14, -1, canvas);
            }
            if (e > 0.0f) {
                this.U.c((cn.M(12.0f) * f14) + rectF6.left + cn.M(30.0f) + (cn.M(32.0f) * f2), rectF6.centerY(), (f3 - f2) * e, -1, canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        canvas2.restore();
        canvas2.save();
        canvas2.translate(rectF3.centerX() + cn.M(2.0f), rectF3.centerY());
        float a3 = this.J.a(0.1f);
        canvas2.scale(a3, a3);
        float M13 = cn.M(6.0f);
        float M14 = cn.M(3.0f);
        float f15 = -M14;
        canvas2.drawLine(-M13, f15, 0.0f, M14, paint2);
        canvas.drawLine(0.0f, M14, M13, f15, paint2);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF4.centerX() + cn.M(f3), rectF4.centerY());
        float a4 = this.M.a(0.1f);
        canvas.scale(a4, a4);
        canvas.drawCircle(0.0f, -cn.M(5.0f), cn.M(1.66f), paint);
        canvas.drawCircle(0.0f, 0.0f, cn.M(1.66f), paint);
        canvas.drawCircle(0.0f, cn.M(5.0f), cn.M(1.66f), paint);
        float e3 = this.T.e(this.S);
        if (e3 > 0.0f) {
            canvas.translate(-cn.O(8.166f), cn.O(3.5f));
            float f16 = (e3 * 0.5f) + 0.5f;
            canvas.scale(f16, f16);
            int q1 = d7c.q1(0.4f, -1);
            Paint paint4 = this.e;
            paint4.setColor(q1);
            canvas.drawPath(this.f, paint4);
            float currentTimeMillis = ((System.currentTimeMillis() - this.N) % 450) / 450.0f;
            float f17 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-cn.M(5.0f), cn.V1(-cn.O(3.5f), cn.O(3.5f), currentTimeMillis), cn.M(5.0f), cn.V1(-cn.O(3.5f), cn.O(3.5f), f17));
            paint4.setColor(d7c.q1(f3, -1));
            canvas.drawPath(this.f, paint4);
            canvas.restore();
            if (f17 > f3) {
                canvas.save();
                canvas.clipRect(-cn.M(5.0f), cn.V1(-cn.O(3.5f), cn.O(3.5f), 0.0f), cn.M(5.0f), cn.V1(-cn.O(3.5f), cn.O(3.5f), f17 - f3));
                paint4.setColor(d7c.q1(f3, -1));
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
