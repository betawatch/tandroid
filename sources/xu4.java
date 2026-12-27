// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xu4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final /* synthetic */ yu4 e;

    public xu4(yu4 yu4Var, Context context, int i) {
        this.e = yu4Var;
        this.d = context;
        this.b = i;
        int M = an.M(18.0f);
        this.c = M;
        av4 av4Var = yu4Var.Q;
        mu4 mu4Var = av4.p;
        LinearLayout b = av4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
