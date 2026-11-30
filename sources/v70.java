// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v70 implements us7 {
    public static final v70 a = new v70();
    public static final ob4 b = ob4.c("sessionId");
    public static final ob4 c = ob4.c("firstSessionId");
    public static final ob4 d = ob4.c("sessionIndex");
    public static final ob4 e = ob4.c("eventTimestampUs");
    public static final ob4 f = ob4.c("dataCollectionStatus");
    public static final ob4 g = ob4.c("firebaseInstallationId");
    public static final ob4 h = ob4.c("firebaseAuthenticationToken");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        nca ncaVar = (nca) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ncaVar.a);
        vs7Var.a(c, ncaVar.b);
        vs7Var.e(d, ncaVar.c);
        vs7Var.g(e, ncaVar.d);
        vs7Var.a(f, ncaVar.e);
        vs7Var.a(g, ncaVar.f);
        vs7Var.a(h, ncaVar.g);
    }
}
