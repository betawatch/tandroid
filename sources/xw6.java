// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xw6 extends IOException {
    public final m93 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public xw6(m93 m93Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = m93Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
