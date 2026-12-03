// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class z9f {
    public static final aea a(aea aeaVar, jqf jqfVar) {
        aeaVar.getClass();
        jqfVar.getClass();
        if (!ov5.a(aeaVar.e(), cea.b)) {
            return aeaVar.isInline() ? a(aeaVar.i(0), jqfVar) : aeaVar;
        }
        yae.a(aeaVar);
        return aeaVar;
    }

    public static final cad b(l06 l06Var, aea aeaVar) {
        aeaVar.getClass();
        h5f e = aeaVar.e();
        if (e instanceof bo8) {
            return cad.f;
        }
        if (ov5.a(e, pjb.c)) {
            return cad.d;
        }
        if (!ov5.a(e, pjb.d)) {
            return cad.c;
        }
        aea a = a(aeaVar.i(0), l06Var.b);
        h5f e2 = a.e();
        if ((e2 instanceof tr8) || ov5.a(e2, cea.c)) {
            return cad.e;
        }
        throw new r06("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
