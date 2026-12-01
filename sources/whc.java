// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class whc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static whc c;
    public final mge a;

    public whc(mge mgeVar) {
        this.a = mgeVar;
    }

    public final boolean a(sa0 sa0Var) {
        if (TextUtils.isEmpty(sa0Var.c)) {
            return true;
        }
        long j = sa0Var.f + sa0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
