// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zy6 extends k26 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // k26
    public final lw6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        z76 z76Var = new z76();
        z76Var.g = ax2.n(1, 1, a);
        return z76Var;
    }

    @Override // k26
    public final char c() {
        return '$';
    }
}
