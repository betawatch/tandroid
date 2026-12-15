// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z64 extends LinearLayout {
    public final yw3 a;
    public final TextView b;
    public y64 c;

    public z64(Context context, cyb cybVar) {
        super(context);
        setOrientation(0);
        yw3 yw3Var = new yw3(context, cybVar);
        this.a = yw3Var;
        yw3Var.setLines(1);
        yw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new x64(this)};
        yw3Var.setInputType(TLObject.FLAG_14);
        yw3Var.setFilters(inputFilterArr);
        yw3Var.setTextSize(1, 16.0f);
        izb.X(yw3Var, gyb.Fe, cybVar);
        izb.G(yw3Var, gyb.Sc, cybVar);
        izb.C(yw3Var, gyb.fg, cybVar);
        int i = gyb.Ge;
        izb.l(yw3Var, 34, i, cybVar);
        izb.D(yw3Var, i, cybVar);
        izb.l(yw3Var, 30, gyb.He, cybVar);
        izb.l(yw3Var, 36, gyb.gg, cybVar);
        yw3Var.setBackground(null);
        yw3Var.setHint(ki6.M0(2131753464, null));
        yw3Var.addTextChangedListener(new d7(this, (byte) 21));
        yw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        izb.X(textView, gyb.d5, cybVar);
        if (!ki6.a0) {
            addView(textView, l3f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(yw3Var, l3f.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = l3f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(yw3Var, t);
            addView(textView, l3f.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(y64 y64Var) {
        this.c = y64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
