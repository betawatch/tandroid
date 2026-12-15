// default package

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zze extends y55 {
    public final ExecutorService F;
    public final an2 G;
    public final an2 H;
    public final an2 I;
    public final an2 J;
    public final an2 K;
    public final an2 L;
    public final an2 M;
    public final an2 N;
    public final an2 O;
    public final an2 P;
    public final j1f Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zze(gh4 gh4Var, f65 f65Var, g65 g65Var, Context context, Looper looper) {
        super(14, gh4Var, f65Var, g65Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        j1f a = j1f.a(context);
        this.G = new an2((byte) 2);
        this.H = new an2((byte) 2);
        this.I = new an2((byte) 2);
        this.J = new an2((byte) 2);
        this.K = new an2((byte) 2);
        this.L = new an2((byte) 2);
        this.M = new an2((byte) 2);
        this.N = new an2((byte) 2);
        this.O = new an2((byte) 2);
        this.P = new an2((byte) 2);
        j7f.h(unconfigurableExecutorService);
        this.F = unconfigurableExecutorService;
        this.Q = a;
        File file = new File(new File(context.getFilesDir(), "wearos_assets"), "streamtmp");
        file.mkdirs();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }

    @Override // rh0
    public final void a(ph0 ph0Var) {
        jrd jrdVar = this.k;
        AtomicInteger atomicInteger = this.C;
        Context context = this.h;
        if (!v()) {
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", 128).metaData;
                int i = bundle != null ? bundle.getInt("com.google.android.wearable.api.version", 0) : 0;
                if (i < 8600000) {
                    Log.w("WearableClient", "The Wear OS app is out of date. Requires API version 8600000 but found " + i);
                    Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
                    if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                        intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
                    }
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, w2e.a);
                    j7f.i(ph0Var, "Connection progress callbacks cannot be null.");
                    this.o = ph0Var;
                    jrdVar.sendMessage(jrdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                j7f.i(ph0Var, "Connection progress callbacks cannot be null.");
                this.o = ph0Var;
                jrdVar.sendMessage(jrdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(ph0Var);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof cfe ? (cfe) queryLocalInterface : new cfe(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // rh0
    public final xb4[] f() {
        return pud.a;
    }

    @Override // rh0
    public final int i() {
        return 8600000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // rh0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // rh0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.c(iBinder);
            this.H.c(iBinder);
            this.I.c(iBinder);
            this.K.c(iBinder);
            this.L.c(iBinder);
            this.M.c(iBinder);
            this.N.c(iBinder);
            this.O.c(iBinder);
            this.P.c(iBinder);
            this.J.c(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // rh0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
