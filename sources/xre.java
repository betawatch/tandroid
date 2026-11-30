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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xre extends a15 {
    public final ExecutorService F;
    public final ib4 G;
    public final ib4 H;
    public final ib4 I;
    public final ib4 J;
    public final ib4 K;
    public final ib4 L;
    public final ib4 M;
    public final ib4 N;
    public final ib4 O;
    public final ib4 P;
    public final hte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xre(h15 h15Var, i15 i15Var, f0c f0cVar, Context context, Looper looper) {
        super(14, h15Var, i15Var, f0cVar, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        hte a = hte.a(context);
        this.G = new ib4((byte) 1);
        this.H = new ib4((byte) 1);
        this.I = new ib4((byte) 1);
        this.J = new ib4((byte) 1);
        this.K = new ib4((byte) 1);
        this.L = new ib4((byte) 1);
        this.M = new ib4((byte) 1);
        this.N = new ib4((byte) 1);
        this.O = new ib4((byte) 1);
        this.P = new ib4((byte) 1);
        vye.h(unconfigurableExecutorService);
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

    @Override // hg0
    public final void a(fg0 fg0Var) {
        fjd fjdVar = this.k;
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
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, sud.a);
                    vye.i(fg0Var, "Connection progress callbacks cannot be null.");
                    this.o = fg0Var;
                    fjdVar.sendMessage(fjdVar.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                vye.i(fg0Var, "Connection progress callbacks cannot be null.");
                this.o = fg0Var;
                fjdVar.sendMessage(fjdVar.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(fg0Var);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof y6e ? (y6e) queryLocalInterface : new y6e(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // hg0
    public final j94[] f() {
        return emd.a;
    }

    @Override // hg0
    public final int i() {
        return 8600000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // hg0
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // hg0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.a(iBinder);
            this.H.a(iBinder);
            this.I.a(iBinder);
            this.K.a(iBinder);
            this.L.a(iBinder);
            this.M.a(iBinder);
            this.N.a(iBinder);
            this.O.a(iBinder);
            this.P.a(iBinder);
            this.J.a(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // hg0
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
