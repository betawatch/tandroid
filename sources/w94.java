// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w94 extends d16 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // d16
    public final bv6 b() {
        String a = a(e);
        if (a != null) {
            return e(ht5.a(a));
        }
        return null;
    }

    @Override // d16
    public final char c() {
        return '&';
    }
}
