// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xs6 extends sw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // sw5
    public final jq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        x16 x16Var = new x16();
        x16Var.g = xu2.l(1, 1, a);
        return x16Var;
    }

    @Override // sw5
    public final char c() {
        return '$';
    }
}
