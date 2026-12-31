// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yn6 extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final xze N;
    public final /* synthetic */ zn6 O;
    public int a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView h;
    public kxb n;
    public int r;
    public final Paint s;
    public final Paint w;
    public final RectF x;
    public final ImageView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn6(zn6 zn6Var, Context context) {
        super(context);
        this.O = zn6Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new RectF();
        this.I = 1.0f;
        this.N = new xze();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.d(-1, -2.0f, 16, 64.0f, 0.0f, 30.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        int i = ave.A6;
        bwe.X(textView, i, null);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = ave.s6;
        bwe.X(textView2, i2, null);
        linearLayout.addView(textView2, g2i.k(0.0f, 4.33f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        this.y = imageView;
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.Di, null, PorterDuff.Mode.SRC_ATOP);
        imageView.setOnClickListener(new ln6(this, (byte) 1));
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        addView(imageView, g2i.d(48, 48.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        bwe.h(ave.X5, null, this);
        setWillNotDraw(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 16.0f);
        bwe.X(textView3, i, null);
        textView3.setLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setTypeface(pm.o());
        textView3.setGravity(5);
        linearLayout2.addView(textView3, g2i.r(-1, -2, 5));
        TextView textView4 = new TextView(context);
        this.h = textView4;
        textView4.setTextSize(1, 13.0f);
        bwe.X(textView4, i2, null);
        textView4.setGravity(5);
        linearLayout2.addView(textView4, g2i.t(-1, -2, 5, 0, 1, 0, 0));
        addView(linearLayout2, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        linearLayout2.setVisibility(8);
    }

    public final int a(float f, int i) {
        kxb kxbVar = this.n;
        if (kxbVar != null && kxbVar.subscription_pricing != null) {
            return ave.v0(null, ave.dk, false);
        }
        if (i == 3) {
            return ave.v0(null, ave.ea, false);
        }
        if (i != 1) {
            return i == 2 ? ave.v0(null, ave.ia, false) : i == 4 ? ave.v0(null, ave.P8, false) : ave.v0(null, ave.xi, false);
        }
        if (f > 0.5f) {
            return en2.f(1.0f - ((f - 0.5f) / 0.5f), ave.v0(null, ave.ha, false), ave.v0(null, ave.ia, false));
        }
        return en2.f(1.0f - (f / 0.5f), ave.v0(null, ave.ia, false), ave.v0(null, ave.ea, false));
    }

    public final void b(kxb kxbVar, int i) {
        int i2;
        String G;
        int i3;
        this.M = false;
        kxb kxbVar2 = this.n;
        if (kxbVar2 == null || kxbVar == null || !kxbVar2.link.equals(kxbVar.link)) {
            this.a = -1;
            this.I = 1.0f;
        }
        this.n = kxbVar;
        this.r = i;
        if (kxbVar == null) {
            return;
        }
        int M = pm.M(30.0f);
        gyc gycVar = kxbVar.subscription_pricing;
        ImageView imageView = this.y;
        LinearLayout linearLayout = this.e;
        if (gycVar != null) {
            linearLayout.setVisibility(0);
            imageView.setVisibility(8);
            SpannableStringBuilder j1 = n2b.j1(false, "⭐️ ".concat(rf6.E(kxbVar.subscription_pricing.amount, ',')), 0.75f, null);
            TextView textView = this.f;
            textView.setText(j1);
            int i4 = kxbVar.subscription_pricing.period;
            TextView textView2 = this.h;
            if (i4 == 2592000) {
                textView2.setText(rf6.M0(2131744474, null));
            } else if (i4 == 300) {
                textView2.setText("per 5 minutes");
            } else if (i4 == 60) {
                textView2.setText("each minute");
            }
            M = pm.M(28.0f) + ((int) Math.max(wj5.h(textView.getText(), textView.getPaint()), wj5.h(textView2.getText(), textView2.getPaint())));
        } else {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
        }
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = M;
        boolean isEmpty = TextUtils.isEmpty(kxbVar.title);
        zn6 zn6Var = this.O;
        TextView textView3 = this.c;
        if (!isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kxbVar.title);
            wx3.l(spannableStringBuilder, textView3.getPaint().getFontMetricsInt(), false);
            textView3.setText(spannableStringBuilder);
        } else if (kxbVar.link.startsWith("https://t.me/+")) {
            StringBuilder sb = new StringBuilder();
            i2 = ((e) zn6Var).currentAccount;
            sb.append(gg7.w1(i2).S2);
            sb.append("/");
            sb.append(kxbVar.link.substring(14));
            textView3.setText(sb.toString());
        } else {
            boolean startsWith = kxbVar.link.startsWith("https://t.me/joinchat/");
            String str = kxbVar.link;
            if (startsWith) {
                textView3.setText(str.substring(22));
            } else {
                boolean startsWith2 = str.startsWith("https://");
                String str2 = kxbVar.link;
                if (startsWith2) {
                    textView3.setText(str2.substring(8));
                } else {
                    textView3.setText(str2);
                }
            }
        }
        int i5 = kxbVar.usage;
        if (i5 == 0 && kxbVar.usage_limit == 0 && kxbVar.requested == 0) {
            G = rf6.M0(kxbVar.subscription_pricing != null ? 2131747721 : 2131747723, null);
        } else {
            int i6 = kxbVar.usage_limit;
            if (i6 > 0 && i5 == 0 && !kxbVar.expired && !kxbVar.revoked) {
                G = rf6.G(i6, "CanJoin", new Object[0]);
            } else if (i6 > 0 && kxbVar.expired && kxbVar.revoked) {
                G = rf6.G(i5, "PeopleJoined", new Object[0]) + ", " + rf6.G(kxbVar.usage_limit - kxbVar.usage, "PeopleJoinedRemaining", new Object[0]);
            } else {
                G = i5 > 0 ? rf6.G(i5, "PeopleJoined", new Object[0]) : "";
                if (kxbVar.requested > 0) {
                    if (kxbVar.usage > 0) {
                        G = G.concat(", ");
                    }
                    G = G.concat(rf6.G(kxbVar.requested, "JoinRequests", new Object[0]));
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(G);
        if (kxbVar.permanent && !kxbVar.revoked) {
            nr3 nr3Var = new nr3();
            nr3Var.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131746853, null));
        } else if (kxbVar.expired || kxbVar.revoked) {
            if (kxbVar.revoked && kxbVar.usage == 0) {
                String M0 = rf6.M0(kxbVar.subscription_pricing != null ? 2131747721 : 2131747723, null);
                spannableStringBuilder2.clear();
                spannableStringBuilder2.append((CharSequence) M0);
            }
            nr3 nr3Var2 = new nr3();
            nr3Var2.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var2, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            boolean z = kxbVar.revoked;
            if (z || (i3 = kxbVar.usage_limit) <= 0 || kxbVar.usage < i3) {
                spannableStringBuilder2.append((CharSequence) rf6.M0(z ? 2131745543 : 2131750799, null));
            } else {
                spannableStringBuilder2.append((CharSequence) rf6.M0(2131748536, null));
            }
        } else if (kxbVar.expire_date > 0) {
            nr3 nr3Var3 = new nr3();
            nr3Var3.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var3, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            long currentTimeMillis = (kxbVar.expire_date * 1000) - ((zn6Var.r0 * 1000) + System.currentTimeMillis());
            if (currentTimeMillis < 0) {
                currentTimeMillis = 0;
            }
            if (currentTimeMillis > 86400000) {
                spannableStringBuilder2.append((CharSequence) rf6.G((int) (currentTimeMillis / 86400000), "DaysLeft", new Object[0]));
            } else {
                long j = currentTimeMillis / 1000;
                int i7 = (int) (j % 60);
                long j2 = j / 60;
                Locale locale = Locale.ENGLISH;
                spannableStringBuilder2.append((CharSequence) String.format(locale, "%02d", Integer.valueOf((int) (j2 / 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf((int) (j2 % 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf(i7)));
                this.M = true;
            }
        }
        if (kxbVar.request_needed) {
            nr3 nr3Var4 = new nr3();
            nr3Var4.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var4, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131754162, null));
        }
        this.d.setText(spannableStringBuilder2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x010b, code lost:
    
        if (r5.revoked == false) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        kxb kxbVar;
        boolean z;
        int i2;
        Canvas canvas2 = canvas;
        if (this.n == null) {
            return;
        }
        int M = pm.M(32.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        kxb kxbVar2 = this.n;
        boolean z2 = kxbVar2.expired;
        zn6 zn6Var = this.O;
        if (z2 || kxbVar2.revoked) {
            f = 32.0f;
            f2 = 1.0f;
            i = kxbVar2.revoked ? 4 : 3;
            f3 = 0.0f;
            f4 = 1.0f;
        } else {
            if (kxbVar2.expire_date <= 0) {
                f = 32.0f;
                if (kxbVar2.usage_limit > 0) {
                    f4 = 1.0f;
                    f2 = 1.0f;
                } else {
                    i = 0;
                    f3 = 0.0f;
                    f4 = 1.0f;
                    f2 = 1.0f;
                }
            } else {
                long currentTimeMillis = (zn6Var.r0 * 1000) + System.currentTimeMillis();
                kxb kxbVar3 = this.n;
                f = 32.0f;
                long j = kxbVar3.expire_date * 1000;
                int i3 = kxbVar3.start_date;
                if (i3 <= 0) {
                    i3 = kxbVar3.date;
                }
                f2 = 1.0f;
                long j2 = i3 * 1000;
                f4 = 1.0f - ((currentTimeMillis - j2) / (j - j2));
                kxbVar2 = kxbVar3;
            }
            int i4 = kxbVar2.usage_limit;
            f3 = Math.min(f4, i4 > 0 ? (i4 - kxbVar2.usage) / i4 : f2);
            if (f3 <= 0.0f) {
                this.n.expired = true;
                pm.a4(zn6Var.b);
                i = 3;
            } else {
                i = 1;
            }
        }
        int i5 = this.a;
        if (i != i5 && i5 >= 0) {
            this.H = i5;
            this.I = 0.0f;
            if ((i5 != 2 && i5 != 1) || i == 2 || i == 1) {
                this.K = false;
            } else {
                this.K = true;
            }
        }
        this.a = i;
        float f6 = this.I;
        if (f6 != f2) {
            float f7 = f6 + 0.064f;
            this.I = f7;
            if (f7 >= f2) {
                f5 = f2;
                this.I = f5;
                this.K = false;
            } else {
                f5 = f2;
                invalidate();
            }
        } else {
            f5 = f2;
        }
        int f8 = this.I != f5 ? en2.f(this.I, a(f3, this.H), a(f3, i)) : a(f3, i);
        Paint paint = this.s;
        paint.setColor(f8);
        canvas2.drawCircle(M, measuredHeight, pm.M(f) / 2.0f, paint);
        if (!this.K) {
            kxb kxbVar4 = this.n;
            if (!kxbVar4.expired) {
                if (kxbVar4.expire_date > 0) {
                }
            }
            kxbVar = this.n;
            if (kxbVar.subscription_pricing == null) {
                zn6Var.e0.setBounds(M - pm.M(12.0f), measuredHeight - pm.M(12.0f), pm.M(12.0f) + M, pm.M(12.0f) + measuredHeight);
                zn6Var.e0.draw(canvas2);
            } else if (kxbVar.revoked) {
                zn6Var.d0.setBounds(M - pm.M(12.0f), measuredHeight - pm.M(12.0f), pm.M(12.0f) + M, pm.M(12.0f) + measuredHeight);
                zn6Var.d0.draw(canvas2);
            } else {
                zn6Var.c0.setBounds(M - pm.M(12.0f), measuredHeight - pm.M(12.0f), pm.M(12.0f) + M, pm.M(12.0f) + measuredHeight);
                zn6Var.c0.draw(canvas2);
            }
            if (this.L) {
                return;
            }
            canvas2.drawLine(pm.M(70.0f), getMeasuredHeight() - 1, pm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), ave.h0);
            return;
        }
        f4 = this.J;
        float f9 = f4;
        Paint paint2 = this.w;
        paint2.setColor(f8);
        float M2 = M - pm.M(20.0f);
        float M3 = measuredHeight - pm.M(20.0f);
        float M4 = pm.M(20.0f) + M;
        float M5 = pm.M(20.0f) + measuredHeight;
        RectF rectF = this.x;
        rectF.set(M2, M3, M4, M5);
        if (this.I == 1.0f || (((i2 = this.H) == 2 || i2 == 1) && !this.K)) {
            float f10 = (-f9) * 360.0f;
            canvas.drawArc(rectF, -90.0f, f10, false, paint2);
            this.N.a(f10, 1.0f, canvas, paint2, rectF);
            canvas2 = canvas;
        } else {
            canvas2.save();
            boolean z3 = this.K;
            float f11 = this.I;
            if (z3) {
                f11 = 1.0f - f11;
            }
            float f12 = (float) ((0.3f * r10) + 0.7d);
            canvas2.scale(f12, f12, rectF.centerX(), rectF.centerY());
            float f13 = (-f9) * 360.0f;
            canvas2.drawArc(rectF, -90.0f, f13, false, paint2);
            this.N.a(f13, f11, canvas, paint2, rectF);
            canvas.restore();
            canvas2 = canvas;
        }
        z = ((e) zn6Var).isPaused;
        if (!z) {
            invalidate();
        }
        this.J = f9;
        kxbVar = this.n;
        if (kxbVar.subscription_pricing == null) {
        }
        if (this.L) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30));
        this.w.setStrokeWidth(pm.M(2.0f));
    }
}
