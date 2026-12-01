// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class z21 extends c21 {
    public final ImageView a;
    public final t96 b;

    public z21(Context context, ysb ysbVar) {
        super(context, ysbVar);
        int i = ctb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        aub.s(imageView, i, ysbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, uxe.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setDisablePaddingsOffsetY(true);
        t96Var.setSingleLine();
        aub.X(t96Var, i, ysbVar);
        t96Var.setTypeface(Typeface.SANS_SERIF);
        t96Var.setTextSize(1, 15.0f);
        addView(t96Var, uxe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // l21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
