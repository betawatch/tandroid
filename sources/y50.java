// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y50 implements us7 {
    public static final y50 a = new y50();
    public static final ob4 b = ob4.c("identifier");
    public static final ob4 c = ob4.c("version");
    public static final ob4 d = ob4.c("displayVersion");
    public static final ob4 e = ob4.c("organization");
    public static final ob4 f = ob4.c("installationUuid");
    public static final ob4 g = ob4.c("developmentPlatform");
    public static final ob4 h = ob4.c("developmentPlatformVersion");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        sz2 sz2Var = (sz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((o80) sz2Var).a);
        o80 o80Var = (o80) sz2Var;
        vs7Var.a(c, o80Var.b);
        vs7Var.a(d, o80Var.c);
        vs7Var.a(e, null);
        vs7Var.a(f, o80Var.d);
        vs7Var.a(g, o80Var.e);
        vs7Var.a(h, o80Var.f);
    }
}
