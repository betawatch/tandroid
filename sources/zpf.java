// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zpf {
    public static epd k;
    public static final wpd l;
    public final String a;
    public final String b;
    public final upf c;
    public final apa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new wpd(objArr);
    }

    public zpf(Context context, apa apaVar, upf upfVar) {
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = apaVar;
        this.c = upfVar;
        jqf.T();
        this.g = "subject-segmentation";
        if9.I0();
        this.e = if9.O0(new yk7(this, (byte) 9));
        if9.I0();
        apaVar.getClass();
        this.f = if9.O0(new q8f(apaVar, (byte) 4));
        wpd wpdVar = l;
        this.h = wpdVar.containsKey("subject-segmentation") ? yu3.d(context, (String) wpdVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(xpf xpfVar, xgf xgfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(xgfVar, elapsedRealtime)) {
            this.i.put(xgfVar, Long.valueOf(elapsedRealtime));
            zzb.c(1, new ee1(this, xpfVar.zza(), xgfVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return t66.c.a(this.g);
    }

    public final boolean d(xgf xgfVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(xgfVar) == null || j - ((Long) hashMap.get(xgfVar)).longValue() > 30000;
    }
}
