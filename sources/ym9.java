// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ym9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ ym9 b;

    static {
        try {
            b = new ym9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static ym9 a() {
        String stringBuffer;
        ym9 ym9Var = b;
        if (ym9Var != null) {
            return ym9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        zv7 zv7Var = new zv7(stringBuffer);
        zv7Var.a = th;
        throw zv7Var;
    }

    public static void b(yja yjaVar) {
        Object obj = yjaVar.c;
        if (obj instanceof z1) {
            if (((z1) obj).isParsed()) {
                return;
            }
            ((z1) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + z1.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
