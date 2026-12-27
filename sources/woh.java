// default package

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class woh {
    public static dof k;
    public static final vof l;
    public final String a;
    public final String b;
    public final roh c;
    public final y0b d;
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
        l = new vof(objArr);
    }

    public woh(Context context, y0b y0bVar, roh rohVar) {
        this.a = context.getPackageName();
        this.b = rr2.a(context);
        this.d = y0bVar;
        this.c = rohVar;
        gph.e();
        this.g = "subject-segmentation";
        vv6.G();
        this.e = vv6.K(new wt7(this, (byte) 9));
        vv6.G();
        y0bVar.getClass();
        this.f = vv6.K(new m7h(y0bVar, (byte) 4));
        vof vofVar = l;
        this.h = vofVar.containsKey("subject-segmentation") ? kz3.d(context, (String) vofVar.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(uoh uohVar, ufh ufhVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(ufhVar, elapsedRealtime)) {
            this.i.put(ufhVar, Long.valueOf(elapsedRealtime));
            vsf.a(1, new bg1(this, uohVar.zza(), ufhVar, c(), (byte) 5));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return qf6.c.a(this.g);
    }

    public final boolean d(ufh ufhVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(ufhVar) == null || j - ((Long) hashMap.get(ufhVar)).longValue() > 30000;
    }
}
