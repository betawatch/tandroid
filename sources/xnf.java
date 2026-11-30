// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xnf {
    public static and k;
    public static final snd l;
    public final String a;
    public final String b;
    public final snf c;
    public final ena d;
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
        l = new snd(objArr);
    }

    public xnf(Context context, ena enaVar, snf snfVar) {
        this.a = context.getPackageName();
        this.b = sn2.a(context);
        this.d = enaVar;
        this.c = snfVar;
        hof.R();
        this.g = "subject-segmentation";
        al6.u();
        this.e = al6.F(new ej7(this, (byte) 9));
        al6.u();
        enaVar.getClass();
        this.f = al6.F(new o6f(enaVar, (byte) 4));
        snd sndVar = l;
        this.h = sndVar.containsKey("subject-segmentation") ? jt3.d(context, (String) sndVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(vnf vnfVar, vef vefVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(vefVar, elapsedRealtime)) {
            this.i.put(vefVar, Long.valueOf(elapsedRealtime));
            irb.c(1, new fd1(this, vnfVar.zza(), vefVar, c(), (byte) 4));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return a56.c.a(this.g);
    }

    public final boolean d(vef vefVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(vefVar) == null || j - ((Long) hashMap.get(vefVar)).longValue() > 30000;
    }
}
