// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class vqf {
    public static final fqa a(fqa fqaVar, h5g h5gVar) {
        fqaVar.getClass();
        h5gVar.getClass();
        if (!n46.a(fqaVar.e(), hqa.b)) {
            return fqaVar.isInline() ? a(fqaVar.i(0), h5gVar) : fqaVar;
        }
        f1f.a(fqaVar);
        return fqaVar;
    }

    public static final fqd b(o96 o96Var, fqa fqaVar) {
        fqaVar.getClass();
        xlf e = fqaVar.e();
        if (e instanceof yy8) {
            return fqd.f;
        }
        if (n46.a(e, vwb.c)) {
            return fqd.d;
        }
        if (!n46.a(e, vwb.d)) {
            return fqd.c;
        }
        fqa a = a(fqaVar.i(0), o96Var.b);
        xlf e2 = a.e();
        if ((e2 instanceof t29) || n46.a(e2, hqa.c)) {
            return fqd.e;
        }
        throw new u96("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
