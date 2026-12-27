// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zra {
    public static final String b;
    public static final String c;
    public final asa a;

    static {
        y57.a("media3.session");
        String str = ufe.a;
        b = "0";
        c = "1";
    }

    public zra(int i, String str, gc7 gc7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new asa(i, str, gc7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zra) {
            return this.a.equals(((zra) obj).a);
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
