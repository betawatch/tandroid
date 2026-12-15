// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class w31 extends z21 {
    public final ImageView a;
    public final gd6 b;

    public w31(Context context, ayb aybVar) {
        super(context, aybVar);
        int i = eyb.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        gzb.s(imageView, i, aybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j3f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        gd6 gd6Var = new gd6(context, null);
        this.b = gd6Var;
        gd6Var.setDisablePaddingsOffsetY(true);
        gd6Var.setSingleLine();
        gzb.X(gd6Var, i, aybVar);
        gd6Var.setTypeface(Typeface.SANS_SERIF);
        gd6Var.setTextSize(1, 15.0f);
        addView(gd6Var, j3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
