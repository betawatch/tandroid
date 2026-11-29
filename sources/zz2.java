// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zz2 {
    public final x73 a;
    public final oz6 b;

    public zz2(x73 x73Var, je4 je4Var) {
        this.a = x73Var;
        this.b = new oz6(je4Var);
    }

    public final String a(String str) {
        String substring;
        oz6 oz6Var = this.b;
        synchronized (oz6Var) {
            if (Objects.equals((String) oz6Var.c, str)) {
                return (String) oz6Var.d;
            }
            je4 je4Var = (je4) oz6Var.b;
            yz2 yz2Var = oz6.n;
            File file = new File((File) je4Var.d, str);
            file.mkdirs();
            List e = je4.e(file.listFiles(yz2Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, oz6.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        oz6 oz6Var = this.b;
        synchronized (oz6Var) {
            if (!Objects.equals((String) oz6Var.c, str)) {
                oz6.b0((je4) oz6Var.b, str, (String) oz6Var.d);
                oz6Var.c = str;
            }
        }
    }
}
