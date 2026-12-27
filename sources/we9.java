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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class we9 extends FrameLayout implements hrd {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public oxa d;
    public Drawable e;
    public final wk2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we9(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, ord.A6, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        boolean z = qo6.a0;
        addView(textView, tzg.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(an.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = qo6.a0;
        addView(textView2, tzg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        qsd.s(imageView, ord.u6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(qo6.M0(2131751258, null));
        addView(imageView, tzg.d(48, 48.0f, (qo6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new pz8(this, (byte) 11));
        wk2 wk2Var = new wk2(21, null, context);
        this.f = wk2Var;
        wk2Var.b(ord.c7, ord.a7, ord.e7);
        wk2Var.setDrawBackgroundAsArc(14);
        wk2Var.setVisibility(8);
        addView(wk2Var, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = qo6.a0 ? -an.M(32.0f) : an.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(d93.f);
            duration.addUpdateListener(new lp1(this, M, (byte) 8));
            duration.addListener(new pp4((byte) 25, this, z));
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
        boolean z3 = qo6.a0;
        int M2 = an.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        wk2 wk2Var = this.f;
        wk2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        wk2Var.setVisibility(z ? 0 : 8);
        wk2Var.setAlpha(1.0f);
        wk2Var.setScaleX(1.0f);
        wk2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        oxa oxaVar = pxa.x1;
        oxa oxaVar2 = this.d;
        TextView textView = this.b;
        if (oxaVar == oxaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = ord.m6;
                    if (oxaVar2.b != 0) {
                        textView.setText(qo6.M0(2131751735, null) + ", " + qo6.a0("Ping", null, 2131746800, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(qo6.M0(2131751735, null));
                    }
                    oxa oxaVar3 = this.d;
                    if (!oxaVar3.c && !oxaVar3.d) {
                        oxaVar3.e = 0L;
                    }
                } else {
                    i = ord.t6;
                    textView.setText(qo6.M0(2131751732, null));
                }
                this.r = ord.v0(null, i, false);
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
        if (oxaVar2.c) {
            textView.setText(qo6.M0(2131752064, null));
            i = ord.t6;
        } else if (oxaVar2.d) {
            if (oxaVar2.b != 0) {
                textView.setText(qo6.M0(2131753715, null) + ", " + qo6.a0("Ping", null, 2131746800, Long.valueOf(this.d.b)));
            } else {
                textView.setText(qo6.M0(2131753715, null));
            }
            i = ord.q6;
        } else {
            textView.setText(qo6.M0(2131743362, null));
            i = ord.j7;
        }
        this.r = ord.v0(null, i, false);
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
        canvas.drawLine(qo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, ord.h0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + 1, TLObject.FLAG_30));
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
        boolean z2 = qo6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(oxa oxaVar) {
        String str;
        ye9 ye9Var = oxaVar.a;
        if (ye9Var.a == 3) {
            str = w50.k(new StringBuilder(), ye9Var.b, " (WEB)");
        } else {
            str = ye9Var.b + ":" + oxaVar.a.c;
        }
        this.a.setText(str);
        this.d = oxaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // hrd
    public final void updateColors() {
        int v0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (v0 = ord.v0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = v0;
                textView.setTextColor(v0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
