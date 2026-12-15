// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y64 extends dw5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // dw5
    public final pp6 b() {
        String a = a(e);
        if (a != null) {
            return e(ko5.a(a));
        }
        return null;
    }

    @Override // dw5
    public final char c() {
        return '&';
    }
}
