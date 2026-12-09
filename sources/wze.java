// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class wze {
    public static final void a(tz2 tz2Var) {
        v06 v06Var = (v06) tz2Var.get(dl5.c);
        if (v06Var != null && !v06Var.isActive()) {
            throw v06Var.getCancellationException();
        }
    }

    public static final v06 b(tz2 tz2Var) {
        v06 v06Var = (v06) tz2Var.get(dl5.c);
        if (v06Var != null) {
            return v06Var;
        }
        pb5.j(tz2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final or3 c(v06 v06Var, boolean z, z06 z06Var) {
        return v06Var instanceof j16 ? ((j16) v06Var).z(z, z06Var) : v06Var.invokeOnCompletion(z06Var.k(), z, new y06(1, z06Var, z06.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
