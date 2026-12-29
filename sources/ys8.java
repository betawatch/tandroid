// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ys8 extends FrameLayout {
    public final mn a;
    public final TextView b;
    public final mi2 c;
    public final /* synthetic */ at8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys8(at8 at8Var, Context context) {
        super(context);
        this.d = at8Var;
        ane.h(yle.c5, null, this);
        mn mnVar = new mn(getContext());
        this.a = mnVar;
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        int i = yle.Z6;
        ane.X(mnVar, i, null);
        mnVar.setSingleLine(true);
        mnVar.setEllipsize(TextUtils.TruncateAt.END);
        mnVar.setGravity((fj6.a0 ? 5 : 3) | 16);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, i, null);
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        mi2 mi2Var = new mi2(this, getContext(), r7);
        this.c = mi2Var;
        mi2Var.setTextSize(nm.M(14.0f));
        ane.U(mi2Var, i, null);
        mi2Var.setGravity(fj6.a0 ? 3 : 5);
        mi2Var.setOnClickListener(new xs8(this, (byte) 0));
        boolean z = fj6.a0;
        addView(mnVar, euh.d(-2, -1.0f, (z ? 5 : 3) | 48, z ? 0 : 16, 0.0f, z ? 16 : 0, 0.0f));
        addView(textView, euh.d(-2, -1.0f, (fj6.a0 ? 5 : 3) | 48, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(mi2Var, euh.d(-2, -1.0f, (fj6.a0 ? (byte) 3 : (byte) 5) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    public final void a(String str, ArrayList arrayList, int i, int i2, int i3, boolean z) {
        mn mnVar = this.a;
        if (arrayList != null) {
            ex7.i(mnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            zz6.j(arrayList, str, spannableStringBuilder, -1);
            CharSequence m = oz3.m(spannableStringBuilder, mnVar.getPaint().getFontMetricsInt(), false, null, 0);
            dc7.Q5(m, arrayList, mnVar.getPaint().getFontMetricsInt(), false);
            mnVar.setText(m);
        } else {
            mnVar.setText(oz3.m(str, mnVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        String format = String.format("%d", Integer.valueOf(i));
        SpannableStringBuilder spannableStringBuilder2 = fj6.a0 ? new SpannableStringBuilder(oq1.o(i, "% – ")) : new SpannableStringBuilder(sh4.p(i, " – ", "%"));
        spannableStringBuilder2.setSpan(new s6f(nm.o()), 3, format.length() + 3, 33);
        this.b.setText(spannableStringBuilder2);
        mi2 mi2Var = this.c;
        if (i3 == 0) {
            if (this.d.r1.quiz) {
                mi2Var.c(fj6.G(i2, "Answer", new Object[0]), z, true);
                return;
            } else {
                mi2Var.c(fj6.G(i2, "Vote", new Object[0]), z, true);
                return;
            }
        }
        if (i3 == 1) {
            mi2Var.c(fj6.M0(2131746702, null), z, true);
        } else {
            mi2Var.c(fj6.M0(2131746706, null), z, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fj6.a0;
        TextView textView = this.b;
        mn mnVar = this.a;
        if (z2) {
            int left = mnVar.getLeft() - textView.getMeasuredWidth();
            textView.layout(left, textView.getTop(), textView.getMeasuredWidth() + left, textView.getBottom());
        } else {
            int right = mnVar.getRight();
            textView.layout(right, textView.getTop(), textView.getMeasuredWidth() + right, textView.getBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30);
        TextView textView = this.b;
        measureChildWithMargins(textView, i, 0, makeMeasureSpec, 0);
        mi2 mi2Var = this.c;
        measureChildWithMargins(mi2Var, i, 0, makeMeasureSpec, 0);
        measureChildWithMargins(this.a, i, nm.M(32.0f) + mi2Var.getMeasuredWidth() + textView.getMeasuredWidth(), makeMeasureSpec, 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(32.0f));
    }
}
