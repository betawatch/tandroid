// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yp5 {
    public static final fp8 c = new fp8("|S||P|");
    public static final fp8 d = new fp8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final yy5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yp5(cl4 cl4Var) {
        cl4Var.a();
        this.a = new yy5(cl4Var.a, "com.google.android.gms.appid");
        cl4Var.a();
        rl4 rl4Var = cl4Var.c;
        String str = rl4Var.e;
        if (str == null) {
            cl4Var.a();
            str = rl4Var.b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] split = str.split(":");
                if (split.length == 4) {
                    str = split[1];
                }
                str = null;
            }
        }
        this.b = str;
    }
}
