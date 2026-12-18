// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_videomessage;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class z3a {
    public static File a(ug7 ug7Var, File file, AtomicBoolean atomicBoolean, yvc yvcVar) {
        z5a z5aVar;
        if (ug7Var != null && ug7Var.l4() && ug7Var.j2() != null && file.exists()) {
            long[] d = fgf.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                TL_videomessage.TL_videoMessageDisplayMetadata j2 = ug7Var.j2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo Q1 = ug7.Q1(ug7Var.F0());
                z5aVar = (j2 == null || Q1 == null) ? null : z5a.c(j2, Q1.w, Q1.h, i);
            } else {
                z5aVar = null;
            }
            if (z5aVar != null) {
                File file2 = new File(cm.E0(), "round_export_" + ug7Var.F0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                ulc[] ulcVarArr = new ulc[1];
                handler.post(new se5(file, z5aVar, ulcVarArr, handlerThread, zArr, countDownLatch, file2, handler, new x3a(ulcVarArr, countDownLatch, atomicBoolean, yvcVar, new z40(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new w0a(ulcVarArr, (byte) 4));
                    Thread.currentThread().interrupt();
                }
                handlerThread.quitSafely();
                if (zArr[0]) {
                    return file2;
                }
                file2.delete();
                return null;
            }
        }
        return null;
    }
}
