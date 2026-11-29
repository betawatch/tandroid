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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wz8 extends FrameLayout implements tqb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public qha d;
    public Drawable e;
    public final vh2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz8(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, brb.G6, null);
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        boolean z = nd6.a0;
        addView(textView, dve.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(nd6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(hm.L(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = nd6.a0;
        addView(textView2, dve.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        asb.s(imageView, brb.A6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(nd6.M0(2131751268, null));
        addView(imageView, dve.d(48, 48.0f, (nd6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new uo8(this, (byte) 6));
        vh2 vh2Var = new vh2(21, null, context);
        this.f = vh2Var;
        vh2Var.b(brb.i7, brb.g7, brb.k7);
        vh2Var.setDrawBackgroundAsArc(14);
        vh2Var.setVisibility(8);
        addView(vh2Var, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float L = nd6.a0 ? -hm.L(32.0f) : hm.L(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(r53.f);
            duration.addUpdateListener(new qn1(this, L, (byte) 7));
            duration.addListener(new kg4((byte) 26, this, z));
            duration.start();
            return;
        }
        if (!z) {
            L = 0.0f;
        }
        this.a.setTranslationX(L);
        this.b.setTranslationX(L);
        ImageView imageView = this.c;
        imageView.setTranslationX(L);
        boolean z3 = nd6.a0;
        int L2 = hm.L(32.0f);
        if (!z3) {
            L2 = -L2;
        }
        vh2 vh2Var = this.f;
        vh2Var.setTranslationX(L2 + L);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        vh2Var.setVisibility(z ? 0 : 8);
        vh2Var.setAlpha(1.0f);
        vh2Var.setScaleX(1.0f);
        vh2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        qha qhaVar = rha.x1;
        qha qhaVar2 = this.d;
        TextView textView = this.b;
        if (qhaVar == qhaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = brb.s6;
                    if (qhaVar2.b != 0) {
                        textView.setText(nd6.M0(2131751745, null) + ", " + nd6.a0("Ping", null, 2131746931, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(nd6.M0(2131751745, null));
                    }
                    qha qhaVar3 = this.d;
                    if (!qhaVar3.c && !qhaVar3.d) {
                        qhaVar3.e = 0L;
                    }
                } else {
                    i = brb.z6;
                    textView.setText(nd6.M0(2131751742, null));
                }
                this.r = brb.w0(null, i, false);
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
        if (qhaVar2.c) {
            textView.setText(nd6.M0(2131752074, null));
            i = brb.z6;
        } else if (qhaVar2.d) {
            if (qhaVar2.b != 0) {
                textView.setText(nd6.M0(2131753722, null) + ", " + nd6.a0("Ping", null, 2131746931, Long.valueOf(this.d.b)));
            } else {
                textView.setText(nd6.M0(2131753722, null));
            }
            i = brb.w6;
        } else {
            textView.setText(nd6.M0(2131743536, null));
            i = brb.p7;
        }
        this.r = brb.w0(null, i, false);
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
        canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), um8.E(64.0f, 1, TLObject.FLAG_30));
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
        boolean z2 = nd6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(qha qhaVar) {
        String str;
        yz8 yz8Var = qhaVar.a;
        if (yz8Var.a == 3) {
            str = b10.k(new StringBuilder(), yz8Var.b, " (WEB)");
        } else {
            str = yz8Var.b + ":" + qhaVar.a.c;
        }
        this.a.setText(str);
        this.d = qhaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // tqb
    public final void updateColors() {
        int w0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (w0 = brb.w0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = w0;
                textView.setTextColor(w0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
