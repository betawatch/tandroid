// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zs9 extends LinearLayout {
    public final TextView a;

    public zs9(Context context, bqd bqdVar) {
        super(context);
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(130.0f), an.M(130.0f)));
        addView(vg0Var, hyg.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        hrd.X(textView, fqd.u6, bqdVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, hyg.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = an.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
