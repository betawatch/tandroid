// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vai {
    public static qui j;
    public static final qjg k;
    public final String a;
    public final String b;
    public final cai c;
    public final dha d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new qjg(objArr);
    }

    public vai(Context context, dha dhaVar, cai caiVar, String str) {
        this.a = context.getPackageName();
        this.b = um2.a(context);
        this.d = dhaVar;
        this.c = caiVar;
        kci.k();
        this.g = str;
        pk6.u();
        this.e = pk6.C(new rh7(this, (byte) 5));
        pk6.u();
        dhaVar.getClass();
        this.f = pk6.C(new kai(dhaVar, (byte) 0));
        qjg qjgVar = k;
        this.h = qjgVar.containsKey(str) ? lt3.d(context, (String) qjgVar.get(str), false) : -1;
    }
}
