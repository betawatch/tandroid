// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z64 extends LinearLayout {
    public final yw3 a;
    public final TextView b;
    public y64 c;

    public z64(Context context, ayb aybVar) {
        super(context);
        setOrientation(0);
        yw3 yw3Var = new yw3(context, aybVar);
        this.a = yw3Var;
        yw3Var.setLines(1);
        yw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new x64(this)};
        yw3Var.setInputType(TLObject.FLAG_14);
        yw3Var.setFilters(inputFilterArr);
        yw3Var.setTextSize(1, 16.0f);
        gzb.X(yw3Var, eyb.Fe, aybVar);
        gzb.G(yw3Var, eyb.Sc, aybVar);
        gzb.C(yw3Var, eyb.fg, aybVar);
        int i = eyb.Ge;
        gzb.l(yw3Var, 34, i, aybVar);
        gzb.D(yw3Var, i, aybVar);
        gzb.l(yw3Var, 30, eyb.He, aybVar);
        gzb.l(yw3Var, 36, eyb.gg, aybVar);
        yw3Var.setBackground(null);
        yw3Var.setHint(ii6.M0(2131753464, null));
        yw3Var.addTextChangedListener(new d7(this, (byte) 21));
        yw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        gzb.X(textView, eyb.d5, aybVar);
        if (!ii6.a0) {
            addView(textView, j3f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(yw3Var, j3f.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = j3f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(yw3Var, t);
            addView(textView, j3f.t(-2, -2, 16, 0, 0, 20, 0));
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
