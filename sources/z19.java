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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z19 extends FrameLayout implements vsb {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public uja d;
    public Drawable e;
    public final qh2 f;
    public boolean h;
    public boolean n;
    public int r;
    public final /* synthetic */ ProxyListActivity s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z19(ProxyListActivity proxyListActivity, Context context) {
        super(context);
        this.s = proxyListActivity;
        TextView textView = new TextView(context);
        this.a = textView;
        aub.X(textView, ctb.G6, null);
        yo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ve6.a0 ? 5 : 3) | 16);
        boolean z = ve6.a0;
        addView(textView, uxe.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 56 : 21, 10.0f, z ? 21 : 56, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ve6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setCompoundDrawablePadding(gl.M(6.0f));
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ve6.a0;
        addView(textView2, uxe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 35.0f, z2 ? 21 : 56, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_info);
        aub.s(imageView, ctb.A6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ve6.M0(2131751292, null));
        addView(imageView, uxe.d(48, 48.0f, (ve6.a0 ? 3 : 5) | 48, 8.0f, 8.0f, 8.0f, 0.0f));
        imageView.setOnClickListener(new gs8(this, (byte) 4));
        qh2 qh2Var = new qh2(21, null, context);
        this.f = qh2Var;
        qh2Var.b(ctb.i7, ctb.g7, ctb.k7);
        qh2Var.setDrawBackgroundAsArc(14);
        qh2Var.setVisibility(8);
        addView(qh2Var, uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.n == z && z2) {
            return;
        }
        this.n = z;
        float M = ve6.a0 ? -gl.M(32.0f) : gl.M(32.0f);
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            duration.setInterpolator(q53.f);
            duration.addUpdateListener(new en1(this, M, (byte) 7));
            duration.addListener(new fh4((byte) 26, this, z));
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
        boolean z3 = ve6.a0;
        int M2 = gl.M(32.0f);
        if (!z3) {
            M2 = -M2;
        }
        qh2 qh2Var = this.f;
        qh2Var.setTranslationX(M2 + M);
        imageView.setVisibility(z ? 8 : 0);
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        qh2Var.setVisibility(z ? 0 : 8);
        qh2Var.setAlpha(1.0f);
        qh2Var.setScaleX(1.0f);
        qh2Var.setScaleY(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        int i;
        Drawable drawable;
        uja ujaVar = vja.x1;
        uja ujaVar2 = this.d;
        TextView textView = this.b;
        if (ujaVar == ujaVar2) {
            ProxyListActivity proxyListActivity = this.s;
            if (proxyListActivity.d) {
                int i2 = proxyListActivity.c;
                if (i2 == 3 || i2 == 5) {
                    i = ctb.s6;
                    if (ujaVar2.b != 0) {
                        textView.setText(ve6.M0(2131751769, null) + ", " + ve6.a0("Ping", null, 2131746955, Long.valueOf(this.d.b)));
                    } else {
                        textView.setText(ve6.M0(2131751769, null));
                    }
                    uja ujaVar3 = this.d;
                    if (!ujaVar3.c && !ujaVar3.d) {
                        ujaVar3.e = 0L;
                    }
                } else {
                    i = ctb.z6;
                    textView.setText(ve6.M0(2131751766, null));
                }
                this.r = ctb.w0(null, i, false);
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
        if (ujaVar2.c) {
            textView.setText(ve6.M0(2131752098, null));
            i = ctb.z6;
        } else if (ujaVar2.d) {
            if (ujaVar2.b != 0) {
                textView.setText(ve6.M0(2131753746, null) + ", " + ve6.a0("Ping", null, 2131746955, Long.valueOf(this.d.b)));
            } else {
                textView.setText(ve6.M0(2131753746, null));
            }
            i = ctb.w6;
        } else {
            textView.setText(ve6.M0(2131743560, null));
            i = ctb.p7;
        }
        this.r = ctb.w0(null, i, false);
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
        canvas.drawLine(ve6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), yo8.E(64.0f, 1, TLObject.FLAG_30));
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
        boolean z2 = ve6.a0;
        Drawable drawable2 = this.e;
        if (z2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setProxy(uja ujaVar) {
        String str;
        b29 b29Var = ujaVar.a;
        if (b29Var.a == 3) {
            str = m00.k(new StringBuilder(), b29Var.b, " (WEB)");
        } else {
            str = b29Var.b + ":" + ujaVar.a.c;
        }
        this.a.setText(str);
        this.d = ujaVar;
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    @Override // vsb
    public final void updateColors() {
        int w0;
        TextView textView = this.b;
        if (textView != null) {
            try {
                if (!(textView.getTag() instanceof Integer) || (w0 = ctb.w0(null, ((Integer) textView.getTag()).intValue(), false)) == this.r) {
                    return;
                }
                this.r = w0;
                textView.setTextColor(w0);
                Drawable drawable = this.e;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.r, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
