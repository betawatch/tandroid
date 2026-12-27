// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yu4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final /* synthetic */ zu4 e;

    public yu4(zu4 zu4Var, Context context, int i) {
        this.e = zu4Var;
        this.d = context;
        this.b = i;
        int M = an.M(18.0f);
        this.c = M;
        bv4 bv4Var = zu4Var.Q;
        nu4 nu4Var = bv4.p;
        LinearLayout b = bv4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
