// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ymd implements ju2, iy3 {
    public /* synthetic */ ymd(Context context) {
    }

    @Override // iy3
    public final le0 a(Context context, String str, hy3 hy3Var) {
        le0 le0Var = new le0();
        int a = hy3Var.a(context, str, true);
        le0Var.b = a;
        if (a != 0) {
            le0Var.c = 1;
            return le0Var;
        }
        int b = hy3Var.b(context, str);
        le0Var.a = b;
        if (b != 0) {
            le0Var.c = -1;
        }
        return le0Var;
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        return new mb4(pp2Var.e(vs7.class));
    }
}
