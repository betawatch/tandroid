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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class xcb extends FrameLayout implements qv7, hg9 {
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
    public final cyb N;
    public final wcb a;
    public final zt8 b;
    public TLRPC.Document c;
    public mga d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public xcb(cyb cybVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = ilc.t0;
        this.I = 1.0f;
        this.N = cybVar;
        this.G = z;
        wcb wcbVar = new wcb(this, cybVar);
        this.a = wcbVar;
        wcbVar.S0 = true;
        wcbVar.A1 = true;
        wcbVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(gyb.v0(null, gyb.xi, false));
        zt8 zt8Var = new zt8(1, null, context);
        this.b = zt8Var;
        zt8Var.setImageReceiver(wcbVar);
        zt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        zt8Var.setImageReceiver(wcbVar);
        addView(zt8Var, l3f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        int M = bm.M(12.0f);
        int i = gyb.k5;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        imageView.setBackground(Y);
        izb.j(imageView, Y, M2, null, cybVar);
        imageView.setAlpha(0.0f);
        addView(imageView, l3f.e(-2, -2, 5));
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
        wcb wcbVar = this.a;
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
            wcbVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            wcbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                wcbVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            wcbVar.h(canvas, null);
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
            wcbVar.setAlpha(interpolation * f);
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
        wcbVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        wcbVar.setAlpha(this.n * f);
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
    public final void d(TLRPC.Document document, mga mgaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = db7.Y3(document);
        this.M = false;
        wcb wcbVar = this.a;
        wcbVar.p1 = null;
        this.L = 0;
        int M = bm.M(12.0f);
        int i3 = gyb.k5;
        izb.B(this.K, gyb.Y(M, gyb.v0(null, i3, false)), izb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int v0 = gyb.v0(null, gyb.X5, false);
            zt8 zt8Var = this.b;
            zt8Var.setColor(v0);
            zt8Var.I = true;
            zt8Var.J = false;
            zt8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (mgaVar != null) {
            this.d = mgaVar;
            if (mgaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                wcbVar.Z(vt5.g(mgaVar.a), "80_80", null, null, ls3.b(gyb.c5), 0L, mgaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                wcbVar.Z(null, null, null, null, ls3.b(gyb.c5), 0L, mgaVar.e ? "tgs" : null, 0, 1);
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
                i = gyb.W6;
                f = 0.2f;
            } else {
                i = gyb.U6;
                f = 1.0f;
            }
            cyb cybVar = this.N;
            nqb f2 = ls3.f(document, i, f, cybVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (db7.D4(document)) {
                wcbVar.p1 = gyb.l0(cybVar);
            }
            if (db7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    wcbVar.Y(vt5.b(document), str2, vt5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    wcbVar.b0(vt5.b(document), str2, vt5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    wcbVar.d0(vt5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        wcbVar.d0(vt5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        wcbVar.d0(vt5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    wcbVar.d0(vt5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    wcbVar.d0(vt5.b(document), str2, null, "webp", this.e, 1);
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
                String str4 = (String) sy6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(ry3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            wcbVar.setAlpha(this.n * this.I);
            if (this.M) {
                wcbVar.p0(this);
                return;
            } else {
                wcbVar.K0 = z3;
                wcbVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        wcbVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.k5) {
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
        zt8 zt8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zt8Var.getLayoutParams();
        if (ilc.h(this.F).p()) {
            int M = bm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = bm.M(8.0f);
            layoutParams.rightMargin = bm.M(8.0f);
            zt8Var.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        } else {
            int M2 = bm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = bm.M(8.0f);
            zt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        zt8Var.setLocked(!ilc.h(r4).p());
        bm.W3(zt8Var, this.J, 0.9f, true, z);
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

    public za7 getSendAnimationData() {
        wcb wcbVar = this.a;
        if (!wcbVar.E()) {
            return null;
        }
        za7 za7Var = new za7();
        getLocationInWindow(new int[2]);
        za7Var.a = wcbVar.r() + r2[0];
        za7Var.b = wcbVar.s() + r2[1];
        za7Var.c = wcbVar.N0;
        return za7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public mga getStickerPath() {
        mga mgaVar = this.d;
        if (mgaVar == null || !mgaVar.c) {
            return null;
        }
        return mgaVar;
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
        wcb wcbVar = this.a;
        if (z) {
            wcbVar.K0 = true;
            wcbVar.p0((View) getParent());
        } else {
            wcbVar.p0(this);
        }
        wcbVar.I();
        uv7.f(this.F).b(this, uv7.k5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        uv7.f(this.F).n(this, uv7.k5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ki6.M0(2131753921, null);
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
                        M0 = g37.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(mga mgaVar) {
        String str = mgaVar.b;
        d(null, mgaVar, null, str, str != null, false);
    }
}
