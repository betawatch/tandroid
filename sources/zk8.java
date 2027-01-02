// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zk8 extends FrameLayout {
    public final on a;
    public final TextView b;
    public final eg2 c;
    public final /* synthetic */ el8 d;
    public final /* synthetic */ al8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk8(al8 al8Var, Context context) {
        super(context);
        this.e = al8Var;
        this.d = (el8) al8Var.w;
        fwe.h(eve.c5, null, this);
        on onVar = new on(getContext());
        this.a = onVar;
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        int i = eve.Z6;
        fwe.X(onVar, i, null);
        onVar.setSingleLine(true);
        onVar.setEllipsize(TextUtils.TruncateAt.END);
        onVar.setGravity((md6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, i, null);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        eg2 eg2Var = new eg2(this, getContext(), r7);
        this.c = eg2Var;
        eg2Var.setTextSize(pm.M(14.0f));
        fwe.U(eg2Var, i, null);
        eg2Var.setGravity(md6.a0 ? 3 : 5);
        eg2Var.setOnClickListener(new cl8(this, (byte) 0));
        boolean z = md6.a0;
        addView(onVar, f2i.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, f2i.d(-2, -1.0f, (md6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(eg2Var, f2i.d(-2, -1.0f, (md6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        on onVar = this.a;
        if (arrayList != null) {
            jq7.i(onVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            ut6.j(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = lw3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0);
            n57.Q5(m, arrayList, onVar.getPaint().getFontMetricsInt(), false);
            onVar.setText(m);
        } else {
            onVar.setText(lw3.m(str, onVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = md6.a0 ? new SpannableStringBuilder(op1.o(i, "% – ")) : new SpannableStringBuilder(vd4.q(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new wef(pm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        eg2 eg2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                eg2Var.c(md6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                eg2Var.c(md6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            eg2Var.c(md6.M0(2131746702, null), z, true);
        } else {
            eg2Var.c(md6.M0(2131746706, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = md6.a0;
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
        eg2 eg2Var = this.c;
        measureChildWithMargins(eg2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, pm.M(32.0f) + eg2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(32.0f));
    }
}
