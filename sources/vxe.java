// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class vxe extends FrameLayout implements ss7, tue {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public ve2 K;
    public final wf0 L;
    public final int M;
    public ocb N;
    public final byte O;
    public int P;
    public float Q;
    public p82 R;
    public boolean S;
    public final ImageReceiver T;
    public nd0 U;
    public final c77 V;
    public final c77 W;
    public final float a;
    public ibd a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public sq f;
    public sq h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final wue y;

    /* JADX WARN: Multi-variable type inference failed */
    public vxe(int i, int i2, wue wueVar, Context context) {
        super(context);
        this.a = pm.M(8.0f);
        this.b = pm.M(6.0f);
        this.c = pm.M(4.0f);
        this.d = pm.M(21.0f);
        this.e = pm.M(41.0f);
        this.f = new sq(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new c77(0, true, false, null);
        this.W = new c77(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = wueVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.o0(pm.M(8.0f));
        bwe.h(ave.c5, wueVar, this);
        wf0 wf0Var = new wf0(context);
        this.L = wf0Var;
        wf0Var.getImageReceiver().E0 = true;
        wf0Var.getImageReceiver().y0 = false;
        wf0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(wf0Var, g2i.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(wf0Var, g2i.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(pm.M(120.0f) / bitmap.getWidth(), pm.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.J;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(ws7.M1);
        this.I = textPaint;
        textPaint.setColor(ave.u0(ave.If, this.y));
        this.I.setTextSize(pm.M(d()));
        this.I.setTypeface(pm.o());
        int M = pm.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = pm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = o3b.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return rf6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sq sqVar;
        sq sqVar2;
        if (this.K == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.R != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.R.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.R.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (sqVar2 = this.h) != null) {
            sqVar2.g(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.g(canvas, f);
        }
        if (this.n != 1.0f && (sqVar = this.h) != null) {
            sqVar.f(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.f(canvas, f2);
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            float f4 = f3 + 0.10666667f;
            this.n = f4;
            if (f4 >= 1.0f) {
                this.n = 1.0f;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (this.L.getImageReceiver().x() != null) {
            pm.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(pm.H).start();
            ocb ocbVar = new ocb(this, (byte) 21);
            this.N = ocbVar;
            pm.i3(ocbVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ve2 ve2Var, long j, boolean z) {
        long j2;
        sq sqVar;
        ve2 ve2Var2;
        long i;
        c1d c1dVar;
        TLRPC.Document document;
        e14 e14Var;
        d14 d14Var;
        ve2 ve2Var3;
        Drawable vk7Var;
        ve2 ve2Var4;
        int i2;
        int i3;
        int i4;
        int i5;
        vk7 vk7Var2;
        e14 e14Var2;
        p82 p82Var;
        p82 p82Var2;
        boolean z2 = this.K != ve2Var;
        int i6 = this.c0;
        int i7 = ve2Var.c;
        boolean z3 = i6 != i7;
        this.c0 = i7;
        this.K = ve2Var;
        TLRPC.Document e = ve2Var.a.e();
        e14 e14Var3 = ve2Var.a;
        if (e14Var3.d instanceof ftb) {
            Long l = (Long) gf2.e(e14Var3.g).r.get(((ftb) e14Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.b0 = j2;
                if (j == j2) {
                    this.b0 = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.U == null) {
                        this.U = new nd0((wue) null);
                    }
                    TLObject f2 = gg7.w1(this.M).f2(this.b0);
                    this.U.q(f2);
                    this.T.S(f2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    ocb ocbVar = this.N;
                    if (ocbVar != null) {
                        pm.r(ocbVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? lr3.f(e, ave.W6, 0.2f, null) : null;
                    if (f == null) {
                        wx3.k(ve2Var.a.e);
                        f = wx3.g(ve2Var.a.e);
                    }
                    this.L.n(tq5.c(e), "50_50", f, null);
                    ve2Var.a.getClass();
                    ibd ibdVar = this.a0;
                    boolean z4 = this.S;
                    if (ibdVar != null) {
                        if (z4 && (p82Var2 = this.R) != null) {
                            p82Var2.g(this);
                        }
                        p82 p82Var3 = new p82(ibdVar, false, true);
                        this.R = p82Var3;
                        p82Var3.b = this;
                        vk7 vk7Var3 = p82Var3.f;
                        if (vk7Var3 != null) {
                            vk7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (p82Var = this.R) != null) {
                            p82Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((ve2Var.a.m() || this.a0 == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new sq(this);
                        invalidate();
                    }
                    sqVar = this.f;
                    ve2Var2 = this.K;
                    if (ve2Var2 != null && (e14Var = ve2Var2.a) != null) {
                        d14 d14Var2 = (d14) e14Var.f.get(ve2Var2.c);
                        int i8 = d14Var2.h;
                        if (this.b0 != 0) {
                            i8 = d14Var2.k;
                        }
                        Paint paint = (Paint) sqVar.c;
                        Paint paint2 = (Paint) sqVar.a;
                        Paint paint3 = (Paint) sqVar.b;
                        paint.setColor(i8);
                        paint3.setColor(d14Var2.i);
                        int u0 = !this.K.a.m() ? ave.u0(ave.xi, this.y) : d14Var2.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        ve2 ve2Var5 = this.K;
                        d14Var = (d14) ve2Var5.a.f.get(ve2Var5.c);
                        if (d14Var != null || d14Var.a() == 0) {
                            ve2 ve2Var6 = this.K;
                            d14 d14Var3 = (d14) ve2Var6.a.f.get(ve2Var6.c);
                            ve2Var3 = this.K;
                            if (ve2Var3 != null) {
                                ve2Var4 = ve2Var3;
                            } else {
                                int i9 = d14Var3.k;
                                int i10 = d14Var3.l;
                                int i11 = d14Var3.m;
                                int i12 = d14Var3.n;
                                if (d14Var3.a.i(false) != null) {
                                    if (i10 != 0) {
                                        vk7 vk7Var4 = new vk7(false, i9, i10, i11, i12);
                                        this.P = vk7Var4.f();
                                        vk7Var = vk7Var4;
                                    } else {
                                        Drawable vk7Var5 = new vk7(false, i9, i9, i9, i9);
                                        this.P = -16777216;
                                        vk7Var = vk7Var5;
                                    }
                                } else if (i9 != 0) {
                                    vk7Var = i10 != 0 ? new vk7(false, i9, i10, i11, i12) : new ColorDrawable(i9);
                                } else {
                                    zue zueVar = d14Var3.a;
                                    if (zueVar == null || (zueVar.T <= 0 && zueVar.c == null)) {
                                        e14 e14Var4 = this.K.a;
                                        if (e14Var4 == null || !e14Var4.m()) {
                                            vk7Var = new vk7(false, -2368069, -9722489, -2762611, -7817084);
                                        }
                                        vk7Var = null;
                                    } else {
                                        float M = pm.M(112.0f);
                                        float M2 = pm.M(134.0f);
                                        zue zueVar2 = d14Var3.a;
                                        Bitmap h1 = pm.h1(M, M2, zueVar2.c, zueVar2.b, zueVar2.T);
                                        if (h1 != null) {
                                            BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                            bitmapDrawable.setFilterBitmap(true);
                                            vk7Var = bitmapDrawable;
                                        }
                                        vk7Var = null;
                                    }
                                }
                                ve2Var4 = this.K;
                                ve2Var4.b = vk7Var;
                            }
                        } else {
                            ve2 ve2Var7 = this.K;
                            int i13 = ((d14) ve2Var7.a.f.get(ve2Var7.c)).d;
                            ArrayList<Integer> arrayList = d14Var.b(i13).message_colors;
                            if (arrayList.size() > 1) {
                                int[] iArr = new int[arrayList.size()];
                                for (int i14 = 0; i14 != arrayList.size(); i14++) {
                                    iArr[i14] = arrayList.get(i14).intValue() | (-16777216);
                                }
                                float M3 = this.c + pm.M(8.0f);
                                paint3.setShader(new LinearGradient(0.0f, M3, 0.0f, M3 + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                            } else {
                                paint3.setShader(null);
                            }
                            paint3.setAlpha(ws7.d4);
                            ve2Var4 = this.K;
                            if (ve2Var4 != null) {
                                if (i13 >= 0) {
                                    jbd jbdVar = d14Var.b(i13).wallpaper.settings;
                                    int i15 = jbdVar.background_color;
                                    int i16 = jbdVar.second_background_color;
                                    int i17 = jbdVar.third_background_color;
                                    i5 = jbdVar.fourth_background_color;
                                    i2 = i15;
                                    i3 = i16;
                                    i4 = i17;
                                } else {
                                    i2 = 0;
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 0;
                                }
                                int i18 = i2;
                                if (i3 != 0) {
                                    vk7Var2 = new vk7(false, i18, i3, i4, i5);
                                    this.P = vk7Var2.f();
                                } else {
                                    vk7 vk7Var6 = new vk7(false, i2, i18, i18, i2);
                                    this.P = -16777216;
                                    vk7Var2 = vk7Var6;
                                }
                                ve2Var4 = this.K;
                                ve2Var4.b = vk7Var2;
                            }
                        }
                        sqVar.d = ve2Var4.b;
                        invalidate();
                    }
                    i = ve2Var.a.i(this.c0);
                    e14 e14Var5 = ve2Var.a;
                    int i19 = this.c0;
                    if (i == 0) {
                        ibd k = e14Var5.k(i19);
                        if (k != null) {
                            ve2Var.a.q(this.c0, new zg(this, i, ve2Var, k.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = e14Var5.j(i19).e0;
                        yue yueVar = sparseArray != null ? (yue) sparseArray.get(((d14) ve2Var.a.f.get(this.c0)).e) : null;
                        if (yueVar != null && (c1dVar = yueVar.r) != null && c1dVar.settings.size() > 0) {
                            ibd ibdVar2 = yueVar.r.settings.get(0).wallpaper;
                            if (ibdVar2 != null && (document = ibdVar2.document) != null) {
                                tq5 d = tq5.d(le4.y(document.thumbs, ws7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.b0(d, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new da8((Object) this, (Object) ve2Var, (Object) ibdVar2, (byte) 18);
                                sq5.z().J(imageReceiver, null);
                            }
                        } else if (yueVar != null && yueVar.r == null) {
                            int i20 = (int) (yueVar.p * 100.0f);
                            Drawable drawable = ve2Var.b;
                            if (drawable instanceof vk7) {
                                vk7 vk7Var7 = (vk7) drawable;
                                vk7Var7.v(i20, vk7Var7.t);
                            }
                            gf2.s.b(new lw8((Object) this, (Object) ve2Var, i20, (byte) 28));
                        }
                    }
                }
                if (!z) {
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                    pm.r(this.N);
                    if (this.L.getImageReceiver().x() != null) {
                        this.L.getImageReceiver().x().stop();
                        this.L.getImageReceiver().x().J(0, false, false);
                    }
                }
                e14Var2 = this.K.a;
                if (e14Var2 != null || e14Var2.m()) {
                    setContentDescription(rf6.M0(2131752141, null));
                }
                gwe gweVar = this.K.a.c;
                if (gweVar != null && (str = gweVar.b) == null) {
                    str = gweVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.b0 = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.L.setVisibility((ve2Var.a.m() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        sqVar = this.f;
        ve2Var2 = this.K;
        if (ve2Var2 != null) {
            d14 d14Var22 = (d14) e14Var.f.get(ve2Var2.c);
            int i82 = d14Var22.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = (Paint) sqVar.c;
            Paint paint22 = (Paint) sqVar.a;
            Paint paint32 = (Paint) sqVar.b;
            paint4.setColor(i82);
            paint32.setColor(d14Var22.i);
            if (!this.K.a.m()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            ve2 ve2Var52 = this.K;
            d14Var = (d14) ve2Var52.a.f.get(ve2Var52.c);
            if (d14Var != null) {
            }
            ve2 ve2Var62 = this.K;
            d14 d14Var32 = (d14) ve2Var62.a.f.get(ve2Var62.c);
            ve2Var3 = this.K;
            if (ve2Var3 != null) {
            }
            sqVar.d = ve2Var4.b;
            invalidate();
        }
        i = ve2Var.a.i(this.c0);
        e14 e14Var52 = ve2Var.a;
        int i192 = this.c0;
        if (i == 0) {
        }
        if (!z) {
        }
        e14Var2 = this.K.a;
        if (e14Var2 != null) {
        }
        setContentDescription(rf6.M0(2131752141, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            this.Q = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.d0 != z) {
            float f = this.Q;
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new fbb(this, (byte) 10));
            this.H.addListener(new gka(this, z, (byte) 5));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
        this.S = true;
        p82 p82Var = this.R;
        if (p82Var != null) {
            p82Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
        this.S = false;
        p82 p82Var = this.R;
        if (p82Var != null) {
            p82Var.g(this);
        }
        this.T.J();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.d0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.O;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = pm.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        wf0 wf0Var = this.L;
        wf0Var.setPivotY(wf0Var.getMeasuredHeight());
        wf0Var.setPivotX(wf0Var.getMeasuredWidth() / 2.0f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        float f = this.c;
        RectF rectF = this.w;
        rectF.set(f, f, i - f, i2 - f);
        this.x.reset();
        Path path = this.x;
        float f2 = this.b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        int i2 = ave.c5;
        wue wueVar = this.y;
        this.s.setColor(ave.u0(i2, wueVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(ave.u0(ave.If, wueVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(ibd ibdVar) {
        if (this.a0 != ibdVar) {
            this.a0 = ibdVar;
            ve2 ve2Var = this.K;
            if (ve2Var != null) {
                this.K = null;
                g(ve2Var, 0L, false);
            }
        }
    }

    @Override // tue
    public final void updateColors() {
        wue wueVar = this.y;
        try {
            this.s.setColor(ave.u0(ave.c5, wueVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(ave.u0(ave.If, wueVar));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
