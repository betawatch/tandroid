// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public vw5(int i, Bitmap bitmap) {
        n7f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        n7f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static vw5 a(int i, Bitmap bitmap) {
        zgf b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vw5 vw5Var = new vw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (uhf.class) {
            b = uhf.b(new egf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        o1f o1fVar = o1f.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(o1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(o1fVar)).longValue() <= 30000) {
            return vw5Var;
        }
        hashMap.put(o1fVar, Long.valueOf(elapsedRealtime3));
        it2 it2Var = new it2();
        it2Var.c = hze.b;
        it2Var.b = i0f.b;
        it2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        it2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        r0f r0fVar = new r0f(it2Var);
        dyd dydVar = new dyd((byte) 10);
        dydVar.d = r0fVar;
        n4c.c(1, new b02(b, new ugc(dydVar), task.isSuccessful() ? (String) task.getResult() : n96.c.a(b.g)));
        return vw5Var;
    }
}
