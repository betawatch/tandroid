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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class xab extends FrameLayout implements uv7, lf9 {
    public static final AccelerateInterpolator R = new AccelerateInterpolator(0.5f);
    public boolean H;
    public final int I;
    public final boolean J;
    public boolean K;
    public final float L;
    public boolean M;
    public final ImageView N;
    public int O;
    public boolean P;
    public final wie Q;
    public final wab a;
    public final qt8 b;
    public TLRPC.Document c;
    public ofa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public xab(wie wieVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = b6f.w0;
        this.L = 1.0f;
        this.Q = wieVar;
        this.J = z;
        wab wabVar = new wab(this, wieVar);
        this.a = wabVar;
        wabVar.V0 = true;
        wabVar.C1 = true;
        wabVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(aje.v0(null, aje.xi, false));
        qt8 qt8Var = new qt8(1, null, context);
        this.b = qt8Var;
        qt8Var.setImageReceiver(wabVar);
        qt8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        qt8Var.setImageReceiver(wabVar);
        addView(qt8Var, nqh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        int M = nm.M(12.0f);
        int i = aje.k5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        imageView.setBackground(Z);
        cke.j(imageView, Z, M2, null, wieVar);
        imageView.setAlpha(0.0f);
        addView(imageView, nqh.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(h63.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ViewGroup viewGroup) {
        boolean z = this.r;
        float f = this.L;
        wab wabVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(nm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            wabVar.g0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            wabVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                wabVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            wabVar.g(canvas);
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
            float interpolation = (R.getInterpolation(j2 / 150.0f) * 0.5f) + 0.5f;
            this.n = interpolation;
            if (interpolation >= 1.0f) {
                this.r = false;
                this.n = 1.0f;
                interpolation = 1.0f;
            }
            wabVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(nm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        wabVar.g0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        wabVar.setAlpha(this.n * f);
        if (this.x != 1.0f) {
        }
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (!z) {
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(h63.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, ofa ofaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = xa7.j4(document);
        this.P = false;
        wab wabVar = this.a;
        wabVar.r1 = null;
        this.O = 0;
        int M = nm.M(12.0f);
        int i3 = aje.k5;
        cke.B(this.N, aje.Z(M, aje.v0(null, i3, false)), cke.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = aje.v0(null, aje.X5, false);
            qt8 qt8Var = this.b;
            qt8Var.setColor(v0);
            qt8Var.L = true;
            qt8Var.M = false;
            qt8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (ofaVar != null) {
            this.d = ofaVar;
            if (ofaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                wabVar.X(yt5.g(ofaVar.a), "80_80", null, null, at3.b(aje.c5), 0L, ofaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                wabVar.X(null, null, null, null, at3.b(aje.c5), 0L, ofaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(nz3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = aje.W6;
                f = 0.2f;
            } else {
                i = aje.U6;
                f = 1.0f;
            }
            wie wieVar = this.Q;
            lob f2 = at3.f(document, i, f, wieVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (xa7.O4(document)) {
                wabVar.r1 = aje.m0(wieVar);
            }
            if (xa7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    wabVar.W(yt5.b(document), str2, yt5.c(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    wabVar.Z(yt5.b(document), str2, yt5.c(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    wabVar.b0(yt5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        wabVar.b0(yt5.c(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        wabVar.b0(yt5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    wabVar.b0(yt5.c(y, document), str2, null, "webp", this.e, 1);
                } else {
                    wabVar.b0(yt5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(nz3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(nz3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) sy6.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(nz3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            wabVar.setAlpha(this.n * this.L);
            if (this.P) {
                wabVar.n0(this);
                return;
            } else {
                wabVar.N0 = z3;
                wabVar.n0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        wabVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.o5) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.P) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.K) {
            this.M = true;
        } else {
            this.M = false;
        }
        qt8 qt8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qt8Var.getLayoutParams();
        if (b6f.h(this.I).p()) {
            int M = nm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = nm.M(8.0f);
            layoutParams.rightMargin = nm.M(8.0f);
            qt8Var.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        } else {
            int M2 = nm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = nm.M(8.0f);
            qt8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        }
        qt8Var.setLocked(!b6f.h(r4).p());
        nm.Y3(qt8Var, this.M, 0.9f, true, z);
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

    public sa7 getSendAnimationData() {
        wab wabVar = this.a;
        if (!wabVar.D()) {
            return null;
        }
        sa7 sa7Var = new sa7();
        getLocationInWindow(new int[2]);
        sa7Var.a = wabVar.q() + r2[0];
        sa7Var.b = wabVar.r() + r2[1];
        sa7Var.c = wabVar.Q0;
        return sa7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public ofa getStickerPath() {
        ofa ofaVar = this.d;
        if (ofaVar == null || !ofaVar.c) {
            return null;
        }
        return ofaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.P;
        wab wabVar = this.a;
        if (z) {
            wabVar.N0 = true;
            wabVar.n0((View) getParent());
        } else {
            wabVar.n0(this);
        }
        wabVar.H();
        yv7.f(this.I).b(this, yv7.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        yv7.f(this.I).n(this, yv7.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ki6.M0(2131753889, null);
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
                        textView.setText(nz3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = ss6.q(documentAttribute.alt, " ", M0, new StringBuilder());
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
        this.H = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(ofa ofaVar) {
        String str = ofaVar.b;
        d(null, ofaVar, null, str, str != null, false);
    }
}
