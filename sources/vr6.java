// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vr6 extends iw5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // iw5
    public final up6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        m16 m16Var = new m16();
        m16Var.g = zu2.l(1, 1, a);
        return m16Var;
    }

    @Override // iw5
    public final char c() {
        return '$';
    }
}
