// default package

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Field;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class we1 extends zja {
    public static final ql6 m = new ql6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final krd e;
    public final ve1 f;
    public final vvd g;
    public final mzf h;
    public fyd i;
    public sk9 j;
    public CastDevice k;
    public rdd l;

    public we1(Context context, String str, String str2, ve1 ve1Var, vvd vvdVar, mzf mzfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ve1Var;
        this.g = vvdVar;
        this.h = mzfVar;
        xr5 f = f();
        wod wodVar = new wod(this);
        ql6 ql6Var = ypd.a;
        krd krdVar = null;
        if (f != null) {
            try {
                krdVar = ypd.b(context).Z(ve1Var, f, wodVar);
            } catch (RemoteException | to7 e) {
                ypd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", tqd.class.getSimpleName());
            }
        }
        this.e = krdVar;
    }

    public static void g(we1 we1Var, int i) {
        mzf mzfVar = we1Var.h;
        if (mzfVar.q) {
            mzfVar.q = false;
            sk9 sk9Var = mzfVar.n;
            if (sk9Var != null) {
                euf eufVar = mzfVar.m;
                saf.e("Must be called from the main thread.");
                if (eufVar != null) {
                    sk9Var.i.remove(eufVar);
                }
            }
            mzfVar.c.T(null);
            ko2 ko2Var = mzfVar.h;
            if (ko2Var != null) {
                ko2Var.I();
                ko2Var.f = null;
            }
            ko2 ko2Var2 = mzfVar.i;
            if (ko2Var2 != null) {
                ko2Var2.I();
                ko2Var2.f = null;
            }
            b57 b57Var = mzfVar.p;
            if (b57Var != null) {
                b57Var.p0(null, null);
                mzfVar.p.r0(new MediaMetadataCompat(new Bundle()));
                mzfVar.j(0, null);
            }
            b57 b57Var2 = mzfVar.p;
            if (b57Var2 != null) {
                b57Var2.n0(false);
                o47 o47Var = (o47) mzfVar.p.b;
                MediaSession mediaSession = o47Var.a;
                o47Var.e.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
                    }
                }
                mediaSession.setCallback(null);
                o47Var.b.a.set(null);
                mediaSession.release();
                mzfVar.p = null;
            }
            mzfVar.n = null;
            mzfVar.o = null;
            mzfVar.h();
            if (i == 0) {
                mzfVar.i();
            }
        }
        fyd fydVar = we1Var.i;
        if (fydVar != null) {
            kwb b = lwb.b();
            b.a = nm5.e;
            b.d = (char) 8403;
            fydVar.e(1, b.a());
            fydVar.h();
            df6 df6Var = zd3.B0(fydVar.g, fydVar.l, "castDeviceControllerListenerKey").b;
            saf.i(df6Var, "Key must not be null");
            fydVar.c(df6Var, 8415);
            we1Var.i = null;
        }
        we1Var.k = null;
        sk9 sk9Var2 = we1Var.j;
        if (sk9Var2 != null) {
            sk9Var2.v(null);
            we1Var.j = null;
        }
    }

    public static void h(we1 we1Var, String str, Task task) {
        ql6 ql6Var = m;
        krd krdVar = we1Var.e;
        if (krdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof bp)) {
                    zqd zqdVar = (zqd) krdVar;
                    Parcel R = zqdVar.R();
                    R.writeInt(2476);
                    zqdVar.V(R, 5);
                    return;
                }
                int statusCode = ((bp) exception).getStatusCode();
                zqd zqdVar2 = (zqd) krdVar;
                Parcel R2 = zqdVar2.R();
                R2.writeInt(statusCode);
                zqdVar2.V(R2, 5);
                return;
            }
            lsf lsfVar = (lsf) task.getResult();
            Status status = lsfVar.a;
            if (!status.b()) {
                ql6Var.b("%s() -> failure result", str);
                int i = status.a;
                zqd zqdVar3 = (zqd) krdVar;
                Parcel R3 = zqdVar3.R();
                R3.writeInt(i);
                zqdVar3.V(R3, 5);
                return;
            }
            ql6Var.b("%s() -> success result", str);
            sk9 sk9Var = new sk9(new esd());
            we1Var.j = sk9Var;
            sk9Var.v(we1Var.i);
            we1Var.j.p(new euf(we1Var, b));
            we1Var.j.u();
            mzf mzfVar = we1Var.h;
            sk9 sk9Var2 = we1Var.j;
            saf.e("Must be called from the main thread.");
            mzfVar.a(sk9Var2, we1Var.k);
            vs vsVar = lsfVar.b;
            saf.h(vsVar);
            String str2 = lsfVar.c;
            String str3 = lsfVar.d;
            saf.h(str3);
            boolean z = lsfVar.e;
            zqd zqdVar4 = (zqd) krdVar;
            Parcel R4 = zqdVar4.R();
            ozd.c(R4, vsVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            zqdVar4.V(R4, 4);
        } catch (RemoteException e) {
            ql6Var.a(e, "Unable to call %s on %s.", "methods", krd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        mtd mtdVar = this.a;
        ql6 ql6Var = zja.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            fyd fydVar = this.i;
            if (fydVar != null) {
                kwb b2 = lwb.b();
                b2.a = nm5.e;
                b2.d = (char) 8403;
                fydVar.e(1, b2.a());
                fydVar.h();
                df6 df6Var = zd3.B0(fydVar.g, fydVar.l, "castDeviceControllerListenerKey").b;
                saf.i(df6Var, "Key must not be null");
                fydVar.c(df6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            saf.h(castDevice);
            Bundle bundle2 = new Bundle();
            ve1 ve1Var = this.f;
            te1 te1Var = ve1Var == null ? null : ve1Var.f;
            dy7 dy7Var = te1Var != null ? te1Var.d : null;
            boolean z2 = te1Var != null && te1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", dy7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            b57 b57Var = new b57(castDevice, new w0g(this));
            b57Var.d = bundle2;
            qe1 qe1Var = new qe1(b57Var);
            Context context = this.c;
            int i = re1.a;
            fyd fydVar2 = new fyd(context, qe1Var);
            fydVar2.F.add(new ood(this));
            this.i = fydVar2;
            ff6 B0 = zd3.B0(fydVar2.g, fydVar2.l, "castDeviceControllerListenerKey");
            dk9 dk9Var = new dk9();
            dk9Var.e = true;
            oq9 oq9Var = new oq9((Object) fydVar2, (byte) 20);
            lif lifVar = lif.f;
            dk9Var.c = B0;
            dk9Var.a = oq9Var;
            dk9Var.b = lifVar;
            dk9Var.d = new vb4[]{pxd.a};
            dk9Var.f = (short) 8428;
            fydVar2.b(dk9Var.a());
            return;
        }
        saf.e("Must be called from the main thread.");
        if (mtdVar != null) {
            try {
                zsd zsdVar = (zsd) mtdVar;
                Parcel T = zsdVar.T(zsdVar.R(), 9);
                int i2 = ozd.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ql6Var.a(e, "Unable to call %s on %s.", "isResuming", mtd.class.getSimpleName());
            }
            if (z) {
                if (mtdVar != null) {
                    try {
                        zsd zsdVar2 = (zsd) mtdVar;
                        Parcel R = zsdVar2.R();
                        R.writeInt(2151);
                        zsdVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ql6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", mtd.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (mtdVar != null) {
                try {
                    zsd zsdVar3 = (zsd) mtdVar;
                    Parcel R2 = zsdVar3.R();
                    R2.writeInt(2153);
                    zsdVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ql6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", mtd.class.getSimpleName());
                    return;
                }
            }
            return;
        }
        z = false;
        if (z) {
        }
    }
}
