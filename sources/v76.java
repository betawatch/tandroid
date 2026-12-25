// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v76 extends g26 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // g26
    public final iw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        w76 w76Var = new w76();
        w76Var.g = yw2.n(2, 2, a);
        return w76Var;
    }

    @Override // g26
    public final char c() {
        return '$';
    }
}
