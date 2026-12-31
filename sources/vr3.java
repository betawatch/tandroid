// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vr3 implements t06 {
    public static final vr3 a = new vr3();
    public static final wr8 b = new wr8("kotlin.Double", vr8.c);

    @Override // t06
    public final void b(y40 y40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        tk1 tk1Var = (tk1) ((t41) y40Var.b).c;
        if (y40Var.a) {
            y40Var.k(String.valueOf(doubleValue));
        } else {
            tk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new i06("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) v1i.b(-1, tk1Var.toString())));
        }
    }

    @Override // t06
    public final Object c(nti ntiVar) {
        mo6 mo6Var = (mo6) ntiVar.d;
        String l = mo6Var.l();
        try {
            double parseDouble = Double.parseDouble(l);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            mo6.o(mo6Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            mo6.o(mo6Var, "Failed to parse type 'double' for input '" + l + '\'', 0, 6);
            throw null;
        }
    }

    @Override // t06
    public final hca d() {
        return b;
    }
}
