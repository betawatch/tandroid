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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class zxe extends FrameLayout implements fq7, xue {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public ae2 K;
    public final vf0 L;
    public final int M;
    public x7b N;
    public final byte O;
    public int P;
    public float Q;
    public y72 R;
    public boolean S;
    public final ImageReceiver T;
    public md0 U;
    public final q47 V;
    public final q47 W;
    public final float a;
    public mbd a0;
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
    public final ave y;

    /* JADX WARN: Multi-variable type inference failed */
    public zxe(int i, int i2, ave aveVar, Context context) {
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
        this.V = new q47(0, true, false, null);
        this.W = new q47(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = aveVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.o0(pm.M(8.0f));
        fwe.h(eve.c5, aveVar, this);
        vf0 vf0Var = new vf0(context);
        this.L = vf0Var;
        vf0Var.getImageReceiver().E0 = true;
        vf0Var.getImageReceiver().y0 = false;
        vf0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(vf0Var, f2i.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(vf0Var, f2i.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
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
        TextPaint textPaint = new TextPaint(jq7.M1);
        this.I = textPaint;
        textPaint.setColor(eve.u0(eve.If, this.y));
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
        StaticLayout d = pya.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return md6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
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
            x7b x7bVar = new x7b(this, (byte) 20);
            this.N = x7bVar;
            pm.i3(x7bVar, 2500L);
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
    public final void g(ae2 ae2Var, long j, boolean z) {
        long j2;
        sq sqVar;
        ae2 ae2Var2;
        long i;
        i1d i1dVar;
        dsb dsbVar;
        oz3 oz3Var;
        nz3 nz3Var;
        ae2 ae2Var3;
        Drawable gi7Var;
        ae2 ae2Var4;
        int i2;
        int i3;
        int i4;
        int i5;
        gi7 gi7Var2;
        oz3 oz3Var2;
        y72 y72Var;
        y72 y72Var2;
        boolean z2 = this.K != ae2Var;
        int i6 = this.c0;
        int i7 = ae2Var.c;
        boolean z3 = i6 != i7;
        this.c0 = i7;
        this.K = ae2Var;
        dsb e = ae2Var.a.e();
        oz3 oz3Var3 = ae2Var.a;
        if (oz3Var3.d instanceof lob) {
            Long l = (Long) le2.e(oz3Var3.g).r.get(((lob) oz3Var3.d).gift.slug);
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
                        this.U = new md0((ave) null);
                    }
                    TLObject f2 = rd7.w1(this.M).f2(this.b0);
                    this.U.q(f2);
                    this.T.S(f2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    x7b x7bVar = this.N;
                    if (x7bVar != null) {
                        pm.r(x7bVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable e2 = e != null ? iuh.e(e, eve.W6, 0.2f, null) : null;
                    if (e2 == null) {
                        lw3.k(ae2Var.a.e);
                        e2 = lw3.g(ae2Var.a.e);
                    }
                    this.L.m(vo5.b(e), "50_50", e2, null);
                    ae2Var.a.getClass();
                    mbd mbdVar = this.a0;
                    boolean z4 = this.S;
                    if (mbdVar != null) {
                        if (z4 && (y72Var2 = this.R) != null) {
                            y72Var2.g(this);
                        }
                        y72 y72Var3 = new y72(mbdVar, false, true);
                        this.R = y72Var3;
                        y72Var3.b = this;
                        gi7 gi7Var3 = y72Var3.f;
                        if (gi7Var3 != null) {
                            gi7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (y72Var = this.R) != null) {
                            y72Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((ae2Var.a.m() || this.a0 == null) ? 0 : 8);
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
                    ae2Var2 = this.K;
                    if (ae2Var2 != null && (oz3Var = ae2Var2.a) != null) {
                        nz3 nz3Var2 = (nz3) oz3Var.f.get(ae2Var2.c);
                        int i8 = nz3Var2.h;
                        if (this.b0 != 0) {
                            i8 = nz3Var2.k;
                        }
                        Paint paint = (Paint) sqVar.c;
                        Paint paint2 = (Paint) sqVar.a;
                        Paint paint3 = (Paint) sqVar.b;
                        paint.setColor(i8);
                        paint3.setColor(nz3Var2.i);
                        int u0 = !this.K.a.m() ? eve.u0(eve.xi, this.y) : nz3Var2.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        ae2 ae2Var5 = this.K;
                        nz3Var = (nz3) ae2Var5.a.f.get(ae2Var5.c);
                        if (nz3Var != null || nz3Var.a() == 0) {
                            ae2 ae2Var6 = this.K;
                            nz3 nz3Var3 = (nz3) ae2Var6.a.f.get(ae2Var6.c);
                            ae2Var3 = this.K;
                            if (ae2Var3 != null) {
                                ae2Var4 = ae2Var3;
                            } else {
                                int i9 = nz3Var3.k;
                                int i10 = nz3Var3.l;
                                int i11 = nz3Var3.m;
                                int i12 = nz3Var3.n;
                                if (nz3Var3.a.i(false) != null) {
                                    if (i10 != 0) {
                                        gi7 gi7Var4 = new gi7(false, i9, i10, i11, i12);
                                        this.P = gi7Var4.f();
                                        gi7Var = gi7Var4;
                                    } else {
                                        Drawable gi7Var5 = new gi7(false, i9, i9, i9, i9);
                                        this.P = -16777216;
                                        gi7Var = gi7Var5;
                                    }
                                } else if (i9 != 0) {
                                    gi7Var = i10 != 0 ? new gi7(false, i9, i10, i11, i12) : new ColorDrawable(i9);
                                } else {
                                    dve dveVar = nz3Var3.a;
                                    if (dveVar == null || (dveVar.T <= 0 && dveVar.c == null)) {
                                        oz3 oz3Var4 = this.K.a;
                                        if (oz3Var4 == null || !oz3Var4.m()) {
                                            gi7Var = new gi7(false, -2368069, -9722489, -2762611, -7817084);
                                        }
                                        gi7Var = null;
                                    } else {
                                        float M = pm.M(112.0f);
                                        float M2 = pm.M(134.0f);
                                        dve dveVar2 = nz3Var3.a;
                                        Bitmap h1 = pm.h1(M, M2, dveVar2.c, dveVar2.b, dveVar2.T);
                                        if (h1 != null) {
                                            BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                            bitmapDrawable.setFilterBitmap(true);
                                            gi7Var = bitmapDrawable;
                                        }
                                        gi7Var = null;
                                    }
                                }
                                ae2Var4 = this.K;
                                ae2Var4.b = gi7Var;
                            }
                        } else {
                            ae2 ae2Var7 = this.K;
                            int i13 = ((nz3) ae2Var7.a.f.get(ae2Var7.c)).d;
                            ArrayList<Integer> arrayList = nz3Var.b(i13).message_colors;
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
                            paint3.setAlpha(jq7.d4);
                            ae2Var4 = this.K;
                            if (ae2Var4 != null) {
                                if (i13 >= 0) {
                                    nbd nbdVar = nz3Var.b(i13).wallpaper.settings;
                                    int i15 = nbdVar.background_color;
                                    int i16 = nbdVar.second_background_color;
                                    int i17 = nbdVar.third_background_color;
                                    i5 = nbdVar.fourth_background_color;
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
                                    gi7Var2 = new gi7(false, i18, i3, i4, i5);
                                    this.P = gi7Var2.f();
                                } else {
                                    gi7 gi7Var6 = new gi7(false, i2, i18, i18, i2);
                                    this.P = -16777216;
                                    gi7Var2 = gi7Var6;
                                }
                                ae2Var4 = this.K;
                                ae2Var4.b = gi7Var2;
                            }
                        }
                        sqVar.d = ae2Var4.b;
                        invalidate();
                    }
                    i = ae2Var.a.i(this.c0);
                    oz3 oz3Var5 = ae2Var.a;
                    int i19 = this.c0;
                    if (i == 0) {
                        mbd k = oz3Var5.k(i19);
                        if (k != null) {
                            ae2Var.a.q(this.c0, new bh(this, i, ae2Var, k.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = oz3Var5.j(i19).e0;
                        cve cveVar = sparseArray != null ? (cve) sparseArray.get(((nz3) ae2Var.a.f.get(this.c0)).e) : null;
                        if (cveVar != null && (i1dVar = cveVar.r) != null && i1dVar.settings.size() > 0) {
                            mbd mbdVar2 = cveVar.r.settings.get(0).wallpaper;
                            if (mbdVar2 != null && (dsbVar = mbdVar2.document) != null) {
                                vo5 c = vo5.c(sc4.y(dsbVar.thumbs, jq7.E1, false, null, false), dsbVar);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.b0(c, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new k78((Object) this, (Object) ae2Var, (Object) mbdVar2, (byte) 18);
                                uo5.z().J(imageReceiver, null);
                            }
                        } else if (cveVar != null && cveVar.r == null) {
                            int i20 = (int) (cveVar.p * 100.0f);
                            Drawable drawable = ae2Var.b;
                            if (drawable instanceof gi7) {
                                gi7 gi7Var7 = (gi7) drawable;
                                gi7Var7.v(i20, gi7Var7.t);
                            }
                            le2.s.b(new ft8((Object) this, (Object) ae2Var, i20, (byte) 28));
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
                oz3Var2 = this.K.a;
                if (oz3Var2 != null || oz3Var2.m()) {
                    setContentDescription(md6.M0(2131752141, null));
                }
                kwe kweVar = this.K.a.c;
                if (kweVar != null && (str = kweVar.b) == null) {
                    str = kweVar.a;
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
        this.L.setVisibility((ae2Var.a.m() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        sqVar = this.f;
        ae2Var2 = this.K;
        if (ae2Var2 != null) {
            nz3 nz3Var22 = (nz3) oz3Var.f.get(ae2Var2.c);
            int i82 = nz3Var22.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = (Paint) sqVar.c;
            Paint paint22 = (Paint) sqVar.a;
            Paint paint32 = (Paint) sqVar.b;
            paint4.setColor(i82);
            paint32.setColor(nz3Var22.i);
            if (!this.K.a.m()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            ae2 ae2Var52 = this.K;
            nz3Var = (nz3) ae2Var52.a.f.get(ae2Var52.c);
            if (nz3Var != null) {
            }
            ae2 ae2Var62 = this.K;
            nz3 nz3Var32 = (nz3) ae2Var62.a.f.get(ae2Var62.c);
            ae2Var3 = this.K;
            if (ae2Var3 != null) {
            }
            sqVar.d = ae2Var4.b;
            invalidate();
        }
        i = ae2Var.a.i(this.c0);
        oz3 oz3Var52 = ae2Var.a;
        int i192 = this.c0;
        if (i == 0) {
        }
        if (!z) {
        }
        oz3Var2 = this.K.a;
        if (oz3Var2 != null) {
        }
        setContentDescription(md6.M0(2131752141, null));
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
            ofFloat.addUpdateListener(new w5b(this, (byte) 10));
            this.H.addListener(new qfa(this, z, (byte) 5));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
        this.S = true;
        y72 y72Var = this.R;
        if (y72Var != null) {
            y72Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
        this.S = false;
        y72 y72Var = this.R;
        if (y72Var != null) {
            y72Var.g(this);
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
        vf0 vf0Var = this.L;
        vf0Var.setPivotY(vf0Var.getMeasuredHeight());
        vf0Var.setPivotX(vf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = eve.c5;
        ave aveVar = this.y;
        this.s.setColor(eve.u0(i2, aveVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(eve.u0(eve.If, aveVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(mbd mbdVar) {
        if (this.a0 != mbdVar) {
            this.a0 = mbdVar;
            ae2 ae2Var = this.K;
            if (ae2Var != null) {
                this.K = null;
                g(ae2Var, 0L, false);
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.y;
        try {
            this.s.setColor(eve.u0(eve.c5, aveVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(eve.u0(eve.If, aveVar));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
