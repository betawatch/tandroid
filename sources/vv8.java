// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vv8 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new vv8());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        x76 x76Var = (x76) view;
        x76Var.setGravity(zefVar.A);
        Object obj = zefVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = zefVar.H;
            fwe.X(x76Var, intValue, obj2 instanceof ave ? (ave) obj2 : null);
        } else {
            ewe eweVar = fwe.a;
            x76Var.setTag(R.id.theme_bind, null);
            x76Var.setTextColor((int) zefVar.C);
        }
        x76Var.setTextSize(1, zefVar.B);
        x76Var.setTypeface(zefVar.r ? pm.o() : null);
        int i = zefVar.i;
        x76Var.setPadding(i, 0, i, zefVar.k);
        x76Var.setText(zefVar.m);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new kk(context, null, (byte) 9);
    }
}
