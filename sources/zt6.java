// default package

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zt6 extends IOException {
    public final v63 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public zt6(v63 v63Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = v63Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
