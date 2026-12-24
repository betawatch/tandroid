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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xcf extends yb5 {
    public final ExecutorService F;
    public final hee G;
    public final hee H;
    public final hee I;
    public final hee J;
    public final hee K;
    public final hee L;
    public final hee M;
    public final hee N;
    public final hee O;
    public final hee P;
    public final hef Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xcf(am4 am4Var, ec5 ec5Var, fc5 fc5Var, Context context, Looper looper) {
        super(14, am4Var, ec5Var, fc5Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        hef a = hef.a(context);
        this.G = new hee((byte) 2);
        this.H = new hee((byte) 2);
        this.I = new hee((byte) 2);
        this.J = new hee((byte) 2);
        this.K = new hee((byte) 2);
        this.L = new hee((byte) 2);
        this.M = new hee((byte) 2);
        this.N = new hee((byte) 2);
        this.O = new hee((byte) 2);
        this.P = new hee((byte) 2);
        zkf.h(unconfigurableExecutorService);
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

    @Override // dj0
    public final void a(bj0 bj0Var) {
        i4e i4eVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, wfe.a);
                    zkf.i(bj0Var, "Connection progress callbacks cannot be null.");
                    this.o = bj0Var;
                    i4eVar.sendMessage(i4eVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                zkf.i(bj0Var, "Connection progress callbacks cannot be null.");
                this.o = bj0Var;
                i4eVar.sendMessage(i4eVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(bj0Var);
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof bse ? (bse) queryLocalInterface : new bse(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // dj0
    public final pg4[] f() {
        return fae.a;
    }

    @Override // dj0
    public final int i() {
        return 8600000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // dj0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // dj0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.l(iBinder);
            this.H.l(iBinder);
            this.I.l(iBinder);
            this.K.l(iBinder);
            this.L.l(iBinder);
            this.M.l(iBinder);
            this.N.l(iBinder);
            this.O.l(iBinder);
            this.P.l(iBinder);
            this.J.l(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // dj0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
