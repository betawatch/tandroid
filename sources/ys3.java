// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ys3 implements h46 {
    public static final ys3 a = new ys3();
    public static final ex8 b = new ex8("kotlin.Double", dx8.c);

    @Override // h46
    public final void b(k40 k40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        fl1 fl1Var = (fl1) ((t41) k40Var.b).c;
        if (k40Var.a) {
            k40Var.k(String.valueOf(doubleValue));
        } else {
            fl1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new w36("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) c5f.b(-1, fl1Var.toString())));
        }
    }

    @Override // h46
    public final Object c(kzf kzfVar) {
        bs6 bs6Var = (bs6) kzfVar.d;
        String k = bs6Var.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            bs6.m(bs6Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            bs6.m(bs6Var, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // h46
    public final nja d() {
        return b;
    }
}
