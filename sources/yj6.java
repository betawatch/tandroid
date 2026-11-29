// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yj6 implements dz5 {
    public static final yj6 a = new yj6();
    public static final cp8 b = new cp8("kotlin.Long", bp8.e);

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        c40Var.e(((Number) obj).longValue());
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        return Long.valueOf(hofVar.g());
    }

    @Override // dz5
    public final hba d() {
        return b;
    }
}
