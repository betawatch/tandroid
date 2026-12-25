// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class w1e {
    public static final a36 a = new a36("COMPLETING_ALREADY", (byte) 2);
    public static final a36 b = new a36("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final a36 c = new a36("COMPLETING_RETRY", (byte) 2);
    public static final a36 d = new a36("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final a36 e = new a36("SEALED", (byte) 2);
    public static final p94 f = new p94(false);
    public static final p94 g = new p94(true);

    public static final Object a(Object obj) {
        s16 s16Var = obj instanceof s16 ? (s16) obj : null;
        return s16Var != null ? s16Var.a : obj;
    }
}
