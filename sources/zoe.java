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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class zoe extends FrameLayout implements ax7, rle {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public hg2 K;
    public final cg0 L;
    public final int M;
    public vib N;
    public final byte O;
    public int P;
    public float Q;
    public w92 R;
    public boolean S;
    public final ImageReceiver T;
    public sd0 U;
    public final db7 V;
    public final db7 W;
    public final float a;
    public m4d a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public qq f;
    public qq h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final ule y;

    /* JADX WARN: Multi-variable type inference failed */
    public zoe(int i, int i2, ule uleVar, Context context) {
        super(context);
        this.a = nm.M(8.0f);
        this.b = nm.M(6.0f);
        this.c = nm.M(4.0f);
        this.d = nm.M(21.0f);
        this.e = nm.M(41.0f);
        this.f = new qq(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new db7(0, true, false, null);
        this.W = new db7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = uleVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.o0(nm.M(8.0f));
        ane.h(yle.c5, uleVar, this);
        cg0 cg0Var = new cg0(context);
        this.L = cg0Var;
        cg0Var.getImageReceiver().E0 = true;
        cg0Var.getImageReceiver().y0 = false;
        cg0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(cg0Var, euh.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(cg0Var, euh.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(nm.M(120.0f) / bitmap.getWidth(), nm.M(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(ex7.M1);
        this.I = textPaint;
        textPaint.setColor(yle.u0(yle.If, this.y));
        this.I.setTextSize(nm.M(d()));
        this.I.setTypeface(nm.o());
        int M = nm.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = nm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = mab.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return fj6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qq qqVar;
        qq qqVar2;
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
        if (this.n != 1.0f && (qqVar2 = this.h) != null) {
            qqVar2.f(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.f(canvas, f);
        }
        if (this.n != 1.0f && (qqVar = this.h) != null) {
            qqVar.e(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.e(canvas, f2);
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
            nm.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(nm.H).start();
            vib vibVar = new vib(this, (byte) 24);
            this.N = vibVar;
            nm.i3(vibVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(hg2 hg2Var, long j, boolean z) {
        long j2;
        qq qqVar;
        hg2 hg2Var2;
        long i;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        y24 y24Var;
        wr5 wr5Var;
        hg2 hg2Var3;
        Drawable bp7Var;
        hg2 hg2Var4;
        int i2;
        int i3;
        int i4;
        int i5;
        bp7 bp7Var2;
        y24 y24Var2;
        w92 w92Var;
        w92 w92Var2;
        boolean z2 = this.K != hg2Var;
        int i6 = this.c0;
        int i7 = hg2Var.c;
        boolean z3 = i6 != i7;
        this.c0 = i7;
        this.K = hg2Var;
        TLRPC.Document e = hg2Var.a.e();
        y24 y24Var3 = hg2Var.a;
        if (y24Var3.d instanceof ezb) {
            Long l = (Long) tg2.e(y24Var3.g).r.get(((ezb) y24Var3.d).gift.slug);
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
                        this.U = new sd0((ule) null);
                    }
                    TLObject f2 = mk7.w1(this.M).f2(this.b0);
                    this.U.q(f2);
                    this.T.S(f2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    vib vibVar = this.N;
                    if (vibVar != null) {
                        nm.r(vibVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? bt3.f(e, yle.W6, 0.2f, null) : null;
                    if (f == null) {
                        oz3.k(hg2Var.a.e);
                        f = oz3.g(hg2Var.a.e);
                    }
                    this.L.m(au5.b(e), "50_50", f, null);
                    hg2Var.a.getClass();
                    m4d m4dVar = this.a0;
                    boolean z4 = this.S;
                    if (m4dVar != null) {
                        if (z4 && (w92Var2 = this.R) != null) {
                            w92Var2.g(this);
                        }
                        w92 w92Var3 = new w92(m4dVar, false, true);
                        this.R = w92Var3;
                        w92Var3.b = this;
                        bp7 bp7Var3 = w92Var3.f;
                        if (bp7Var3 != null) {
                            bp7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (w92Var = this.R) != null) {
                            w92Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((hg2Var.a.m() || this.a0 == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new qq(this);
                        invalidate();
                    }
                    qqVar = this.f;
                    hg2Var2 = this.K;
                    if (hg2Var2 != null && (y24Var = hg2Var2.a) != null) {
                        x24 x24Var = (x24) y24Var.f.get(hg2Var2.c);
                        int i8 = x24Var.h;
                        if (this.b0 != 0) {
                            i8 = x24Var.k;
                        }
                        Paint paint = (Paint) qqVar.c;
                        Paint paint2 = (Paint) qqVar.a;
                        Paint paint3 = (Paint) qqVar.b;
                        paint.setColor(i8);
                        paint3.setColor(x24Var.i);
                        int u0 = !this.K.a.m() ? yle.u0(yle.xi, this.y) : x24Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        hg2 hg2Var5 = this.K;
                        wr5Var = (wr5) hg2Var5.a.f.get(hg2Var5.c);
                        if (wr5Var != null) {
                            x24 x24Var2 = (x24) wr5Var;
                            if (x24Var2.a() != 0) {
                                hg2 hg2Var6 = this.K;
                                int i9 = ((x24) hg2Var6.a.f.get(hg2Var6.c)).d;
                                ArrayList<Integer> arrayList = x24Var2.b(i9).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i10 = 0; i10 != arrayList.size(); i10++) {
                                        iArr[i10] = arrayList.get(i10).intValue() | (-16777216);
                                    }
                                    float M = this.c + nm.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(ex7.d4);
                                hg2Var4 = this.K;
                                if (hg2Var4 != null) {
                                    if (i9 >= 0) {
                                        n4d n4dVar = x24Var2.b(i9).wallpaper.settings;
                                        int i11 = n4dVar.background_color;
                                        int i12 = n4dVar.second_background_color;
                                        int i13 = n4dVar.third_background_color;
                                        i5 = n4dVar.fourth_background_color;
                                        i2 = i11;
                                        i3 = i12;
                                        i4 = i13;
                                    } else {
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    int i14 = i2;
                                    if (i3 != 0) {
                                        bp7Var2 = new bp7(false, i14, i3, i4, i5);
                                        this.P = bp7Var2.f();
                                    } else {
                                        bp7 bp7Var4 = new bp7(false, i2, i14, i14, i2);
                                        this.P = -16777216;
                                        bp7Var2 = bp7Var4;
                                    }
                                    hg2Var4 = this.K;
                                    hg2Var4.b = bp7Var2;
                                }
                                qqVar.d = hg2Var4.b;
                                invalidate();
                            }
                        }
                        hg2 hg2Var7 = this.K;
                        x24 x24Var3 = (x24) hg2Var7.a.f.get(hg2Var7.c);
                        hg2Var3 = this.K;
                        if (hg2Var3 != null) {
                            hg2Var4 = hg2Var3;
                        } else {
                            int i15 = x24Var3.k;
                            int i16 = x24Var3.l;
                            int i17 = x24Var3.m;
                            int i18 = x24Var3.n;
                            if (x24Var3.a.i(false) != null) {
                                if (i16 != 0) {
                                    bp7 bp7Var5 = new bp7(false, i15, i16, i17, i18);
                                    this.P = bp7Var5.f();
                                    bp7Var = bp7Var5;
                                } else {
                                    Drawable bp7Var6 = new bp7(false, i15, i15, i15, i15);
                                    this.P = -16777216;
                                    bp7Var = bp7Var6;
                                }
                            } else if (i15 != 0) {
                                bp7Var = i16 != 0 ? new bp7(false, i15, i16, i17, i18) : new ColorDrawable(i15);
                            } else {
                                xle xleVar = x24Var3.a;
                                if (xleVar == null || (xleVar.T <= 0 && xleVar.c == null)) {
                                    y24 y24Var4 = this.K.a;
                                    if (y24Var4 == null || !y24Var4.m()) {
                                        bp7Var = new bp7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    bp7Var = null;
                                } else {
                                    float M2 = nm.M(112.0f);
                                    float M3 = nm.M(134.0f);
                                    xle xleVar2 = x24Var3.a;
                                    Bitmap h1 = nm.h1(M2, M3, xleVar2.c, xleVar2.b, xleVar2.T);
                                    if (h1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        bp7Var = bitmapDrawable;
                                    }
                                    bp7Var = null;
                                }
                            }
                            hg2Var4 = this.K;
                            hg2Var4.b = bp7Var;
                        }
                        qqVar.d = hg2Var4.b;
                        invalidate();
                    }
                    i = hg2Var.a.i(this.c0);
                    y24 y24Var5 = hg2Var.a;
                    int i19 = this.c0;
                    if (i == 0) {
                        m4d k = y24Var5.k(i19);
                        if (k != null) {
                            hg2Var.a.q(this.c0, new xg(this, i, hg2Var, k.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = y24Var5.j(i19).e0;
                        wle wleVar = sparseArray != null ? (wle) sparseArray.get(((x24) hg2Var.a.f.get(this.c0)).e) : null;
                        if (wleVar != null && (tL_theme = wleVar.r) != null && tL_theme.settings.size() > 0) {
                            m4d m4dVar2 = wleVar.r.settings.get(0).wallpaper;
                            if (m4dVar2 != null && (document = m4dVar2.document) != null) {
                                au5 c = au5.c(pg4.y(document.thumbs, ex7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.b0(c, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new ue8((Object) this, (Object) hg2Var, (Object) m4dVar2, (byte) 18);
                                zt5.z().J(imageReceiver, null);
                            }
                        } else if (wleVar != null && wleVar.r == null) {
                            int i20 = (int) (wleVar.p * 100.0f);
                            Drawable drawable = hg2Var.b;
                            if (drawable instanceof bp7) {
                                bp7 bp7Var7 = (bp7) drawable;
                                bp7Var7.v(i20, bp7Var7.t);
                            }
                            tg2.s.b(new n19((Object) this, (Object) hg2Var, i20, (byte) 28));
                        }
                    }
                }
                if (!z) {
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                    nm.r(this.N);
                    if (this.L.getImageReceiver().x() != null) {
                        this.L.getImageReceiver().x().stop();
                        this.L.getImageReceiver().x().J(0, false, false);
                    }
                }
                y24Var2 = this.K.a;
                if (y24Var2 != null || y24Var2.m()) {
                    setContentDescription(fj6.M0(2131752141, null));
                }
                fne fneVar = this.K.a.c;
                if (fneVar != null && (str = fneVar.b) == null) {
                    str = fneVar.a;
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
        this.L.setVisibility((hg2Var.a.m() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        qqVar = this.f;
        hg2Var2 = this.K;
        if (hg2Var2 != null) {
            x24 x24Var4 = (x24) y24Var.f.get(hg2Var2.c);
            int i82 = x24Var4.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = (Paint) qqVar.c;
            Paint paint22 = (Paint) qqVar.a;
            Paint paint32 = (Paint) qqVar.b;
            paint4.setColor(i82);
            paint32.setColor(x24Var4.i);
            if (!this.K.a.m()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            hg2 hg2Var52 = this.K;
            wr5Var = (wr5) hg2Var52.a.f.get(hg2Var52.c);
            if (wr5Var != null) {
            }
            hg2 hg2Var72 = this.K;
            x24 x24Var32 = (x24) hg2Var72.a.f.get(hg2Var72.c);
            hg2Var3 = this.K;
            if (hg2Var3 != null) {
            }
            qqVar.d = hg2Var4.b;
            invalidate();
        }
        i = hg2Var.a.i(this.c0);
        y24 y24Var52 = hg2Var.a;
        int i192 = this.c0;
        if (i == 0) {
        }
        if (!z) {
        }
        y24Var2 = this.K.a;
        if (y24Var2 != null) {
        }
        setContentDescription(fj6.M0(2131752141, null));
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
            ofFloat.addUpdateListener(new jib(this, (byte) 10));
            this.H.addListener(new uqa(this, z, (byte) 5));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
        this.S = true;
        w92 w92Var = this.R;
        if (w92Var != null) {
            w92Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
        this.S = false;
        w92 w92Var = this.R;
        if (w92Var != null) {
            w92Var.g(this);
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
            int M = nm.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        cg0 cg0Var = this.L;
        cg0Var.setPivotY(cg0Var.getMeasuredHeight());
        cg0Var.setPivotX(cg0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = yle.c5;
        ule uleVar = this.y;
        this.s.setColor(yle.u0(i2, uleVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(yle.u0(yle.If, uleVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(m4d m4dVar) {
        if (this.a0 != m4dVar) {
            this.a0 = m4dVar;
            hg2 hg2Var = this.K;
            if (hg2Var != null) {
                this.K = null;
                g(hg2Var, 0L, false);
            }
        }
    }

    @Override // rle
    public final void updateColors() {
        ule uleVar = this.y;
        try {
            this.s.setColor(yle.u0(yle.c5, uleVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(yle.u0(yle.If, uleVar));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
