// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y64 extends LinearLayout {
    public final xw3 a;
    public final TextView b;
    public x64 c;

    public y64(Context context, yxb yxbVar) {
        super(context);
        setOrientation(0);
        xw3 xw3Var = new xw3(context, yxbVar);
        this.a = xw3Var;
        xw3Var.setLines(1);
        xw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new w64(this)};
        xw3Var.setInputType(TLObject.FLAG_14);
        xw3Var.setFilters(inputFilterArr);
        xw3Var.setTextSize(1, 16.0f);
        ezb.X(xw3Var, cyb.Fe, yxbVar);
        ezb.G(xw3Var, cyb.Sc, yxbVar);
        ezb.C(xw3Var, cyb.fg, yxbVar);
        int i = cyb.Ge;
        ezb.l(xw3Var, 34, i, yxbVar);
        ezb.D(xw3Var, i, yxbVar);
        ezb.l(xw3Var, 30, cyb.He, yxbVar);
        ezb.l(xw3Var, 36, cyb.gg, yxbVar);
        xw3Var.setBackground(null);
        xw3Var.setHint(hi6.M0(2131753464, null));
        xw3Var.addTextChangedListener(new d7(this, (byte) 21));
        xw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        ezb.X(textView, cyb.d5, yxbVar);
        if (!hi6.a0) {
            addView(textView, h3f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(xw3Var, h3f.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = h3f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(xw3Var, t);
            addView(textView, h3f.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(x64 x64Var) {
        this.c = x64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
