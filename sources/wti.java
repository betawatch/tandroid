// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wti extends a35 {
    public static final dg6 X = new dg6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public kt F;
    public final CastDevice G;
    public final sui H;
    public final HashMap I;
    public final Bundle J;
    public fti K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public ong Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public wti(Context context, Looper looper, ee4 ee4Var, CastDevice castDevice, sui suiVar, Bundle bundle, g35 g35Var, h35 h35Var) {
        super(10, ee4Var, g35Var, h35Var, context, looper);
        this.G = castDevice;
        this.H = suiVar;
        this.J = bundle;
        this.I = new HashMap();
        new AtomicLong(0L);
        this.W = new HashMap();
        this.R = -1;
        this.S = -1;
        this.F = null;
        this.L = null;
        this.P = 0.0d;
        E();
        this.M = false;
        this.Q = null;
        E();
    }

    public final void B() {
        X.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.I) {
            this.I.clear();
        }
    }

    public final void C(int i, long j) {
        di0 di0Var;
        synchronized (this.W) {
            di0Var = (di0) this.W.remove(Long.valueOf(j));
        }
        if (di0Var != null) {
            di0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        c7i.i(castDevice, "device should not be null");
        if (castDevice.d(2048) || !castDevice.d(4) || castDevice.d(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.e);
    }

    @Override // ai0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return queryLocalInterface instanceof jkg ? (jkg) queryLocalInterface : new jkg(iBinder);
    }

    @Override // ai0
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        dg6 dg6Var = X;
        dg6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        fti ftiVar = this.K;
        wti wtiVar = null;
        this.K = null;
        if (ftiVar != null) {
            wti wtiVar2 = (wti) ftiVar.c.getAndSet(null);
            if (wtiVar2 != null) {
                wtiVar2.R = -1;
                wtiVar2.S = -1;
                wtiVar2.F = null;
                wtiVar2.L = null;
                wtiVar2.P = 0.0d;
                wtiVar2.E();
                wtiVar2.M = false;
                wtiVar2.Q = null;
                wtiVar = wtiVar2;
            }
            if (wtiVar != null) {
                B();
                try {
                    try {
                        ((jkg) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    dg6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        dg6Var.b("already disposed, so short-circuiting", new Object[0]);
    }

    @Override // ai0
    public final Bundle g() {
        Bundle bundle = this.V;
        if (bundle == null) {
            return null;
        }
        this.V = null;
        return bundle;
    }

    @Override // ai0
    public final Bundle h() {
        Bundle bundle = new Bundle();
        X.b("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.T, this.U);
        CastDevice castDevice = this.G;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", 0L);
        Bundle bundle2 = this.J;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        fti ftiVar = new fti(this);
        this.K = ftiVar;
        bundle.putParcelable("listener", new BinderWrapper(ftiVar));
        String str = this.T;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.U;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override // ai0
    public final int i() {
        return 12800000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // ai0
    public final void s(ks2 ks2Var) {
        super.s(ks2Var);
        B();
    }

    @Override // ai0
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        X.b("in onPostInitHandler; statusCode=%d", Integer.valueOf(i));
        if (i == 0 || i == 2300) {
            this.N = true;
            this.O = true;
        }
        if (i == 2300) {
            Bundle bundle2 = new Bundle();
            this.V = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }
}
