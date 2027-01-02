// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wdi {
    public static x76 a(Context context, float f, int i, boolean z, ave aveVar) {
        int i2 = eve.Rc;
        x76 x76Var = new x76(context, null);
        x76Var.setTextSize(1, f);
        fwe.X(x76Var, i, aveVar);
        fwe.G(x76Var, i2, aveVar);
        if (z) {
            x76Var.setTypeface(pm.o());
        }
        return x76Var;
    }

    public static TextView b(Context context, float f, int i, boolean z, ave aveVar) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, f);
        fwe.X(textView, i, aveVar);
        if (z) {
            textView.setTypeface(pm.o());
        }
        return textView;
    }
}
