// default package

import android.media.session.MediaSession;
import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
