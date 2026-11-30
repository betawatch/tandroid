// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yue {
    public static final void a(xx2 xx2Var) {
        ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
        if (ix5Var != null && !ix5Var.isActive()) {
            throw ix5Var.getCancellationException();
        }
    }

    public static final ix5 b(xx2 xx2Var) {
        ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
        if (ix5Var != null) {
            return ix5Var;
        }
        d85.h(xx2Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final rp3 c(ix5 ix5Var, boolean z, mx5 mx5Var) {
        return ix5Var instanceof wx5 ? ((wx5) ix5Var).z(z, mx5Var) : ix5Var.invokeOnCompletion(mx5Var.k(), z, new lx5(1, mx5Var, mx5.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
