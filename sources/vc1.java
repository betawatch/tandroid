// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class vc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public hsb D0;
    public final Paint E;
    public hsb E0;
    public final LinearGradient F;
    private Path F0;
    public final Matrix G;
    public Paint G0;
    public Bitmap H;
    private Path H0;
    public final TextPaint I;
    public float[] I0;
    public final Paint J;
    private final Path J0;
    public final FrameLayout K;
    public boolean K0;
    public final kua L;
    public int L0;
    public final c26 M;
    public final zm M0;
    public rc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final wm0 P;
    public Paint P0;
    public final an0 Q;
    public RadialGradient Q0;
    public final an0 R;
    public Matrix R0;
    public final an0 S;
    public final an0 T;
    public an0 U;
    public int V;
    public boolean W;
    public nvb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final klb c;
    public int c0;
    public final klb d;
    public final nc1 d0;
    public final Paint e;
    public boolean e0;
    public final pc1 f;
    public final z51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public nm0 h0;
    public lm0 i0;
    public mkc j0;
    public mkc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final uo2 n;
    public final nc1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final sc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final zm v0;
    public final ao w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public vc1(Context context, FrameLayout frameLayout, kua kuaVar, FrameLayout frameLayout2, nvb nvbVar, wm0 wm0Var) {
        super(context);
        klb klbVar = new klb();
        this.c = klbVar;
        klb klbVar2 = new klb();
        this.d = klbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = uic.t0;
        this.d0 = new nc1(this, b);
        this.f0 = new z51(this, 1.0f, 3.0f);
        this.n0 = new nc1(this, (byte) 1);
        n63 n63Var = n63.h;
        this.v0 = new zm(this, 0L, 300L, n63Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new zm(500L, this, n63Var);
        this.a = nvbVar;
        this.K = frameLayout;
        this.L = kuaVar;
        this.b = frameLayout2;
        this.P = wm0Var;
        this.S = new an0(wm0Var, this, 0, !g());
        this.T = new an0(wm0Var, this, 8, false);
        this.R = new an0(wm0Var, this, 9, false);
        klbVar.l = true;
        int i = svb.d6;
        float f = 0.0f;
        klbVar.a = new oc1(nvbVar, i, f, b);
        klbVar.a();
        klbVar.g.setColor(0);
        klbVar.invalidateSelf();
        klbVar2.l = true;
        klbVar2.a = new oc1(nvbVar, i, f, (byte) 1);
        klbVar2.a();
        klbVar2.g.setColor(0);
        klbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.M = new c26(frameLayout, false, new og2(this, (byte) 11));
        pc1 pc1Var = new pc1(this, context, kuaVar, getEditTextStyle(), new b83(), nvbVar, wm0Var);
        this.f = pc1Var;
        pc1Var.a0 = true;
        pc1Var.getEditText().addTextChangedListener(new ui());
        pc1Var.setFocusable(true);
        pc1Var.setFocusableInTouchMode(true);
        pc1Var.getEditText().r0 = true;
        pc1Var.getEditText().t0 = new c(this, (byte) 22);
        pc1Var.getEditText().setSupportRtlHint(true);
        this.Q = new an0(wm0Var, pc1Var.getEditText(), g() ? 1 : 2, false);
        pc1Var.getEditText().setHintColor(-1);
        pc1Var.getEditText().s(fg6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        pc1Var.getEditText().setTranslationX(ul.M(-26.0f));
        boolean z = this instanceof gi8;
        if (z) {
            pc1Var.getEditText().setGravity(48);
        }
        pc1Var.getEmojiButton().setAlpha(0.0f);
        pc1Var.getEmojiButton().setTranslationY(ul.M(z ? 1.0f : -1.0f));
        pc1Var.setTranslationY(ul.M(z ? 1.0f : -1.0f));
        pc1Var.getEditText().addTextChangedListener(new qc1(this));
        pc1Var.getEditText().setLinkTextColor(-1);
        addView(pc1Var, n0f.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        sc1 sc1Var = new sc1(context);
        this.r = sc1Var;
        b7f.b(sc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        qwb.x(this, mutate, svb.U5, null, PorterDuff.Mode.SRC_IN);
        uo2 uo2Var = new uo2(svb.K(ul.M(18.0f), svb.w0(svb.og, nvbVar)), mutate, 0, ul.M(1.0f));
        this.n = uo2Var;
        int M = ul.M(36.0f);
        int M2 = ul.M(36.0f);
        uo2Var.h = M;
        uo2Var.n = M2;
        sc1Var.setImageDrawable(uo2Var);
        sc1Var.setScaleType(ImageView.ScaleType.CENTER);
        sc1Var.setContentDescription(fg6.M0(2131751312, null));
        sc1Var.setAlpha(0.0f);
        sc1Var.setVisibility(8);
        sc1Var.setOnClickListener(new x91(this, (byte) 3));
        addView(sc1Var, n0f.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ao aoVar = new ao(context, false, true, true);
        this.w = aoVar;
        aoVar.setGravity(17);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTextColor(-1);
        aoVar.b(0.4f, 320L, n63Var);
        aoVar.setTypeface(ul.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(ul.M(2.0f));
        frameLayout3.addView(aoVar, n0f.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, n0f.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return ul.n;
    }

    public int b() {
        return 0;
    }

    public abstract void c(boolean z);

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f.clearFocus();
    }

    public abstract void d(boolean z);

    /* JADX WARN: Code restructure failed: missing block: B:37:0x021c, code lost:
    
        if ((r2 <= 0.0f ? r10 : 0) != (r11 <= 0.0f ? r10 : 0)) goto L64;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        float f;
        vc1 vc1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        an0 an0Var;
        an0 an0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.y0) {
            return;
        }
        pc1 pc1Var = this.f;
        int height = pc1Var.getHeight();
        int M = this.K0 ? ul.M(44.0f) : this.p0 ? Math.max(ul.M(44.0f), height) : Math.min(ul.M(82.0f), height);
        if (!this.K0 && this.C0) {
            M += ul.M(50.0f);
        }
        float f7 = M;
        int e = (int) this.v0.e(false, f7);
        if (e != this.w0) {
            r(e);
            mkc mkcVar = this.j0;
            if (mkcVar != null) {
                mkcVar.a(Integer.valueOf(e));
            }
            this.w0 = M;
        }
        y();
        int M2 = ul.M(7.0f);
        int M3 = ul.M(8.0f);
        boolean z = this instanceof gi8;
        RectF rectF4 = this.B0;
        RectF rectF5 = this.A0;
        if (z) {
            if (!this.K0) {
                float T1 = ul.T1(ul.O(-1.0f), ul.O(1.0f), this.o0);
                fw3 editText = pc1Var.getEditText();
                this.x0 = T1;
                editText.setTranslationY(T1);
            }
            float f8 = M2;
            float f9 = M3;
            rectF5.set(f8, f9, getWidth() - M2, M3 + e);
            rectF4.set(f8, f9, getWidth() - M2, ul.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float T12 = (ul.T1(ul.O(1.0f), ul.O(-1.0f), this.o0) + f7) - e;
            if (Math.abs(this.x0 - T12) >= 1.0f && !this.K0) {
                fw3 editText2 = pc1Var.getEditText();
                this.x0 = T12;
                editText2.setTranslationY(T12);
            }
            rectF5.set(M2, (getHeight() - M3) - e, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - e) - ul.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.f0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float W1 = ul.W1(this.o0 * 0.0f, ul.M(21.0f), 0);
        nm0 nm0Var = this.h0;
        if (nm0Var != null) {
            if (this.i0 == null) {
                lm0 c = nm0Var.c(this, null, false);
                c.q(c2e.i(this.a));
                c.r(ul.M(5.0f));
                c.s(ul.M(22.0f));
                this.i0 = c;
            }
            Rect rect = ul.Q;
            rectF5.round(rect);
            rect.inset(-ul.W1(this.o0, ul.M(1.0f), ul.M(5.0f)), -ul.M(5.0f));
            this.i0.setBounds(rect);
            this.i0.draw(canvas2);
            vc1Var = this;
            rectF = rectF5;
            f2 = W1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            an0 an0Var3 = this.S;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(an0Var3, canvas, rectF5, W1, false, 0.0f, 0.0f, true);
                vc1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = W1;
                paint2.setAlpha(ul.W1(vc1Var.o0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                vc1Var = this;
                rectF = rectF5;
                f2 = W1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = an0Var3.d();
                if (d[1] == null) {
                    paint2.setAlpha(128);
                    canvas2.drawRoundRect(rectF, f2, f2, paint2);
                } else {
                    Paint paint3 = d[0];
                    if (paint3 != null) {
                        canvas2.drawRoundRect(rectF, f2, f2, paint3);
                    }
                    Paint paint4 = d[1];
                    if (paint4 != null) {
                        canvas2.drawRoundRect(rectF, f2, f2, paint4);
                    }
                    paint2.setAlpha(51);
                    canvas2.drawRoundRect(rectF, f2, f2, paint2);
                }
            }
        }
        zm zmVar = vc1Var.M0;
        float f10 = zmVar.c;
        float d2 = zmVar.d(vc1Var.K0);
        if (Math.abs(f10 - d2) <= 0.001f) {
        }
        vc1Var.n();
        if (d2 > 0.0f) {
            canvas2.saveLayerAlpha(rectF, yt7.d4, 31);
        }
        if (!vc1Var.C0 || (an0Var = vc1Var.T) == null || (an0Var2 = vc1Var.R) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (vc1Var.K0) {
                float max = rectF.bottom - (vc1Var.p0 ? Math.max(ul.M(46.0f), pc1Var.getHeight()) : Math.min(ul.M(f), pc1Var.getHeight()));
                f5 = max - ul.M(f4);
                f6 = 1.0f - zmVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f11 = f5;
            Paint c2 = an0Var.c(f6);
            Paint c3 = an0Var2.c(f6);
            RectF rectF6 = ul.P;
            rectF6.set(rectF.left + ul.M(10.0f), f11 + ul.M(10.0f), rectF.right - ul.M(10.0f), f11 + ul.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, ul.M(5.0f), ul.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, yt7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = vc1Var.F0;
            if (path == null) {
                vc1Var.F0 = new Path();
            } else {
                path.rewind();
            }
            float W12 = ul.W1(vc1Var.o0, ul.M(f3), 0);
            Path path2 = vc1Var.F0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, W12, W12, direction);
            canvas2.clipPath(vc1Var.F0);
            hsb hsbVar = vc1Var.D0;
            if (hsbVar != null) {
                hsbVar.p = (int) (rectF2.width() - ul.M(40.0f));
                hsbVar.c(rectF2.left + ul.M(20.0f), f11 + ul.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = vc1Var.H0;
            if (path3 == null) {
                vc1Var.H0 = new Path();
                float[] fArr = new float[8];
                vc1Var.I0 = fArr;
                float M4 = ul.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = vc1Var.I0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = ul.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f12 = rectF3.left;
            rectF3.set(f12, rectF3.top, ul.M(3.0f) + f12, rectF3.bottom);
            vc1Var.H0.addRoundRect(rectF3, vc1Var.I0, direction);
            if (vc1Var.G0 == null) {
                Paint paint5 = new Paint();
                vc1Var.G0 = paint5;
                paint5.setColor(-1);
            }
            vc1Var.G0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(vc1Var.H0, vc1Var.G0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            hsb hsbVar2 = vc1Var.E0;
            if (hsbVar2 != null) {
                hsbVar2.p = (int) (rectF2.width() - ul.M(40.0f));
                hsbVar2.c(rectF2.left + ul.M(20.0f), f11 + ul.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (d2 > 0.0f) {
            int i4 = vc1Var.L0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - ul.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + ul.M(20.0f) : i4;
            float M7 = rectF2.bottom - ul.M(20.0f);
            float max2 = Math.max(Math.max(s1f.a(rectF2.left, rectF2.top, M6, M7), s1f.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(s1f.a(rectF2.right, rectF2.top, M6, M7), s1f.a(rectF2.right, rectF2.bottom, M6, M7))) * d2;
            if (vc1Var.N0 == null) {
                Paint paint6 = new Paint(i2);
                vc1Var.N0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                vc1Var.O0 = radialGradient;
                vc1Var.N0.setShader(radialGradient);
                vc1Var.R0 = new Matrix();
                Paint paint7 = new Paint(1);
                vc1Var.P0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                vc1Var.Q0 = radialGradient2;
                vc1Var.P0.setShader(radialGradient2);
            }
            vc1Var.R0.reset();
            vc1Var.R0.postTranslate(M6, M7);
            vc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            vc1Var.O0.setLocalMatrix(vc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, vc1Var.N0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, yt7.d4, 31);
            vc1Var.j(canvas2, rectF2);
            vc1Var.R0.reset();
            vc1Var.R0.postTranslate(M6, M7);
            vc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            vc1Var.Q0.setLocalMatrix(vc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, vc1Var.P0);
            canvas2.restore();
            canvas2.restore();
            if (!(vc1Var instanceof ajb)) {
                vc1Var.k(canvas2, rectF2, d2);
            }
        }
        canvas2.restore();
        if (vc1Var.h0 == null) {
            vc1Var.J0.rewind();
            vc1Var.J0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(vc1Var.J0);
            klb klbVar = vc1Var.c;
            klbVar.m = f2;
            klbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            klbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                z51 z51Var = this.f0;
                if (action != 0 || this.p0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        z51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof ed1) && ((ed1) this).O1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    pc1 pc1Var = this.f;
                    if (i >= childCount) {
                        this.M.b(false);
                        pc1Var.getEditText().setForceCursorEnd(true);
                        pc1Var.getEditText().requestFocus();
                        mw3 mw3Var = pc1Var.a;
                        mw3Var.requestFocus();
                        sw3 sw3Var = pc1Var.Q;
                        if (sw3Var != null) {
                            ((b32) ((in6) sw3Var).a).w(mw3Var);
                        } else {
                            ul.G3(mw3Var);
                        }
                        pc1Var.getEditText().setScrollY(0);
                        z51Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && pc1Var != childAt) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        float x2 = childAt.getX() + childAt.getWidth();
                        float y2 = childAt.getY() + childAt.getHeight();
                        RectF rectF = this.z0;
                        rectF.set(x, y, x2, y2);
                        if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    }
                    i++;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float max;
        RectF rectF = this.A0;
        if (view != this.f) {
            if (!f(view)) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            canvas.clipRect(rectF);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (this instanceof gi8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.o0) * Math.max(0, (r1.getHeight() - ul.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, max);
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        canvas.save();
        Matrix matrix = this.G;
        matrix.reset();
        matrix.postTranslate(0.0f, rectF.top - 1.0f);
        LinearGradient linearGradient = this.F;
        linearGradient.setLocalMatrix(matrix);
        float f = rectF.left;
        float f2 = rectF.top;
        Paint paint = this.E;
        canvas.drawRect(f, f2, rectF.right, ul.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - ul.M(10.0f), rectF.right, rectF.bottom, paint);
        canvas.restore();
        canvas.restore();
        return drawChild2;
    }

    public abstract boolean e();

    public boolean f(View view) {
        return true;
    }

    public boolean g() {
        return true;
    }

    public RectF getBounds() {
        return this.A0;
    }

    public int getCaptionDefaultLimit() {
        return 0;
    }

    public int getCaptionLimit() {
        return uic.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    public int getCaptionPremiumLimit() {
        return 0;
    }

    public int getCodePointCount() {
        return this.x;
    }

    public int getEditTextHeight() {
        return (int) this.v0.c;
    }

    public int getEditTextHeightClosedKeyboard() {
        return Math.min(ul.M(82.0f), this.f.getHeight());
    }

    public int getEditTextLeft() {
        return 0;
    }

    public int getEditTextStyle() {
        return 2;
    }

    public float getOver2Alpha() {
        return this.M0.c;
    }

    public int getSelectionLength() {
        pc1 pc1Var = this.f;
        if (pc1Var != null && pc1Var.getEditText() != null) {
            try {
                return pc1Var.getEditText().getSelectionEnd() - pc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(an0 an0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        pc1 pc1Var = this.f;
        pc1Var.getEditText().invalidate();
        pc1Var.getEmojiButton().invalidate();
        rc1 rc1Var = this.N;
        if (rc1Var != null) {
            rc1Var.invalidate();
        }
        if (pc1Var.getEmojiView() == null || !g()) {
            return;
        }
        pc1Var.getEmojiView().invalidate();
    }

    public final boolean o() {
        return getCodePointCount() > getCaptionLimit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            Bitmap bitmap = this.H;
            if (bitmap != null) {
                bitmap.recycle();
                this.H = null;
            }
            TextPaint textPaint = this.I;
            textPaint.setColor(-16777216);
            textPaint.setTextSize(ul.M(16.0f));
            String M0 = fg6.M0(2131754447, null);
            this.H = Bitmap.createBitmap((int) Math.ceil(textPaint.measureText(M0)), (int) Math.ceil(textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent), Bitmap.Config.ARGB_8888);
            new Canvas(this.H).drawText(M0, 0.0f, -((int) textPaint.getFontMetrics().ascent), textPaint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.r0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.s0 = null;
        this.u0 = null;
        Bitmap bitmap2 = this.H;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.H = null;
        }
    }

    public final boolean p() {
        pc1 pc1Var = this.f;
        boolean z = pc1Var.y;
        c26 c26Var = this.M;
        if (z && pc1Var.getEmojiView() != null) {
            if (c26Var.c()) {
                pc1Var.getEmojiView().z();
                return true;
            }
            nw3 nw3Var = pc1Var.d;
            if (nw3Var != null) {
                nw3Var.z();
                pc1Var.d.s(false);
            }
            return true;
        }
        if (pc1Var.e) {
            pc1Var.m(true);
            return true;
        }
        if ((!pc1Var.w && !c26Var.c()) || c26Var.d) {
            return false;
        }
        pc1Var.l();
        pc1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(nm0 nm0Var) {
        this.h0 = nm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        rc1 rc1Var = this.N;
        if (rc1Var != null) {
            rc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(mkc mkcVar) {
        this.j0 = mkcVar;
    }

    public void setOnKeyboardOpen(mkc mkcVar) {
        this.k0 = mkcVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.f0.c(z && !this.p0);
    }

    public void setText(CharSequence charSequence) {
        this.W = true;
        this.f.setText(charSequence);
    }

    public abstract void u(float f);

    public final void v(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        if (spannableStringBuilder == null && charSequence == null) {
            this.C0 = false;
            invalidate();
            return;
        }
        this.C0 = true;
        CharSequence charSequence2 = spannableStringBuilder;
        if (spannableStringBuilder == null) {
            charSequence2 = "";
        }
        this.D0 = new hsb(charSequence2, 14.0f, ul.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new hsb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof ed1;
    }

    public void x(int i) {
        kua kuaVar = this.L;
        if (kuaVar != null) {
            kuaVar.K();
        }
        pc1 pc1Var = this.f;
        if (pc1Var.e) {
            i = Math.max(0, pc1Var.getEmojiPadding() + a());
        } else if (pc1Var.N) {
            i = Math.max(0, pc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (kuaVar == null ? 0 : kuaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof gi8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = ul.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(jb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(n63.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        this.m0 = max > ul.M(20.0f);
        nc1 nc1Var = this.n0;
        ul.r(nc1Var);
        ul.e3(nc1Var);
        if (max < ul.M(20.0f)) {
            pc1Var.getEditText().clearFocus();
            pc1Var.m(true);
        }
    }

    public void y() {
        if (this.N != null) {
            float translationY = ((View) getParent()).getTranslationY() - this.v0.c;
            if (this.N.getY() != translationY) {
                this.N.setTranslationY(translationY);
                this.N.invalidate();
            }
        }
    }

    public void n() {
    }

    public void q(boolean z) {
    }

    public void r(int i) {
    }

    public void setUiBlurBitmap(okc okcVar) {
    }

    public void t() {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
