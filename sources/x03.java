// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x03 {
    public final w83 a;
    public final x27 b;

    public x03(w83 w83Var, qg4 qg4Var) {
        this.a = w83Var;
        this.b = new x27(qg4Var);
    }

    public final String a(String str) {
        String substring;
        x27 x27Var = this.b;
        synchronized (x27Var) {
            if (Objects.equals((String) x27Var.c, str)) {
                return (String) x27Var.d;
            }
            qg4 qg4Var = (qg4) x27Var.b;
            w03 w03Var = x27.n;
            File file = new File((File) qg4Var.d, str);
            file.mkdirs();
            List g = qg4.g(file.listFiles(w03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, x27.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        x27 x27Var = this.b;
        synchronized (x27Var) {
            if (!Objects.equals((String) x27Var.c, str)) {
                x27.d0((qg4) x27Var.b, str, (String) x27Var.d);
                x27Var.c = str;
            }
        }
    }
}
