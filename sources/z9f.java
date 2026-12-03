// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class z9f {
    public static final bea a(bea beaVar, jqf jqfVar) {
        beaVar.getClass();
        jqfVar.getClass();
        if (!qv5.a(beaVar.e(), dea.b)) {
            return beaVar.isInline() ? a(beaVar.i(0), jqfVar) : beaVar;
        }
        yae.a(beaVar);
        return beaVar;
    }

    public static final cad b(n06 n06Var, bea beaVar) {
        beaVar.getClass();
        h5f e = beaVar.e();
        if (e instanceof co8) {
            return cad.f;
        }
        if (qv5.a(e, qjb.c)) {
            return cad.d;
        }
        if (!qv5.a(e, qjb.d)) {
            return cad.c;
        }
        bea a = a(beaVar.i(0), n06Var.b);
        h5f e2 = a.e();
        if ((e2 instanceof ur8) || qv5.a(e2, dea.c)) {
            return cad.e;
        }
        throw new t06("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
