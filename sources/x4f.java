// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class x4f {
    public static final void a(a03 a03Var) {
        f26 f26Var = (f26) a03Var.get(nm5.c);
        if (f26Var != null && !f26Var.isActive()) {
            throw f26Var.getCancellationException();
        }
    }

    public static final f26 b(a03 a03Var) {
        f26 f26Var = (f26) a03Var.get(nm5.c);
        if (f26Var != null) {
            return f26Var;
        }
        ad5.i(a03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final hs3 c(f26 f26Var, boolean z, j26 j26Var) {
        return f26Var instanceof t26 ? ((t26) f26Var).z(z, j26Var) : f26Var.invokeOnCompletion(j26Var.k(), z, new i26(1, j26Var, j26.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
