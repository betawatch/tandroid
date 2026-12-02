// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class z21 extends c21 {
    public final ImageView a;
    public final t96 b;

    public z21(Context context, atb atbVar) {
        super(context, atbVar);
        int i = etb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        cub.s(imageView, i, atbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, vxe.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setDisablePaddingsOffsetY(true);
        t96Var.setSingleLine();
        cub.X(t96Var, i, atbVar);
        t96Var.setTypeface(Typeface.SANS_SERIF);
        t96Var.setTextSize(1, 15.0f);
        addView(t96Var, vxe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // l21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
