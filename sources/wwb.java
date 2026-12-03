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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class wwb extends FrameLayout implements as7, ptb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public eg2 H;
    public final bf0 I;
    public final int J;
    public jcb K;
    public final byte L;
    public int M;
    public float N;
    public v92 O;
    public boolean P;
    public final ImageReceiver Q;
    public pc0 R;
    public final t77 S;
    public final t77 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public vwb f;
    public vwb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final stb y;

    /* JADX WARN: Multi-variable type inference failed */
    public wwb(int i, int i2, stb stbVar, Context context) {
        super(context);
        this.a = pl.M(8.0f);
        this.b = pl.M(6.0f);
        this.c = pl.M(4.0f);
        this.d = pl.M(21.0f);
        this.e = pl.M(41.0f);
        this.f = new vwb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new t77(0, true, false, null);
        this.T = new t77(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = stbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(pl.M(8.0f));
        uub.h(wtb.i5, stbVar, this);
        bf0 bf0Var = new bf0(context);
        this.I = bf0Var;
        bf0Var.getImageReceiver().B0 = true;
        bf0Var.getImageReceiver().v0 = false;
        bf0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(bf0Var, sye.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(bf0Var, sye.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(pl.M(120.0f) / bitmap.getWidth(), pl.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.G;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(es7.M1);
        this.F = textPaint;
        textPaint.setColor(wtb.v0(wtb.Of, this.y));
        this.F.setTextSize(pl.M(d()));
        this.F.setTypeface(pl.o());
        int M = pl.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = pl.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = g6b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return qf6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vwb vwbVar;
        vwb vwbVar2;
        if (this.H == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.O != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.O.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.O.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (vwbVar2 = this.h) != null) {
            vwbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (vwbVar = this.h) != null) {
            vwbVar.a(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.a(canvas, f2);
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
        if (this.I.getImageReceiver().y() != null) {
            pl.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().J(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(pl.H).start();
            jcb jcbVar = new jcb(this, (byte) 28);
            this.K = jcbVar;
            pl.f3(jcbVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(eg2 eg2Var, long j, boolean z) {
        long j2;
        vwb vwbVar;
        eg2 eg2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        i14 i14Var;
        dp5 dp5Var;
        eg2 eg2Var3;
        Drawable nl7Var;
        eg2 eg2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        nl7 nl7Var2;
        i14 i14Var2;
        v92 v92Var;
        v92 v92Var2;
        boolean z2 = this.H != eg2Var;
        int i5 = this.W;
        int i6 = eg2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = eg2Var;
        TLRPC.Document e = eg2Var.a.e();
        i14 i14Var3 = eg2Var.a;
        if (i14Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) rg2.e(i14Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) i14Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.V = j2;
                if (j == j2) {
                    this.V = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.R == null) {
                        this.R = new pc0((stb) null);
                    }
                    TLObject b2 = ah7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    jcb jcbVar = this.K;
                    if (jcbVar != null) {
                        pl.r(jcbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? nr3.f(e, wtb.c7, 0.2f, null) : null;
                    if (f == null) {
                        tx3.k(eg2Var.a.e);
                        f = tx3.g(eg2Var.a.e);
                    }
                    this.I.n(er5.b(e), "50_50", f, null);
                    eg2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (v92Var2 = this.O) != null) {
                            v92Var2.g(this);
                        }
                        v92 v92Var3 = new v92(wallPaper, false, true);
                        this.O = v92Var3;
                        v92Var3.b = this;
                        nl7 nl7Var3 = v92Var3.f;
                        if (nl7Var3 != null) {
                            nl7Var3.s(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (v92Var = this.O) != null) {
                            v92Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((eg2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new vwb(this);
                        invalidate();
                    }
                    vwbVar = this.f;
                    eg2Var2 = this.H;
                    if (eg2Var2 != null && (i14Var = eg2Var2.a) != null) {
                        h14 h14Var = (h14) i14Var.f.get(eg2Var2.c);
                        int i7 = h14Var.h;
                        if (this.V != 0) {
                            i7 = h14Var.k;
                        }
                        Paint paint = vwbVar.c;
                        Paint paint2 = vwbVar.a;
                        Paint paint3 = vwbVar.b;
                        paint.setColor(i7);
                        paint3.setColor(h14Var.i);
                        int v0 = !this.H.a.l() ? wtb.v0(wtb.Fi, this.y) : h14Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(v0);
                        paint2.setAlpha(alpha);
                        eg2 eg2Var5 = this.H;
                        dp5Var = (dp5) eg2Var5.a.f.get(eg2Var5.c);
                        if (dp5Var != null) {
                            h14 h14Var2 = (h14) dp5Var;
                            if (h14Var2.a() != 0) {
                                eg2 eg2Var6 = this.H;
                                int i8 = ((h14) eg2Var6.a.f.get(eg2Var6.c)).d;
                                ArrayList<Integer> arrayList = h14Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + pl.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(es7.d4);
                                eg2Var4 = this.H;
                                if (eg2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = h14Var2.b(i8).wallpaper.settings;
                                        int i10 = wallPaperSettings.background_color;
                                        int i11 = wallPaperSettings.second_background_color;
                                        int i12 = wallPaperSettings.third_background_color;
                                        i4 = wallPaperSettings.fourth_background_color;
                                        i = i10;
                                        i2 = i11;
                                        i3 = i12;
                                    } else {
                                        i = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                    }
                                    int i13 = i;
                                    if (i2 != 0) {
                                        nl7Var2 = new nl7(false, i13, i2, i3, i4);
                                        this.M = nl7Var2.e();
                                    } else {
                                        nl7 nl7Var4 = new nl7(false, i, i13, i13, i);
                                        this.M = -16777216;
                                        nl7Var2 = nl7Var4;
                                    }
                                    eg2Var4 = this.H;
                                    eg2Var4.b = nl7Var2;
                                }
                                vwbVar.d = eg2Var4.b;
                                invalidate();
                            }
                        }
                        eg2 eg2Var7 = this.H;
                        h14 h14Var3 = (h14) eg2Var7.a.f.get(eg2Var7.c);
                        eg2Var3 = this.H;
                        if (eg2Var3 != null) {
                            eg2Var4 = eg2Var3;
                        } else {
                            int i14 = h14Var3.k;
                            int i15 = h14Var3.l;
                            int i16 = h14Var3.m;
                            int i17 = h14Var3.n;
                            if (h14Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    nl7 nl7Var5 = new nl7(false, i14, i15, i16, i17);
                                    this.M = nl7Var5.e();
                                    nl7Var = nl7Var5;
                                } else {
                                    Drawable nl7Var6 = new nl7(false, i14, i14, i14, i14);
                                    this.M = -16777216;
                                    nl7Var = nl7Var6;
                                }
                            } else if (i14 != 0) {
                                nl7Var = i15 != 0 ? new nl7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                vtb vtbVar = h14Var3.a;
                                if (vtbVar == null || (vtbVar.Q <= 0 && vtbVar.c == null)) {
                                    i14 i14Var4 = this.H.a;
                                    if (i14Var4 == null || !i14Var4.l()) {
                                        nl7Var = new nl7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    nl7Var = null;
                                } else {
                                    float M2 = pl.M(112.0f);
                                    float M3 = pl.M(134.0f);
                                    vtb vtbVar2 = h14Var3.a;
                                    Bitmap f1 = pl.f1(M2, M3, vtbVar2.c, vtbVar2.b, vtbVar2.Q);
                                    if (f1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(f1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        nl7Var = bitmapDrawable;
                                    }
                                    nl7Var = null;
                                }
                            }
                            eg2Var4 = this.H;
                            eg2Var4.b = nl7Var;
                        }
                        vwbVar.d = eg2Var4.b;
                        invalidate();
                    }
                    h = eg2Var.a.h(this.W);
                    i14 i14Var5 = eg2Var.a;
                    int i18 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = i14Var5.j(i18);
                        if (j3 != null) {
                            eg2Var.a.p(this.W, new of(this, h, eg2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = i14Var5.i(i18).b0;
                        utb utbVar = sparseArray != null ? (utb) sparseArray.get(((h14) eg2Var.a.f.get(this.W)).e) : null;
                        if (utbVar != null && (tL_theme = utbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = utbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                er5 c = er5.c(qe4.x(document.thumbs, es7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new o98((Object) this, (Object) eg2Var, (Object) wallPaper2, (byte) 18);
                                dr5.z().J(imageReceiver, null);
                            }
                        } else if (utbVar != null && utbVar.r == null) {
                            int i19 = (int) (utbVar.p * 100.0f);
                            Drawable drawable = eg2Var.b;
                            if (drawable instanceof nl7) {
                                nl7 nl7Var7 = (nl7) drawable;
                                nl7Var7.u(i19, nl7Var7.t);
                            }
                            rg2.s.b(new q49((Object) this, (Object) eg2Var, i19, (byte) 26));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    pl.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().J(0, false, false);
                    }
                }
                i14Var2 = this.H.a;
                if (i14Var2 != null || i14Var2.l()) {
                    setContentDescription(qf6.M0(2131752174, null));
                }
                zub zubVar = this.H.a.c;
                if (zubVar != null && (str = zubVar.b) == null) {
                    str = zubVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.V = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.I.setVisibility((eg2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        vwbVar = this.f;
        eg2Var2 = this.H;
        if (eg2Var2 != null) {
            h14 h14Var4 = (h14) i14Var.f.get(eg2Var2.c);
            int i72 = h14Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = vwbVar.c;
            Paint paint22 = vwbVar.a;
            Paint paint32 = vwbVar.b;
            paint4.setColor(i72);
            paint32.setColor(h14Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(v0);
            paint22.setAlpha(alpha2);
            eg2 eg2Var52 = this.H;
            dp5Var = (dp5) eg2Var52.a.f.get(eg2Var52.c);
            if (dp5Var != null) {
            }
            eg2 eg2Var72 = this.H;
            h14 h14Var32 = (h14) eg2Var72.a.f.get(eg2Var72.c);
            eg2Var3 = this.H;
            if (eg2Var3 != null) {
            }
            vwbVar.d = eg2Var4.b;
            invalidate();
        }
        h = eg2Var.a.h(this.W);
        i14 i14Var52 = eg2Var.a;
        int i182 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        i14Var2 = this.H.a;
        if (i14Var2 != null) {
        }
        setContentDescription(qf6.M0(2131752174, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            this.N = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.a0 != z) {
            float f = this.N;
            ValueAnimator valueAnimator2 = this.E;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.E = ofFloat;
            ofFloat.addUpdateListener(new dja(this, (byte) 29));
            this.E.addListener(new t6a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
        this.P = true;
        v92 v92Var = this.O;
        if (v92Var != null) {
            v92Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
        this.P = false;
        v92 v92Var = this.O;
        if (v92Var != null) {
            v92Var.g(this);
        }
        this.Q.K();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.L;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = pl.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        bf0 bf0Var = this.I;
        bf0Var.setPivotY(bf0Var.getMeasuredHeight());
        bf0Var.setPivotX(bf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = wtb.i5;
        stb stbVar = this.y;
        this.s.setColor(wtb.v0(i2, stbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(wtb.v0(wtb.Of, stbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            eg2 eg2Var = this.H;
            if (eg2Var != null) {
                this.H = null;
                g(eg2Var, 0L, false);
            }
        }
    }

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.y;
        try {
            this.s.setColor(wtb.v0(wtb.i5, stbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(wtb.v0(wtb.Of, stbVar));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
