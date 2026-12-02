// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zo6 extends qt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // qt5
    public final ym6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ty5 ty5Var = new ty5();
        ty5Var.g = wt2.n(1, 1, a);
        return ty5Var;
    }

    @Override // qt5
    public final char c() {
        return '$';
    }
}
