// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vac {
    public static WeakReference d;
    public final SharedPreferences a;
    public cn9 b;
    public final ScheduledThreadPoolExecutor c;

    public vac(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.c = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
    }

    public final synchronized j8c a() {
        j8c j8cVar;
        String w = this.b.w();
        Pattern pattern = j8c.d;
        j8cVar = null;
        if (!TextUtils.isEmpty(w)) {
            String[] split = w.split("!", -1);
            if (split.length == 2) {
                j8cVar = new j8c(split[0], split[1]);
            }
        }
        return j8cVar;
    }

    public final synchronized void b() {
        this.b = cn9.l(this.a, this.c);
    }

    public final synchronized void c(j8c j8cVar) {
        this.b.A(j8cVar.c);
    }
}
