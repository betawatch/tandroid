// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ybf {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ybf c;
    public final d8i a;

    public ybf(d8i d8iVar) {
        this.a = d8iVar;
    }

    public final boolean a(kc0 kc0Var) {
        if (TextUtils.isEmpty(kc0Var.c)) {
            return true;
        }
        long j = kc0Var.f + kc0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
