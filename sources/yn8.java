// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yn8 extends FrameLayout {
    public final on a;
    public final TextView b;
    public final zg2 c;
    public final /* synthetic */ do8 d;
    public final /* synthetic */ zn8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn8(zn8 zn8Var, Context context) {
        super(context);
        this.e = zn8Var;
        this.d = zn8Var.s;
        bwe.h(ave.c5, null, this);
        on onVar = new on(getContext());
        this.a = onVar;
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        int i = ave.Z6;
        bwe.X(onVar, i, null);
        onVar.setSingleLine(true);
        onVar.setEllipsize(TextUtils.TruncateAt.END);
        onVar.setGravity((rf6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, i, null);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        zg2 zg2Var = new zg2(this, getContext(), r7);
        this.c = zg2Var;
        zg2Var.setTextSize(pm.M(14.0f));
        bwe.U(zg2Var, i, null);
        zg2Var.setGravity(rf6.a0 ? 3 : 5);
        zg2Var.setOnClickListener(new bo8(this, (byte) 0));
        boolean z = rf6.a0;
        addView(onVar, g2i.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, g2i.d(-2, -1.0f, (rf6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(zg2Var, g2i.d(-2, -1.0f, (rf6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        on onVar = this.a;
        if (arrayList != null) {
            ws7.i(onVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            cw6.j(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = wx3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0);
            z77.Q5(m, arrayList, onVar.getPaint().getFontMetricsInt(), false);
            onVar.setText(m);
        } else {
            onVar.setText(wx3.m(str, onVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = rf6.a0 ? new SpannableStringBuilder(vp1.o(i, "% – ")) : new SpannableStringBuilder(of4.q(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new xef(pm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        zg2 zg2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                zg2Var.c(rf6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                zg2Var.c(rf6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            zg2Var.c(rf6.M0(2131746702, null), z, true);
        } else {
            zg2Var.c(rf6.M0(2131746706, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = rf6.a0;
        TextView textView = this.b;
        on onVar = this.a;
        if (z2) {
            int left = onVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = onVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        zg2 zg2Var = this.c;
        measureChildWithMargins(zg2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, pm.M(32.0f) + zg2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(32.0f));
    }
}
