// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zhc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static zhc c;
    public final nge a;

    public zhc(nge ngeVar) {
        this.a = ngeVar;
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
