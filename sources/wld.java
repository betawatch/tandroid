// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wld implements os2, cv3 {
    @Override // cv3
    public final ud0 a(Context context, String str, bv3 bv3Var) {
        ud0 ud0Var = new ud0();
        int a = bv3Var.a(context, str, true);
        ud0Var.b = a;
        if (a != 0) {
            ud0Var.c = 1;
            return ud0Var;
        }
        int b = bv3Var.b(context, str);
        ud0Var.a = b;
        if (b != 0) {
            ud0Var.c = -1;
        }
        return ud0Var;
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        return new v74(vn2Var.e(il7.class));
    }
}
