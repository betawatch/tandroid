// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class vcb extends FrameLayout implements ov7, fg9 {
    public static final AccelerateInterpolator O = new AccelerateInterpolator(0.5f);
    public boolean E;
    public final int F;
    public final boolean G;
    public boolean H;
    public final float I;
    public boolean J;
    public final ImageView K;
    public int L;
    public boolean M;
    public final ayb N;
    public final ucb a;
    public final xt8 b;
    public TLRPC.Document c;
    public kga d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public vcb(ayb aybVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = glc.t0;
        this.I = 1.0f;
        this.N = aybVar;
        this.G = z;
        ucb ucbVar = new ucb(this, aybVar);
        this.a = ucbVar;
        ucbVar.S0 = true;
        ucbVar.A1 = true;
        ucbVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(eyb.v0(null, eyb.xi, false));
        xt8 xt8Var = new xt8(1, null, context);
        this.b = xt8Var;
        xt8Var.setImageReceiver(ucbVar);
        xt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        xt8Var.setImageReceiver(ucbVar);
        addView(xt8Var, j3f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        int M = bm.M(12.0f);
        int i = eyb.k5;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        imageView.setBackground(Y);
        gzb.j(imageView, Y, M2, null, aybVar);
        imageView.setAlpha(0.0f);
        addView(imageView, j3f.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(f73.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ViewGroup viewGroup) {
        boolean z = this.r;
        float f = this.I;
        ucb ucbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(bm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            ucbVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            ucbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                ucbVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            ucbVar.h(canvas, null);
            canvas.restore();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s;
        this.s = currentTimeMillis;
        if (this.r) {
            long j2 = this.y + j;
            this.y = j2;
            if (j2 > 1050) {
                this.y = 1050L;
                j2 = 1050;
            }
            float interpolation = (O.getInterpolation(j2 / 150.0f) * 0.5f) + 0.5f;
            this.n = interpolation;
            if (interpolation >= 1.0f) {
                this.r = false;
                this.n = 1.0f;
                interpolation = 1.0f;
            }
            ucbVar.setAlpha(interpolation * f);
        } else {
            if (this.w) {
                float f6 = this.x;
                if (f6 != 0.8f) {
                    float f7 = f6 - (j / 400.0f);
                    this.x = f7;
                    if (f7 < 0.8f) {
                        this.x = 0.8f;
                    }
                }
            }
            float f8 = (j / 400.0f) + this.x;
            this.x = f8;
            if (f8 > 1.0f) {
                this.x = 1.0f;
            }
        }
        viewGroup.invalidate();
        int min2 = Math.min(bm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        ucbVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        ucbVar.setAlpha(this.n * f);
        if (this.x != 1.0f) {
        }
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (!z) {
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, kga kgaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = bb7.Y3(document);
        this.M = false;
        ucb ucbVar = this.a;
        ucbVar.p1 = null;
        this.L = 0;
        int M = bm.M(12.0f);
        int i3 = eyb.k5;
        gzb.B(this.K, eyb.Y(M, eyb.v0(null, i3, false)), gzb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int v0 = eyb.v0(null, eyb.X5, false);
            xt8 xt8Var = this.b;
            xt8Var.setColor(v0);
            xt8Var.I = true;
            xt8Var.J = false;
            xt8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (kgaVar != null) {
            this.d = kgaVar;
            if (kgaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                ucbVar.Z(tt5.g(kgaVar.a), "80_80", null, null, ls3.b(eyb.c5), 0L, kgaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                ucbVar.Z(null, null, null, null, ls3.b(eyb.c5), 0L, kgaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(ry3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = eyb.W6;
                f = 0.2f;
            } else {
                i = eyb.U6;
                f = 1.0f;
            }
            ayb aybVar = this.N;
            lqb f2 = ls3.f(document, i, f, aybVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (bb7.D4(document)) {
                ucbVar.p1 = eyb.l0(aybVar);
            }
            if (bb7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    ucbVar.Y(tt5.b(document), str2, tt5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    ucbVar.b0(tt5.b(document), str2, tt5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    ucbVar.d0(tt5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        ucbVar.d0(tt5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        ucbVar.d0(tt5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    ucbVar.d0(tt5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    ucbVar.d0(tt5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(ry3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else if (z) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i4);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        String str3 = documentAttribute.alt;
                        if (str3 != null && str3.length() > 0) {
                            textView2.setText(ry3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) qy6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(ry3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            ucbVar.setAlpha(this.n * this.I);
            if (this.M) {
                ucbVar.p0(this);
                return;
            } else {
                ucbVar.K0 = z3;
                ucbVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        ucbVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.k5) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.H) {
            this.J = true;
        } else {
            this.J = false;
        }
        xt8 xt8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xt8Var.getLayoutParams();
        if (glc.h(this.F).p()) {
            int M = bm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = bm.M(8.0f);
            layoutParams.rightMargin = bm.M(8.0f);
            xt8Var.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        } else {
            int M2 = bm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = bm.M(8.0f);
            xt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        xt8Var.setLocked(!glc.h(r4).p());
        bm.W3(xt8Var, this.J, 0.9f, true, z);
        invalidate();
    }

    public String getEmoji() {
        return this.f;
    }

    public ImageReceiver getImageView() {
        return this.a;
    }

    public Object getParentObject() {
        return this.e;
    }

    public xa7 getSendAnimationData() {
        ucb ucbVar = this.a;
        if (!ucbVar.E()) {
            return null;
        }
        xa7 xa7Var = new xa7();
        getLocationInWindow(new int[2]);
        xa7Var.a = ucbVar.r() + r2[0];
        xa7Var.b = ucbVar.s() + r2[1];
        xa7Var.c = ucbVar.N0;
        return xa7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public kga getStickerPath() {
        kga kgaVar = this.d;
        if (kgaVar == null || !kgaVar.c) {
            return null;
        }
        return kgaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.M && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.M;
        ucb ucbVar = this.a;
        if (z) {
            ucbVar.K0 = true;
            ucbVar.p0((View) getParent());
        } else {
            ucbVar.p0(this);
        }
        ucbVar.I();
        sv7.f(this.F).b(this, sv7.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        sv7.f(this.F).n(this, sv7.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ii6.M0(2131753921, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.c.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    String str = documentAttribute.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = documentAttribute.alt;
                        TextView textView = this.h;
                        textView.setText(ry3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = e37.o(documentAttribute.alt, " ", M0, new StringBuilder());
                    }
                } else {
                    i++;
                }
            }
        }
        accessibilityNodeInfo.setContentDescription(M0);
        accessibilityNodeInfo.setEnabled(true);
    }

    public void setRecent(boolean z) {
        this.E = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(kga kgaVar) {
        String str = kgaVar.b;
        d(null, kgaVar, null, str, str != null, false);
    }
}
