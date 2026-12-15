// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yf6 extends FrameLayout implements p06 {
    public final hza E;
    public final TextView F;
    public final TextView G;
    public final ip2[] H;
    public final ip2[] I;
    public int J;
    public ValueAnimator K;
    public dg6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final uf6 h;
    public final LinearLayout n;
    public final hza r;
    public final hza s;
    public CharSequence w;
    public final mf0 x;
    public final ad0 y;

    public yf6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new ip2[1];
        this.I = new ip2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        uf6 uf6Var = new uf6(this, context);
        this.h = uf6Var;
        uf6Var.setOrientation(0);
        addView(uf6Var, x2f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.x = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        uf6Var.addView(mf0Var, x2f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        uf6Var.addView(linearLayout, x2f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, x2f.o(-2, -2));
        hza hzaVar = new hza(context);
        this.r = hzaVar;
        hzaVar.setTextColor(-1);
        hzaVar.setTextSize(1, 14.0f);
        hzaVar.setGravity(3);
        hzaVar.setTypeface(bm.o());
        linearLayout2.addView(hzaVar, x2f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        hza hzaVar2 = new hza(context);
        this.s = hzaVar2;
        hzaVar2.setTextColor(vxb.p1(0.55f, -1));
        hzaVar2.setTextSize(1, 12.0f);
        hzaVar2.setGravity(5);
        linearLayout2.addView(hzaVar2, x2f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        hza hzaVar3 = new hza(context);
        this.E = hzaVar3;
        hzaVar3.setTextColor(-1);
        hzaVar3.setTextSize(1, 14.0f);
        hzaVar3.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), vxb.p1(0.6f, -16777216));
        ov7.i(hzaVar3);
        linearLayout.addView(hzaVar3, x2f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(bm.M(4.66f), 0, bm.M(4.66f), 0);
        textView.setVisibility(8);
        uf6Var.addView(textView, x2f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        uf6Var.addView(textView2, x2f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                this.h.invalidate();
            }
        }
        dg6 dg6Var = this.L;
        if (dg6Var == null || this.e == null) {
            return;
        }
        this.J = dg6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new qf6(this, (byte) 1));
        this.K.addListener(new nx4((Object) this, (byte) 20));
        this.K.setDuration(350L);
        this.K.setInterpolator(f73.h);
        this.K.start();
    }

    @Override // p06
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // p06
    public final void e(Canvas canvas, float f) {
        uf6 uf6Var = this.h;
        if (uf6Var.getBackground() == null) {
            int p1 = vxb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = bm.P;
            rectF.set(uf6Var.getX(), uf6Var.getY(), uf6Var.getX() + uf6Var.getWidth(), uf6Var.getY() + uf6Var.getHeight());
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(dg6 dg6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = dg6Var;
        uf6 uf6Var = this.h;
        if ((dg6Var == null || this.J != dg6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                uf6Var.invalidate();
            }
        }
        long j = dg6Var.c;
        mf0 mf0Var = this.x;
        ad0 ad0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = ij7.s1(i4).X1(Long.valueOf(dg6Var.c));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
            str = klc.l(X1);
        } else {
            TLRPC.Chat M0 = ij7.s1(i4).M0(Long.valueOf(-dg6Var.c));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = lm5.b(i4, (int) dg6Var.g, 3);
        int b2 = lm5.b(i4, (int) dg6Var.g, 4);
        int b3 = lm5.b(i4, (int) dg6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z2 = dg6Var.b;
        String str3 = " ";
        boolean z3 = this.d;
        hza hzaVar = this.E;
        if (!z2 || dg6Var.g > 0) {
            if (dg6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + dg6Var.h));
                z = z3;
                ip2 ip2Var = new ip2(0, new sf1(getContext(), dg6Var.h));
                ip2Var.s = bm.M(1.0f);
                spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z3;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, hzaVar.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new wf6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z3;
        }
        int b4 = lm5.b(i4, (int) dg6Var.g, 1);
        int b5 = lm5.b(i4, (int) dg6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = dg6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = xa7.j0(tL_textWithEntities, false, false, hzaVar.getPaint());
            this.w = j0;
            Typeface typeface = bm.a;
            if (j0 == null) {
                str2 = " ";
                subSequence = null;
            } else {
                int length = j0.length();
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        i2 = length;
                        break;
                    }
                    char charAt = j0.charAt(i5);
                    if (!Character.isWhitespace(charAt)) {
                        i2 = length;
                        if (charAt != 10240 && charAt != 12644 && charAt != 65440) {
                            break;
                        }
                    } else {
                        i2 = length;
                    }
                    i5++;
                    length = i2;
                }
                int i6 = i2;
                while (true) {
                    if (i5 >= i6) {
                        str2 = str3;
                        break;
                    }
                    char charAt2 = j0.charAt(i6 - 1);
                    if (!Character.isWhitespace(charAt2)) {
                        str2 = str3;
                        if (charAt2 != 10240 && charAt2 != 12644 && charAt2 != 65440) {
                            break;
                        }
                    } else {
                        str2 = str3;
                    }
                    i6--;
                    str3 = str2;
                }
                subSequence = (i5 > 0 || i6 < j0.length()) ? j0.subSequence(i5, i6) : j0;
            }
            this.w = subSequence;
            if (subSequence.length() <= b4 || dg6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                bn[] bnVarArr = (bn[]) spannable.getSpans(i3, charSequence.length(), bn.class);
                ly3[] ly3VarArr = (ly3[]) spannable.getSpans(i3, this.w.length(), ly3.class);
                if (bnVarArr.length + ly3VarArr.length > b5 && !dg6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < bnVarArr.length) {
                        bn[] bnVarArr2 = bnVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(bnVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(bnVarArr2[i8]))));
                        i7 = i8 + 1;
                        bnVarArr = bnVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < ly3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(ly3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(ly3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new rf6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!dg6Var.b) {
                this.w = bm.M2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            str2 = " ";
            this.w = "";
        }
        hzaVar.setText(oy3.m(spannableStringBuilder, hzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!dg6Var.b || dg6Var.g > 0) ? 8 : 0);
        long j2 = dg6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z4 = j2 >= 250;
            this.a = z4;
            uf6Var.setWillNotDraw(!z4);
            uf6Var.invalidate();
            hzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = bm.M(13.0f);
            int i11 = vxb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            uf6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (dg6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(vxb.Y(bm.M(13.0f), vxb.p1(0.25f, b3)));
                textView2.setText(g9b.Z0(false, "⭐️ ".concat(fi6.E(dg6Var.g, ',')), 0.75f, this.H, bm.M(0.66f), 1.0f));
                ip2 ip2Var2 = this.H[0];
                if (ip2Var2 != null) {
                    ip2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(g9b.Z0(false, "⭐️ ".concat(fi6.E(dg6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (dg6Var.b) {
            this.a = false;
            uf6Var.setWillNotDraw(true);
            ShapeDrawable Y = vxb.Y(bm.M(13.0f), -16777216);
            this.e = Y;
            uf6Var.setBackground(Y);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(ov7.K1);
            hzaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) ri3.k(i4, dg6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) fi6.M0(2131748543, null));
            spannableStringBuilder2.setSpan(new vf6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(fi6.M0(2131748546, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            uf6Var.setWillNotDraw(true);
            hzaVar.setShadowLayer(bm.M(2.5f), 0.0f, bm.M(1.5f), vxb.p1(0.6f, -16777216));
            this.e = null;
            uf6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        uf6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        ip2 ip2Var = this.H[0];
        if (ip2Var == null || ip2Var.a == z) {
            return;
        }
        ip2Var.a = z;
        this.F.invalidate();
    }

    @Override // p06
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        go4.a(this, z);
    }
}
