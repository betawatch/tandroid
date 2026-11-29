// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vfc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static vfc c;
    public final dee a;

    public vfc(dee deeVar) {
        this.a = deeVar;
    }

    public final boolean a(ib0 ib0Var) {
        if (TextUtils.isEmpty(ib0Var.c)) {
            return true;
        }
        long j = ib0Var.f + ib0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
