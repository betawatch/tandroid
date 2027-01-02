// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yj1 extends LinearLayout {
    public final LinearLayout a;
    public final LinearLayout[] b;
    public final on[] c;
    public final TextView[] d;
    public final TextView e;
    public final DecimalFormat f;

    public yj1(Context context, ave aveVar) {
        super(context);
        this.b = new LinearLayout[2];
        this.c = new on[2];
        this.d = new TextView[2];
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.k(22.0f, 9.0f, 22.0f, 0.0f, -1, -2));
        for (int i = 0; i < 2; i++) {
            this.b[i] = new LinearLayout(context);
            this.b[i].setOrientation(0);
            this.a.addView(this.b[i], f2i.p(-1, -2, 1.0f, jq7.D1));
            this.c[i] = new on(context);
            this.c[i].setTypeface(pm.o());
            this.c[i].setTextSize(1, 16.0f);
            fwe.X(this.c[i], eve.A6, aveVar);
            this.b[i].addView(this.c[i], f2i.t(-2, -2, 80, 0, 0, 5, 0));
            this.d[i] = new on(context);
            this.d[i].setTextSize(1, 11.5f);
            fwe.X(this.d[i], eve.s6, aveVar);
            this.b[i].addView(this.d[i], f2i.r(-2, -2, 80));
        }
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 13.0f);
        fwe.X(textView, eve.s6, aveVar);
        addView(textView, f2i.t(-1, -2, 55, 22, 5, 22, 9));
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.f = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void set(xj1 xj1Var) {
        String str;
        long j;
        int i;
        int indexOf;
        this.e.setText(xj1Var.c);
        int i2 = 0;
        while (i2 < 2) {
            if (i2 == 0) {
                str = xj1Var.b;
                j = xj1Var.e;
            } else {
                str = xj1Var.h;
                j = xj1Var.j;
            }
            LinearLayout[] linearLayoutArr = this.b;
            if (i2 == 0 && !xj1Var.a) {
                linearLayoutArr[i2].setVisibility(8);
            } else if (i2 != 1 || xj1Var.g) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vd4.r(str, " "));
                boolean equalsIgnoreCase = "TON".equalsIgnoreCase(str);
                TextView[] textViewArr = this.c;
                if (equalsIgnoreCase) {
                    String format = this.f.format(xj1Var.d / 1.0E9d);
                    int indexOf2 = format.indexOf(46);
                    i = i2;
                    if (indexOf2 >= 0) {
                        spannableStringBuilder.append((CharSequence) md6.E((long) Math.floor(xj1Var.d / 1.0E9d), ' '));
                        spannableStringBuilder.append((CharSequence) format.substring(indexOf2));
                    } else {
                        spannableStringBuilder.append((CharSequence) format);
                    }
                    spannableStringBuilder = zj1.L(spannableStringBuilder, textViewArr[i].getPaint(), 1.05f, 0.0f, true);
                } else {
                    i = i2;
                    if ("XTR".equalsIgnoreCase(str)) {
                        if (i == 0) {
                            spannableStringBuilder.append((CharSequence) md6.E(xj1Var.d, ' '));
                        } else {
                            spannableStringBuilder.append((CharSequence) oxa.P0(xj1Var.i, 0.8f, ' '));
                        }
                        spannableStringBuilder = oxa.j1(false, spannableStringBuilder, 0.7f, null);
                    } else {
                        spannableStringBuilder.append((CharSequence) Long.toString(xj1Var.d));
                    }
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                if ("TON".equalsIgnoreCase(str) && (indexOf = TextUtils.indexOf(spannableStringBuilder2, ".")) >= 0) {
                    spannableStringBuilder2.setSpan(new RelativeSizeSpan(0.8125f), indexOf, spannableStringBuilder2.length(), 33);
                }
                linearLayoutArr[i].setVisibility(0);
                textViewArr[i].setText(spannableStringBuilder2);
                this.d[i].setText("≈" + vj0.h().e(j, xj1Var.f));
                i2 = i + 1;
            } else {
                linearLayoutArr[i2].setVisibility(8);
            }
            i = i2;
            i2 = i + 1;
        }
    }
}
