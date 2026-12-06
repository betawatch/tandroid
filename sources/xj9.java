// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xj9 extends LinearLayout {
    public final TextView a;

    public xj9(Context context, nvb nvbVar) {
        super(context);
        setOrientation(1);
        gf0 gf0Var = new gf0(context);
        gf0Var.setImageDrawable(new d99(R.raw.utyan_empty, ul.M(130.0f), ul.M(130.0f)));
        addView(gf0Var, n0f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        qwb.X(textView, svb.A6, nvbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, n0f.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ul.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
