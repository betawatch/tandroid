// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
