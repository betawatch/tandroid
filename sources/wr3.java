// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wr3 implements d16 {
    public static final wr3 a = new wr3();
    public static final vr8 b = new vr8("kotlin.Double", ur8.c);

    @Override // d16
    public final void b(z30 z30Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        xk1 xk1Var = (xk1) ((l41) z30Var.b).c;
        if (z30Var.a) {
            z30Var.k(String.valueOf(doubleValue));
        } else {
            xk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new s06("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) ixe.b(-1, xk1Var.toString())));
        }
    }

    @Override // d16
    public final Object c(qrf qrfVar) {
        b8c b8cVar = (b8c) qrfVar.d;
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

    @Override // d16
    public final bea d() {
        return b;
    }
}
