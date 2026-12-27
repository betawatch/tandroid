// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wa4 extends a26 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // a26
    public final cw6 b() {
        String a = a(e);
        if (a != null) {
            return e(du5.a(a));
        }
        return null;
    }

    @Override // a26
    public final char c() {
        return '&';
    }
}
