// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xz2 {
    public final v73 a;
    public final v07 b;

    public xz2(v73 v73Var, ef4 ef4Var) {
        this.a = v73Var;
        this.b = new v07(ef4Var);
    }

    public final String a(String str) {
        String substring;
        v07 v07Var = this.b;
        synchronized (v07Var) {
            if (Objects.equals((String) v07Var.c, str)) {
                return (String) v07Var.d;
            }
            ef4 ef4Var = (ef4) v07Var.b;
            wz2 wz2Var = v07.n;
            File file = new File((File) ef4Var.d, str);
            file.mkdirs();
            List g = ef4.g(file.listFiles(wz2Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, v07.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        v07 v07Var = this.b;
        synchronized (v07Var) {
            if (!Objects.equals((String) v07Var.c, str)) {
                v07.e0((ef4) v07Var.b, str, (String) v07Var.d);
                v07Var.c = str;
            }
        }
    }
}
