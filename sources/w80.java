// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w80 implements nx7 {
    public static final w80 a = new w80();
    public static final yd4 b = yd4.c("processName");
    public static final yd4 c = yd4.c("pid");
    public static final yd4 d = yd4.c("importance");
    public static final yd4 e = yd4.c("defaultProcess");

    @Override // t54
    public final void a(Object obj, Object obj2) {
        iv8 iv8Var = (iv8) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, iv8Var.a);
        ox7Var.e(c, iv8Var.b);
        ox7Var.e(d, iv8Var.c);
        ox7Var.d(e, iv8Var.d);
    }
}
