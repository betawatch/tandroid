// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yo4 implements rx3 {
    public final Context a;
    public final xo4 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public qoe h;

    public yo4(Context context, xo4 xo4Var) {
        w0f.a(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = xo4Var;
    }

    public final void a() {
        synchronized (this.c) {
            this.h = null;
            Handler handler = this.d;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.d = null;
            ThreadPoolExecutor threadPoolExecutor = this.f;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.e = null;
            this.f = null;
        }
    }

    @Override // rx3
    public final void b(qoe qoeVar) {
        synchronized (this.c) {
            this.h = qoeVar;
        }
        c();
    }

    public final void c() {
        synchronized (this.c) {
            if (this.h == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.e;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new vr2("emojiCompat", (byte) 0));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.f = threadPoolExecutor2;
                this.e = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new qm4(this, (byte) 6));
        }
    }

    public final jp4 d() {
        try {
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            ip4 a = wo4.a(context, DesugarCollections.unmodifiableList(arrayList));
            boolean z = a.c;
            if (z) {
                oj4.i(se4.o(z ? 1 : 0, "fetchFonts failed (", ")"));
                return null;
            }
            jp4[] jp4VarArr = (jp4[]) a.b.get(0);
            if (jp4VarArr != null && jp4VarArr.length != 0) {
                return jp4VarArr[0];
            }
            oj4.i("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            fhc.g("provider not found", e);
            return null;
        }
    }
}
