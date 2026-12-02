// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class wkd {
    public static final yd3 a = new yd3("COMPLETING_ALREADY", (byte) 2);
    public static final yd3 b = new yd3("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final yd3 c = new yd3("COMPLETING_RETRY", (byte) 2);
    public static final yd3 d = new yd3("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final yd3 e = new yd3("SEALED", (byte) 2);
    public static final y34 f = new y34(false);
    public static final y34 g = new y34(true);

    public static final Object a(Object obj) {
        hs5 hs5Var = obj instanceof hs5 ? (hs5) obj : null;
        return hs5Var != null ? hs5Var.a : obj;
    }
}
