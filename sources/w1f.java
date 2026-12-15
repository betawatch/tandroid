// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class w1f {
    public static final void a(d03 d03Var) {
        u16 u16Var = (u16) d03Var.get(cm5.c);
        if (u16Var != null && !u16Var.isActive()) {
            throw u16Var.getCancellationException();
        }
    }

    public static final u16 b(d03 d03Var) {
        u16 u16Var = (u16) d03Var.get(cm5.c);
        if (u16Var != null) {
            return u16Var;
        }
        j95.j(d03Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final es3 c(u16 u16Var, boolean z, y16 y16Var) {
        return u16Var instanceof i26 ? ((i26) u16Var).z(z, y16Var) : u16Var.invokeOnCompletion(y16Var.k(), z, new x16(1, y16Var, y16.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
