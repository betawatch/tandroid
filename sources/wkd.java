// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
