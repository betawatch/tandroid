// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class x2d implements q8 {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public l1b F;
    public ValueAnimator G;
    public boolean H;
    public final u2d I;
    public final gn J;
    public final gn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final gn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final b61 Y;
    public l1b Z;
    public final li2 a;
    public float a0;
    public final k0c b;
    public l1b b0;
    public float c0;
    public v2d d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final h5d k;
    public ko1 k0;
    public final cd9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public w2d m;
    public boolean m0;
    public boolean n;
    public dxb n0;
    public boolean o;
    public dxb o0;
    public float p;
    public dxb p0;
    public float q;
    public dxb q0;
    public float r;
    public boolean r0;
    public float s;
    public ki2 s0;
    public float t;
    public int t0;
    public final tl u0;
    public long v;
    public int v0;
    public final gn w0;
    public final s2d x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final g8d u = new g8d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public x2d(li2 li2Var, k0c k0cVar) {
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        Path path = new Path();
        this.W = path;
        Paint paint3 = new Paint(1);
        this.X = paint3;
        this.a0 = 1.0f;
        this.t0 = -10624001;
        this.u0 = new tl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new s2d();
        this.a = li2Var;
        this.b = k0cVar;
        this.i = li2Var.getResources().getDrawable(R.drawable.wallet_action_card_gradient).mutate();
        Context context = li2Var.getContext();
        h5d h5dVar = h5d.H;
        if (h5dVar == null) {
            h5dVar = new h5d(context.getApplicationContext());
            h5d.H = h5dVar;
        }
        this.k = h5dVar;
        cd9 cd9Var = new cd9(R.raw.wallet_diamond_white, bm.M(42.0f), bm.M(42.0f), false, null);
        this.l = cd9Var;
        cd9Var.N(li2Var);
        cd9Var.G(0);
        byte b = 2;
        li2Var.addOnAttachStateChangeListener(new cn0(this, li2Var, b));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(1.0f));
        ki2 ki2Var = new ki2(li2Var, b);
        a73 a73Var = a73.h;
        this.Q = new gn(1.0f, ki2Var, 0L, 180L, a73Var);
        this.K = new gn(new ki2(li2Var, b), 320L, a73Var, 0);
        this.J = new gn(new ki2(li2Var, b), 320L, a73Var, 0);
        u2d u2dVar = new u2d(li2Var, li2Var);
        this.I = u2dVar;
        u2dVar.y = -1;
        x35.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(bm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(48.0f), bm.M(48.0f), new int[]{16777215, p0c.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-bm.M(10.0f), 0.0f, bm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        b61 b61Var = new b61(li2Var);
        this.Y = b61Var;
        b61Var.f = new t2d(this, (byte) 0);
        this.w0 = new gn(1.0f, new ki2(li2Var, b), 0L, 400L, a73Var);
    }

    public final void a(float f) {
        if (this.F == null) {
            l1b l1bVar = new l1b(new to4(this.C));
            this.F = l1bVar;
            m1b m1bVar = new m1b(f);
            m1bVar.a(0.55f);
            m1bVar.b(280.0f);
            l1bVar.m = m1bVar;
            this.F.f(0.001f);
            this.F.b(new r2d(this, (byte) 0));
        }
        this.F.c(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03c5  */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        float f2;
        Path.Direction direction;
        cd9 cd9Var;
        g8d g8dVar;
        boolean z;
        dxb dxbVar;
        Canvas canvas2;
        v2d v2dVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        float f6;
        long j;
        float f7;
        u2d u2dVar;
        w2d w2dVar;
        canvas.save();
        b61 b61Var = this.Y;
        float z3 = m0c.z(this.c0, 0.012f, 1.0f, b61Var.a(0.025f) * this.a0);
        float B = m0c.B(this.c0, 0.04f, 1.0f, b61Var.a(0.025f) * this.a0);
        float M = bm.M(4.0f) * this.c0;
        m(canvas, 0.0f, 0.0f);
        float M2 = bm.M(4.0f);
        RectF rectF = this.f;
        rectF.set(M2, M2, getWidth() - M2, bm.M(140.0f) - M2);
        Canvas.EdgeType edgeType = Canvas.EdgeType.AA;
        boolean quickReject = canvas.quickReject(rectF, edgeType);
        li2 li2Var = this.a;
        h5d h5dVar = this.k;
        if (!quickReject) {
            Handler handler = h5dVar.d;
            Sensor sensor = h5dVar.b;
            if (sensor != null && li2Var.isAttachedToWindow() && li2Var.isShown() && li2Var.getWindowVisibility() == 0) {
                f2 = 4.0f;
                h5dVar.e.put(li2Var, Long.valueOf(SystemClock.uptimeMillis()));
                if (!h5dVar.r) {
                    h5dVar.s = false;
                    boolean registerListener = h5dVar.a.registerListener(h5dVar, sensor, 1, handler);
                    h5dVar.r = registerListener;
                    if (registerListener) {
                        f = z3;
                        handler.postDelayed(h5dVar.G, 250L);
                        this.j.rewind();
                        Path path = this.j;
                        float M3 = bm.M(16.0f);
                        float M4 = bm.M(16.0f);
                        direction = Path.Direction.CW;
                        path.addRoundRect(rectF, M3, M4, direction);
                        canvas.save();
                        canvas.clipPath(this.j);
                        canvas.translate((bm.M(10.0f) * h5dVar.E) + rectF.centerX(), (bm.M(8.0f) * h5dVar.F) + rectF.centerY());
                        w();
                        canvas.rotate((h5dVar.F * 6.0f) + (h5dVar.E * 14.0f) + this.R);
                        float hypot = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + bm.M(16.0f);
                        Drawable drawable = this.i;
                        int max = Math.max(1, drawable.getIntrinsicWidth());
                        int max2 = Math.max(1, drawable.getIntrinsicHeight());
                        float min = hypot / Math.min(max, max2);
                        int ceil = (int) Math.ceil(max * min);
                        int ceil2 = (int) Math.ceil(max2 * min);
                        float f8 = this.w0.f(false, 1.0f);
                        drawable.setBounds(-ceil, -ceil2, ceil, ceil2);
                        drawable.draw(canvas);
                        this.t0 = f8 < 1.0f ? fp2.f(f8, -10624001, -10624001) : -10624001;
                        canvas.restore();
                        int M5 = bm.M(42.0f);
                        float f9 = M5 / 2.0f;
                        int round = Math.round(rectF.centerX() - f9);
                        float g = xu2.g(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                        float M6 = rectF.top + bm.M(8.0f);
                        int round2 = Math.round((((rectF.centerY() - f9) - M6) * g) + M6);
                        int i = round + M5;
                        int i2 = M5 + round2;
                        cd9Var = this.l;
                        cd9Var.setBounds(round, round2, i, i2);
                        boolean quickReject2 = canvas.quickReject(round, round2, i, i2, edgeType);
                        Rect bounds = cd9Var.getBounds();
                        Rect rect = this.w;
                        rect.set(bounds);
                        g8dVar = this.u;
                        if (g8dVar.d()) {
                            canvas.save();
                            canvas.clipPath(this.j);
                            canvas.translate(rect.exactCenterX(), rect.exactCenterY());
                            g8dVar.c(canvas);
                            canvas.restore();
                            li2Var.postInvalidateOnAnimation();
                        }
                        v();
                        if (this.m != null) {
                            float exactCenterX = ((rect.exactCenterX() - (getWidth() / 2.0f)) * f) + (getWidth() / 2.0f);
                            float z4 = ho4.z(rect.exactCenterY(), bm.M(70.0f), B, M + bm.M(70.0f));
                            this.m.setTranslationX((this.p + exactCenterX) - f9);
                            this.m.setTranslationY((this.q + z4) - f9);
                            this.m.setScaleX(this.C * f);
                            this.m.setScaleY(B * this.C);
                        }
                        z = quickReject2 && (w2dVar = this.m) != null && w2dVar.n;
                        if (z) {
                            cd9Var.stop();
                            this.H = false;
                        } else if (!this.H && !quickReject2) {
                            this.H = true;
                            cd9Var.P(true, 0.0f);
                            cd9Var.start();
                        }
                        if (!z && !this.E) {
                            cd9Var.draw(canvas);
                        }
                        dxbVar = this.n0;
                        if (dxbVar != null) {
                            float j2 = dxbVar.j();
                            float width = rectF.width() - bm.M(16.0f);
                            float f10 = j2 > width ? width / j2 : 1.0f;
                            float M7 = rectF.top + bm.M(55.0f) + (this.n0.h() / 2.0f);
                            canvas.save();
                            canvas.scale(f10, f10, rectF.centerX(), M7);
                            this.n0.c(rectF.centerX() - (j2 / 2.0f), M7, 1.0f, -1, canvas);
                            canvas.restore();
                        }
                        if (this.o0 != null) {
                            float width2 = (getWidth() - this.o0.j()) / 2.0f;
                            float M8 = (rectF.bottom - bm.M(7.0f)) - this.o0.h();
                            dxb dxbVar2 = this.p0;
                            if (dxbVar2 != null) {
                                dxbVar2.c((getWidth() - this.p0.j()) / 2.0f, (M8 - bm.M(f2)) - (this.p0.h() / 2.0f), 1.0f, this.t0, canvas);
                            }
                            this.o0.c(width2, M8 + bm.M(1.0f), 1.0f, 268435455, canvas);
                            this.o0.c(width2, M8, 1.0f, f8 < 1.0f ? fp2.f(f8, -16693808, -16693808) : -16693808, canvas);
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                        }
                        v2dVar = this.d0;
                        if (v2dVar != null && !v2dVar.c()) {
                            if (this.e0 != 0 && !this.h0 && !this.f0 && SystemClock.elapsedRealtime() - this.e0 >= 600) {
                                this.d0.a();
                                this.f0 = true;
                            }
                            float strokeWidth = this.d0.x.getStrokeWidth() / 2.0f;
                            RectF rectF2 = this.g;
                            rectF2.set(rectF);
                            rectF2.inset(strokeWidth, strokeWidth);
                            float max3 = Math.max(0.0f, bm.M(16.0f) - strokeWidth);
                            this.h.rewind();
                            this.h.addRoundRect(rectF2, max3, max3, direction);
                            this.d0.f(rectF);
                            this.d0.draw(canvas2);
                            if (this.e0 != 0 && this.d0.c()) {
                                this.e0 = 0L;
                            }
                        }
                        ValueAnimator valueAnimator = this.j0;
                        boolean z5 = valueAnimator == null && valueAnimator.getCurrentPlayTime() < 1000;
                        float f11 = (!this.h0 || this.i0 || z5) ? 0.0f : 1.0f;
                        gn gnVar = this.K;
                        f3 = gnVar.f(false, f11);
                        z2 = this.h0;
                        k0c k0cVar = this.b;
                        if (!z2 || this.i0 || z5) {
                            f4 = 255.0f;
                        } else {
                            boolean z6 = this.y0;
                            gn gnVar2 = this.J;
                            if (z6) {
                                f6 = 1.0f;
                                if (gnVar2.c >= 1.0f) {
                                    this.U = p0c.u0(p0c.k7, k0cVar);
                                }
                            } else {
                                f6 = 1.0f;
                            }
                            float f12 = gnVar2.f(false, f6);
                            int f13 = f12 >= f6 ? this.U : fp2.f(f12, this.T, this.U);
                            this.V = f13;
                            u2d u2dVar2 = this.I;
                            u2dVar2.f(f13);
                            f4 = 255.0f;
                            u2dVar2.setBounds(((int) rectF.right) - bm.M(46.0f), ((int) rectF.top) - bm.M(2.0f), bm.M(2.0f) + ((int) rectF.right), bm.M(46.0f) + ((int) rectF.top));
                            canvas2.save();
                            if (f3 < 1.0f) {
                                float exactCenterX2 = u2dVar2.getBounds().exactCenterX();
                                f7 = 48.0f;
                                float exactCenterY = u2dVar2.getBounds().exactCenterY();
                                float M9 = bm.M(48.0f) * 0.70710677f * f3;
                                canvas2.rotate(45.0f, exactCenterX2, exactCenterY);
                                j = 0;
                                canvas2.clipRect(exactCenterX2 - M9, exactCenterY - bm.M(48.0f), M9 + exactCenterX2, bm.M(48.0f) + exactCenterY);
                                canvas2.rotate(-45.0f, exactCenterX2, exactCenterY);
                            } else {
                                j = 0;
                                f7 = 48.0f;
                            }
                            u2dVar2.draw(canvas2);
                            float f14 = this.U == -15352320 ? f12 : this.T == -15352320 ? 1.0f - f12 : 0.0f;
                            if (f14 > 0.0f) {
                                Rect bounds2 = u2dVar2.getBounds();
                                canvas2.save();
                                canvas2.translate(bounds2.right - bm.M(f7), bounds2.top);
                                canvas2.clipPath(this.W);
                                Paint paint = this.X;
                                paint.setAlpha((int) (f14 * 255.0f));
                                canvas2.drawPath(this.W, paint);
                                canvas2.restore();
                            }
                            if (f3 < 1.0f || gnVar.i) {
                                this.M = true;
                                this.N = 0L;
                            } else {
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (this.M) {
                                    this.M = false;
                                    u2dVar = u2dVar2;
                                    this.N = elapsedRealtime + 500;
                                    li2Var.postInvalidateDelayed(500L);
                                } else {
                                    u2dVar = u2dVar2;
                                }
                                long j3 = this.N;
                                if (j3 != j && elapsedRealtime >= j3) {
                                    float f15 = (elapsedRealtime - j3) / 600.0f;
                                    if (f15 >= 1.0f) {
                                        this.N = j;
                                    } else {
                                        Rect bounds3 = u2dVar.getBounds();
                                        canvas2.save();
                                        canvas2.translate(bounds3.right - bm.M(f7), bounds3.top);
                                        canvas2.clipPath(this.W);
                                        canvas2.rotate(45.0f);
                                        float M10 = bm.M(10.0f);
                                        float f16 = -M10;
                                        canvas2.translate(xr1.j(M10, 2.0f, bm.M(f7) * 1.4142135f, f15, f16), 0.0f);
                                        canvas2.drawRect(f16, -bm.M(f7), M10, bm.M(f7), this.L);
                                        canvas2.restore();
                                        li2Var.postInvalidateOnAnimation();
                                    }
                                }
                            }
                            canvas2.restore();
                        }
                        f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
                        if (this.g0 && !this.E && f3 < 1.0f && f5 > 0.0f) {
                            int round3 = Math.round((1.0f - f3) * f5 * f4);
                            Paint paint2 = this.O;
                            paint2.setAlpha(round3);
                            float O = rectF.right - bm.O(15.5f);
                            float O2 = bm.O(15.5f) + rectF.top;
                            canvas2.drawCircle(O, O2, bm.O(5.0f), paint2);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - this.P;
                            float f17 = ((elapsedRealtime2 % 2000) / 2000.0f) * 360.0f;
                            canvas2.save();
                            canvas2.rotate(f17, O, O2);
                            canvas2.drawLine(O, O2, O, O2 - bm.O(f2), paint2);
                            canvas2.rotate((360.0f * ((elapsedRealtime2 % 24000) / 24000.0f)) - f17, O, O2);
                            canvas2.drawLine(O, O2, bm.O(2.5f) + O, O2, paint2);
                            canvas2.restore();
                            li2Var.postInvalidateOnAnimation();
                        }
                        if (this.q0 != null) {
                            int u0 = p0c.g1(k0cVar) ? p0c.u0(p0c.za, k0cVar) : -1;
                            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
                            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                                canvas2.save();
                                canvas2.translate((getWidth() - this.q0.j()) / 2.0f, bm.M(143.0f));
                                ArrayList arrayList = this.c;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    d1b d1bVar = (d1b) obj;
                                    d1bVar.h(u0);
                                    d1bVar.draw(canvas2);
                                }
                                canvas2.restore();
                            } else {
                                this.q0.c((getWidth() - this.q0.j()) / 2.0f, bm.M(143.0f), 1.0f, u0, canvas);
                            }
                        }
                        canvas.restore();
                    }
                }
                f = z3;
                this.j.rewind();
                Path path2 = this.j;
                float M32 = bm.M(16.0f);
                float M42 = bm.M(16.0f);
                direction = Path.Direction.CW;
                path2.addRoundRect(rectF, M32, M42, direction);
                canvas.save();
                canvas.clipPath(this.j);
                canvas.translate((bm.M(10.0f) * h5dVar.E) + rectF.centerX(), (bm.M(8.0f) * h5dVar.F) + rectF.centerY());
                w();
                canvas.rotate((h5dVar.F * 6.0f) + (h5dVar.E * 14.0f) + this.R);
                float hypot2 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + bm.M(16.0f);
                Drawable drawable2 = this.i;
                int max4 = Math.max(1, drawable2.getIntrinsicWidth());
                int max22 = Math.max(1, drawable2.getIntrinsicHeight());
                float min2 = hypot2 / Math.min(max4, max22);
                int ceil3 = (int) Math.ceil(max4 * min2);
                int ceil22 = (int) Math.ceil(max22 * min2);
                float f82 = this.w0.f(false, 1.0f);
                drawable2.setBounds(-ceil3, -ceil22, ceil3, ceil22);
                drawable2.draw(canvas);
                this.t0 = f82 < 1.0f ? fp2.f(f82, -10624001, -10624001) : -10624001;
                canvas.restore();
                int M52 = bm.M(42.0f);
                float f92 = M52 / 2.0f;
                int round4 = Math.round(rectF.centerX() - f92);
                float g2 = xu2.g(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
                float M62 = rectF.top + bm.M(8.0f);
                int round22 = Math.round((((rectF.centerY() - f92) - M62) * g2) + M62);
                int i4 = round4 + M52;
                int i22 = M52 + round22;
                cd9Var = this.l;
                cd9Var.setBounds(round4, round22, i4, i22);
                boolean quickReject22 = canvas.quickReject(round4, round22, i4, i22, edgeType);
                Rect bounds4 = cd9Var.getBounds();
                Rect rect2 = this.w;
                rect2.set(bounds4);
                g8dVar = this.u;
                if (g8dVar.d()) {
                }
                v();
                if (this.m != null) {
                }
                if (quickReject22) {
                }
                if (z) {
                }
                if (!z) {
                    cd9Var.draw(canvas);
                }
                dxbVar = this.n0;
                if (dxbVar != null) {
                }
                if (this.o0 != null) {
                }
                v2dVar = this.d0;
                if (v2dVar != null) {
                    if (this.e0 != 0) {
                        this.d0.a();
                        this.f0 = true;
                    }
                    float strokeWidth2 = this.d0.x.getStrokeWidth() / 2.0f;
                    RectF rectF22 = this.g;
                    rectF22.set(rectF);
                    rectF22.inset(strokeWidth2, strokeWidth2);
                    float max32 = Math.max(0.0f, bm.M(16.0f) - strokeWidth2);
                    this.h.rewind();
                    this.h.addRoundRect(rectF22, max32, max32, direction);
                    this.d0.f(rectF);
                    this.d0.draw(canvas2);
                    if (this.e0 != 0) {
                        this.e0 = 0L;
                    }
                }
                ValueAnimator valueAnimator2 = this.j0;
                if (valueAnimator2 == null) {
                }
                if (this.h0) {
                }
                gn gnVar3 = this.K;
                f3 = gnVar3.f(false, f11);
                z2 = this.h0;
                k0c k0cVar2 = this.b;
                if (z2) {
                }
                f4 = 255.0f;
                f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
                if (this.g0) {
                    int round32 = Math.round((1.0f - f3) * f5 * f4);
                    Paint paint22 = this.O;
                    paint22.setAlpha(round32);
                    float O3 = rectF.right - bm.O(15.5f);
                    float O22 = bm.O(15.5f) + rectF.top;
                    canvas2.drawCircle(O3, O22, bm.O(5.0f), paint22);
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - this.P;
                    float f172 = ((elapsedRealtime22 % 2000) / 2000.0f) * 360.0f;
                    canvas2.save();
                    canvas2.rotate(f172, O3, O22);
                    canvas2.drawLine(O3, O22, O3, O22 - bm.O(f2), paint22);
                    canvas2.rotate((360.0f * ((elapsedRealtime22 % 24000) / 24000.0f)) - f172, O3, O22);
                    canvas2.drawLine(O3, O22, bm.O(2.5f) + O3, O22, paint22);
                    canvas2.restore();
                    li2Var.postInvalidateOnAnimation();
                }
                if (this.q0 != null) {
                }
                canvas.restore();
            }
        }
        f = z3;
        f2 = 4.0f;
        this.j.rewind();
        Path path22 = this.j;
        float M322 = bm.M(16.0f);
        float M422 = bm.M(16.0f);
        direction = Path.Direction.CW;
        path22.addRoundRect(rectF, M322, M422, direction);
        canvas.save();
        canvas.clipPath(this.j);
        canvas.translate((bm.M(10.0f) * h5dVar.E) + rectF.centerX(), (bm.M(8.0f) * h5dVar.F) + rectF.centerY());
        w();
        canvas.rotate((h5dVar.F * 6.0f) + (h5dVar.E * 14.0f) + this.R);
        float hypot22 = (((float) Math.hypot(rectF.width(), rectF.height())) / 2.0f) + bm.M(16.0f);
        Drawable drawable22 = this.i;
        int max42 = Math.max(1, drawable22.getIntrinsicWidth());
        int max222 = Math.max(1, drawable22.getIntrinsicHeight());
        float min22 = hypot22 / Math.min(max42, max222);
        int ceil32 = (int) Math.ceil(max42 * min22);
        int ceil222 = (int) Math.ceil(max222 * min22);
        float f822 = this.w0.f(false, 1.0f);
        drawable22.setBounds(-ceil32, -ceil222, ceil32, ceil222);
        drawable22.draw(canvas);
        this.t0 = f822 < 1.0f ? fp2.f(f822, -10624001, -10624001) : -10624001;
        canvas.restore();
        int M522 = bm.M(42.0f);
        float f922 = M522 / 2.0f;
        int round42 = Math.round(rectF.centerX() - f922);
        float g22 = xu2.g(this.C, 1.0f, 2.0f, 1.0f, 0.0f);
        float M622 = rectF.top + bm.M(8.0f);
        int round222 = Math.round((((rectF.centerY() - f922) - M622) * g22) + M622);
        int i42 = round42 + M522;
        int i222 = M522 + round222;
        cd9Var = this.l;
        cd9Var.setBounds(round42, round222, i42, i222);
        boolean quickReject222 = canvas.quickReject(round42, round222, i42, i222, edgeType);
        Rect bounds42 = cd9Var.getBounds();
        Rect rect22 = this.w;
        rect22.set(bounds42);
        g8dVar = this.u;
        if (g8dVar.d()) {
        }
        v();
        if (this.m != null) {
        }
        if (quickReject222) {
        }
        if (z) {
        }
        if (!z) {
        }
        dxbVar = this.n0;
        if (dxbVar != null) {
        }
        if (this.o0 != null) {
        }
        v2dVar = this.d0;
        if (v2dVar != null) {
        }
        ValueAnimator valueAnimator22 = this.j0;
        if (valueAnimator22 == null) {
        }
        if (this.h0) {
        }
        gn gnVar32 = this.K;
        f3 = gnVar32.f(false, f11);
        z2 = this.h0;
        k0c k0cVar22 = this.b;
        if (z2) {
        }
        f4 = 255.0f;
        f5 = this.Q.f(false, this.E ? 0.0f : 1.0f);
        if (this.g0) {
        }
        if (this.q0 != null) {
        }
        canvas.restore();
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // q8
    public final float f(int i) {
        return bm.M(11.0f) + i;
    }

    @Override // q8
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        ki2 ki2Var;
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        int actionMasked = motionEvent.getActionMasked();
        b61 b61Var = this.Y;
        li2 li2Var = this.a;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX() - f;
            float y2 = motionEvent.getY() - f2;
            w2d w2dVar = this.m;
            if (w2dVar != null && w2dVar.n) {
                if (this.w.contains((int) x2, (int) y2)) {
                    if (!this.D && this.C <= 1.001f) {
                        this.A = p();
                        this.B = this.k.F * 0.14f;
                    }
                    ValueAnimator valueAnimator = this.G;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.G = null;
                    }
                    this.D = false;
                    this.x = motionEvent.getPointerId(0);
                    this.y = motionEvent.getX();
                    this.z = motionEvent.getY();
                    this.r0 = false;
                    b61Var.c(false);
                    if (li2Var.getParent() != null) {
                        li2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    a(3.0f);
                    return true;
                }
            }
        } else if (this.x != -1) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 != 1) {
                if (actionMasked2 == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.x);
                    if (findPointerIndex < 0) {
                        r();
                        return true;
                    }
                    float f3 = 0.013962634f / bm.p;
                    this.A = ho4.z(motionEvent.getX(findPointerIndex), this.y, f3, this.A);
                    this.B = ho4.z(motionEvent.getY(findPointerIndex), this.z, f3, this.B);
                    this.y = motionEvent.getX(findPointerIndex);
                    this.z = motionEvent.getY(findPointerIndex);
                    li2Var.invalidate();
                    return true;
                }
                if (actionMasked2 != 3) {
                    if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.x) {
                        int i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                        this.x = motionEvent.getPointerId(i);
                        this.y = motionEvent.getX(i);
                        this.z = motionEvent.getY(i);
                    }
                    return true;
                }
            }
            r();
            return true;
        }
        float M = bm.M(4.0f);
        boolean z2 = x >= M && x <= getWidth() - M && y >= M && y <= ((float) bm.M(140.0f)) - M;
        dxb dxbVar = this.q0;
        ArrayList arrayList = this.c;
        if (dxbVar != null) {
            TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = this.l0;
            if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
                float width = x - ((getWidth() - this.q0.j()) / 2.0f);
                float M2 = y - bm.M(143.0f);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((d1b) obj).getBounds().contains((int) width, (int) M2)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        z = false;
        boolean z3 = z2 || z;
        if (motionEvent.getAction() == 0) {
            this.r0 = z3;
            b61Var.c(z3);
        } else if (motionEvent.getAction() == 2) {
            if (this.r0) {
                b61Var.c(z3);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            boolean z4 = this.r0;
            boolean z5 = motionEvent.getAction() == 1 && z4 && z3;
            this.r0 = false;
            b61Var.c(false);
            if (z5 && z) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer2 = this.l0;
                if (tL_messageActionGramTransfer2.comment_encrypted_preparing) {
                    this.m0 = true;
                    dxb dxbVar2 = this.q0;
                    dxbVar2.p(sy3.m(tL_messageActionGramTransfer2.comment, dxbVar2.a.getFontMetricsInt(), false, null, 0));
                    this.d.addAll(arrayList);
                    arrayList.clear();
                    li2Var.requestLayout();
                    li2Var.invalidate();
                    return z4;
                }
            }
            if (z5 && (ki2Var = this.s0) != null) {
                ki2Var.run();
            }
            return z4;
        }
        return this.r0;
    }

    @Override // q8
    public final float getHeight() {
        return this.q0 == null ? bm.M(140.0f) : bm.M(150.0f) + ((int) Math.ceil(this.q0.h()));
    }

    @Override // q8
    public final float getWidth() {
        return bm.M(206.0f);
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return bm.M(8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.save();
        m(canvas, rectF.left, rectF.top);
        canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint);
        if (paint2 != null) {
            canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint2);
        }
        canvas.restore();
    }

    public final void l() {
        li2 li2Var = this.a;
        if (li2Var.isShown()) {
            bm.b4(li2Var);
        }
        l1b l1bVar = this.Z;
        if (l1bVar != null) {
            l1bVar.d();
        }
        l1b l1bVar2 = new l1b(new to4(this.a0));
        this.Z = l1bVar2;
        m1b m1bVar = new m1b(1.0f);
        m1bVar.a(0.55f);
        m1bVar.b(280.0f);
        l1bVar2.m = m1bVar;
        this.Z.f(0.001f);
        l1b l1bVar3 = this.Z;
        l1bVar3.a = -3.0f;
        l1bVar3.b(new r2d(this, (byte) 2));
        this.Z.h();
    }

    public final void m(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, bm.M(4.0f) * this.c0);
        b61 b61Var = this.Y;
        canvas.scale(m0c.z(this.c0, 0.012f, 1.0f, b61Var.a(0.025f) * this.a0), m0c.B(this.c0, 0.04f, 1.0f, b61Var.a(0.025f) * this.a0), (getWidth() / 2.0f) + f, f2 + bm.M(70.0f));
    }

    public final void n() {
        if (this.d0 != null) {
            return;
        }
        v2d v2dVar = new v2d(this, this.b);
        this.d0 = v2dVar;
        v2dVar.h(4969977, p0c.p1(0.125f, -11807239), 4969977, p0c.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(bm.O(2.0f));
        v2d v2dVar2 = this.d0;
        v2dVar2.t = 2.0f;
        v2dVar2.m(this.h);
        this.d0.D = true;
    }

    public final void o() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            gn gnVar = this.K;
            if (gnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            gnVar.f(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            ko1 ko1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (ko1Var != null) {
                bm.h3(ko1Var, 1L);
            }
        }
    }

    public final float p() {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.v != 0) {
            float min = Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
            float f = this.h0 ? 1.7883515f : 0.0f;
            float f2 = -min;
            float exp = (float) Math.exp(f2 / 0.2f);
            float f3 = (min * f) + this.r;
            float f4 = this.s - f;
            this.r = (((1.0f - exp) * (0.2f * f4)) + f3) % 6.2831855f;
            this.s = (f4 * exp) + f;
            float exp2 = (float) Math.exp(f2 / 0.75f);
            float f5 = this.r;
            float f6 = this.t;
            this.r = (((1.0f - exp2) * (0.75f * f6)) + f5) % 6.2831855f;
            float f7 = f6 * exp2;
            this.t = f7;
            if (f7 < 0.001f) {
                this.t = 0.0f;
            }
        }
        this.v = uptimeMillis;
        return (this.k.E * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void q(boolean z) {
        if (z) {
            this.Q.f(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        w2d w2dVar = this.m;
        if (w2dVar != null) {
            w2dVar.setAlpha(z ? 0.0f : 1.0f);
        }
        this.a.invalidate();
    }

    public final void r() {
        this.x = -1;
        li2 li2Var = this.a;
        if (li2Var.getParent() != null) {
            li2Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        float IEEEremainder = (float) Math.IEEEremainder(this.A - p(), 6.283185307179586d);
        float IEEEremainder2 = (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d);
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(a73.h);
        this.G.addUpdateListener(new gz1(this, IEEEremainder, IEEEremainder2, (byte) 10));
        this.G.start();
        a(1.0f);
    }

    public final void s() {
        q(false);
        this.Q.f(true, 1.0f);
        if (this.x != -1) {
            li2 li2Var = this.a;
            if (li2Var.getParent() != null) {
                li2Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        l1b l1bVar = this.F;
        if (l1bVar != null) {
            l1bVar.d();
            this.F = null;
        }
        this.D = false;
        this.C = 1.0f;
        this.B = 0.0f;
        this.v = 0L;
        this.t = 0.0f;
        this.s = 0.0f;
        this.r = 0.0f;
        this.u.a.clear();
        w2d w2dVar = this.m;
        if (w2dVar != null) {
            w2dVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void t() {
        l1b l1bVar = this.b0;
        if (l1bVar != null) {
            l1bVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        li2 li2Var = this.a;
        li2Var.invalidate();
        if (li2Var.getParent() instanceof View) {
            ((View) li2Var.getParent()).invalidate();
        }
    }

    public final void u(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d1b) obj).invalidateSelf();
        }
    }

    public final void v() {
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = p();
            this.B = this.k.F * 0.14f;
        }
        boolean z = true;
        boolean z2 = this.x != -1 || this.D || this.C > 1.001f;
        w2d w2dVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z2 && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z = false;
        }
        w2dVar.r = f;
        w2dVar.s = f2;
        w2dVar.w = z;
        w2dVar.x = z2;
    }

    public final void w() {
        if (!this.h0 || this.S == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.R = ((((elapsedRealtime - this.S) * 360.0f) / 4000.0f) + this.R) % 360.0f;
        this.S = elapsedRealtime;
    }

    @Override // q8
    public final void c() {
    }

    @Override // q8
    public final void h() {
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }
}
