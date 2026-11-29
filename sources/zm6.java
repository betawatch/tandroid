// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zm6 extends rr5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // rr5
    public final yk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        sw5 sw5Var = new sw5();
        sw5Var.g = ht2.n(1, 1, a);
        return sw5Var;
    }

    @Override // rr5
    public final char c() {
        return '$';
    }
}
