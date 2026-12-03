// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class zn8 extends FrameLayout {
    public final nm a;
    public final TextView b;
    public final gi2 c;
    public final /* synthetic */ bo8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn8(bo8 bo8Var, Context context) {
        super(context);
        this.d = bo8Var;
        vub.h(xtb.i5, null, this);
        nm nmVar = new nm(getContext());
        this.a = nmVar;
        nmVar.setTextSize(1, 14.0f);
        nmVar.setTypeface(ol.o());
        int i = xtb.f7;
        vub.X(nmVar, i, null);
        nmVar.setSingleLine(true);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        nmVar.setGravity((pf6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        vub.X(textView, i, null);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        gi2 gi2Var = new gi2(this, getContext(), r7);
        this.c = gi2Var;
        gi2Var.setTextSize(ol.M(14.0f));
        vub.U(gi2Var, i, null);
        gi2Var.setGravity(pf6.a0 ? 3 : 5);
        gi2Var.setOnClickListener(new ov7(this, (byte) 23));
        boolean z = pf6.a0;
        addView(nmVar, tye.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, tye.d(-2, -1.0f, (pf6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(gi2Var, tye.d(-2, -1.0f, (pf6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        nm nmVar = this.a;
        if (arrayList != null) {
            es7.i(nmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            hw6.h(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = sx3.m(spannableStringBuilder, nmVar.getPaint().getFontMetricsInt(), false, null, 0);
            t87.B5(m, arrayList, nmVar.getPaint().getFontMetricsInt(), false);
            nmVar.setText(m);
        } else {
            nmVar.setText(sx3.m(str, nmVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = pf6.a0 ? new SpannableStringBuilder(cq1.n(i, "% – ")) : new SpannableStringBuilder(jg4.n(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new zdc(ol.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        gi2 gi2Var = this.c;
        if (i3 == 0) {
            if (this.d.o1.quiz) {
                gi2Var.c(pf6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                gi2Var.c(pf6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            gi2Var.c(pf6.M0(2131746885, null), z, true);
        } else {
            gi2Var.c(pf6.M0(2131746889, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = pf6.a0;
        TextView textView = this.b;
        nm nmVar = this.a;
        if (z2) {
            int left = nmVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = nmVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        gi2 gi2Var = this.c;
        measureChildWithMargins(gi2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, ol.M(32.0f) + gi2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(32.0f));
    }
}
