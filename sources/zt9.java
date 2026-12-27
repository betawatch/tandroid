// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zt9 extends TextView {
    public final hr2 a;

    public zt9(Context context, krd krdVar) {
        super(context);
        int i = ord.s8;
        int u0 = ord.u0(i, krdVar);
        qsd.X(this, i, krdVar);
        e4a X = ord.X(ord.q1(0.08f, u0), ord.q1(0.15f, u0), an.M(13.0f), an.M(13.0f));
        msd K = qsd.K(0.08f, i);
        msd K2 = qsd.K(0.15f, i);
        setBackground(X);
        qsd.j(this, X, K, K2, krdVar);
        setPadding(an.M(11.0f), 0, an.M(11.0f), 0);
        setGravity(17);
        setTypeface(an.o());
        m6h.a(this);
        hr2 hr2Var = new hr2(R.drawable.arrows_select, 0);
        this.a = hr2Var;
        hr2Var.K = 0.8f;
        float M = an.M(1.0f);
        hr2Var.r = 0.0f;
        hr2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(26.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(iu9 iu9Var) {
        hr2 hr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        hr2 hr2Var2 = null;
        if (iu9Var != iu9.d) {
            if (iu9Var == iu9.b || iu9Var == iu9.c) {
                hr2 hr2Var3 = new hr2(R.drawable.mini_gift_sorting_price, 0);
                spannableStringBuilder.setSpan(hr2Var3, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) qo6.M0(iu9Var.a, null));
                hr2Var2 = hr2Var3;
            } else if (iu9Var == iu9.e) {
                hr2Var = new hr2(R.drawable.mini_gift_sorting_num, 0);
                spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) qo6.M0(2131745701, null));
            }
            if (hr2Var2 != null) {
                float M = an.M(1.0f);
                hr2Var2.r = 0.0f;
                hr2Var2.s = M;
            }
            setText(spannableStringBuilder);
        }
        hr2Var = new hr2(R.drawable.mini_gift_sorting_date, 0);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131745703, null));
        hr2Var2 = hr2Var;
        if (hr2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
