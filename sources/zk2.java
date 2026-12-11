// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* loaded from: classes.dex */
public final class zk2 {
    public static final zo j = new zo("ClearcutLogger.API", new cx5(10), new xo());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final uke f;
    public final zd4 g;
    public final rje h;
    public final clf i;

    public zk2(Context context) {
        zd4 zd4Var = new zd4(context, j, null, new rrf((byte) 13));
        rje rjeVar = rje.a;
        clf clfVar = new clf(context);
        this.e = -1;
        uke ukeVar = uke.b;
        this.f = ukeVar;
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
        this.g = zd4Var;
        this.h = rjeVar;
        this.f = ukeVar;
        this.i = clfVar;
    }
}
