// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xgf {
    public static cvf j;
    public static final sxf k;
    public final String a;
    public final String b;
    public final ogf c;
    public final wsa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new sxf(objArr);
    }

    public xgf(Context context, wsa wsaVar, ogf ogfVar) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = wsaVar;
        this.c = ogfVar;
        aif.M3();
        this.g = "vision-common";
        yi9.O();
        this.e = yi9.T(new jn7(this, (byte) 6));
        yi9.O();
        wsaVar.getClass();
        this.f = yi9.T(new adf(wsaVar, (byte) 1));
        sxf sxfVar = k;
        this.h = sxfVar.containsKey("vision-common") ? wv3.d(context, (String) sxfVar.get("vision-common"), false) : -1;
    }
}
