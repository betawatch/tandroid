// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class zk2 {
    public static final zo j = new zo("ClearcutLogger.API", new ex5(10), new xo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final cle f;
    public final ae4 g;
    public final yje h;
    public final klf i;

    public zk2(Context context) {
        ae4 ae4Var = new ae4(context, j, null, new zrf((byte) 13));
        yje yjeVar = yje.a;
        klf klfVar = new klf(context);
        this.e = -1;
        cle cleVar = cle.b;
        this.f = cleVar;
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
        this.g = ae4Var;
        this.h = yjeVar;
        this.f = cleVar;
        this.i = klfVar;
    }
}
