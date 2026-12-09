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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class y33 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y33(ru6 ru6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(ru6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        l33 a;
        String string;
        Bundle bundle2;
        d33 a2;
        boolean z;
        d33 d33Var;
        aq5 aq5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                x33 x33Var = new x33(2, y43.a, t43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                z33 z33Var = (z33) this.b;
                Executor executor = z33Var.g;
                if (executor == null) {
                    hx5.e("executor");
                    throw null;
                }
                p43 p43Var = z33Var.f;
                if (p43Var == null) {
                    hx5.e("callback");
                    throw null;
                }
                if (y43.b(bundle, x33Var, executor, p43Var, z33Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) d4e.a(bundle);
                boolean z2 = y43.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(z33Var, b3);
                CancellationSignal cancellationSignal = z33Var.h;
                if (i != -1) {
                    sg9 sg9Var = new sg9();
                    sg9Var.a = new c33(cpe.a(i), (byte) 2);
                    if (i == 0) {
                        sg9Var.a = new b33("activity is cancelled by the user.");
                    }
                    x43 x43Var = new x43(a2Var, sg9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m53.a(cancellationSignal)) {
                        x43Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = z33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (m53.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = z33Var.g;
                        if (executor2 != null) {
                            executor2.execute(new t33(z33Var, b3));
                            return;
                        } else {
                            hx5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : goe.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = z33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (m53.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = z33Var.g;
                        if (executor3 != null) {
                            executor3.execute(new ix2((Object) z33Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            hx5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = d33.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                jh6.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = rme.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = z33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = z33Var.g;
                    if (executor4 != null) {
                        executor4.execute(new v33(z33Var, a2, b3));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                x33 x33Var2 = new x33(2, y43.a, t43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                w43 w43Var = (w43) this.b;
                if (y43.b(bundle, x33Var2, w43Var.f(), w43Var.e(), w43Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = y43.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(w43Var, b2);
                CancellationSignal cancellationSignal5 = w43Var.h;
                if (i != -1) {
                    sg9 sg9Var2 = new sg9();
                    sg9Var2.a = new zy4(cpe.a(i), (byte) 2);
                    if (i == 0) {
                        sg9Var2.a = new xy4("activity is cancelled by the user.");
                    }
                    x43 x43Var2 = new x43(a2Var2, sg9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal5)) {
                        return;
                    }
                    x43Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    zye.a(w43Var.e);
                    dz4 d = w43Var.d(nhd.f(intent2));
                    CancellationSignal cancellationSignal6 = w43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal6)) {
                        return;
                    }
                    w43Var.f().execute(new ix2(w43Var, d, b4));
                    return;
                } catch (ap e) {
                    sg9 sg9Var3 = new sg9();
                    sg9Var3.a = new zy4(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        sg9Var3.a = new xy4(e.getMessage());
                    } else if (y43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        sg9Var3.a = new bz4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = w43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal7)) {
                        return;
                    }
                    w43Var.f().execute(new ix2((Object) w43Var, (Object) sg9Var3, (byte) 17));
                    return;
                } catch (az4 e2) {
                    CancellationSignal cancellationSignal8 = w43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal8)) {
                        return;
                    }
                    w43Var.f().execute(new v43(w43Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    zy4 zy4Var = new zy4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = w43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal9)) {
                        return;
                    }
                    w43Var.f().execute(new ix2((Object) w43Var, (Object) zy4Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                x33 x33Var3 = new x33(2, y43.a, t43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                d53 d53Var = (d53) this.b;
                Executor executor5 = d53Var.g;
                if (executor5 == null) {
                    hx5.e("executor");
                    throw null;
                }
                p43 p43Var2 = d53Var.f;
                if (p43Var2 == null) {
                    hx5.e("callback");
                    throw null;
                }
                if (y43.b(bundle, x33Var3, executor5, p43Var2, d53Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = y43.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) d53Var, (byte) 3);
                CancellationSignal cancellationSignal10 = d53Var.h;
                if (i != -1) {
                    sg9 sg9Var4 = new sg9();
                    sg9Var4.a = new c33(cpe.a(i), (byte) 2);
                    if (i == 0) {
                        sg9Var4.a = new b33("activity is cancelled by the user.");
                    }
                    x43 x43Var3 = new x43(a2Var3, sg9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m53.a(cancellationSignal10)) {
                        x43Var3.invoke();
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
                    m53 m53Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = d53Var.h;
                    m53Var.getClass();
                    if (m53.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = d53Var.g;
                    if (executor6 != null) {
                        executor6.execute(new b53(d53Var, b3));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                }
                e69 e69Var = (e69) s7f.a(byteArrayExtra, e69.CREATOR);
                e69Var.getClass();
                LinkedHashMap linkedHashMap = f69.a;
                j60 j60Var = e69Var.d;
                Object obj = j60Var;
                if (j60Var == null) {
                    i60 i60Var = e69Var.e;
                    obj = i60Var;
                    if (i60Var == null) {
                        k60 k60Var = e69Var.f;
                        obj = k60Var;
                        if (k60Var == null) {
                            bqb.d("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof k60) {
                    k60 k60Var2 = (k60) obj;
                    a74 a74Var = k60Var2.a;
                    a74Var.getClass();
                    i1 i1Var = (i1) f69.a.get(a74Var);
                    String str = k60Var2.b;
                    d33Var = i1Var == null ? new a43(new i1((byte) 26), k10.i("unknown fido gms exception - ", str)) : (a74Var != a74.x || str == null || rlb.f(0, 2, str, "Unable to get sync account") < 0) ? new a43(i1Var, str) : new b33("Passkey registration was cancelled by the user.");
                } else {
                    d33Var = null;
                }
                if (d33Var != null) {
                    CancellationSignal cancellationSignal12 = d53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = d53Var.g;
                    if (executor7 != null) {
                        executor7.execute(new c53(d53Var, d33Var, b3));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                }
                try {
                    c43 e3 = d53.e(e69Var);
                    CancellationSignal cancellationSignal13 = d53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = d53Var.g;
                    if (executor8 != null) {
                        executor8.execute(new ix2((Object) d53Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = d53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = d53Var.g;
                    if (executor9 != null) {
                        executor9.execute(new z43(d53Var, e4, b));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = d53Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m53.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = d53Var.g;
                    if (executor10 != null) {
                        executor10.execute(new a53(d53Var, th2, b));
                        return;
                    } else {
                        hx5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                x33 x33Var4 = new x33(2, y43.a, t43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                j53 j53Var = (j53) this.b;
                Executor executor11 = j53Var.g;
                if (executor11 == null) {
                    hx5.e("executor");
                    throw null;
                }
                p43 p43Var3 = j53Var.f;
                if (p43Var3 == null) {
                    hx5.e("callback");
                    throw null;
                }
                if (y43.b(bundle, x33Var4, executor11, p43Var3, j53Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) d4e.a(bundle);
                Executor executor12 = j53Var.g;
                if (executor12 == null) {
                    hx5.e("executor");
                    throw null;
                }
                p43 p43Var4 = j53Var.f;
                if (p43Var4 != null) {
                    c7f.a(i7, i, intent4, executor12, p43Var4, j53Var.h);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                x33 x33Var5 = new x33(2, y43.a, t43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                yy4 yy4Var = (yy4) this.b;
                Executor executor13 = yy4Var.g;
                if (executor13 == null) {
                    hx5.e("executor");
                    throw null;
                }
                p43 p43Var5 = yy4Var.f;
                if (p43Var5 == null) {
                    hx5.e("callback");
                    throw null;
                }
                if (y43.b(bundle, x33Var5, executor13, p43Var5, yy4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) d4e.a(bundle);
                Executor executor14 = yy4Var.g;
                if (executor14 == null) {
                    hx5.e("executor");
                    throw null;
                }
                p43 p43Var6 = yy4Var.f;
                if (p43Var6 != null) {
                    c7f.a(i8, i, intent5, executor14, p43Var6, yy4Var.h);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                ru6 ru6Var = (ru6) ((WeakReference) this.b).get();
                if (ru6Var == null || bundle == null) {
                    return;
                }
                synchronized (ru6Var.b) {
                    h37 h37Var = ru6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = x27.b;
                    if (binder == null) {
                        aq5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof aq5)) {
                            yp5 yp5Var = new yp5();
                            yp5Var.a = binder;
                            aq5Var = yp5Var;
                        } else {
                            aq5Var = (aq5) queryLocalInterface;
                        }
                    }
                    h37Var.b(aq5Var);
                    ru6Var.e.c(x58.b(bundle));
                    ArrayList arrayList = ru6Var.c;
                    if (ru6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                ru6Var.d.put(null, new ou6());
                                throw null;
                            }
                            ffc.d();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y33(y43 y43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = y43Var;
    }
}
