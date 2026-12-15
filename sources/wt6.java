// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wt6(Object obj, int i, long j, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.e;
                int i = this.b;
                long j = this.c;
                int i2 = this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                mediaController.x1 = null;
                if (mediaController.y1) {
                    MediaController.h0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = hoa.p();
                    mediaController.e1.user_id = glc.h(i).e();
                    mediaController.e1.mime_type = "audio/ogg";
                    hoa.x();
                    try {
                        mediaController.w1 = new b40(a.b, xf4.A(1), new du6(mediaController));
                        q40 q40Var = mediaController.w1.b;
                        q40Var.getClass();
                        q40.s();
                        if (q40Var.G != 1 || !q40Var.g()) {
                            throw new IllegalStateException("Unable to start AudioRecorderV2");
                        }
                        q40Var.h.b("start requested");
                        q40Var.d();
                        q40Var.u(2);
                        q40Var.w(0L, -1L, null);
                        if (o21.a) {
                            cg4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        cg4.e("AudioRecorderV2 failed", e);
                        sv7.f(mediaController.g1).k(sv7.o2, Integer.valueOf(mediaController.f1));
                        mediaController.t(false);
                        return;
                    }
                }
                return;
            default:
                am7 am7Var = (am7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = am7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    am7Var.b.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    am7Var.p(e2, true);
                    return;
                }
        }
    }
}
