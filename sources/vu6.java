// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vu6 extends IOException {
    public final z73 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public vu6(z73 z73Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = z73Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
