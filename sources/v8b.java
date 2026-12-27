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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v8b extends e11 {
    public static final /* synthetic */ int X1 = 0;
    public final ah0 R1;
    public final LinearLayout S1;
    public final LinearLayout T1;
    public boolean U1;
    public boolean V1;
    public kce W1;

    public v8b(Context context, int i, bqd bqdVar, x0 x0Var) {
        super(1, bqdVar, context, true);
        this.a = i;
        this.t1 = 0.2f;
        this.R0 = true;
        this.S0 = true;
        ah0 ah0Var = new ah0(context, i, il.b, bqdVar);
        this.R1 = ah0Var;
        ah0Var.setScaleX(0.6f);
        ah0Var.setScaleY(0.6f);
        ah0Var.setAlpha(0.0f);
        this.c.addView(ah0Var, 0, hyg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        y4h.a(ah0Var);
        ah0Var.setOnClickListener(new z00(context, bqdVar, (byte) 2));
        TLRPC.EmojiGameInfo emojiGameInfo = wp7.w1(i).u5;
        if (!(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo)) {
            return;
        }
        TLRPC.TL_emojiGameDiceInfo tL_emojiGameDiceInfo = (TLRPC.TL_emojiGameDiceInfo) emojiGameInfo;
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(4.0f));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.dice6);
        linearLayout.addView(imageView, hyg.t(80, 80, 1, 0, 0, 0, 8));
        int i2 = fqd.d5;
        TextView b = q7h.b(context, 20.0f, i2, true, null);
        b.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131744691, null));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) oo6.M0(2131744690, null));
        spannableStringBuilder.setSpan(new em6(bqdVar), length, spannableStringBuilder.length(), 33);
        b.setText(spannableStringBuilder);
        linearLayout.addView(b, hyg.k(32.0f, 0.0f, 32.0f, 8.0f, -1, -2));
        TextView b2 = q7h.b(context, 14.0f, i2, false, null);
        dd9.p(b2, 17, null, 2131744692);
        linearLayout.addView(b2, hyg.k(32.0f, 0.0f, 32.0f, 12.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView b3 = q7h.b(context, 14.0f, fqd.F6, true, null);
        b3.setText(oo6.M0(2131744694, null));
        linearLayout2.addView(b3, hyg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        nld nldVar = new nld(context, bqdVar);
        linearLayout2.addView(nldVar, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        TableRow tableRow = new TableRow(context);
        nldVar.addView(tableRow);
        TableRow tableRow2 = new TableRow(context);
        nldVar.addView(tableRow2);
        mv mvVar = new mv((Object) context, (Object) new int[]{R.drawable.dice1, R.drawable.dice2, R.drawable.dice3, R.drawable.dice4, R.drawable.dice5, R.drawable.dice6, R.drawable.dice6}, (Object) bqdVar, (Object) nldVar, (byte) 23);
        if (tL_emojiGameDiceInfo.params.size() == 7) {
            tableRow.addView((View) mvVar.h(1, Float.valueOf(tL_emojiGameDiceInfo.params.get(0).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) mvVar.h(2, Float.valueOf(tL_emojiGameDiceInfo.params.get(1).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) mvVar.h(3, Float.valueOf(tL_emojiGameDiceInfo.params.get(2).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow.addView((View) mvVar.h(4, Float.valueOf(tL_emojiGameDiceInfo.params.get(3).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) mvVar.h(5, Float.valueOf(tL_emojiGameDiceInfo.params.get(4).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) mvVar.h(6, Float.valueOf(tL_emojiGameDiceInfo.params.get(5).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 1.0f));
            tableRow2.addView((View) mvVar.h(7, Float.valueOf(tL_emojiGameDiceInfo.params.get(6).intValue() / 1000.0f)), new TableRow.LayoutParams(0, -1, 2.0f));
        }
        TextView b4 = q7h.b(context, 14.0f, fqd.s6, false, null);
        b4.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("🎲");
        gr2 gr2Var = new gr2(R.drawable.dice6, 0);
        gr2Var.d = false;
        gr2Var.L = 0.8f;
        gr2Var.M = 0.8f;
        spannableStringBuilder2.setSpan(gr2Var, 0, spannableStringBuilder2.length(), 33);
        b4.setText(an.N2(oo6.M0(2131744693, null), spannableStringBuilder2, "🎲"));
        linearLayout2.addView(b4, hyg.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.addView(linearLayout2, hyg.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.T1 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(an.M(42.0f), an.M(0.0f), an.M(42.0f), an.M(7.0f));
        linearLayout3.setClipToPadding(false);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        y98 y98Var = new y98(context, bqdVar);
        y98Var.setForceForceUseCenter(true);
        y98Var.setText(oo6.M0(2131744695, null));
        y98Var.setLeftPadding(an.M(36.0f));
        hrd.X(editTextBoldCursor, fqd.A6, bqdVar);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = an.M(16.0f);
        editTextBoldCursor.setPadding(an.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        hrd.C(editTextBoldCursor, fqd.fg, bqdVar);
        hrd.l(editTextBoldCursor, 36, fqd.gg, bqdVar);
        editTextBoldCursor.setGravity(oo6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iw0(y98Var, editTextBoldCursor, (byte) 1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(0);
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView2.setImageResource(R.drawable.diamond);
        linearLayout4.addView(imageView2, hyg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout4.addView(editTextBoldCursor, hyg.p(-1, -2, 1.0f, q28.D1));
        y98Var.e(editTextBoldCursor);
        y98Var.addView(linearLayout4, hyg.e(-1, -2, 48));
        linearLayout3.addView(y98Var, hyg.o(-1, -2));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        hrd.X(textView, fqd.u6, null);
        y98Var.addView(textView, hyg.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        long j = tL_emojiGameDiceInfo.prev_stake;
        j = j <= 0 ? 1000000000L : j;
        editTextBoldCursor.setText(xhb.S0(j));
        float f = 1.0f;
        textView.setAlpha(1.0f);
        StringBuilder sb = new StringBuilder("≈");
        vk0.h();
        sb.append(vk0.f("USD", 2, (long) ((j / 1.0E9d) * wp7.w1(i).r4.k.i * 100.0d), false));
        textView.setText(sb.toString());
        int[] iArr = {2};
        y98Var.c(false, !TextUtils.isEmpty(editTextBoldCursor.getText()));
        editTextBoldCursor.addTextChangedListener(new u8b(i, editTextBoldCursor, y98Var, iArr, textView));
        q qVar = new q(context, bqdVar, editTextBoldCursor);
        long[] jArr = wp7.w1(i).a4;
        int i3 = 0;
        while (true) {
            int length2 = jArr.length;
            Pattern pattern = Utilities.a;
            int i4 = 3;
            if (i3 >= (length2 + 2) / 3) {
                y71 y71Var = new y71(bqdVar, context, true);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("🎲");
                gr2 gr2Var2 = new gr2(R.drawable.mini_roll, 0);
                gr2Var2.s = an.M(f);
                spannableStringBuilder3.setSpan(gr2Var2, 0, spannableStringBuilder3.length(), 33);
                spannableStringBuilder3.append((CharSequence) "  ").append((CharSequence) oo6.M0(2131744696, null));
                y71Var.i(spannableStringBuilder3, false, true);
                y71Var.setOnClickListener(new rz4(this, editTextBoldCursor, i, y98Var, iArr, context, bqdVar, x0Var));
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(y71Var, hyg.t(-1, 48, 87, 16, 0, 16, 10));
                ViewGroup viewGroup = this.b;
                int i5 = this.v0;
                viewGroup.addView(frameLayout, hyg.f(-2.0f, -1, 87, i5, 0, i5, 0));
                pn9 pn9Var = this.m1;
                int i6 = this.v0;
                pn9Var.setPadding(i6, 0, i6, an.M(68.0f));
                this.W1.O(false);
                return;
            }
            LinearLayout j2 = dd9.j(context, 0);
            int i7 = 0;
            float f2 = f;
            while (true) {
                int i8 = i3 * 3;
                if (i7 < Math.min(i4, jArr.length - i8)) {
                    j2.addView((View) qVar.a(Long.valueOf(jArr[i8 + i7])), hyg.q(0, 26, 1.0f, q28.w1, 0, 0, i7 == 2 ? 0 : 6, 0));
                    i7++;
                    i4 = 3;
                }
            }
            this.T1.addView(j2, hyg.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
            i3++;
            f = f2;
        }
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new hy8(this, (byte) 24), this.K0);
        this.W1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131744691, null);
    }

    @Override // d01
    public final boolean Q(float f, float f2) {
        ah0 ah0Var = this.R1;
        if (f < ah0Var.getX() || f > ah0Var.getX() + ah0Var.getWidth() || f2 < ah0Var.getY() || f2 > ah0Var.getY() + ah0Var.getHeight()) {
            return super.Q(f, f2);
        }
        return false;
    }

    public final void U0() {
        boolean z = (!this.U1 || this.L || this.d) ? false : true;
        if (this.V1 != z) {
            this.V1 = z;
            ah0 ah0Var = this.R1;
            if (ah0Var != null) {
                ah0Var.setEnabled(z);
                ah0Var.setClickable(z);
                g09.t(ah0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    @Override // d01
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    @Override // d01
    public final void h0() {
        this.U1 = false;
        U0();
    }

    @Override // d01
    public final void j0() {
        this.U1 = true;
        U0();
    }
}
