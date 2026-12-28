// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class z31 extends j31 {
    public final cg0 a;
    public final TextView b;

    public z31(Context context, wie wieVar) {
        super(context, wieVar);
        cg0 cg0Var = new cg0(getContext());
        this.a = cg0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(cg0Var, nqh.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        cke.X(textView, aje.qj, wieVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, nqh.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // s31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
