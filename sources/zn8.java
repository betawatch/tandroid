// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class zn8 extends FrameLayout {
    public final om a;
    public final TextView b;
    public final hi2 c;
    public final /* synthetic */ bo8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn8(bo8 bo8Var, Context context) {
        super(context);
        this.d = bo8Var;
        uub.h(wtb.i5, null, this);
        om omVar = new om(getContext());
        this.a = omVar;
        omVar.setTextSize(1, 14.0f);
        omVar.setTypeface(pl.o());
        int i = wtb.f7;
        uub.X(omVar, i, null);
        omVar.setSingleLine(true);
        omVar.setEllipsize(TextUtils.TruncateAt.END);
        omVar.setGravity((qf6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i, null);
        textView.setGravity((qf6.a0 ? 5 : 3) | 16);
        hi2 hi2Var = new hi2(this, getContext(), r7);
        this.c = hi2Var;
        hi2Var.setTextSize(pl.M(14.0f));
        uub.U(hi2Var, i, null);
        hi2Var.setGravity(qf6.a0 ? 3 : 5);
        hi2Var.setOnClickListener(new ov7(this, (byte) 23));
        boolean z = qf6.a0;
        addView(omVar, sye.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, sye.d(-2, -1.0f, (qf6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(hi2Var, sye.d(-2, -1.0f, (qf6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        om omVar = this.a;
        if (arrayList != null) {
            es7.i(omVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            iw6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = tx3.m(spannableStringBuilder, omVar.getPaint().getFontMetricsInt(), false, null, 0);
            u87.C5(m, arrayList, omVar.getPaint().getFontMetricsInt(), false);
            omVar.setText(m);
        } else {
            omVar.setText(tx3.m(str, omVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = qf6.a0 ? new SpannableStringBuilder(dq1.o(i, "% – ")) : new SpannableStringBuilder(en4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new zdc(pl.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        hi2 hi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                hi2Var.c(qf6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                hi2Var.c(qf6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            hi2Var.c(qf6.M0(2131746885, null), z, true);
        } else {
            hi2Var.c(qf6.M0(2131746889, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = qf6.a0;
        TextView textView = this.b;
        om omVar = this.a;
        if (z2) {
            int left = omVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = omVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        hi2 hi2Var = this.c;
        measureChildWithMargins(hi2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, pl.M(32.0f) + hi2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(32.0f));
    }
}
