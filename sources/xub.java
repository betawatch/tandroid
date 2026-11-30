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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class xub extends FrameLayout implements hq7, qrb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public xe2 H;
    public final de0 I;
    public final int J;
    public qbb K;
    public final byte L;
    public int M;
    public float N;
    public n82 O;
    public boolean P;
    public final ImageReceiver Q;
    public rb0 R;
    public final a67 S;
    public final a67 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public wub f;
    public wub h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final trb y;

    /* JADX WARN: Multi-variable type inference failed */
    public xub(int i, int i2, trb trbVar, Context context) {
        super(context);
        this.a = hl.M(8.0f);
        this.b = hl.M(6.0f);
        this.c = hl.M(4.0f);
        this.d = hl.M(21.0f);
        this.e = hl.M(41.0f);
        this.f = new wub(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new a67(0, true, false, null);
        this.T = new a67(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = trbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(hl.M(8.0f));
        vsb.h(xrb.i5, trbVar, this);
        de0 de0Var = new de0(context);
        this.I = de0Var;
        de0Var.getImageReceiver().B0 = true;
        de0Var.getImageReceiver().v0 = false;
        de0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(de0Var, rwe.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(de0Var, rwe.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(hl.M(120.0f) / bitmap.getWidth(), hl.M(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(lq7.M1);
        this.F = textPaint;
        textPaint.setColor(xrb.v0(xrb.Of, this.y));
        this.F.setTextSize(hl.M(d()));
        this.F.setTypeface(hl.o());
        int M = hl.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = hl.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = i4b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return xd6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wub wubVar;
        wub wubVar2;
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
        if (this.n != 1.0f && (wubVar2 = this.h) != null) {
            wubVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (wubVar = this.h) != null) {
            wubVar.a(canvas, 1.0f);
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
            hl.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().I(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(hl.H).start();
            qbb qbbVar = new qbb(this, (byte) 25);
            this.K = qbbVar;
            hl.e3(qbbVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(xe2 xe2Var, long j, boolean z) {
        long j2;
        wub wubVar;
        xe2 xe2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        qz3 qz3Var;
        kn5 kn5Var;
        xe2 xe2Var3;
        Drawable sj7Var;
        xe2 xe2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        sj7 sj7Var2;
        qz3 qz3Var2;
        n82 n82Var;
        n82 n82Var2;
        boolean z2 = this.H != xe2Var;
        int i5 = this.W;
        int i6 = xe2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = xe2Var;
        TLRPC.Document e = xe2Var.a.e();
        qz3 qz3Var3 = xe2Var.a;
        if (qz3Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) kf2.e(qz3Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) qz3Var3.d).gift.slug);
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
                        this.R = new rb0((trb) null);
                    }
                    TLObject b2 = ef7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    qbb qbbVar = this.K;
                    if (qbbVar != null) {
                        hl.r(qbbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? yp3.f(e, xrb.c7, 0.2f, null) : null;
                    if (f == null) {
                        bw3.k(xe2Var.a.e);
                        f = bw3.g(xe2Var.a.e);
                    }
                    this.I.n(mp5.b(e), "50_50", f, null);
                    xe2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (n82Var2 = this.O) != null) {
                            n82Var2.g(this);
                        }
                        n82 n82Var3 = new n82(wallPaper, false, true);
                        this.O = n82Var3;
                        n82Var3.b = this;
                        sj7 sj7Var3 = n82Var3.f;
                        if (sj7Var3 != null) {
                            sj7Var3.p(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (n82Var = this.O) != null) {
                            n82Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((xe2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new wub(this);
                        invalidate();
                    }
                    wubVar = this.f;
                    xe2Var2 = this.H;
                    if (xe2Var2 != null && (qz3Var = xe2Var2.a) != null) {
                        pz3 pz3Var = (pz3) qz3Var.f.get(xe2Var2.c);
                        int i7 = pz3Var.h;
                        if (this.V != 0) {
                            i7 = pz3Var.k;
                        }
                        Paint paint = wubVar.c;
                        Paint paint2 = wubVar.a;
                        Paint paint3 = wubVar.b;
                        paint.setColor(i7);
                        paint3.setColor(pz3Var.i);
                        int v0 = !this.H.a.l() ? xrb.v0(xrb.Fi, this.y) : pz3Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(v0);
                        paint2.setAlpha(alpha);
                        xe2 xe2Var5 = this.H;
                        kn5Var = (kn5) xe2Var5.a.f.get(xe2Var5.c);
                        if (kn5Var != null) {
                            pz3 pz3Var2 = (pz3) kn5Var;
                            if (pz3Var2.a() != 0) {
                                xe2 xe2Var6 = this.H;
                                int i8 = ((pz3) xe2Var6.a.f.get(xe2Var6.c)).d;
                                ArrayList<Integer> arrayList = pz3Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + hl.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(lq7.d4);
                                xe2Var4 = this.H;
                                if (xe2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = pz3Var2.b(i8).wallpaper.settings;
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
                                    if (i2 != 0) {
                                        sj7Var2 = new sj7(i, i2, i3, i4, true, false);
                                        this.M = sj7Var2.f();
                                    } else {
                                        sj7 sj7Var4 = new sj7(i, i, i, i, true, false);
                                        this.M = -16777216;
                                        sj7Var2 = sj7Var4;
                                    }
                                    xe2Var4 = this.H;
                                    xe2Var4.b = sj7Var2;
                                }
                                wubVar.d = xe2Var4.b;
                                invalidate();
                            }
                        }
                        xe2 xe2Var7 = this.H;
                        pz3 pz3Var3 = (pz3) xe2Var7.a.f.get(xe2Var7.c);
                        xe2Var3 = this.H;
                        if (xe2Var3 != null) {
                            xe2Var4 = xe2Var3;
                        } else {
                            int i13 = pz3Var3.k;
                            int i14 = pz3Var3.l;
                            int i15 = pz3Var3.m;
                            int i16 = pz3Var3.n;
                            if (pz3Var3.a.i(false) != null) {
                                if (i14 != 0) {
                                    sj7 sj7Var5 = new sj7(i13, i14, i15, i16, true, false);
                                    this.M = sj7Var5.f();
                                    sj7Var = sj7Var5;
                                } else {
                                    Drawable sj7Var6 = new sj7(i13, i13, i13, i13, true, false);
                                    this.M = -16777216;
                                    sj7Var = sj7Var6;
                                }
                            } else if (i13 != 0) {
                                sj7Var = i14 != 0 ? new sj7(i13, i14, i15, i16, true, false) : new ColorDrawable(i13);
                            } else {
                                wrb wrbVar = pz3Var3.a;
                                if (wrbVar == null || (wrbVar.Q <= 0 && wrbVar.c == null)) {
                                    qz3 qz3Var4 = this.H.a;
                                    if (qz3Var4 == null || !qz3Var4.l()) {
                                        sj7Var = new sj7(-2368069, -9722489, -2762611, -7817084, true, false);
                                    }
                                    sj7Var = null;
                                } else {
                                    float M2 = hl.M(112.0f);
                                    float M3 = hl.M(134.0f);
                                    wrb wrbVar2 = pz3Var3.a;
                                    Bitmap e1 = hl.e1(M2, M3, wrbVar2.c, wrbVar2.b, wrbVar2.Q);
                                    if (e1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(e1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        sj7Var = bitmapDrawable;
                                    }
                                    sj7Var = null;
                                }
                            }
                            xe2Var4 = this.H;
                            xe2Var4.b = sj7Var;
                        }
                        wubVar.d = xe2Var4.b;
                        invalidate();
                    }
                    h = xe2Var.a.h(this.W);
                    qz3 qz3Var5 = xe2Var.a;
                    int i17 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = qz3Var5.j(i17);
                        if (j3 != null) {
                            xe2Var.a.p(this.W, new ff(this, h, xe2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = qz3Var5.i(i17).b0;
                        vrb vrbVar = sparseArray != null ? (vrb) sparseArray.get(((pz3) xe2Var.a.f.get(this.W)).e) : null;
                        if (vrbVar != null && (tL_theme = vrbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = vrbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                mp5 c = mp5.c(zc4.x(document.thumbs, lq7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new u78((Object) this, (Object) xe2Var, (Object) wallPaper2, (byte) 18);
                                lp5.z().I(imageReceiver, null);
                            }
                        } else if (vrbVar != null && vrbVar.r == null) {
                            int i18 = (int) (vrbVar.p * 100.0f);
                            Drawable drawable = xe2Var.b;
                            if (drawable instanceof sj7) {
                                sj7 sj7Var7 = (sj7) drawable;
                                sj7Var7.r(i18, sj7Var7.u);
                            }
                            kf2.s.c(new o69((Object) this, (Object) xe2Var, i18, (byte) 25));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    hl.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().I(0, false, false);
                    }
                }
                qz3Var2 = this.H.a;
                if (qz3Var2 != null || qz3Var2.l()) {
                    setContentDescription(xd6.M0(2131752174, null));
                }
                atb atbVar = this.H.a.c;
                if (atbVar != null && (str = atbVar.b) == null) {
                    str = atbVar.a;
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
        this.I.setVisibility((xe2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        wubVar = this.f;
        xe2Var2 = this.H;
        if (xe2Var2 != null) {
            pz3 pz3Var4 = (pz3) qz3Var.f.get(xe2Var2.c);
            int i72 = pz3Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = wubVar.c;
            Paint paint22 = wubVar.a;
            Paint paint32 = wubVar.b;
            paint4.setColor(i72);
            paint32.setColor(pz3Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(v0);
            paint22.setAlpha(alpha2);
            xe2 xe2Var52 = this.H;
            kn5Var = (kn5) xe2Var52.a.f.get(xe2Var52.c);
            if (kn5Var != null) {
            }
            xe2 xe2Var72 = this.H;
            pz3 pz3Var32 = (pz3) xe2Var72.a.f.get(xe2Var72.c);
            xe2Var3 = this.H;
            if (xe2Var3 != null) {
            }
            wubVar.d = xe2Var4.b;
            invalidate();
        }
        h = xe2Var.a.h(this.W);
        qz3 qz3Var52 = xe2Var.a;
        int i172 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        qz3Var2 = this.H.a;
        if (qz3Var2 != null) {
        }
        setContentDescription(xd6.M0(2131752174, null));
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
            ofFloat.addUpdateListener(new opa(this, (byte) 25));
            this.E.addListener(new a5a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
        this.P = true;
        n82 n82Var = this.O;
        if (n82Var != null) {
            n82Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
        this.P = false;
        n82 n82Var = this.O;
        if (n82Var != null) {
            n82Var.g(this);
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
            int M = hl.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        de0 de0Var = this.I;
        de0Var.setPivotY(de0Var.getMeasuredHeight());
        de0Var.setPivotX(de0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = xrb.i5;
        trb trbVar = this.y;
        this.s.setColor(xrb.v0(i2, trbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(xrb.v0(xrb.Of, trbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            xe2 xe2Var = this.H;
            if (xe2Var != null) {
                this.H = null;
                g(xe2Var, 0L, false);
            }
        }
    }

    @Override // qrb
    public final void updateColors() {
        trb trbVar = this.y;
        try {
            this.s.setColor(xrb.v0(xrb.i5, trbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(xrb.v0(xrb.Of, trbVar));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
