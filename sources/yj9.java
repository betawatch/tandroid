// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yj9 extends TextView {
    public final ro2 a;
    public final int b;
    public final boolean c;

    public yj9(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            qwb.X(this, svb.G6, nvbVar);
            setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = ul.M(40.0f);
        } else {
            int i = svb.y8;
            int w0 = svb.w0(i, nvbVar);
            qwb.X(this, i, nvbVar);
            kg0 Z = svb.Z(svb.r1(0.08f, w0), svb.r1(0.15f, w0), ul.M(13.0f), ul.M(13.0f));
            mwb K = qwb.K(0.08f, i);
            mwb K2 = qwb.K(0.15f, i);
            setBackground(Z);
            qwb.j(this, Z, K, K2, nvbVar);
            setPadding(ul.M(11.0f), 0, ul.M(11.0f), 0);
            this.b = ul.M(26.0f);
        }
        setGravity(17);
        setTypeface(ul.o());
        if (!z) {
            b7f.a(this);
        }
        ro2 ro2Var = new ro2(R.drawable.arrows_select, 0);
        this.a = ro2Var;
        ro2Var.H = 0.8f;
        float M = ul.M(1.0f);
        ro2Var.r = 0.0f;
        ro2Var.s = M;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b, TLObject.FLAG_30));
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.c && super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSorting(fk9 fk9Var) {
        ro2 ro2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v ");
        ro2 ro2Var2 = null;
        if (fk9Var == fk9.b) {
            ro2Var = new ro2(R.drawable.mini_gift_sorting_date, 0);
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131745814, null));
        } else {
            if (fk9Var != fk9.a) {
                if (fk9Var == fk9.c) {
                    ro2Var = new ro2(R.drawable.mini_gift_sorting_num, 0);
                    spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131745812, null));
                }
                if (ro2Var2 != null) {
                    float M = ul.M(1.0f);
                    ro2Var2.r = 0.0f;
                    ro2Var2.s = M;
                }
                setText(spannableStringBuilder);
            }
            ro2Var = new ro2(R.drawable.mini_gift_sorting_price, 0);
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131745810, null));
        }
        ro2Var2 = ro2Var;
        if (ro2Var2 != null) {
        }
        setText(spannableStringBuilder);
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        append.setSpan(this.a, append.length() - 1, append.length(), 33);
        setText(append);
    }
}
