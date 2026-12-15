// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zgf {
    public static evf j;
    public static final uxf k;
    public final String a;
    public final String b;
    public final qgf c;
    public final ysa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new uxf(objArr);
    }

    public zgf(Context context, ysa ysaVar, qgf qgfVar) {
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ysaVar;
        this.c = qgfVar;
        cif.M3();
        this.g = "vision-common";
        aj9.O();
        this.e = aj9.T(new ln7(this, (byte) 6));
        aj9.O();
        ysaVar.getClass();
        this.f = aj9.T(new cdf(ysaVar, (byte) 1));
        uxf uxfVar = k;
        this.h = uxfVar.containsKey("vision-common") ? wv3.d(context, (String) uxfVar.get("vision-common"), false) : -1;
    }
}
