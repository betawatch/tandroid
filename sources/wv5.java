// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wv5 extends vq5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // vq5
    public final dk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        xv5 xv5Var = new xv5();
        xv5Var.g = ks2.n(2, 2, a);
        return xv5Var;
    }

    @Override // vq5
    public final char c() {
        return '$';
    }
}
