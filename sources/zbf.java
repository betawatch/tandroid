// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class zbf {
    public static final tfa a(tfa tfaVar, esf esfVar) {
        tfaVar.getClass();
        esfVar.getClass();
        if (!dw5.a(tfaVar.e(), vfa.b)) {
            return tfaVar.isInline() ? a(tfaVar.i(0), esfVar) : tfaVar;
        }
        tce.a(tfaVar);
        return tfaVar;
    }

    public static final xbd b(b16 b16Var, tfa tfaVar) {
        tfaVar.getClass();
        g7f e = tfaVar.e();
        if (e instanceof sp8) {
            return xbd.f;
        }
        if (dw5.a(e, llb.c)) {
            return xbd.d;
        }
        if (!dw5.a(e, llb.d)) {
            return xbd.c;
        }
        tfa a = a(tfaVar.i(0), b16Var.b);
        g7f e2 = a.e();
        if ((e2 instanceof kt8) || dw5.a(e2, vfa.c)) {
            return xbd.e;
        }
        throw new h16("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
