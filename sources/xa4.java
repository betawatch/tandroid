// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xa4 extends c26 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // c26
    public final ew6 b() {
        String a = a(e);
        if (a != null) {
            return e(fu5.a(a));
        }
        return null;
    }

    @Override // c26
    public final char c() {
        return '&';
    }
}
