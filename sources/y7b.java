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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class y7b extends FrameLayout implements kr7, wb9 {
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
    public final atb N;
    public final x7b a;
    public final tp8 b;
    public TLRPC.Document c;
    public hca d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public y7b(atb atbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = dgc.t0;
        this.I = 1.0f;
        this.N = atbVar;
        this.G = z;
        x7b x7bVar = new x7b(this, atbVar);
        this.a = x7bVar;
        x7bVar.S0 = true;
        x7bVar.A1 = true;
        x7bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(etb.w0(null, etb.Fi, false));
        tp8 tp8Var = new tp8(1, null, context);
        this.b = tp8Var;
        tp8Var.setImageReceiver(x7bVar);
        tp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        tp8Var.setImageReceiver(x7bVar);
        addView(tp8Var, vxe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        int M = gl.M(12.0f);
        int i = etb.q5;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        imageView.setBackground(b0);
        cub.j(imageView, b0, M2, null, atbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, vxe.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(q53.f).start();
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
        x7b x7bVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(gl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            x7bVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            x7bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                x7bVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            x7bVar.h(canvas, null);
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
            x7bVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(gl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        x7bVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        x7bVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(q53.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, hca hcaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = z77.W3(document);
        this.M = false;
        x7b x7bVar = this.a;
        x7bVar.p1 = null;
        this.L = 0;
        int M = gl.M(12.0f);
        int i3 = etb.q5;
        cub.B(this.K, etb.b0(M, etb.w0(null, i3, false)), cub.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int w0 = etb.w0(null, etb.d6, false);
            tp8 tp8Var = this.b;
            tp8Var.setColor(w0);
            tp8Var.I = true;
            tp8Var.J = false;
            tp8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (hcaVar != null) {
            this.d = hcaVar;
            if (hcaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                x7bVar.Z(iq5.g(hcaVar.a), "80_80", null, null, rq3.b(etb.i5), 0L, hcaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                x7bVar.Z(null, null, null, null, rq3.b(etb.i5), 0L, hcaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(yw3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = etb.c7;
                f = 0.2f;
            } else {
                i = etb.a7;
                f = 1.0f;
            }
            atb atbVar = this.N;
            jlb f2 = rq3.f(document, i, f, atbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (z77.B4(document)) {
                x7bVar.p1 = etb.n0(atbVar);
            }
            if (z77.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    x7bVar.Y(iq5.b(document), str2, iq5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    x7bVar.b0(iq5.b(document), str2, iq5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    x7bVar.d0(iq5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        x7bVar.d0(iq5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        x7bVar.d0(iq5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    x7bVar.d0(iq5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    x7bVar.d0(iq5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(yw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(yw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) nv6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(yw3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            x7bVar.setAlpha(this.n * this.I);
            if (this.M) {
                x7bVar.p0(this);
                return;
            } else {
                x7bVar.K0 = z3;
                x7bVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        x7bVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.i5) {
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
        tp8 tp8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tp8Var.getLayoutParams();
        if (dgc.h(this.F).p()) {
            int M = gl.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = gl.M(8.0f);
            layoutParams.rightMargin = gl.M(8.0f);
            tp8Var.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        } else {
            int M2 = gl.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = gl.M(8.0f);
            tp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        }
        tp8Var.setLocked(!dgc.h(r4).p());
        gl.U3(tp8Var, this.J, 0.9f, true, z);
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

    public v77 getSendAnimationData() {
        x7b x7bVar = this.a;
        if (!x7bVar.E()) {
            return null;
        }
        v77 v77Var = new v77();
        getLocationInWindow(new int[2]);
        v77Var.a = x7bVar.r() + r2[0];
        v77Var.b = x7bVar.s() + r2[1];
        v77Var.c = x7bVar.N0;
        return v77Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public hca getStickerPath() {
        hca hcaVar = this.d;
        if (hcaVar == null || !hcaVar.c) {
            return null;
        }
        return hcaVar;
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
        x7b x7bVar = this.a;
        if (z) {
            x7bVar.K0 = true;
            x7bVar.p0((View) getParent());
        } else {
            x7bVar.p0(this);
        }
        x7bVar.I();
        or7.f(this.F).b(this, or7.i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        or7.f(this.F).n(this, or7.i5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ue6.M0(2131753921, null);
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
                        textView.setText(yw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = rw6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(hca hcaVar) {
        String str = hcaVar.b;
        d(null, hcaVar, null, str, str != null, false);
    }
}
