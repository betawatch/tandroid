// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class yhf {
    public static final nja a(nja njaVar, eyf eyfVar) {
        njaVar.getClass();
        eyfVar.getClass();
        if (!ry5.a(njaVar.e(), pja.b)) {
            return njaVar.isInline() ? a(njaVar.i(0), eyfVar) : njaVar;
        }
        nde.a(njaVar);
        return njaVar;
    }

    public static final yhd b(q36 q36Var, nja njaVar) {
        njaVar.getClass();
        gdf e = njaVar.e();
        if (e instanceof jt8) {
            return yhd.f;
        }
        if (ry5.a(e, zpb.c)) {
            return yhd.d;
        }
        if (!ry5.a(e, zpb.d)) {
            return yhd.c;
        }
        nja a = a(njaVar.i(0), q36Var.b);
        gdf e2 = a.e();
        if ((e2 instanceof dx8) || ry5.a(e2, pja.c)) {
            return yhd.e;
        }
        throw new w36("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
