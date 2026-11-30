// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class y2f {
    public static s76 a(Context context, float f, int i, boolean z, kqb kqbVar) {
        int i2 = pqb.Xc;
        s76 s76Var = new s76(context, null);
        s76Var.setTextSize(1, f);
        nrb.X(s76Var, i, kqbVar);
        nrb.G(s76Var, i2, kqbVar);
        if (z) {
            s76Var.setTypeface(gl.o());
        }
        return s76Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, kqb kqbVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        nrb.X(textView, i, kqbVar);
        if (z) {
            textView.setTypeface(gl.o());
        }
        return textView;
    }
}
