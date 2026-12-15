// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vs3 implements w36 {
    public static final vs3 a = new vs3();
    public static final ov8 b = new ov8("kotlin.Double", nv8.c);

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        il1 il1Var = (il1) ((w41) k40Var.b).c;
        if (k40Var.a) {
            k40Var.k(String.valueOf(doubleValue));
        } else {
            il1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new l36("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) a2f.b(-1, il1Var.toString())));
        }
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        ncc nccVar = (ncc) cwfVar.d;
        String k = nccVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            ncc.m(nccVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            ncc.m(nccVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // w36
    public final rha d() {
        return b;
    }
}
