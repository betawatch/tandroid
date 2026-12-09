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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xe1 extends vga {
    public static final ek6 m = new ek6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final dmd e;
    public final we1 f;
    public final nqd g;
    public final fuf h;
    public xsd i;
    public yh9 j;
    public CastDevice k;
    public awd l;

    public xe1(Context context, String str, String str2, we1 we1Var, nqd nqdVar, fuf fufVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = we1Var;
        this.g = nqdVar;
        this.h = fufVar;
        nq5 f = f();
        pjd pjdVar = new pjd(this);
        ek6 ek6Var = rkd.a;
        dmd dmdVar = null;
        if (f != null) {
            try {
                dmdVar = rkd.b(context).Z(we1Var, f, pjdVar);
            } catch (RemoteException | bn7 e) {
                rkd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", mld.class.getSimpleName());
            }
        }
        this.e = dmdVar;
    }

    public static void g(xe1 xe1Var, int i) {
        fuf fufVar = xe1Var.h;
        if (fufVar.q) {
            fufVar.q = false;
            yh9 yh9Var = fufVar.n;
            if (yh9Var != null) {
                xof xofVar = fufVar.m;
                o5f.e("Must be called from the main thread.");
                if (xofVar != null) {
                    yh9Var.i.remove(xofVar);
                }
            }
            fufVar.c.T(null);
            ao2 ao2Var = fufVar.h;
            if (ao2Var != null) {
                ao2Var.K();
                ao2Var.f = null;
            }
            ao2 ao2Var2 = fufVar.i;
            if (ao2Var2 != null) {
                ao2Var2.K();
                ao2Var2.f = null;
            }
            j37 j37Var = fufVar.p;
            if (j37Var != null) {
                j37Var.q0(null, null);
                fufVar.p.s0(new MediaMetadataCompat(new Bundle()));
                fufVar.j(0, null);
            }
            j37 j37Var2 = fufVar.p;
            if (j37Var2 != null) {
                j37Var2.o0(false);
                w27 w27Var = (w27) fufVar.p.b;
                MediaSession mediaSession = w27Var.a;
                w27Var.e.kill();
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
                w27Var.b.a.set(null);
                mediaSession.release();
                fufVar.p = null;
            }
            fufVar.n = null;
            fufVar.o = null;
            fufVar.h();
            if (i == 0) {
                fufVar.i();
            }
        }
        xsd xsdVar = xe1Var.i;
        if (xsdVar != null) {
            isb b = jsb.b();
            b.a = dl5.e;
            b.d = (char) 8403;
            xsdVar.e(1, b.a());
            xsdVar.h();
            rd6 rd6Var = cv4.Z(xsdVar.g, xsdVar.l, "castDeviceControllerListenerKey").b;
            o5f.i(rd6Var, "Key must not be null");
            xsdVar.c(rd6Var, 8415);
            xe1Var.i = null;
        }
        xe1Var.k = null;
        yh9 yh9Var2 = xe1Var.j;
        if (yh9Var2 != null) {
            yh9Var2.v(null);
            xe1Var.j = null;
        }
    }

    public static void h(xe1 xe1Var, String str, Task task) {
        ek6 ek6Var = m;
        dmd dmdVar = xe1Var.e;
        if (dmdVar == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof ap)) {
                    sld sldVar = (sld) dmdVar;
                    Parcel R = sldVar.R();
                    R.writeInt(2476);
                    sldVar.V(R, 5);
                    return;
                }
                int statusCode = ((ap) exception).getStatusCode();
                sld sldVar2 = (sld) dmdVar;
                Parcel R2 = sldVar2.R();
                R2.writeInt(statusCode);
                sldVar2.V(R2, 5);
                return;
            }
            enf enfVar = (enf) task.getResult();
            Status status = enfVar.a;
            if (!status.b()) {
                ek6Var.b("%s() -> failure result", str);
                int i = status.a;
                sld sldVar3 = (sld) dmdVar;
                Parcel R3 = sldVar3.R();
                R3.writeInt(i);
                sldVar3.V(R3, 5);
                return;
            }
            ek6Var.b("%s() -> success result", str);
            yh9 yh9Var = new yh9(new xmd());
            xe1Var.j = yh9Var;
            yh9Var.v(xe1Var.i);
            xe1Var.j.p(new xof(xe1Var, b));
            xe1Var.j.u();
            fuf fufVar = xe1Var.h;
            yh9 yh9Var2 = xe1Var.j;
            o5f.e("Must be called from the main thread.");
            fufVar.a(yh9Var2, xe1Var.k);
            us usVar = enfVar.b;
            o5f.h(usVar);
            String str2 = enfVar.c;
            String str3 = enfVar.d;
            o5f.h(str3);
            boolean z = enfVar.e;
            sld sldVar4 = (sld) dmdVar;
            Parcel R4 = sldVar4.R();
            fud.c(R4, usVar);
            R4.writeString(str2);
            R4.writeString(str3);
            R4.writeInt(z ? 1 : 0);
            sldVar4.V(R4, 4);
        } catch (RemoteException e) {
            ek6Var.a(e, "Unable to call %s on %s.", "methods", dmd.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        fod fodVar = this.a;
        ek6 ek6Var = vga.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            xsd xsdVar = this.i;
            if (xsdVar != null) {
                isb b2 = jsb.b();
                b2.a = dl5.e;
                b2.d = (char) 8403;
                xsdVar.e(1, b2.a());
                xsdVar.h();
                rd6 rd6Var = cv4.Z(xsdVar.g, xsdVar.l, "castDeviceControllerListenerKey").b;
                o5f.i(rd6Var, "Key must not be null");
                xsdVar.c(rd6Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            o5f.h(castDevice);
            Bundle bundle2 = new Bundle();
            we1 we1Var = this.f;
            ue1 ue1Var = we1Var == null ? null : we1Var.f;
            jw7 jw7Var = ue1Var != null ? ue1Var.d : null;
            boolean z2 = ue1Var != null && ue1Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", jw7Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            j37 j37Var = new j37(castDevice, new qvf(this));
            j37Var.d = bundle2;
            re1 re1Var = new re1(j37Var);
            Context context = this.c;
            int i = se1.a;
            xsd xsdVar2 = new xsd(context, re1Var);
            xsdVar2.F.add(new hjd(this));
            this.i = xsdVar2;
            td6 Z = cv4.Z(xsdVar2.g, xsdVar2.l, "castDeviceControllerListenerKey");
            jh9 jh9Var = new jh9();
            jh9Var.e = true;
            sm9 sm9Var = new sm9((Object) xsdVar2, (byte) 25);
            edf edfVar = edf.f;
            jh9Var.c = Z;
            jh9Var.a = sm9Var;
            jh9Var.b = edfVar;
            jh9Var.d = new ib4[]{isd.a};
            jh9Var.f = (short) 8428;
            xsdVar2.b(jh9Var.a());
            return;
        }
        o5f.e("Must be called from the main thread.");
        if (fodVar != null) {
            try {
                snd sndVar = (snd) fodVar;
                Parcel T = sndVar.T(sndVar.R(), 9);
                int i2 = fud.a;
                z = T.readInt() != 0;
                T.recycle();
            } catch (RemoteException e) {
                ek6Var.a(e, "Unable to call %s on %s.", "isResuming", fod.class.getSimpleName());
            }
            if (z) {
                if (fodVar != null) {
                    try {
                        snd sndVar2 = (snd) fodVar;
                        Parcel R = sndVar2.R();
                        R.writeInt(2151);
                        sndVar2.V(R, 12);
                        return;
                    } catch (RemoteException e2) {
                        ek6Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", fod.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (fodVar != null) {
                try {
                    snd sndVar3 = (snd) fodVar;
                    Parcel R2 = sndVar3.R();
                    R2.writeInt(2153);
                    sndVar3.V(R2, 15);
                    return;
                } catch (RemoteException e3) {
                    ek6Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", fod.class.getSimpleName());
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
