// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xx5 extends vs5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // vs5
    public final em6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        yx5 yx5Var = new yx5();
        yx5Var.g = et2.m(2, 2, a);
        return yx5Var;
    }

    @Override // vs5
    public final char c() {
        return '$';
    }
}
