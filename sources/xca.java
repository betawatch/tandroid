// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xca {
    public static final String b;
    public static final String c;
    public final yca a;

    static {
        ku6.a("media3.session");
        String str = xec.a;
        b = "0";
        c = "1";
    }

    public xca(int i, String str, w07 w07Var, Bundle bundle, MediaSession.Token token) {
        this.a = new yca(i, str, w07Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xca) {
            return this.a.equals(((xca) obj).a);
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
