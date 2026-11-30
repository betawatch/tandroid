// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class w7f {
    public static final hca a(hca hcaVar, hof hofVar) {
        hcaVar.getClass();
        hofVar.getClass();
        if (!xt5.a(hcaVar.e(), jca.b)) {
            return hcaVar.isInline() ? a(hcaVar.i(0), hofVar) : hcaVar;
        }
        q3e.a(hcaVar);
        return hcaVar;
    }

    public static final a8d b(uy5 uy5Var, hca hcaVar) {
        hcaVar.getClass();
        g3f e = hcaVar.e();
        if (e instanceof hm8) {
            return a8d.f;
        }
        if (xt5.a(e, rhb.c)) {
            return a8d.d;
        }
        if (!xt5.a(e, rhb.d)) {
            return a8d.c;
        }
        hca a = a(hcaVar.i(0), uy5Var.b);
        g3f e2 = a.e();
        if ((e2 instanceof aq8) || xt5.a(e2, jca.c)) {
            return a8d.e;
        }
        throw new az5("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
