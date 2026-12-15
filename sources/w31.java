// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class w31 extends z21 {
    public final ImageView a;
    public final id6 b;

    public w31(Context context, cyb cybVar) {
        super(context, cybVar);
        int i = gyb.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        izb.s(imageView, i, cybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, l3f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setDisablePaddingsOffsetY(true);
        id6Var.setSingleLine();
        izb.X(id6Var, i, cybVar);
        id6Var.setTypeface(Typeface.SANS_SERIF);
        id6Var.setTextSize(1, 15.0f);
        addView(id6Var, l3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
