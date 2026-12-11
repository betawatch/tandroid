// default package

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w33 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w33(fu6 fu6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(fu6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        j33 a;
        String string;
        Bundle bundle2;
        b33 a2;
        boolean z;
        b33 b33Var;
        zp5 zp5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                v33 v33Var = new v33(2, w43.a, r43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                x33 x33Var = (x33) this.b;
                Executor executor = x33Var.g;
                if (executor == null) {
                    fx5.e("executor");
                    throw null;
                }
                n43 n43Var = x33Var.f;
                if (n43Var == null) {
                    fx5.e("callback");
                    throw null;
                }
                if (w43.b(bundle, v33Var, executor, n43Var, x33Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) w3e.a(bundle);
                boolean z2 = w43.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(x33Var, b3);
                CancellationSignal cancellationSignal = x33Var.h;
                if (i != -1) {
                    jg9 jg9Var = new jg9();
                    jg9Var.a = new a33(uoe.a(i), (byte) 2);
                    if (i == 0) {
                        jg9Var.a = new z23("activity is cancelled by the user.");
                    }
                    v43 v43Var = new v43(a2Var, jg9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!k53.a(cancellationSignal)) {
                        v43Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = x33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (k53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = x33Var.g;
                        if (executor2 != null) {
                            executor2.execute(new r33(x33Var, b3));
                            return;
                        } else {
                            fx5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : yne.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = x33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (k53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = x33Var.g;
                        if (executor3 != null) {
                            executor3.execute(new gx2((Object) x33Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            fx5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = b33.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                ih6.i("Bundle was missing exception type.");
                                return;
                            }
                            a2 = jme.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = x33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = x33Var.g;
                    if (executor4 != null) {
                        executor4.execute(new t33(x33Var, a2, b3));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                v33 v33Var2 = new v33(2, w43.a, r43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                u43 u43Var = (u43) this.b;
                if (w43.b(bundle, v33Var2, u43Var.f(), u43Var.e(), u43Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = w43.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(u43Var, b2);
                CancellationSignal cancellationSignal5 = u43Var.h;
                if (i != -1) {
                    jg9 jg9Var2 = new jg9();
                    jg9Var2.a = new xy4(uoe.a(i), (byte) 2);
                    if (i == 0) {
                        jg9Var2.a = new vy4("activity is cancelled by the user.");
                    }
                    v43 v43Var2 = new v43(a2Var2, jg9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal5)) {
                        return;
                    }
                    v43Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    qye.a(u43Var.e);
                    bz4 d = u43Var.d(fhd.f(intent2));
                    CancellationSignal cancellationSignal6 = u43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal6)) {
                        return;
                    }
                    u43Var.f().execute(new gx2(u43Var, d, b4));
                    return;
                } catch (ap e) {
                    jg9 jg9Var3 = new jg9();
                    jg9Var3.a = new xy4(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        jg9Var3.a = new vy4(e.getMessage());
                    } else if (w43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        jg9Var3.a = new zy4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = u43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal7)) {
                        return;
                    }
                    u43Var.f().execute(new gx2((Object) u43Var, (Object) jg9Var3, (byte) 17));
                    return;
                } catch (yy4 e2) {
                    CancellationSignal cancellationSignal8 = u43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal8)) {
                        return;
                    }
                    u43Var.f().execute(new t43(u43Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    xy4 xy4Var = new xy4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = u43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal9)) {
                        return;
                    }
                    u43Var.f().execute(new gx2((Object) u43Var, (Object) xy4Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                v33 v33Var3 = new v33(2, w43.a, r43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                b53 b53Var = (b53) this.b;
                Executor executor5 = b53Var.g;
                if (executor5 == null) {
                    fx5.e("executor");
                    throw null;
                }
                n43 n43Var2 = b53Var.f;
                if (n43Var2 == null) {
                    fx5.e("callback");
                    throw null;
                }
                if (w43.b(bundle, v33Var3, executor5, n43Var2, b53Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = w43.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) b53Var, (byte) 3);
                CancellationSignal cancellationSignal10 = b53Var.h;
                if (i != -1) {
                    jg9 jg9Var4 = new jg9();
                    jg9Var4.a = new a33(uoe.a(i), (byte) 2);
                    if (i == 0) {
                        jg9Var4.a = new z23("activity is cancelled by the user.");
                    }
                    v43 v43Var3 = new v43(a2Var3, jg9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!k53.a(cancellationSignal10)) {
                        v43Var3.invoke();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
                byte[] byteArrayExtra = intent3 != null ? intent3.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA") : null;
                if (byteArrayExtra == null) {
                    k53 k53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = b53Var.h;
                    k53Var.getClass();
                    if (k53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = b53Var.g;
                    if (executor6 != null) {
                        executor6.execute(new z43(b53Var, b3));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                }
                u59 u59Var = (u59) j7f.a(byteArrayExtra, u59.CREATOR);
                u59Var.getClass();
                LinkedHashMap linkedHashMap = v59.a;
                j60 j60Var = u59Var.d;
                Object obj = j60Var;
                if (j60Var == null) {
                    i60 i60Var = u59Var.e;
                    obj = i60Var;
                    if (i60Var == null) {
                        k60 k60Var = u59Var.f;
                        obj = k60Var;
                        if (k60Var == null) {
                            xpb.d("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof k60) {
                    k60 k60Var2 = (k60) obj;
                    z64 z64Var = k60Var2.a;
                    z64Var.getClass();
                    i1 i1Var = (i1) v59.a.get(z64Var);
                    String str = k60Var2.b;
                    b33Var = i1Var == null ? new y33(new i1((byte) 26), j10.i("unknown fido gms exception - ", str)) : (z64Var != z64.x || str == null || mlb.f(0, 2, str, "Unable to get sync account") < 0) ? new y33(i1Var, str) : new z23("Passkey registration was cancelled by the user.");
                } else {
                    b33Var = null;
                }
                if (b33Var != null) {
                    CancellationSignal cancellationSignal12 = b53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = b53Var.g;
                    if (executor7 != null) {
                        executor7.execute(new a53(b53Var, b33Var, b3));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                }
                try {
                    a43 e3 = b53.e(u59Var);
                    CancellationSignal cancellationSignal13 = b53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = b53Var.g;
                    if (executor8 != null) {
                        executor8.execute(new gx2((Object) b53Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = b53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = b53Var.g;
                    if (executor9 != null) {
                        executor9.execute(new x43(b53Var, e4, b));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = b53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = b53Var.g;
                    if (executor10 != null) {
                        executor10.execute(new y43(b53Var, th2, b));
                        return;
                    } else {
                        fx5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                v33 v33Var4 = new v33(2, w43.a, r43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                h53 h53Var = (h53) this.b;
                Executor executor11 = h53Var.g;
                if (executor11 == null) {
                    fx5.e("executor");
                    throw null;
                }
                n43 n43Var3 = h53Var.f;
                if (n43Var3 == null) {
                    fx5.e("callback");
                    throw null;
                }
                if (w43.b(bundle, v33Var4, executor11, n43Var3, h53Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) w3e.a(bundle);
                Executor executor12 = h53Var.g;
                if (executor12 == null) {
                    fx5.e("executor");
                    throw null;
                }
                n43 n43Var4 = h53Var.f;
                if (n43Var4 != null) {
                    t6f.a(i7, i, intent4, executor12, n43Var4, h53Var.h);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                v33 v33Var5 = new v33(2, w43.a, r43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                wy4 wy4Var = (wy4) this.b;
                Executor executor13 = wy4Var.g;
                if (executor13 == null) {
                    fx5.e("executor");
                    throw null;
                }
                n43 n43Var5 = wy4Var.f;
                if (n43Var5 == null) {
                    fx5.e("callback");
                    throw null;
                }
                if (w43.b(bundle, v33Var5, executor13, n43Var5, wy4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) w3e.a(bundle);
                Executor executor14 = wy4Var.g;
                if (executor14 == null) {
                    fx5.e("executor");
                    throw null;
                }
                n43 n43Var6 = wy4Var.f;
                if (n43Var6 != null) {
                    t6f.a(i8, i, intent5, executor14, n43Var6, wy4Var.h);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                fu6 fu6Var = (fu6) ((WeakReference) this.b).get();
                if (fu6Var == null || bundle == null) {
                    return;
                }
                synchronized (fu6Var.b) {
                    v27 v27Var = fu6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = l27.b;
                    if (binder == null) {
                        zp5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof zp5)) {
                            xp5 xp5Var = new xp5();
                            xp5Var.a = binder;
                            zp5Var = xp5Var;
                        } else {
                            zp5Var = (zp5) queryLocalInterface;
                        }
                    }
                    v27Var.b(zp5Var);
                    fu6Var.e.c(m58.b(bundle));
                    ArrayList arrayList = fu6Var.c;
                    if (fu6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                fu6Var.d.put(null, new cu6());
                                throw null;
                            }
                            odc.d();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w33(w43 w43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = w43Var;
    }
}
