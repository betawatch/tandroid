// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zef implements gef {
    public final k56 a;
    public final qdf b;

    public zef(Context context, qdf qdfVar) {
        this.b = qdfVar;
        c61 c61Var = c61.e;
        nac.b(context);
        lac c = nac.a().c(c61Var);
        if (c61.d.contains(new v44("json"))) {
            new k56(new s8f(c, (byte) 4));
        }
        this.a = new k56(new s8f(c, (byte) 5));
    }

    @Override // gef
    public final void a(px pxVar) {
        this.b.getClass();
        ((mac) this.a.get()).a(pxVar.b ? z90.a(pxVar.k()) : new z90(null, pxVar.k(), hr8.b, null), new rmb((byte) 21));
    }
}
