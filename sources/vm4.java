// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vm4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final /* synthetic */ wm4 e;

    public vm4(wm4 wm4Var, Context context, int i) {
        this.e = wm4Var;
        this.d = context;
        this.b = i;
        int M = pm.M(18.0f);
        this.c = M;
        ym4 ym4Var = wm4Var.Q;
        km4 km4Var = ym4.p;
        LinearLayout b = ym4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
