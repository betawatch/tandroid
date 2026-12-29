// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z16 extends ow5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // ow5
    public final rq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        a26 a26Var = new a26();
        a26Var.g = eu2.n(2, 2, a);
        return a26Var;
    }

    @Override // ow5
    public final char c() {
        return '$';
    }
}
