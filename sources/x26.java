// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public x26(int i, Bitmap bitmap) {
        zkf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        zkf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static x26 a(int i, Bitmap bitmap) {
        ttf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        x26 x26Var = new x26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (nuf.class) {
            a = nuf.a(new xsf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ief iefVar = ief.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(iefVar) != null && elapsedRealtime3 - ((Long) hashMap.get(iefVar)).longValue() <= 30000) {
            return x26Var;
        }
        hashMap.put(iefVar, Long.valueOf(elapsedRealtime3));
        am4 am4Var = new am4();
        am4Var.c = bcf.b;
        am4Var.b = cdf.b;
        am4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        am4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        am4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        am4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        am4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ldf ldfVar = new ldf(am4Var);
        g5e g5eVar = new g5e((byte) 14);
        g5eVar.d = ldfVar;
        ide.a(1, new x12(a, new s8b(g5eVar), task.isSuccessful() ? (String) task.getResult() : ag6.c.a(a.g)));
        return x26Var;
    }
}
