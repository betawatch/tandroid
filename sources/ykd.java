// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ykd implements mh9, xmd, rd6, OnCompleteListener, uha {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ykd(zd4 zd4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    @Override // uha
    public final /* bridge */ /* synthetic */ void a(nga ngaVar, int i) {
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5f.a(r5fVar, i);
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                g98 g98Var = (g98) obj3;
                kjd kjdVar = (kjd) obj;
                Bundle B = kjdVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                bjd bjdVar = new bjd((TaskCompletionSource) obj2, b2);
                try {
                    jqf jqfVar = (jqf) kjdVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = qud.a;
                    obtain.writeInt(1);
                    g98Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bjdVar);
                    try {
                        jqfVar.a.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    bjdVar.R(Status.h, null);
                    return;
                }
            case 1:
            case 3:
            case 4:
            default:
                dx5 dx5Var = new dx5((TaskCompletionSource) obj2, (byte) 1);
                yo5 yo5Var = (yo5) ((or5) obj).k();
                hp hpVar = new hp(new bs2(-1, -1, 0, true), false);
                hpVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = gud.a;
                obtain2.writeStrongBinder(dx5Var);
                gud.b(obtain2, (GetCredentialRequest) obj3);
                gud.b(obtain2, hpVar);
                ((wo5) yo5Var).a(obtain2, 1);
                return;
            case 2:
                ngf ngfVar = (ngf) ((g1e) obj).k();
                xxd xxdVar = new xxd((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = ngfVar.R();
                int i3 = hud.a;
                R.writeInt(1);
                ((ij6) obj3).writeToParcel(R, 0);
                hud.c(R, xxdVar);
                R.writeString(null);
                ngfVar.V(R, 63);
                return;
            case 5:
                p5f p5fVar = new p5f((TaskCompletionSource) obj2, (byte) 0);
                eld eldVar = (eld) ((sif) obj).k();
                Parcel R2 = eldVar.R();
                ztd.d(R2, p5fVar);
                R2.writeStringArray((String[]) obj3);
                eldVar.W(R2, 5);
                return;
            case 6:
                f0f f0fVar = new f0f((TaskCompletionSource) obj2, b3);
                ece eceVar = (ece) ((ndf) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = oud.a;
                obtain3.writeStrongBinder(f0fVar);
                obtain3.writeInt(1);
                ((bv5) obj3).writeToParcel(obtain3, 0);
                eceVar.a(obtain3, 1);
                return;
        }
    }

    @Override // uha
    public final void b(nga ngaVar) {
        dk6 dk6Var = r5f.j;
        dk6Var.b("onSessionStarting", new Object[0]);
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        if (r5fVar.g != null) {
            Log.w(dk6Var.a, dk6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        r5fVar.d();
        sdf sdfVar = r5fVar.c;
        aaf aafVar = r5fVar.g;
        lhf b = sdfVar.b(aafVar);
        if (aafVar.j == 1) {
            zgf m = ahf.m(b.d());
            m.c();
            ahf.r((ahf) m.b, 17);
            b.e((ahf) m.a());
        }
        r5fVar.a.a((nhf) b.a(), ru7.x3);
    }

    @Override // rd6
    public final void c(Object obj) {
        qd6 qd6Var;
        ny nyVar = ((tzd) this.b).b;
        synchronized (nyVar) {
            nyVar.b = false;
            qd6Var = ((sd6) nyVar.c).b;
        }
        if (qd6Var != null) {
            ((zd4) nyVar.d).c(qd6Var, 2441);
        }
    }

    @Override // uha
    public final void d(nga ngaVar, int i) {
        r5f.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5fVar.c();
        f5f.h(r5fVar.g);
        r5fVar.a.a(r5fVar.c.a(r5fVar.g, i), ru7.B3);
        r5f.b(r5fVar);
        r5fVar.e.removeCallbacks(r5fVar.d);
    }

    @Override // uha
    public final /* synthetic */ void e(nga ngaVar) {
        ((r5f) this.b).h = (we1) ngaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[LOOP:0: B:8:0x0033->B:10:0x0039, LOOP_END] */
    @Override // xmd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(String str, long j, int i, imd imdVar, long j2, long j3) {
        int i2;
        Iterator it;
        erd erdVar = (erd) this.b;
        try {
            i2 = i;
            try {
                erdVar.a(new nqd(new Status(i2, null, null, null), (byte) 2));
            } catch (IllegalStateException e) {
                e = e;
                dk6 dk6Var = ph9.k;
                Log.e(dk6Var.a, dk6Var.d("Result already set when calling onRequestCompleted", new Object[0]), e);
                it = erdVar.q.i.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (IllegalStateException e2) {
            e = e2;
            i2 = i;
        }
        it = erdVar.q.i.iterator();
        while (it.hasNext()) {
            ((oh9) it.next()).h(str, j, i2, j2, j3);
            i2 = i;
        }
    }

    @Override // uha
    public final void i(nga ngaVar, boolean z) {
        r5f.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5fVar.c();
        f5f.h(r5fVar.g);
        lhf b = r5fVar.c.b(r5fVar.g);
        zgf m = ahf.m(b.d());
        m.c();
        ahf.p((ahf) m.b, z);
        b.c();
        nhf.p((nhf) b.b, (ahf) m.a());
        r5fVar.a.a((nhf) b.a(), ru7.D3);
        r5f.b(r5fVar);
        r5fVar.e();
    }

    @Override // uha
    public final /* bridge */ /* synthetic */ void j(nga ngaVar, int i) {
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5f.a(r5fVar, i);
    }

    @Override // uha
    public final /* bridge */ /* synthetic */ void k(nga ngaVar, int i) {
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5f.a(r5fVar, i);
    }

    @Override // xmd
    public final void l(String str, long j, long j2, long j3) {
        erd erdVar = (erd) this.b;
        try {
            erdVar.a(new nqd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            dk6 dk6Var = ph9.k;
            Log.e(dk6Var.a, dk6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = erdVar.q.i.iterator();
        while (it.hasNext()) {
            ((oh9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // uha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(nga ngaVar, String str) {
        aaf aafVar;
        dk6 dk6Var = r5f.j;
        boolean z = false;
        dk6Var.b("onSessionResuming with sessionId = %s", str);
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        SharedPreferences sharedPreferences = r5fVar.f;
        boolean g = r5fVar.g(str);
        fkd fkdVar = r5fVar.b;
        if (g) {
            dk6Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            f5f.h(r5fVar.g);
        } else {
            if (sharedPreferences == null) {
                dk6 dk6Var2 = aaf.k;
            } else {
                aafVar = new aaf(fkdVar);
                aafVar.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    aafVar.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        aafVar.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            aafVar.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                aafVar.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    aafVar.f = sharedPreferences.getString("receiver_session_id", "");
                                    aafVar.g = sharedPreferences.getInt("device_capabilities", 0);
                                    aafVar.h = sharedPreferences.getString("device_model_name", "");
                                    aafVar.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    r5fVar.g = aafVar;
                                    if (r5fVar.g(str)) {
                                        dk6Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        aaf aafVar2 = new aaf(fkdVar);
                                        aaf.l++;
                                        r5fVar.g = aafVar2;
                                        we1 we1Var = r5fVar.h;
                                        if (we1Var != null && we1Var.g.f) {
                                            z = true;
                                        }
                                        aafVar2.i = z;
                                        dk6 dk6Var3 = se1.l;
                                        f5f.e("Must be called from the main thread.");
                                        se1 se1Var = se1.n;
                                        f5f.h(se1Var);
                                        f5f.e("Must be called from the main thread.");
                                        aafVar2.b = se1Var.e.a;
                                        aaf aafVar3 = r5fVar.g;
                                        f5f.h(aafVar3);
                                        aafVar3.f = str;
                                    } else {
                                        dk6Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        f5f.h(r5fVar.g);
                                        aaf.l = r5fVar.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            aafVar = null;
            r5fVar.g = aafVar;
            if (r5fVar.g(str)) {
            }
        }
        f5f.h(r5fVar.g);
        lhf b = r5fVar.c.b(r5fVar.g);
        zgf m = ahf.m(b.d());
        m.c();
        ahf.r((ahf) m.b, 10);
        b.e((ahf) m.a());
        zgf m2 = ahf.m(b.d());
        m2.c();
        ahf.p((ahf) m2.b, true);
        b.c();
        nhf.p((nhf) b.b, (ahf) m2.a());
        r5fVar.a.a((nhf) b.a(), ru7.C3);
    }

    @Override // uha
    public final void o(nga ngaVar, String str) {
        r5f.j.b("onSessionStarted with sessionId = %s", str);
        r5f r5fVar = (r5f) this.b;
        r5fVar.h = (we1) ngaVar;
        r5fVar.c();
        aaf aafVar = r5fVar.g;
        aafVar.f = str;
        r5fVar.a.a((nhf) r5fVar.c.b(aafVar).a(), ru7.y3);
        r5f.b(r5fVar);
        r5fVar.e();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                we1.h((we1) ((hjd) obj).c, "joinApplication", task);
                break;
        }
    }

    public /* synthetic */ ykd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
