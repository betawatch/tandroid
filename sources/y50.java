// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y50 implements cu7 {
    public static final y50 a = new y50();
    public static final ub4 b = ub4.c("identifier");
    public static final ub4 c = ub4.c("version");
    public static final ub4 d = ub4.c("displayVersion");
    public static final ub4 e = ub4.c("organization");
    public static final ub4 f = ub4.c("installationUuid");
    public static final ub4 g = ub4.c("developmentPlatform");
    public static final ub4 h = ub4.c("developmentPlatformVersion");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        tz2 tz2Var = (tz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((o80) tz2Var).a);
        o80 o80Var = (o80) tz2Var;
        du7Var.a(c, o80Var.b);
        du7Var.a(d, o80Var.c);
        du7Var.a(e, null);
        du7Var.a(f, o80Var.d);
        du7Var.a(g, o80Var.e);
        du7Var.a(h, o80Var.f);
    }
}
