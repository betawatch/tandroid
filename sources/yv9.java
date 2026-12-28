// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class yv9 {
    public static File a(xa7 xa7Var, File file, AtomicBoolean atomicBoolean, d8f d8fVar) {
        xx9 xx9Var;
        if (xa7Var != null && xa7Var.t4() && xa7Var.o2() != null && file.exists()) {
            long[] d = ssh.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                h1d o2 = xa7Var.o2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo V1 = xa7.V1(xa7Var.I0());
                xx9Var = (o2 == null || V1 == null) ? null : xx9.c(o2, V1.w, V1.h, i);
            } else {
                xx9Var = null;
            }
            if (xx9Var != null) {
                File file2 = new File(nm.F0(), "round_export_" + xa7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                eye[] eyeVarArr = new eye[1];
                handler.post(new qb5(file, xx9Var, eyeVarArr, handlerThread, zArr, countDownLatch, file2, handler, new wv9(eyeVarArr, countDownLatch, atomicBoolean, d8fVar, new i50(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new vm9(eyeVarArr, (byte) 12));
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
