// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wrd implements ct2, wv3 {
    @Override // ct2
    public final Object K(ko2 ko2Var) {
        return new m84(ko2Var.d(go7.class));
    }

    @Override // wv3
    public final ae0 a(Context context, String str, vv3 vv3Var) {
        ae0 ae0Var = new ae0();
        int a = vv3Var.a(context, str, true);
        ae0Var.b = a;
        if (a != 0) {
            ae0Var.c = 1;
            return ae0Var;
        }
        int b = vv3Var.b(context, str);
        ae0Var.a = b;
        if (b != 0) {
            ae0Var.c = -1;
        }
        return ae0Var;
    }
}
