// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xp5 {
    public static final fp8 c = new fp8("|S||P|");
    public static final fp8 d = new fp8("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final xy5 a;
    public final String b;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.isEmpty() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xp5(cl4 cl4Var) {
        cl4Var.a();
        this.a = new xy5(cl4Var.a, "com.google.android.gms.appid");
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
