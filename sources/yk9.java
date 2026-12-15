// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yk9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ yk9 b;

    static {
        try {
            b = new yk9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static yk9 a() {
        String stringBuffer;
        yk9 yk9Var = b;
        if (yk9Var != null) {
            return yk9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        qu7 qu7Var = new qu7(stringBuffer);
        qu7Var.a = th;
        throw qu7Var;
    }

    public static void b(wha whaVar) {
        Object obj = whaVar.c;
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
