// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class vy8 extends FrameLayout {
    public final bo a;
    public final TextView b;
    public final fl2 c;
    public final /* synthetic */ xy8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy8(xy8 xy8Var, Context context) {
        super(context);
        this.d = xy8Var;
        f8c.h(d7c.c5, null, this);
        bo boVar = new bo(getContext());
        this.a = boVar;
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        int i = d7c.Z6;
        f8c.X(boVar, i, null);
        boVar.setSingleLine(true);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        boVar.setGravity((uo6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, i, null);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        fl2 fl2Var = new fl2(this, getContext(), r7);
        this.c = fl2Var;
        fl2Var.setTextSize(cn.M(14.0f));
        f8c.U(fl2Var, i, null);
        fl2Var.setGravity(uo6.a0 ? 3 : 5);
        fl2Var.setOnClickListener(new uy8(this, (byte) 0));
        boolean z = uo6.a0;
        addView(boVar, eff.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, eff.d(-2, -1.0f, (uo6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(fl2Var, eff.d(-2, -1.0f, (uo6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        bo boVar = this.a;
        if (arrayList != null) {
            v28.i(boVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            i57.i(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = s24.m(spannableStringBuilder, boVar.getPaint().getFontMetricsInt(), false, null, 0);
            qh7.O5(m, arrayList, boVar.getPaint().getFontMetricsInt(), false);
            boVar.setText(m);
        } else {
            boVar.setText(s24.m(str, boVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = uo6.a0 ? new SpannableStringBuilder(bs1.o(i, "% – ")) : new SpannableStringBuilder(pl4.p(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new vrc(cn.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        fl2 fl2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                fl2Var.c(uo6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                fl2Var.c(uo6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            fl2Var.c(uo6.M0(2131746735, null), z, true);
        } else {
            fl2Var.c(uo6.M0(2131746739, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = uo6.a0;
        TextView textView = this.b;
        bo boVar = this.a;
        if (z2) {
            int left = boVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = boVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        fl2 fl2Var = this.c;
        measureChildWithMargins(fl2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, cn.M(32.0f) + fl2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(32.0f));
    }
}
