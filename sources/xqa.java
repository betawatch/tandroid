// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class xqa extends FrameLayout implements qd5 {
    public static long I0;
    public static boolean J0;
    public boolean A0;
    public boolean B0;
    public final RectF C0;
    private Path D0;
    public ValueAnimator E0;
    public float F0;
    public boolean G0;
    public float H;
    public final sn H0;
    public final RectF I;
    public boolean J;
    public boolean K;
    public StaticLayout L;
    public String M;
    public boolean N;
    public int O;
    public Bitmap P;
    public Paint Q;
    public boolean R;
    public final sn S;
    public final uo T;
    public qfe U;
    public CheckBoxBase V;
    public final ts2 W;
    public int a;
    public boolean a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public boolean c0;
    public final ImageReceiver d;
    public boolean d0;
    public zka e;
    public boolean e0;
    public final int f;
    public GradientDrawable f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    private Path k0;
    public pxa l0;
    public float m0;
    public xa7 n;
    public float n0;
    public float o0;
    public float p0;
    public oxa q0;
    public int r;
    private final Path r0;
    public kp4 s;
    public qfe s0;
    public qfe t0;
    public qfe u0;
    public int v0;
    public float w;
    public final Paint w0;
    public boolean x;
    public final Paint x0;
    public float y;
    public final sn y0;
    public pc1 z0;

    public xqa(Context context, ts2 ts2Var, int i) {
        super(context);
        this.a = 0;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.c = imageReceiver2;
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.d = imageReceiver3;
        this.w = 1.0f;
        this.y = 1.0f;
        this.H = 1.0f;
        this.I = new RectF();
        this.N = true;
        h63 h63Var = h63.h;
        this.S = new sn(this, 0L, 350L, h63Var);
        uo uoVar = new uo(false, true, true);
        this.T = uoVar;
        this.k0 = new Path();
        this.r0 = new Path();
        this.v0 = 0;
        this.w0 = new Paint(1);
        this.x0 = new Paint(1);
        this.y0 = new sn(this, 0L, 200L, h63Var);
        this.C0 = new RectF();
        this.H0 = new sn(this, 0L, 320L, h63Var);
        this.W = ts2Var;
        this.f = i;
        j(false, false);
        imageReceiver2.n0(this);
        imageReceiver.n0(this);
        imageReceiver3.n0(this);
        imageReceiver2.k1 = new saa(this, (byte) 5);
        uoVar.setCallback(this);
        uoVar.w(nm.M(12.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.N = nm.q.x;
        setWillNotDraw(false);
    }

    private float getPadding() {
        if (this.x) {
            return 0.0f;
        }
        return nm.O(this.r == 9 ? 1.0f : 2.0f);
    }

    private void setPrivacyType(int i) {
        if (this.O == i) {
            return;
        }
        this.O = i;
        this.P = null;
        int i2 = i != 1 ? i != 2 ? i != 3 ? i != 100 ? 0 : R.drawable.msg_pin_mini : R.drawable.msg_folders_groups : R.drawable.msg_folders_private : R.drawable.msg_stories_closefriends;
        if (i2 != 0) {
            Context context = getContext();
            HashMap hashMap = (HashMap) this.W.a;
            Bitmap bitmap = (Bitmap) hashMap.get(Integer.valueOf(i2));
            if (bitmap == null) {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), i2);
                int width = decodeResource.getWidth();
                int height = decodeResource.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                paint.setColorFilter(new PorterDuffColorFilter(-10461088, mode));
                canvas.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                Utilities.stackBlurBitmap(createBitmap, nm.M(1.0f));
                Bitmap createBitmap2 = Bitmap.createBitmap(decodeResource.getWidth(), decodeResource.getHeight(), config);
                Canvas canvas2 = new Canvas(createBitmap2);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
                canvas2.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                createBitmap.recycle();
                decodeResource.recycle();
                hashMap.put(Integer.valueOf(i2), createBitmap2);
                bitmap = createBitmap2;
            }
            this.P = bitmap;
        }
        invalidate();
    }

    @Override // qd5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.y == f && this.H == f2) {
                return;
            }
            this.y = f;
            this.H = f2;
            invalidate();
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        Path path = this.D0;
        if (path == null) {
            path = new Path();
            this.D0 = path;
        }
        path.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, f, f2);
        float M = nm.M(12.0f) * f3;
        this.D0.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.D0.close();
        canvas.clipPath(this.D0);
        canvas.scale(f / getWidth(), f2 / getHeight());
        boolean B = this.b.B();
        if (!B || f3 < 1.0f) {
            float f4 = 1.0f - f3;
            e(f4, 1.0f, f4, canvas, false);
        }
        if (B && f3 > 0.0f) {
            e(1.0f - f3, f3, 0.0f, canvas, true);
        }
        canvas.restore();
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        if (this.h0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.U0) && this.h && this.U != null) {
                float M = nm.M(5.33f);
                qfe qfeVar = this.U;
                qfeVar.p = (int) (rectF.width() - (2.0f * M));
                qfeVar.t = nm.M(14.0f);
                qfeVar.a.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(0.66f), aje.q1(0.4f * f, -16777216));
                qfeVar.c(rectF.left + M, rectF.top + nm.M(this.r <= 2 ? 15.0f : 11.33f), 1.0f, aje.q1(f, -1), canvas);
            }
        }
    }

    public final void d(Canvas canvas, RectF rectF, float f) {
        String str;
        float f2 = f;
        if (this.J) {
            ImageReceiver imageReceiver = this.c;
            if (imageReceiver == null || imageReceiver.U0) {
                float M = (nm.M(20.0f) * this.F0) + rectF.width();
                float width = rectF.width() / M;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(width, width, 0.0f, rectF.height());
                canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                int i = this.r;
                ts2 ts2Var = this.W;
                if (i != 9 && this.L == null && (str = this.M) != null) {
                    this.L = new StaticLayout(this.M, (TextPaint) ts2Var.b, (int) Math.ceil(((TextPaint) ts2Var.b).measureText(str)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else if ((i >= 9 || this.M == null) && this.L != null) {
                    this.L = null;
                }
                boolean q = q(M);
                int M2 = nm.M(8.0f);
                StaticLayout staticLayout = this.L;
                int width2 = M2 + (staticLayout != null ? staticLayout.getWidth() : 0) + (this.N ? nm.M(10.0f) : 0);
                canvas.translate(nm.M(5.0f), (((rectF.height() + nm.M(1.0f)) - nm.M(17.0f)) - nm.M(4.0f)) - (q ? nm.M(22.0f) : 0));
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, 0.0f, width2, nm.M(17.0f));
                int alpha = aje.c2.getAlpha();
                aje.c2.setAlpha((int) (alpha * f2));
                canvas.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), aje.c2);
                aje.c2.setAlpha(alpha);
                if (this.N) {
                    canvas.save();
                    float M3 = this.L == null ? nm.M(5.0f) : nm.M(4.0f);
                    int M4 = nm.M(17.0f);
                    Drawable drawable = (Drawable) ts2Var.d;
                    Drawable drawable2 = (Drawable) ts2Var.d;
                    canvas.translate(M3, (M4 - drawable.getIntrinsicHeight()) / 2.0f);
                    drawable2.setAlpha((int) (this.w * 255.0f * f2));
                    drawable2.draw(canvas);
                    canvas.restore();
                }
                if (this.L != null) {
                    canvas.translate(nm.M((this.N ? 10 : 0) + 4), (nm.M(17.0f) - this.L.getHeight()) / 2.0f);
                    TextPaint textPaint = (TextPaint) ts2Var.b;
                    TextPaint textPaint2 = (TextPaint) ts2Var.b;
                    int alpha2 = textPaint.getAlpha();
                    textPaint2.setAlpha((int) (alpha2 * f2));
                    this.L.draw(canvas);
                    textPaint2.setAlpha(alpha2);
                }
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x05f3, code lost:
    
        if (r0.getProgress() != 0.0f) goto L172;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(float f, float f2, float f3, Canvas canvas, boolean z) {
        float f4;
        float f5;
        RectF rectF;
        float f6;
        float f7;
        boolean z2;
        Canvas canvas2;
        float f8;
        float f9;
        float f10;
        xqa xqaVar;
        ImageReceiver imageReceiver;
        float f11;
        RectF rectF2;
        float f12;
        RectF rectF3;
        float f13;
        float M;
        float f14;
        Drawable drawable;
        float f15;
        Canvas canvas3;
        float f16;
        ImageReceiver imageReceiver2;
        int i;
        float f17;
        int i2;
        int i3;
        kp4 kp4Var;
        float padding = getPadding() * f;
        float f18 = this.c0 ? padding : 0.0f;
        float e = this.H0.e(this.G0);
        float measuredWidth = (getMeasuredWidth() - f18) - padding;
        float measuredHeight = (getMeasuredHeight() - 0.0f) - padding;
        ImageReceiver imageReceiver3 = z ? this.b : this.c;
        imageReceiver3.setAlpha(f2);
        RectF rectF4 = imageReceiver3.T0;
        if ((this.n != null || this.v0 == 1) && imageReceiver3.A() && imageReceiver3.l1 == 1.0f && this.w == 1.0f) {
            f4 = 1.0f;
            f5 = f18;
        } else {
            if (getParent() == null || (kp4Var = this.s) == null) {
                f4 = 1.0f;
            } else {
                int measuredWidth2 = ((View) getParent()).getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                float f19 = -getX();
                kp4Var.S = measuredWidth2;
                kp4Var.T = measuredHeight2;
                kp4Var.U = f19;
                this.s.updateColors();
                this.s.f();
                f4 = 1.0f;
                canvas.drawRect(f18, padding, f18 + measuredWidth, padding + measuredHeight, this.s.getPaint());
            }
            f5 = f18;
            invalidate();
        }
        float f20 = this.w;
        if (f20 != f4) {
            f6 = f4;
            f7 = padding;
            rectF = rectF4;
            z2 = true;
            canvas.saveLayerAlpha(0.0f, 0.0f, f5 + padding + measuredWidth, padding + 0.0f + measuredHeight, (int) (f20 * 255.0f), 31);
        } else {
            rectF = rectF4;
            f6 = f4;
            f7 = padding;
            z2 = true;
            canvas.save();
        }
        CheckBoxBase checkBoxBase = this.V;
        ts2 ts2Var = this.W;
        if (((checkBoxBase == null || !checkBoxBase.q) && !PhotoViewer.Q0(this.n)) || this.A0) {
            canvas2 = canvas;
            f8 = f5;
        } else {
            canvas2 = canvas;
            f8 = f5;
            canvas2.drawRect(f8, 0.0f, (f5 + measuredWidth) - f7, (measuredHeight + 0.0f) - f7, (Paint) ts2Var.c);
        }
        boolean z3 = this.h0;
        ImageReceiver imageReceiver4 = this.d;
        if (z3 && this.r == z2) {
            float height = getHeight() * 0.72f;
            f9 = 2.0f;
            GradientDrawable gradientDrawable = this.f0;
            if (gradientDrawable != null) {
                gradientDrawable.setBounds(0, 0, getWidth(), getHeight());
                this.f0.draw(canvas2);
            } else if (!this.g0 && imageReceiver3.m() != null) {
                this.g0 = z2;
                Bitmap m = imageReceiver3.m();
                boolean o = aje.I.o();
                if (m == null) {
                    int[] iArr = {0, 0};
                    if (this.g0) {
                        this.f0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
                        invalidate();
                        this.g0 = false;
                    }
                } else {
                    int[] b = aih.b(m, o);
                    if (this.g0) {
                        this.f0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b);
                        invalidate();
                        this.g0 = false;
                    }
                }
            }
            imageReceiver3.g0((measuredWidth - height) / 2.0f, 0.0f, height, getHeight());
        } else {
            f9 = 2.0f;
            if (this.F0 > 0.0f) {
                float M2 = nm.M(this.A0 ? 7.0f : 10.0f) * this.F0;
                float f21 = f8 + M2;
                float f22 = f7 + M2;
                float f23 = M2 * 2.0f;
                float f24 = measuredWidth - f23;
                float f25 = measuredHeight - f23;
                imageReceiver3.g0(f21, f22, f24, f25);
                imageReceiver4.g0(f21, f22, f24, f25);
            } else {
                imageReceiver3.g0(f8, f7, measuredWidth, measuredHeight);
                imageReceiver4.g0(f8, f7, measuredWidth, measuredHeight);
            }
        }
        float M3 = nm.M(18.0f) / this.y;
        float M4 = nm.M(f6) / this.y;
        float M5 = nm.M(8.0f) / this.y;
        int V1 = (int) nm.V1((this.c0 && this.e0) ? M3 : M4, M5, this.F0);
        if (!this.d0 || !this.e0) {
            M3 = M4;
        }
        imageReceiver3.p0(V1, (int) nm.V1(M3, M5, this.F0), (int) nm.V1(M4, M5, this.F0), (int) nm.V1(M4, M5, this.F0));
        if (this.A0) {
            canvas2.save();
            if (this.B0 || this.G0) {
                canvas2.translate(imageReceiver3.q(), imageReceiver3.r());
                zka zkaVar = this.e;
                if (zkaVar == null) {
                    zkaVar = new zka(this);
                    this.e = zkaVar;
                }
                zkaVar.a(canvas2, Math.max(this.F0, e));
                float f26 = f6 - (e * 0.075f);
                canvas2.scale(f26, f26);
                canvas2.translate(-imageReceiver3.q(), -imageReceiver3.r());
            }
        }
        if (PhotoViewer.Q0(this.n)) {
            f10 = e;
            xqaVar = this;
            imageReceiver = imageReceiver3;
            f11 = 0.075f;
            rectF2 = rectF;
            f12 = 0.5f;
        } else {
            imageReceiver3.g(canvas2);
            xa7 xa7Var = this.n;
            if (xa7Var == null || !xa7Var.D2() || this.n.P0) {
                f10 = e;
                xqaVar = this;
                imageReceiver = imageReceiver3;
                f11 = 0.075f;
                rectF2 = rectF;
                f12 = 0.5f;
            } else {
                canvas2.save();
                canvas2.clipRect(f8, 0.0f, (f8 + measuredWidth) - f7, (measuredHeight + 0.0f) - f7);
                if (this.m0 != 0.0f) {
                    this.k0.rewind();
                    this.k0.addCircle(this.n0, this.o0, this.p0 * this.m0, Path.Direction.CW);
                    canvas2.clipPath(this.k0, Region.Op.DIFFERENCE);
                }
                imageReceiver4.g(canvas2);
                if (this.q0 != null) {
                    canvas2.clipRect(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                    imageReceiver2 = imageReceiver3;
                    Canvas canvas4 = canvas2;
                    f15 = e;
                    f16 = f6;
                    f11 = 0.075f;
                    rectF2 = rectF;
                    f12 = 0.5f;
                    i = 1;
                    this.q0.c(canvas4, this, (int) imageReceiver3.Q0, (int) imageReceiver3.R0, 1.0f, false);
                    canvas3 = canvas4;
                    xqaVar = this;
                } else {
                    Canvas canvas5 = canvas2;
                    f15 = e;
                    canvas3 = canvas5;
                    f16 = f6;
                    xqaVar = this;
                    imageReceiver2 = imageReceiver3;
                    f11 = 0.075f;
                    rectF2 = rectF;
                    f12 = 0.5f;
                    i = 1;
                    pxa pxaVar = xqaVar.l0;
                    if (pxaVar == null) {
                        pxaVar = new pxa();
                        xqaVar.l0 = pxaVar;
                    }
                    pxaVar.h(ro2.p(-1, 82));
                    xqaVar.l0.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) imageReceiver2.w());
                    xqaVar.l0.draw(canvas3);
                }
                canvas3.restore();
                if (xqaVar.n.B4()) {
                    qfe qfeVar = xqaVar.s0;
                    if (qfeVar == null) {
                        f17 = f16;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ".concat(ki6.M0(2131748124, null)));
                        spannableStringBuilder.setSpan(new so2(R.drawable.filled_sensitive, 0), 0, i, 33);
                        qfe qfeVar2 = new qfe(spannableStringBuilder, 14.0f, nm.r1("fonts/rmedium.ttf"));
                        xqaVar.s0 = qfeVar2;
                        qfeVar = qfeVar2;
                    } else {
                        f17 = f16;
                    }
                    if (measuredWidth < (nm.M(13.0f) << i) + qfeVar.c && (qfeVar = xqaVar.t0) == null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ".concat(ki6.M0(2131748123, null)));
                        spannableStringBuilder2.setSpan(new so2(R.drawable.filled_sensitive, 0), 0, i, 33);
                        qfe qfeVar3 = new qfe(spannableStringBuilder2, 14.0f, nm.r1("fonts/rmedium.ttf"));
                        xqaVar.t0 = qfeVar3;
                        qfeVar = qfeVar3;
                    }
                    if (measuredWidth < (nm.M(26.0f) << i) + qfeVar.c) {
                        qfeVar = xqaVar.u0;
                        if (qfeVar == null) {
                            qfe qfeVar4 = new qfe(new SpannableStringBuilder(ki6.M0(2131748123, null)), 13.0f, nm.r1("fonts/rmedium.ttf"));
                            xqaVar.u0 = qfeVar4;
                            qfeVar = qfeVar4;
                        }
                        i2 = 10;
                        i3 = 28;
                    } else {
                        i2 = 13;
                        i3 = 32;
                    }
                    float f27 = (imageReceiver2.Q0 / f9) + imageReceiver2.O0;
                    float f28 = (imageReceiver2.R0 / f9) + imageReceiver2.P0;
                    float M6 = qfeVar.c + nm.M(i2 << 1);
                    float M7 = nm.M(i3) / f9;
                    qfe qfeVar5 = qfeVar;
                    float V12 = nm.V1(0.8f, f17, f17 - xqaVar.m0);
                    RectF rectF5 = nm.P;
                    float f29 = M6 / f9;
                    float f30 = f29 * V12;
                    float f31 = M7 * V12;
                    f10 = f15;
                    rectF5.set(f27 - f30, f28 - f31, f27 + f30, f28 + f31);
                    xqaVar.r0.reset();
                    xqaVar.r0.addRoundRect(rectF5, M7, M7, Path.Direction.CW);
                    canvas3.save();
                    canvas3.clipPath(xqaVar.r0);
                    float alpha = imageReceiver4.getAlpha();
                    imageReceiver4.setAlpha((1.0f - xqaVar.m0) * alpha);
                    imageReceiver4.g(canvas3);
                    imageReceiver4.setAlpha(alpha);
                    canvas3.restore();
                    Paint W0 = aje.W0("paintChatTimeBackground");
                    int alpha2 = W0.getAlpha();
                    imageReceiver = imageReceiver2;
                    W0.setAlpha((int) rh4.h(1.0f, xqaVar.m0, alpha2, 0.35f));
                    canvas3.drawRoundRect(rectF5, M7, M7, W0);
                    W0.setAlpha(alpha2);
                    canvas3.save();
                    canvas3.scale(V12, V12, f27, f28);
                    Canvas canvas6 = canvas3;
                    qfeVar5.c(nm.M(i2) + (f27 - f29), f28, 1.0f - xqaVar.m0, -1, canvas6);
                    canvas2 = canvas6;
                    canvas2.restore();
                } else {
                    f10 = f15;
                    imageReceiver = imageReceiver2;
                    canvas2 = canvas3;
                }
                xqaVar.invalidate();
            }
            if (!xqaVar.h) {
                float f32 = xqaVar.b0;
                if (f32 > 0.0f) {
                    ((Paint) ts2Var.f).setColor(ro2.p(-16777216, (int) (f32 * f12 * 255.0f)));
                    canvas2.drawRect(rectF2, (Paint) ts2Var.f);
                }
            }
        }
        if (xqaVar.i0) {
            Paint paint = xqaVar.w0;
            paint.setColor(805306368);
            canvas2.drawRect(rectF2, paint);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint2 = xqaVar.x0;
            paint2.setStyle(style);
            paint2.setColor(-1);
            paint2.setStrokeWidth(nm.M(3.0f));
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            float M8 = nm.M(18.0f);
            RectF rectF6 = nm.P;
            rectF6.set(imageReceiver.q() - M8, imageReceiver.r() - M8, imageReceiver.q() + M8, imageReceiver.r() + M8);
            float currentTimeMillis = ((System.currentTimeMillis() % 1500) / 1500.0f) * 360.0f;
            xa7 xa7Var2 = xqaVar.n;
            canvas2.drawArc(rectF6, currentTimeMillis, xqaVar.y0.f(false, nm.V1(0.15f, 0.95f, xa7Var2 != null ? xa7Var2.L1() : 0.0f)) * 360.0f, false, paint2);
            xqaVar.invalidate();
        }
        ImageReceiver imageReceiver5 = imageReceiver;
        float f33 = imageReceiver5.O0;
        float f34 = imageReceiver5.P0;
        float v = imageReceiver5.v();
        float w = imageReceiver5.w();
        RectF rectF7 = xqaVar.C0;
        rectF7.set(f33, f34, v, w);
        if (xqaVar.y == 1.0f) {
            rectF3 = rectF7;
        } else {
            canvas2.save();
            float f35 = 1.0f / xqaVar.y;
            canvas2.scale(f35, f35, rectF7.left, rectF7.top);
            float f36 = rectF7.left;
            float f37 = rectF7.top;
            float width = (rectF7.width() * xqaVar.y) + f36;
            float height2 = (rectF7.height() * xqaVar.y) + rectF7.top;
            rectF3 = xqaVar.I;
            rectF3.set(f36, f37, width, height2);
        }
        if (xqaVar.K && (drawable = aje.f3) != null) {
            drawable.setBounds((int) (rectF3.left + nm.M(8.0f)), (int) (rectF3.top + nm.M(8.0f)), (int) ((aje.f3.getIntrinsicWidth() * 0.75f) + rectF3.left + nm.M(8.0f)), (int) ((aje.f3.getIntrinsicHeight() * 0.75f) + rectF3.top + nm.M(8.0f)));
            aje.f3.draw(canvas2);
        }
        xqaVar.d(canvas2, rectF3, f3);
        xqaVar.g(canvas2, rectF3, f3);
        if (xqaVar.h) {
            xqaVar.c(canvas2, rectF3, f3);
        } else {
            xqaVar.f(canvas2, rectF3, f3);
        }
        if (rectF3 != rectF7) {
            canvas2.restore();
        }
        if (xqaVar.A0) {
            canvas2.restore();
        }
        CheckBoxBase checkBoxBase2 = xqaVar.V;
        if (checkBoxBase2 != null) {
            float f38 = xqaVar.v0 != 1 ? 0.0f : 0.0f;
            canvas2.save();
            if (xqaVar.A0 && (xqaVar.B0 || xqaVar.G0)) {
                canvas2.translate(imageReceiver5.q(), imageReceiver5.r());
                zka zkaVar2 = xqaVar.e;
                if (zkaVar2 == null) {
                    zkaVar2 = new zka(xqaVar);
                    xqaVar.e = zkaVar2;
                }
                float f39 = f10;
                zkaVar2.a(canvas2, Math.max(xqaVar.F0, f39) * f12);
                f13 = 1.0f;
                float f40 = 1.0f - (f39 * f11);
                canvas2.scale(f40, f40);
                canvas2.translate(-imageReceiver5.q(), -imageReceiver5.r());
            } else {
                f13 = 1.0f;
            }
            float f41 = xqaVar.y;
            float f42 = measuredWidth * f41;
            if (f41 != f13) {
                float f43 = f13 / f41;
                canvas2.scale(f43, f43);
            }
            if (xqaVar.v0 == 1) {
                M = ((f42 + nm.M(f9)) - nm.M(25.0f)) - nm.M(4.0f);
                f14 = nm.M(4.0f);
            } else if (xqaVar.A0) {
                M = (f42 + nm.M(f9)) - nm.M((xqaVar.F0 * 5.0f) + 22.0f);
                f14 = (nm.M(5.0f) * xqaVar.F0) + nm.M(-2.0f);
            } else {
                M = (f42 + nm.M(f9)) - nm.M(25.0f);
                f14 = f38;
            }
            float f44 = xqaVar.H;
            if (f44 != 1.0f) {
                canvas2.scale(f44, f44, xqaVar.V.b.width() + M, f14);
            }
            canvas2.translate(M, f14);
            xqaVar.V.a(canvas2);
            if (xqaVar.z0 != null) {
                RectF rectF8 = nm.P;
                rectF8.set(M, f14, xqaVar.V.b.width() + M, xqaVar.V.b.height() + f14);
                pc1 pc1Var = xqaVar.z0;
                pc1Var.i = false;
                pc1Var.c = 0;
                pc1Var.a(rectF8);
            }
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void f(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap;
        if (!this.h0 || (bitmap = this.P) == null || bitmap.isRecycled()) {
            return;
        }
        int M = nm.M((rectF.width() / ((nm.M(20.0f) * this.F0) + rectF.width())) * 17.33f);
        canvas.save();
        float f2 = M;
        canvas.translate((rectF.right - f2) - nm.M(5.66f), rectF.top + nm.M(5.66f));
        Paint paint = this.Q;
        if (paint == null) {
            paint = new Paint(3);
            this.Q = paint;
        }
        paint.setAlpha((int) (f * 255.0f));
        RectF rectF2 = nm.P;
        rectF2.set(0.0f, 0.0f, f2, f2);
        canvas.drawBitmap(this.P, (Rect) null, rectF2, this.Q);
        canvas.restore();
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        if (this.h0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.U0) && this.r < 5) {
                float M = (nm.M(20.0f) * this.F0) + rectF.width();
                float width = rectF.width() / M;
                boolean q = q(M);
                float e = this.S.e(this.R);
                float f2 = f * e;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                if (e > 0.0f) {
                    canvas.save();
                    canvas.translate(rectF.left, rectF.top);
                    canvas.scale(width, width, q ? 0.0f : rectF.width(), rectF.height());
                    canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                    float M2 = nm.M(26.0f);
                    uo uoVar = this.T;
                    float c = uoVar.c() + M2;
                    canvas.translate(q ? nm.M(5.0f) : (rectF.width() - nm.M(5.0f)) - c, ((rectF.height() + nm.M(1.0f)) - nm.M(17.0f)) - nm.M(4.0f));
                    RectF rectF2 = nm.P;
                    rectF2.set(0.0f, 0.0f, c, nm.M(17.0f));
                    int alpha = aje.c2.getAlpha();
                    aje.c2.setAlpha((int) (alpha * f2));
                    canvas.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), aje.c2);
                    aje.c2.setAlpha(alpha);
                    canvas.save();
                    float M3 = nm.M(3.0f);
                    int M4 = nm.M(17.0f);
                    ts2 ts2Var = this.W;
                    Drawable drawable = (Drawable) ts2Var.e;
                    Drawable drawable2 = (Drawable) ts2Var.e;
                    canvas.translate(M3, (M4 - drawable.getBounds().height()) / 2.0f);
                    drawable2.setAlpha((int) (this.w * 255.0f * f2));
                    drawable2.draw(canvas);
                    canvas.restore();
                    canvas.translate(nm.M(22.0f), 0.0f);
                    uoVar.setBounds(0, 0, (int) c, nm.M(17.0f));
                    uoVar.C = (int) (f2 * 255.0f);
                    uoVar.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public int getMessageId() {
        xa7 xa7Var = this.n;
        if (xa7Var != null) {
            return xa7Var.j1();
        }
        return 0;
    }

    public xa7 getMessageObject() {
        return this.n;
    }

    public int getStyle() {
        return this.v0;
    }

    public final int h(xa7 xa7Var) {
        TL_stories.StoryItem storyItem;
        if (this.j0) {
            return 100;
        }
        if (!this.h0 || xa7Var == null || (storyItem = xa7Var.l) == null) {
            return -1;
        }
        aib aibVar = storyItem.parsedPrivacy;
        if (aibVar == null) {
            aibVar = new aib(this.f, storyItem.privacy);
            storyItem.parsedPrivacy = aibVar;
        }
        int i = aibVar.a;
        if (i == 2 || i == 1 || i == 3) {
            return i;
        }
        return -1;
    }

    public final void j(boolean z, boolean z2) {
        int i;
        CheckBoxBase checkBoxBase = this.V;
        byte b = 1;
        if ((checkBoxBase != null && checkBoxBase.q) == z) {
            return;
        }
        if (checkBoxBase == null) {
            CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, null, this);
            this.V = checkBoxBase2;
            checkBoxBase2.h(-1, aje.ui, aje.e7);
            if (this.A0 && (i = this.a) != 0) {
                CheckBoxBase checkBoxBase3 = this.V;
                int s = aje.s(i, aje.q1(0.25f, -1));
                if (checkBoxBase3.x != s) {
                    checkBoxBase3.x = s;
                    checkBoxBase3.b();
                }
            }
            this.V.k(false);
            this.V.d(1);
            this.V.e(0, 0, nm.M(24.0f), nm.M(24.0f));
            if (this.a0) {
                this.V.l = true;
            }
        }
        this.V.f(-1, z, z2);
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            this.E0 = null;
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F0, z ? 1.0f : 0.0f);
            this.E0 = ofFloat;
            ofFloat.addUpdateListener(new bg0(this, (byte) 12));
            this.E0.setDuration(200L);
            this.E0.addListener(new bpa(this, z, b));
            this.E0.start();
        } else {
            this.F0 = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i, xa7 xa7Var, boolean z) {
        TLRPC.Document document;
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        TLRPC.Document document2;
        TL_stories.StoryItem storyItem;
        String str;
        String str2;
        boolean z2;
        float f;
        float f2;
        ImageReceiver imageReceiver;
        j2d j2dVar;
        String str3;
        dsc dscVar;
        xa7 xa7Var2;
        int i2 = i;
        if (i2 < 1) {
            i2 = 1;
        }
        int i3 = this.r;
        this.r = i2;
        xa7 xa7Var3 = this.n;
        if (xa7Var3 == null) {
            if (xa7Var == null) {
                return;
            }
        } else if (xa7Var != null && xa7Var3.j1() == xa7Var.j1()) {
            xa7 xa7Var4 = this.n;
            if ((xa7Var4 != null ? xa7Var4.m : null) == xa7Var.m) {
                if ((xa7Var4 != null ? xa7Var4.j : null) == xa7Var.j) {
                    TLRPC.MessageMedia messageMedia = (xa7Var4 == null || (storyItem = xa7Var4.l) == null) ? null : storyItem.media;
                    TL_stories.StoryItem storyItem2 = xa7Var.l;
                    TLRPC.MessageMedia messageMedia2 = storyItem2 == null ? null : storyItem2.media;
                    if (messageMedia != null ? !(messageMedia2 == null || ((document = messageMedia.document) == null ? (photo = messageMedia.photo) == null || (photo2 = messageMedia2.photo) == null || photo2.id != photo.id : (document2 = messageMedia2.document) == null || document2.id != document.id)) : messageMedia2 == null) {
                        if (i3 == i2) {
                            int i4 = this.O;
                            if ((i4 == 100) == this.j0 && i4 == h(xa7Var) && !z) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        boolean z3 = (z || i3 == i2 || (xa7Var2 = this.n) == null || xa7Var == null || xa7Var2.j1() != xa7Var.j1() || xa7.E0(this.n.k) != xa7.E0(xa7Var.k)) ? false : true;
        this.n = xa7Var;
        this.h0 = xa7Var != null && xa7Var.J4();
        xa7 xa7Var5 = this.n;
        this.i0 = (xa7Var5 == null || xa7Var5.m == null) ? false : true;
        p();
        uo uoVar = this.T;
        sn snVar = this.S;
        ImageReceiver imageReceiver2 = this.b;
        ImageReceiver imageReceiver3 = this.c;
        ImageReceiver imageReceiver4 = this.d;
        if (xa7Var == null) {
            imageReceiver3.J();
            imageReceiver2.J();
            imageReceiver4.J();
            this.M = null;
            this.R = false;
            snVar.f(true, 0.0f);
            uoVar.t("", false, true);
            this.L = null;
            this.J = false;
            this.K = false;
            this.g0 = false;
            this.f0 = null;
            this.O = -1;
            this.P = null;
            this.U = null;
            o();
            return;
        }
        TL_stories.StoryItem storyItem3 = xa7Var.l;
        if (this.a0) {
            imageReceiver3.H();
            imageReceiver2.H();
            imageReceiver4.H();
        }
        ImageReceiver imageReceiver5 = z ? imageReceiver2 : imageReceiver3;
        imageReceiver5.E0 = z3;
        imageReceiver5.n1 = z3 ? (byte) 2 : (byte) 1;
        int i5 = this.f;
        String I1 = gj7.w1(i5).I1(xa7Var.k.restriction_reason);
        int i6 = nm.q.x;
        float f3 = nm.p;
        int i7 = (int) ((i6 / i2) / f3);
        if (z) {
            i7 = (((int) (i6 / f3)) * 3) / 5;
        }
        SparseArray sparseArray = (SparseArray) this.W.h;
        String str4 = (String) sparseArray.get(i7);
        boolean z4 = z3;
        if (str4 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i7);
            str = I1;
            sb.append("_");
            sb.append(i7);
            sb.append("_isc");
            String sb2 = sb.toString();
            sparseArray.put(i7, sb2);
            str2 = sb2;
        } else {
            str = I1;
            str2 = str4;
        }
        int b1 = (i2 <= 2 || z) ? nm.b1(false) : yv7.q5;
        this.M = null;
        this.L = null;
        this.J = false;
        this.K = false;
        imageReceiver3.e();
        imageReceiver2.e();
        if (!this.h0 || (dscVar = storyItem3.views) == null) {
            z2 = true;
            this.R = false;
            f = 0.0f;
            snVar.f(true, 0.0f);
            uoVar.t("", false, true);
        } else {
            int i8 = dscVar.views_count;
            this.R = i8 > 0;
            z2 = true;
            uoVar.t(nm.p0(i8, 0), false, true);
            f = 0.0f;
        }
        if (this.R) {
            f = 1.0f;
        }
        snVar.f(z2, f);
        xa7 xa7Var6 = xa7Var.j != null ? storyItem3 : xa7Var;
        if (TextUtils.isEmpty(str)) {
            if (storyItem3 == 0 || !(storyItem3.media instanceof TLRPC.TL_messageMediaUnsupported)) {
                ceb cebVar = xa7Var.m;
                if (cebVar == null || (str3 = cebVar.f) == null) {
                    ImageReceiver imageReceiver6 = imageReceiver5;
                    TLRPC.Document I02 = xa7Var.I0();
                    TLRPC.Photo H1 = xa7.H1(xa7Var.k);
                    if (xa7.X4(I02)) {
                        this.J = !xa7Var.Q3();
                        this.K = xa7Var.Q3();
                        if (i2 == 9 || xa7Var.Q3()) {
                            f2 = 1.0f;
                        } else {
                            f2 = 1.0f;
                            this.M = nm.h0((int) xa7Var.P0(), false, false);
                        }
                        TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
                        if ((r1 instanceof TLRPC.TL_messageMediaDocument ? ((TLRPC.TL_messageMediaDocument) r1).video_cover : (r1 == null || (j2dVar = r1.webpage) == null || !j2dVar.video_cover_photo) ? null : j2dVar.photo) != null) {
                            TLRPC.PhotoSize y = og4.y(xa7Var.p0, 50, false, null, false);
                            TLRPC.PhotoSize y2 = og4.y(xa7Var.p0, b1, false, y, this.h0);
                            if (y2 == y) {
                                y = null;
                            }
                            BitmapDrawable bitmapDrawable = xa7Var.I1;
                            TLObject tLObject = xa7Var.n0;
                            if (bitmapDrawable != null) {
                                imageReceiver6.X(yt5.f(y2, tLObject), str2, null, null, xa7Var.I1, y2 != null ? y2.size : 0L, null, xa7Var6, xa7.g6(xa7Var.k) ? 2 : 1);
                            } else {
                                String str5 = str2;
                                imageReceiver6.X(yt5.f(y2, tLObject), str5, yt5.f(y, xa7Var.n0), str5.concat("_b"), null, y2 != null ? y2.size : 0L, null, xa7Var6, xa7.g6(xa7Var.k) ? 2 : 1);
                            }
                        } else {
                            TLRPC.Document I03 = xa7Var.I0();
                            TLRPC.PhotoSize y3 = og4.y(I03.thumbs, 50, false, null, false);
                            TLRPC.PhotoSize y4 = og4.y(I03.thumbs, b1, false, null, this.h0);
                            if (y3 == y4 && !this.h0) {
                                y4 = null;
                            }
                            if (y3 != null) {
                                if (xa7Var.I1 != null) {
                                    imageReceiver6.b0(yt5.c(y4, I03), str2, xa7Var.I1, null, xa7Var6, 0);
                                } else {
                                    imageReceiver6.X(yt5.c(y4, I03), str2, yt5.c(y3, I03), str2.concat("_b"), null, 0L, null, xa7Var6, 0);
                                }
                            }
                            imageReceiver = imageReceiver6;
                        }
                        imageReceiver = imageReceiver6;
                        imageReceiver.E0 = false;
                        if (z4 && imageReceiver.G0 != null && !imageReceiver.F0 && imageReceiver.W != null && imageReceiver.l1 == f2) {
                            imageReceiver.K(2, null);
                        }
                        if (imageReceiver4.m() != null) {
                            imageReceiver4.m().recycle();
                            imageReceiver4.e0(null);
                        }
                        if (imageReceiver.m() != null && this.n.D2() && !this.n.O0) {
                            imageReceiver4.d0(Utilities.E(imageReceiver.m(), false));
                        }
                        if (storyItem3 != 0) {
                            imageReceiver.a(new vkb(storyItem3));
                        }
                        setPrivacyType(h(xa7Var));
                        if (this.h) {
                            long E0 = xa7.E0(xa7Var.k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.append((CharSequence) gj7.w1(i5).E1(E0, false));
                            fe0 fe0Var = new fe0(i2 == 2 ? 16.0f : 13.66f, i5, this);
                            fe0Var.c(E0);
                            spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
                            this.U = new qfe(spannableStringBuilder, i2 == 2 ? 14.0f : 10.1666f, nm.o());
                        }
                        o();
                        invalidate();
                    }
                    f2 = 1.0f;
                    if (H1 != null && !xa7Var.p0.isEmpty()) {
                        if (!xa7Var.z0) {
                            if (System.currentTimeMillis() - I0 > 5000) {
                                I0 = System.currentTimeMillis();
                                J0 = au3.q(i5).d(xa7Var);
                            }
                            if (!J0 && !this.h0) {
                                BitmapDrawable bitmapDrawable2 = xa7Var.I1;
                                if (bitmapDrawable2 != null) {
                                    imageReceiver6.X(null, null, null, null, bitmapDrawable2, 0L, null, xa7Var6, 0);
                                } else {
                                    imageReceiver6.X(null, null, yt5.f(og4.y(xa7Var.p0, 50, false, null, false), xa7Var.n0), "b", null, 0L, null, xa7Var6, 0);
                                }
                                imageReceiver = imageReceiver6;
                                imageReceiver.E0 = false;
                                if (z4) {
                                    imageReceiver.K(2, null);
                                }
                                if (imageReceiver4.m() != null) {
                                }
                                if (imageReceiver.m() != null) {
                                    imageReceiver4.d0(Utilities.E(imageReceiver.m(), false));
                                }
                                if (storyItem3 != 0) {
                                }
                                setPrivacyType(h(xa7Var));
                                if (this.h) {
                                }
                                o();
                                invalidate();
                            }
                        }
                        TLRPC.PhotoSize y5 = og4.y(xa7Var.p0, 50, false, null, false);
                        TLRPC.PhotoSize y6 = og4.y(xa7Var.p0, b1, false, y5, this.h0);
                        if (y6 == y5) {
                            y5 = null;
                        }
                        BitmapDrawable bitmapDrawable3 = xa7Var.I1;
                        TLObject tLObject2 = xa7Var.n0;
                        if (bitmapDrawable3 != null) {
                            imageReceiver6.X(yt5.f(y6, tLObject2), str2, null, null, xa7Var.I1, y6 != null ? y6.size : 0L, null, xa7Var6, xa7.g6(xa7Var.k) ? 2 : 1);
                        } else {
                            String str6 = str2;
                            imageReceiver6.X(yt5.f(y6, tLObject2), str6, z ? null : yt5.f(y5, xa7Var.n0), str6.concat("_b"), null, y6 != null ? y6.size : 0L, null, xa7Var6, xa7.g6(xa7Var.k) ? 2 : 1);
                        }
                        imageReceiver = imageReceiver6;
                        imageReceiver.E0 = false;
                        if (z4) {
                        }
                        if (imageReceiver4.m() != null) {
                        }
                        if (imageReceiver.m() != null) {
                        }
                        if (storyItem3 != 0) {
                        }
                        setPrivacyType(h(xa7Var));
                        if (this.h) {
                        }
                        o();
                        invalidate();
                    }
                    imageReceiver = imageReceiver6;
                } else {
                    ImageReceiver imageReceiver7 = imageReceiver5;
                    imageReceiver7.b0(yt5.g(str3), str2, null, null, xa7Var6, 0);
                    imageReceiver = imageReceiver7;
                }
            } else {
                storyItem3.dialogId = xa7.E0(xa7Var.k);
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_emoji_recent).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(1090519039, PorterDuff.Mode.SRC_IN));
                imageReceiver5.e0(new vo2(new ColorDrawable(-13421773), mutate));
                imageReceiver = imageReceiver5;
            }
            f2 = 1.0f;
            imageReceiver.E0 = false;
            if (z4) {
            }
            if (imageReceiver4.m() != null) {
            }
            if (imageReceiver.m() != null) {
            }
            if (storyItem3 != 0) {
            }
            setPrivacyType(h(xa7Var));
            if (this.h) {
            }
            o();
            invalidate();
        }
        imageReceiver = imageReceiver5;
        f2 = 1.0f;
        imageReceiver.e0(getContext().getDrawable(R.drawable.photo_placeholder_in));
        imageReceiver.E0 = false;
        if (z4) {
        }
        if (imageReceiver4.m() != null) {
        }
        if (imageReceiver.m() != null) {
        }
        if (storyItem3 != 0) {
        }
        setPrivacyType(h(xa7Var));
        if (this.h) {
        }
        o();
        invalidate();
    }

    public final void l(boolean z, boolean z2) {
        if (this.G0 == z) {
            return;
        }
        this.G0 = z;
        if (!z2) {
            this.H0.a(z);
        }
        invalidate();
    }

    public final void m(String str, boolean z) {
        this.M = str;
        this.J = true;
        this.K = false;
        StaticLayout staticLayout = this.L;
        if (staticLayout != null && !staticLayout.getText().toString().equals(str)) {
            this.L = null;
        }
        this.N = z;
    }

    public final void n(float f, float f2) {
        this.n0 = f;
        this.o0 = f2;
        this.p0 = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) trh.a(this.p0 * 0.3f, 250.0f, 550.0f));
        duration.setInterpolator(h63.j);
        duration.addUpdateListener(new k6a(this, (byte) 13));
        duration.addListener(new kw8((Object) this, (byte) 28));
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[Catch: Exception -> 0x00dc, TRY_ENTER, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0002, B:5:0x0006, B:8:0x000a, B:10:0x0017, B:12:0x001b, B:13:0x0025, B:15:0x002c, B:17:0x0080, B:20:0x0088, B:21:0x008b, B:23:0x0090, B:26:0x009e, B:28:0x00a2, B:30:0x00a6, B:31:0x00b8, B:33:0x00bc, B:34:0x00d4, B:36:0x0034, B:38:0x003a, B:39:0x007c, B:40:0x0046, B:42:0x004e, B:44:0x0056, B:46:0x005a, B:48:0x005e, B:50:0x0068, B:52:0x0071), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0002, B:5:0x0006, B:8:0x000a, B:10:0x0017, B:12:0x001b, B:13:0x0025, B:15:0x002c, B:17:0x0080, B:20:0x0088, B:21:0x008b, B:23:0x0090, B:26:0x009e, B:28:0x00a2, B:30:0x00a6, B:31:0x00b8, B:33:0x00bc, B:34:0x00d4, B:36:0x0034, B:38:0x003a, B:39:0x007c, B:40:0x0046, B:42:0x004e, B:44:0x0056, B:46:0x005a, B:48:0x005e, B:50:0x0068, B:52:0x0071), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:3:0x0002, B:5:0x0006, B:8:0x000a, B:10:0x0017, B:12:0x001b, B:13:0x0025, B:15:0x002c, B:17:0x0080, B:20:0x0088, B:21:0x008b, B:23:0x0090, B:26:0x009e, B:28:0x00a2, B:30:0x00a6, B:31:0x00b8, B:33:0x00bc, B:34:0x00d4, B:36:0x0034, B:38:0x003a, B:39:0x007c, B:40:0x0046, B:42:0x004e, B:44:0x0056, B:46:0x005a, B:48:0x005e, B:50:0x0068, B:52:0x0071), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        String M0;
        double P0;
        String M02;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        int i;
        dsc dscVar;
        try {
            xa7 xa7Var = this.n;
            if (xa7Var == null) {
                setContentDescription(null);
                return;
            }
            TL_stories.StoryItem storyItem2 = xa7Var.l;
            boolean J4 = xa7Var.J4();
            StringBuilder sb = new StringBuilder();
            if (J4 && this.j0) {
                sb.append(ki6.M0(2131754748, null));
            }
            if (!xa7Var.Q3()) {
                if (xa7Var.t4()) {
                    M0 = ki6.M0(2131754777, null);
                    P0 = xa7Var.P0();
                } else {
                    if (!xa7.Y4(xa7Var.k)) {
                        TLRPC.MessageMedia s1 = xa7.s1(xa7Var.k);
                        if (!((s1 == null || (storyItem = s1.storyItem) == null || (messageMedia = storyItem.media) == null) ? false : xa7.X4(messageMedia.document))) {
                            M02 = ki6.M0(2131753901, null);
                        }
                    }
                    M0 = ki6.M0(2131753886, null);
                    P0 = xa7Var.P0();
                }
                String str = M0;
                i = (int) P0;
                M02 = str;
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(M02);
                if (i > 0) {
                    sb.append(", ");
                    sb.append(ki6.z(i));
                }
                if (J4 && storyItem2 != null) {
                    dscVar = storyItem2.views;
                    if (dscVar != null && dscVar.views_count > 0) {
                        sb.append(", ");
                        sb.append(ki6.G(storyItem2.views.views_count, "Views", new Object[0]));
                    }
                    if (storyItem2.date > 0) {
                        sb.append(", ");
                        sb.append(ki6.a0(null, null, 2131754798, ki6.s(storyItem2.date, false)));
                    }
                }
                setContentDescription(sb.toString());
            }
            M02 = ki6.M0(2131754843, null);
            i = 0;
            if (sb.length() > 0) {
            }
            sb.append(M02);
            if (i > 0) {
            }
            if (J4) {
                dscVar = storyItem2.views;
                if (dscVar != null) {
                    sb.append(", ");
                    sb.append(ki6.G(storyItem2.views.views_count, "Views", new Object[0]));
                }
                if (storyItem2.date > 0) {
                }
            }
            setContentDescription(sb.toString());
        } catch (Exception e) {
            tg4.g(e, true);
            try {
                setContentDescription(null);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        if (this.n != null) {
            this.c.H();
            this.b.H();
            this.d.H();
        }
        oxa oxaVar = this.q0;
        if (oxaVar != null) {
            if (oxaVar.i) {
                this.q0 = oxa.e(this);
            } else {
                oxaVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        if (this.n != null) {
            this.c.J();
            this.b.J();
            this.d.J();
        }
        oxa oxaVar = this.q0;
        if (oxaVar != null) {
            oxaVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(1.0f, 1.0f, 1.0f, canvas, false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        try {
            if (this.n != null) {
                accessibilityNodeInfo.setEnabled(true);
                accessibilityNodeInfo.setClickable(true);
                accessibilityNodeInfo.addAction(16);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.h0;
        int i3 = z ? (int) (size * 1.25f) : size;
        if (z && this.r == 1) {
            i3 /= 2;
        }
        setMeasuredDimension(size, i3);
        p();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pc1 pc1Var = this.z0;
        if (pc1Var == null || !pc1Var.b(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final void p() {
        if (getMeasuredHeight() <= 0 || getMeasuredWidth() <= 0) {
            return;
        }
        xa7 xa7Var = this.n;
        if (xa7Var != null && xa7Var.D2()) {
            if (this.q0 == null) {
                this.q0 = oxa.e(this);
            }
        } else {
            oxa oxaVar = this.q0;
            if (oxaVar != null) {
                oxaVar.b(this);
                this.q0 = null;
            }
        }
    }

    public final boolean q(float f) {
        int i;
        if (this.h0 && this.r < 5) {
            int M = nm.M(26.0f) + ((int) this.T.c());
            if (this.J) {
                int M2 = nm.M(8.0f);
                StaticLayout staticLayout = this.L;
                i = M2 + (staticLayout != null ? staticLayout.getWidth() : 0) + (this.N ? nm.M(10.0f) : 0);
            } else {
                i = 0;
            }
            if (M + ((M <= 0 || i <= 0) ? 0 : nm.M(8.0f)) + i > f) {
                return true;
            }
        }
        return false;
    }

    public void setGradientView(kp4 kp4Var) {
        this.s = kp4Var;
    }

    public void setHighlightProgress(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            invalidate();
        }
    }

    public void setReorder(boolean z) {
        this.B0 = z;
        invalidate();
    }

    public void setSpaced(boolean z) {
        if (this.x != z) {
            this.x = z;
            invalidate();
        }
    }

    public void setStyle(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            if (i == 1) {
                CheckBoxBase checkBoxBase = new CheckBoxBase(21, null, this);
                this.V = checkBoxBase;
                checkBoxBase.h(-1, aje.ui, aje.e7);
                this.V.k(true);
                this.V.d(0);
                this.V.e(0, 0, nm.M(24.0f), nm.M(24.0f));
                if (this.a0) {
                    this.V.l = true;
                }
                pc1 pc1Var = new pc1(this);
                this.z0 = pc1Var;
                pc1Var.h = new i7a(this, (byte) 25);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.T == drawable || super.verifyDrawable(drawable);
    }

    public void i() {
    }
}
