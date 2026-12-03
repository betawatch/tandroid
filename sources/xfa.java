// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xfa {
    public static final String b;
    public static final String c;
    public final yfa a;

    static {
        dx6.a("media3.session");
        String str = hic.a;
        b = "0";
        c = "1";
    }

    public xfa(int i, String str, p37 p37Var, Bundle bundle, MediaSession.Token token) {
        this.a = new yfa(i, str, p37Var, bundle, token);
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
