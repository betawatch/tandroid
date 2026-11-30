// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z6f {
    public static xqf j;
    public static final kfd k;
    public final String a;
    public final String b;
    public final f6f c;
    public final ena d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new kfd(objArr);
    }

    public z6f(Context context, ena enaVar, f6f f6fVar, String str) {
        this.a = context.getPackageName();
        this.b = sn2.a(context);
        this.d = enaVar;
        this.c = f6fVar;
        o8f.p();
        this.g = str;
        al6.u();
        this.e = al6.F(new ej7(this, (byte) 5));
        al6.u();
        enaVar.getClass();
        this.f = al6.F(new o6f(enaVar, (byte) 0));
        kfd kfdVar = k;
        this.h = kfdVar.containsKey(str) ? jt3.d(context, (String) kfdVar.get(str), false) : -1;
    }
}
