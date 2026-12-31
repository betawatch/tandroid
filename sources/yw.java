// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseIntArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yw implements Runnable {
    public static final /* synthetic */ yw b = new yw(14);
    public final /* synthetic */ byte a;

    public yw(ina inaVar, int i) {
        this.a = (byte) 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                ArrayList arrayList = vq3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    vq3.j = null;
                    return;
                }
                ArrayList arrayList2 = vq3.j;
                vq3.j = null;
                if (vq3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    vq3 vq3Var = new vq3();
                    vq3Var.a = new ArrayList(10);
                    vq3Var.b = new SparseIntArray();
                    vq3Var.c = new ArrayList(10);
                    vq3Var.i = new o1(vq3Var, (byte) 28);
                    vq3Var.d = max;
                    vq3Var.f = Utilities.b.nextInt();
                    vq3.k = vq3Var;
                }
                Utilities.e.b(new lg(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = b8f.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (mz3.j != null) {
                        mz3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = b8f.a;
                    Trace.endSection();
                    throw th;
                }
            case 8:
                return;
            case 9:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                return;
            case 10:
                Utilities.b.nextInt();
                g65[] g65VarArr = h9b.a;
                ws7.f(zhf.w0).k(2, 0);
                pm.i3(h9b.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                ave.j = false;
                ave.l(false);
                return;
            case 12:
                ave.k = false;
                ave.l(true);
                return;
            case 13:
                duf dufVar = duf.X;
                if (dufVar != null) {
                    cuf cufVar = dufVar.b;
                    int i3 = cuf.h;
                    pm.r(cufVar.f.R);
                    return;
                }
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return;
        }
    }

    public /* synthetic */ yw(x53 x53Var, String str, Bundle bundle, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ yw(Binder binder, Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ yw(Object obj, byte b2) {
        this.a = b2;
    }

    public /* synthetic */ yw(byte b2) {
        this.a = b2;
    }

    public yw(x53 x53Var, int i, Bundle bundle) {
        this.a = (byte) 2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final /* synthetic */ void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }
}
