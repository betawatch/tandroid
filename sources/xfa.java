// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xfa {
    public static final String b;
    public static final String c;
    public final yfa a;

    static {
        ex6.a("media3.session");
        String str = hic.a;
        b = "0";
        c = "1";
    }

    public xfa(int i, String str, q37 q37Var, Bundle bundle, MediaSession.Token token) {
        this.a = new yfa(i, str, q37Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xfa) {
            return this.a.equals(((xfa) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
