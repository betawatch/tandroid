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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z39 extends FrameLayout implements evb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public sla d;
    public Drawable e;
    public final di2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z39(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        jwb.X(textView, lvb.G6, null);
        xq8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        boolean z = ag6.a0;
        addView(textView, j0f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ag6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(pl.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ag6.a0;
        addView(textView2, j0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        jwb.s(imageView, lvb.A6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ag6.M0(2131751292, null));
        addView(imageView, j0f.d(48, 48.0f, (ag6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new au8(this, b));
        di2 di2Var = new di2(21, null, context);
        this.f = di2Var;
        di2Var.b(lvb.i7, lvb.g7, lvb.k7);
        di2Var.setDrawBackgroundAsArc(14);
        di2Var.setVisibility(8);
        addView(di2Var, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = ag6.a0 ? -pl.M(32.0f) : pl.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new rn1(this, M, (byte) 7));
            duration.addListener(new ki4((byte) 26, this, z));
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
        boolean z3 = ag6.a0;
        int M2 = pl.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        di2 di2Var = this.f;
        di2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        di2Var.setVisibility(z ? 0 : 8);
        di2Var.setAlpha(1.0f);
        di2Var.setScaleX(1.0f);
        di2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        sla slaVar = tla.w1;
        sla slaVar2 = this.d;
        TextView textView = this.b;
        if (slaVar == slaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = lvb.s6;
                    if (slaVar2.b != 0) {
                        textView.setText(ag6.M0(2131751769, null) + ", " + ag6.a0("Ping", null, 2131746910, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(ag6.M0(2131751769, null));
                    }
                    sla slaVar3 = this.d;
                    if (!slaVar3.c && !slaVar3.d) {
                        slaVar3.e = 0L;
                    }
                } else {
                    i = lvb.z6;
                    textView.setText(ag6.M0(2131751766, null));
                }
                this.r = lvb.w0(null, i, false);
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
        if (slaVar2.c) {
            textView.setText(ag6.M0(2131752098, null));
            i = lvb.z6;
        } else if (slaVar2.d) {
            if (slaVar2.b != 0) {
                textView.setText(ag6.M0(2131753746, null) + ", " + ag6.a0("Ping", null, 2131746910, Long.valueOf(this.d.b)));
            } else {
                textView.setText(ag6.M0(2131753746, null));
            }
            i = lvb.w6;
        } else {
            textView.setText(ag6.M0(2131743509, null));
            i = lvb.p7;
        }
        this.r = lvb.w0(null, i, false);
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
        canvas.drawLine(ag6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), xq8.E(64.0f, 1, TLObject.FLAG_30));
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
        boolean z2 = ag6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(sla slaVar) {
        String str;
        b49 b49Var = slaVar.a;
        if (b49Var.a == 3) {
            str = a10.k(new StringBuilder(), b49Var.b, " (WEB)");
        } else {
            str = b49Var.b + ":" + slaVar.a.c;
        }
        this.a.setText(str);
        this.d = slaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // evb
    public final void updateColors() {
        int w0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (w0 = lvb.w0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = w0;
                textView.setTextColor(w0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
