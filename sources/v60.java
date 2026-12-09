// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v60 implements sy7 {
    public static final v60 a = new v60();
    public static final ce4 b = ce4.c("eventTimeMs");
    public static final ce4 c = ce4.c("eventCode");
    public static final ce4 d = ce4.c("complianceData");
    public static final ce4 e = ce4.c("eventUptimeMs");
    public static final ce4 f = ce4.c("sourceExtension");
    public static final ce4 g = ce4.c("sourceExtensionJsonProto3");
    public static final ce4 h = ce4.c("timezoneOffsetSeconds");
    public static final ce4 i = ce4.c("networkConnectionInfo");
    public static final ce4 j = ce4.c("experimentIds");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        xj6 xj6Var = (xj6) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.g(b, ((kb0) xj6Var).a);
        kb0 kb0Var = (kb0) xj6Var;
        ty7Var.a(c, kb0Var.b);
        ty7Var.a(d, kb0Var.c);
        ty7Var.g(e, kb0Var.d);
        ty7Var.a(f, kb0Var.e);
        ty7Var.a(g, kb0Var.f);
        ty7Var.g(h, kb0Var.g);
        ty7Var.a(i, kb0Var.h);
        ty7Var.a(j, kb0Var.i);
    }
}
