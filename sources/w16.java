// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w16 extends sw5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // sw5
    public final jq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        x16 x16Var = new x16();
        x16Var.g = xu2.l(2, 2, a);
        return x16Var;
    }

    @Override // sw5
    public final char c() {
        return '$';
    }
}
