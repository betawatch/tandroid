// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class y64 extends sw5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // sw5
    public final jq6 b() {
        String a = a(e);
        if (a != null) {
            return e(ap5.a(a));
        }
        return null;
    }

    @Override // sw5
    public final char c() {
        return '&';
    }
}
