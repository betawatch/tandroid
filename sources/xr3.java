// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xr3 implements e16 {
    public static final xr3 a = new xr3();
    public static final vr8 b = new vr8("kotlin.Double", ur8.c);

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        yk1 yk1Var = (yk1) ((m41) a40Var.b).c;
        if (a40Var.a) {
            a40Var.k(String.valueOf(doubleValue));
        } else {
            yk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new t06("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) hxe.b(-1, yk1Var.toString())));
        }
    }

    @Override // e16
    public final Object c(prf prfVar) {
        b8c b8cVar = (b8c) prfVar.d;
        String k = b8cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            b8c.m(b8cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            b8c.m(b8cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // e16
    public final bea d() {
        return b;
    }
}
