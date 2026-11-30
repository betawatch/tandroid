// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w09 extends FrameLayout implements qrb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public pia d;
    public Drawable e;
    public final yg2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w09(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        vsb.X(textView, xrb.G6, null);
        tn8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        boolean z = xd6.a0;
        addView(textView, rwe.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(xd6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(hl.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = xd6.a0;
        addView(textView2, rwe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        vsb.s(imageView, xrb.A6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xd6.M0(2131751292, null));
        addView(imageView, rwe.d(48, 48.0f, (xd6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new cr8(this, (byte) 4));
        yg2 yg2Var = new yg2(21, null, context);
        this.f = yg2Var;
        yg2Var.b(xrb.i7, xrb.g7, xrb.k7);
        yg2Var.setDrawBackgroundAsArc(14);
        yg2Var.setVisibility(8);
        addView(yg2Var, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = xd6.a0 ? -hl.M(32.0f) : hl.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(v43.f);
            duration.addUpdateListener(new sm1(this, M, (byte) 7));
            duration.addListener(new jg4((byte) 26, this, z));
            duration.start();
            return;
        }
        if (!z) {
            M = 0.0f;
        }
        this.a.setTranslationX(M);
        this.b.setTranslationX(M);
        ImageView imageView = this.c;
        imageView.setTranslationX(M);
        boolean z3 = xd6.a0;
        int M2 = hl.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        yg2 yg2Var = this.f;
        yg2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        yg2Var.setVisibility(z ? 0 : 8);
        yg2Var.setAlpha(1.0f);
        yg2Var.setScaleX(1.0f);
        yg2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        pia piaVar = qia.x1;
        pia piaVar2 = this.d;
        TextView textView = this.b;
        if (piaVar == piaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = xrb.s6;
                    if (piaVar2.b != 0) {
                        textView.setText(xd6.M0(2131751769, null) + ", " + xd6.a0("Ping", null, 2131746955, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(xd6.M0(2131751769, null));
                    }
                    pia piaVar3 = this.d;
                    if (!piaVar3.c && !piaVar3.d) {
                        piaVar3.e = 0L;
                    }
                } else {
                    i = xrb.z6;
                    textView.setText(xd6.M0(2131751766, null));
                }
                this.r = xrb.w0(null, i, false);
                textView.setTag(Integer.valueOf(i));
                textView.setTextColor(this.r);
                drawable = this.e;
                if (drawable == null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                    return;
                }
                return;
            }
        }
        if (piaVar2.c) {
            textView.setText(xd6.M0(2131752098, null));
            i = xrb.z6;
        } else if (piaVar2.d) {
            if (piaVar2.b != 0) {
                textView.setText(xd6.M0(2131753746, null) + ", " + xd6.a0("Ping", null, 2131746955, Long.valueOf(this.d.b)));
            } else {
                textView.setText(xd6.M0(2131753746, null));
            }
            i = xrb.w6;
        } else {
            textView.setText(xd6.M0(2131743560, null));
            i = xrb.p7;
        }
        this.r = xrb.w0(null, i, false);
        textView.setTag(Integer.valueOf(i));
        textView.setTextColor(this.r);
        drawable = this.e;
        if (drawable == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(xd6.a0 ? 0.0f : hl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(20.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), tn8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        TextView textView = this.b;
        if (!z) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        Drawable drawable = this.e;
        if (drawable == null) {
            drawable = getResources().getDrawable(R.drawable.proxy_check).mutate();
            this.e = drawable;
        }
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
        }
        boolean z2 = xd6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(pia piaVar) {
        String str;
        y09 y09Var = piaVar.a;
        if (y09Var.a == 3) {
            str = b00.k(new StringBuilder(), y09Var.b, " (WEB)");
        } else {
            str = y09Var.b + ":" + piaVar.a.c;
        }
        this.a.setText(str);
        this.d = piaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // qrb
    public final void updateColors() {
        int w0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (w0 = xrb.w0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = w0;
                textView.setTextColor(w0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
