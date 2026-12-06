// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class waf {
    public static vuf j;
    public static final hjd k;
    public final String a;
    public final String b;
    public final baf c;
    public final uqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new hjd(objArr);
    }

    public waf(Context context, uqa uqaVar, baf bafVar, String str) {
        this.a = context.getPackageName();
        this.b = cp2.a(context);
        this.d = uqaVar;
        this.c = bafVar;
        lcf.o();
        this.g = str;
        in6.u0();
        this.e = in6.G0(new pl7(this, (byte) 5));
        in6.u0();
        uqaVar.getClass();
        this.f = in6.G0(new laf(uqaVar, (byte) 0));
        hjd hjdVar = k;
        this.h = hjdVar.containsKey(str) ? dv3.d(context, (String) hjdVar.get(str), false) : -1;
    }
}
