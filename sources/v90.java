// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v90 implements mz7 {
    public static final v90 a = new v90();
    public static final kf4 b = kf4.c("processName");
    public static final kf4 c = kf4.c("pid");
    public static final kf4 d = kf4.c("importance");
    public static final kf4 e = kf4.c("defaultProcess");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        yw8 yw8Var = (yw8) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, yw8Var.a);
        nz7Var.e(c, yw8Var.b);
        nz7Var.e(d, yw8Var.c);
        nz7Var.d(e, yw8Var.d);
    }
}
