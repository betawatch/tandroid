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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yw implements Runnable {
    public static final /* synthetic */ yw b = new yw(14);
    public final /* synthetic */ byte a;

    public yw(abb abbVar, int i) {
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
                ArrayList arrayList = mp3.j;
                if (arrayList == null || arrayList.isEmpty()) {
                    mp3.j = null;
                    return;
                }
                ArrayList arrayList2 = mp3.j;
                mp3.j = null;
                if (mp3.k == null) {
                    int max = Math.max(1, Runtime.getRuntime().availableProcessors());
                    mp3 mp3Var = new mp3();
                    mp3Var.a = new ArrayList(10);
                    mp3Var.b = new SparseIntArray();
                    mp3Var.c = new ArrayList(10);
                    mp3Var.i = new o1(mp3Var, (byte) 29);
                    mp3Var.d = max;
                    mp3Var.f = Utilities.b.nextInt();
                    mp3.k = mp3Var;
                }
                Utilities.e.b(new og(arrayList2, (byte) 4));
                return;
            case 7:
                try {
                    int i = e8f.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (zx3.j != null) {
                        zx3.a().c();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = e8f.a;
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
                k45[] k45VarArr = c4b.a;
                jq7.f(yhf.w0).k(2, 0);
                pm.i3(c4b.o, 1000L);
                LaunchActivity.R().getFragmentView();
                return;
            case 11:
                eve.j = false;
                eve.l(false);
                return;
            case 12:
                eve.k = false;
                eve.l(true);
                return;
            case 13:
                buf bufVar = buf.X;
                if (bufVar != null) {
                    auf aufVar = bufVar.b;
                    int i3 = auf.h;
                    pm.r(aufVar.f.R);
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

    public /* synthetic */ yw(t43 t43Var, String str, Bundle bundle, byte b2) {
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

    public yw(t43 t43Var, int i, Bundle bundle) {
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
