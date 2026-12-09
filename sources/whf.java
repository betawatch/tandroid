// default package

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class whf {
    public static etd k;
    public static final cud l;
    public final String a;
    public final String b;
    public final khf c;
    public final qra d;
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
        l = new cud(objArr);
    }

    public whf(Context context, qra qraVar, khf khfVar) {
        this.a = context.getPackageName();
        this.b = hp2.a(context);
        this.d = qraVar;
        this.c = khfVar;
        kjf.A0();
        this.g = "play-services-mlkit-image-labeling";
        oo6.A0();
        this.e = oo6.G0(new vm7(this, (byte) 7));
        oo6.A0();
        qraVar.getClass();
        this.f = oo6.G0(new ebf(qraVar, (byte) 2));
        cud cudVar = l;
        this.h = cudVar.containsKey("play-services-mlkit-image-labeling") ? hv3.d(context, (String) cudVar.get("play-services-mlkit-image-labeling"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        return task.isSuccessful() ? (String) task.getResult() : o86.c.a(this.g);
    }

    public final boolean c(a7f a7fVar, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(a7fVar) == null || j - ((Long) hashMap.get(a7fVar)).longValue() > 30000;
    }
}
