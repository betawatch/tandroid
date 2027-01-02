// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zoa extends nz0 {
    public static final /* synthetic */ int X1 = 0;
    public final ag0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public jgf W1;

    public zoa(Context context, int i, ave aveVar, x0 x0Var) {
        super(1, aveVar, context, true);
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        ag0 ag0Var = new ag0(context, i, xk.b, aveVar);
        this.R1 = ag0Var;
        ag0Var.setScaleX(0.6f);
        ag0Var.setScaleY(0.6f);
        ag0Var.setAlpha(0.0f);
        this.c.addView(ag0Var, 0, f2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        bai.a(ag0Var);
        ag0Var.setOnClickListener(new f00(context, aveVar, (byte) 2));
        pmd pmdVar = rd7.w1(i).u5;
        if (!(pmdVar instanceof qmd)) {
            return;
        }
        qmd qmdVar = (qmd) pmdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.dice6);
        linearLayout.addView(imageView, f2i.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = eve.d5;
        TextView b = wdi.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131744655, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) md6.M0(2131744654, null));
        spannableStringBuilder.setSpan(new oa6(aveVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, f2i.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = wdi.b(context, 14.0f, i2, false, null);
        s98.o(b2, 17, null, 2131744656);
        linearLayout.addView(b2, f2i.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = wdi.b(context, 14.0f, eve.F6, true, null);
        b3.setText(md6.M0(2131744658, null));
        linearLayout2.addView(b3, f2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        rqe rqeVar = new rqe(context, aveVar);
        linearLayout2.addView(rqeVar, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        rqeVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        rqeVar.addView(tableRow2);
        zu zuVar = new zu((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) aveVar, (Object) rqeVar, (byte) 23);
        if (qmdVar.params.size() == 7) {
            tableRow.addView((View) zuVar.h(1, Float.valueOf(qmdVar.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) zuVar.h(2, Float.valueOf(qmdVar.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) zuVar.h(3, Float.valueOf(qmdVar.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) zuVar.h(4, Float.valueOf(qmdVar.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) zuVar.h(5, Float.valueOf(qmdVar.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) zuVar.h(6, Float.valueOf(qmdVar.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) zuVar.h(7, Float.valueOf(qmdVar.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = wdi.b(context, 14.0f, eve.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        jm2 jm2Var = new jm2(R.drawable.dice6, 0);
        jm2Var.d = false;
        jm2Var.L = 0.8f;
        jm2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(jm2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(pm.N2(md6.M0(2131744657, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, f2i.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, f2i.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(pm.M(42.0f), pm.M(0.0f), pm.M(42.0f), pm.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        wx7 wx7Var = new wx7(context, aveVar);
        wx7Var.setForceForceUseCenter(true);
        wx7Var.setText(md6.M0(2131744659, null));
        wx7Var.setLeftPadding(pm.M(36.0f));
        fwe.X(editTextBoldCursor, eve.A6, aveVar);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pm.M(16.0f);
        editTextBoldCursor.setPadding(pm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        fwe.C(editTextBoldCursor, eve.fg, aveVar);
        fwe.l(editTextBoldCursor, 36, eve.gg, aveVar);
        editTextBoldCursor.setGravity(md6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new uu0(wx7Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, f2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, f2i.p(-1, -2, 1.0f, jq7.D1));
        wx7Var.e(editTextBoldCursor);
        wx7Var.addView(linearLayout4, f2i.e(-1, -2, 48));
        linearLayout3.addView(wx7Var, f2i.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        fwe.X(textView, eve.u6, null);
        wx7Var.addView(textView, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = qmdVar.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(oxa.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        vj0.h();
        sb.append(vj0.f((long) ((j / 1.0E9d) * rd7.w1(i).r4.k.i * 100.0d), "USD", 2, false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        wx7Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new yoa(i, editTextBoldCursor, wx7Var, iArr, textView));
        q qVar = new q(context, aveVar, editTextBoldCursor);
        long[] jArr = rd7.w1(i).a4;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                e61 e61Var = new e61(aveVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                jm2 jm2Var2 = new jm2(R.drawable.mini_roll, 0);
                jm2Var2.s = pm.M(f);
                spannableStringBuilder3.setSpan(jm2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) md6.M0(2131744660, null));
                e61Var.i(spannableStringBuilder3, false, true);
                e61Var.setOnClickListener(new lr4(this, editTextBoldCursor, i, wx7Var, iArr, context, aveVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(e61Var, f2i.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.v0;
                viewGroup.addView(frameLayout, f2i.f(-2.0f, -1, 87, i5, 0, i5, 0));
                a89 a89Var = this.m1;
                int i6 = this.v0;
                a89Var.setPadding(i6, 0, i6, pm.M(68.0f));
                this.W1.O(false);
                return;
            }
            LinearLayout j2 = s98.j(context, 0);
            int i7 = 0;
            float f2 = f;
            while (true) {
                int i8 = i3 * 3;
                if (i7 < Math.min(i4, jArr.length - i8)) {
                    j2.addView((View) qVar.a(Long.valueOf(jArr[i8 + i7])), f2i.q(0, 26, 1.0f, jq7.w1, 0, 0, i7 == 2 ? 0 : 6, 0));
                    i7++;
                    i4 = 3;
                }
            }
            this.T1.addView(j2, f2i.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, false, new uk8(this, (byte) 24), this.K0);
        this.W1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131744655, null);
    }

    @Override // ny0
    public final boolean Q(float f, float f2) {
        ag0 ag0Var = this.R1;
        if (f < ag0Var.getX() || f > ag0Var.getX() + ag0Var.getWidth() || f2 < ag0Var.getY() || f2 > ag0Var.getY() + ag0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    public final void U0() {
        boolean z = (!this.U1 || this.L || this.d) ? false : true;
        if (this.V1 != z) {
            this.V1 = z;
            ag0 ag0Var = this.R1;
            if (ag0Var != null) {
                ag0Var.setEnabled(z);
                ag0Var.setClickable(z);
                qm8.t(ag0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    @Override // ny0
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    @Override // ny0
    public final void h0() {
        this.U1 = false;
        U0();
    }

    @Override // ny0
    public final void j0() {
        this.U1 = true;
        U0();
    }
}
