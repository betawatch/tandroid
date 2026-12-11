// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xj9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ xj9 b;

    static {
        try {
            b = new xj9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static xj9 a() {
        String stringBuffer;
        xj9 xj9Var = b;
        if (xj9Var != null) {
            return xj9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        ut7 ut7Var = new ut7(stringBuffer);
        ut7Var.a = th;
        throw ut7Var;
    }

    public static void b(mga mgaVar) {
        Object obj = mgaVar.c;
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
