// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zl9 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ zl9 b;

    static {
        try {
            b = new zl9();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static zl9 a() {
        String stringBuffer;
        zl9 zl9Var = b;
        if (zl9Var != null) {
            return zl9Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        gw7 gw7Var = new gw7(stringBuffer);
        gw7Var.a = th;
        throw gw7Var;
    }

    public static void b(zia ziaVar) {
        Object obj = ziaVar.c;
        if (obj instanceof y1) {
            if (((y1) obj).isParsed()) {
                return;
            }
            ((y1) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + y1.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
