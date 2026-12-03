// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wp5 {
    public static final ep8 c = new ep8("|S||P|");
    public static final ep8 d = new ep8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final wy5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wp5(bl4 bl4Var) {
        bl4Var.a();
        this.a = new wy5(bl4Var.a, "com.google.android.gms.appid");
        bl4Var.a();
        ql4 ql4Var = bl4Var.c;
        String str = ql4Var.e;
        if (str == null) {
            bl4Var.a();
            str = ql4Var.b;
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
