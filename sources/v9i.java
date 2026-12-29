// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v9i {
    public static hlg k;
    public static final gmg l;
    public final String a;
    public final String b;
    public final j9i c;
    public final ssa d;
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
        l = new gmg(objArr);
    }

    public v9i(Context context, ssa ssaVar, j9i j9iVar) {
        this.a = context.getPackageName();
        this.b = ep2.a(context);
        this.d = ssaVar;
        this.c = j9iVar;
        jbi.I1();
        this.g = "play-services-mlkit-image-labeling";
        kq6.w();
        this.e = kq6.F(new mo7(this, (byte) 7));
        kq6.w();
        ssaVar.getClass();
        this.f = kq6.F(new d3i(ssaVar, (byte) 2));
        gmg gmgVar = l;
        this.h = gmgVar.containsKey("play-services-mlkit-image-labeling") ? lw3.d(context, (String) gmgVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : u96.c.a(this.g);
    }

    public final boolean c(yyh yyhVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(yyhVar) == null || j - ((Long) hashMap.get(yyhVar)).longValue() > 30000;
    }
}
