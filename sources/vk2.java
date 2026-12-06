// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class vk2 {
    public static final so j = new so("ClearcutLogger.API", new aw5(10), new qo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final jke f;
    public final wd4 g;
    public final fje h;
    public final rkf i;

    public vk2(Context context) {
        wd4 wd4Var = new wd4(context, j, null, new grf((byte) 13));
        fje fjeVar = fje.a;
        rkf rkfVar = new rkf(context);
        this.e = -1;
        jke jkeVar = jke.b;
        this.f = jkeVar;
        this.a = context;
        this.b = context.getPackageName();
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("ClearcutLogger", "This can't happen.", e);
        }
        this.c = i;
        this.e = -1;
        this.d = "VISION";
        this.g = wd4Var;
        this.h = fjeVar;
        this.f = jkeVar;
        this.i = rkfVar;
    }
}
