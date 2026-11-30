// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zhd implements dr2, it3 {
    @Override // it3
    public final rc0 a(Context context, String str, ht3 ht3Var) {
        rc0 rc0Var = new rc0();
        int a = ht3Var.a(context, str, true);
        rc0Var.b = a;
        if (a != 0) {
            rc0Var.c = 1;
            return rc0Var;
        }
        int b = ht3Var.b(context, str);
        rc0Var.a = b;
        if (b != 0) {
            rc0Var.c = -1;
        }
        return rc0Var;
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        return new b64(km2Var.d(wi7.class));
    }
}
