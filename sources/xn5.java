// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xn5 {
    public static final lm8 c = new lm8("|S||P|");
    public static final lm8 d = new lm8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final ww5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xn5(oj4 oj4Var) {
        oj4Var.a();
        this.a = new ww5(oj4Var.a, "com.google.android.gms.appid");
        oj4Var.a();
        dk4 dk4Var = oj4Var.c;
        String str = dk4Var.e;
        if (str == null) {
            oj4Var.a();
            str = dk4Var.b;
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
