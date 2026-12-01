// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class z8f {
    public static final lda a(lda ldaVar, jpf jpfVar) {
        ldaVar.getClass();
        jpfVar.getClass();
        if (!vu5.a(ldaVar.e(), nda.b)) {
            return ldaVar.isInline() ? a(ldaVar.i(0), jpfVar) : ldaVar;
        }
        z9e.a(ldaVar);
        return ldaVar;
    }

    public static final d9d b(sz5 sz5Var, lda ldaVar) {
        ldaVar.getClass();
        j4f e = ldaVar.e();
        if (e instanceof mn8) {
            return d9d.f;
        }
        if (vu5.a(e, wib.c)) {
            return d9d.d;
        }
        if (!vu5.a(e, wib.d)) {
            return d9d.c;
        }
        lda a = a(ldaVar.i(0), sz5Var.b);
        j4f e2 = a.e();
        if ((e2 instanceof er8) || vu5.a(e2, nda.c)) {
            return d9d.e;
        }
        throw new yz5("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
