// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class xyg {
    public static final void a(c23 c23Var) {
        z76 z76Var = (z76) c23Var.get(ju7.b);
        if (z76Var != null && !z76Var.isActive()) {
            throw z76Var.getCancellationException();
        }
    }

    public static final z76 b(c23 c23Var) {
        z76 z76Var = (z76) c23Var.get(ju7.b);
        if (z76Var != null) {
            return z76Var;
        }
        ye5.j(c23Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final uv3 c(z76 z76Var, boolean z, d86 d86Var) {
        return z76Var instanceof n86 ? ((n86) z76Var).z(z, d86Var) : z76Var.invokeOnCompletion(d86Var.k(), z, new c86(1, d86Var, d86.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
