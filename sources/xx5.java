// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
