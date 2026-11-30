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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z13 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z13(bq6 bq6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(bq6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        m13 a;
        String string;
        Bundle bundle2;
        f13 a2;
        boolean z;
        f13 f13Var;
        ml5 ml5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                y13 y13Var = new y13(2, z23.a, u23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                a23 a23Var = (a23) this.b;
                Executor executor = a23Var.g;
                if (executor == null) {
                    us5.e("executor");
                    throw null;
                }
                q23 q23Var = a23Var.f;
                if (q23Var == null) {
                    us5.e("callback");
                    throw null;
                }
                if (z23.b(bundle, y13Var, executor, q23Var, a23Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) jxd.a(bundle);
                boolean z2 = z23.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(a23Var, b3);
                CancellationSignal cancellationSignal = a23Var.h;
                if (i != -1) {
                    xa9 xa9Var = new xa9();
                    xa9Var.a = new e13(yhe.a(i), (byte) 2);
                    if (i == 0) {
                        xa9Var.a = new d13("activity is cancelled by the user.");
                    }
                    y23 y23Var = new y23(a2Var, xa9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m33.a(cancellationSignal)) {
                        y23Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = a23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (m33.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = a23Var.g;
                        if (executor2 != null) {
                            executor2.execute(new u13(a23Var, b3));
                            return;
                        } else {
                            us5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : fhe.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = a23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (m33.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = a23Var.g;
                        if (executor3 != null) {
                            executor3.execute(new kv2((Object) a23Var, (Object) a, (byte) 12));
                            return;
                        } else {
                            us5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = f13.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                kr5.i("Bundle was missing exception type.");
                                return;
                            }
                            a2 = q1e.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = a23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = a23Var.g;
                    if (executor4 != null) {
                        executor4.execute(new w13(a23Var, a2, b3));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                y13 y13Var2 = new y13(2, z23.a, u23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                x23 x23Var = (x23) this.b;
                if (z23.b(bundle, y13Var2, x23Var.f(), x23Var.e(), x23Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = z23.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(x23Var, b2);
                CancellationSignal cancellationSignal5 = x23Var.h;
                if (i != -1) {
                    xa9 xa9Var2 = new xa9();
                    xa9Var2.a = new uv4(yhe.a(i), (byte) 2);
                    if (i == 0) {
                        xa9Var2.a = new sv4("activity is cancelled by the user.");
                    }
                    y23 y23Var2 = new y23(a2Var2, xa9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal5)) {
                        return;
                    }
                    y23Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    hse.a(x23Var.e);
                    yv4 d = x23Var.d(ebd.f(intent2));
                    CancellationSignal cancellationSignal6 = x23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal6)) {
                        return;
                    }
                    x23Var.f().execute(new kv2(x23Var, d, b4));
                    return;
                } catch (vv4 e) {
                    CancellationSignal cancellationSignal7 = x23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal7)) {
                        return;
                    }
                    x23Var.f().execute(new w23(x23Var, e, b3));
                    return;
                } catch (zn e2) {
                    xa9 xa9Var3 = new xa9();
                    xa9Var3.a = new uv4(e2.getMessage(), (byte) 2);
                    if (e2.getStatusCode() == 16) {
                        xa9Var3.a = new sv4(e2.getMessage());
                    } else if (z23.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                        xa9Var3.a = new wv4(e2.getMessage());
                    }
                    CancellationSignal cancellationSignal8 = x23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal8)) {
                        return;
                    }
                    x23Var.f().execute(new kv2((Object) x23Var, (Object) xa9Var3, (byte) 17));
                    return;
                } catch (Throwable th) {
                    uv4 uv4Var = new uv4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = x23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal9)) {
                        return;
                    }
                    x23Var.f().execute(new kv2((Object) x23Var, (Object) uv4Var, (byte) 15));
                    return;
                }
            case 2:
                bundle.getClass();
                y13 y13Var3 = new y13(2, z23.a, u23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                e33 e33Var = (e33) this.b;
                Executor executor5 = e33Var.g;
                if (executor5 == null) {
                    us5.e("executor");
                    throw null;
                }
                q23 q23Var2 = e33Var.f;
                if (q23Var2 == null) {
                    us5.e("callback");
                    throw null;
                }
                if (z23.b(bundle, y13Var3, executor5, q23Var2, e33Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = z23.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) e33Var, (byte) 3);
                CancellationSignal cancellationSignal10 = e33Var.h;
                if (i != -1) {
                    xa9 xa9Var4 = new xa9();
                    xa9Var4.a = new e13(yhe.a(i), (byte) 2);
                    if (i == 0) {
                        xa9Var4.a = new d13("activity is cancelled by the user.");
                    }
                    y23 y23Var3 = new y23(a2Var3, xa9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!m33.a(cancellationSignal10)) {
                        y23Var3.invoke();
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
                    m33 m33Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = e33Var.h;
                    m33Var.getClass();
                    if (m33.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = e33Var.g;
                    if (executor6 != null) {
                        executor6.execute(new c33(e33Var, b3));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                }
                a09 a09Var = (a09) b1f.a(byteArrayExtra, a09.CREATOR);
                a09Var.getClass();
                LinkedHashMap linkedHashMap = b09.a;
                b50 b50Var = a09Var.d;
                Object obj = b50Var;
                if (b50Var == null) {
                    a50 a50Var = a09Var.e;
                    obj = a50Var;
                    if (a50Var == null) {
                        c50 c50Var = a09Var.f;
                        obj = c50Var;
                        if (c50Var == null) {
                            wtb.i("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof c50) {
                    c50 c50Var2 = (c50) obj;
                    z44 z44Var = c50Var2.a;
                    z44Var.getClass();
                    i1 i1Var = (i1) b09.a.get(z44Var);
                    String str = c50Var2.b;
                    f13Var = i1Var == null ? new b23(new i1((byte) 26), b00.i("unknown fido gms exception - ", str)) : (z44Var != z44.x || str == null || ufb.f(0, 2, str, "Unable to get sync account") < 0) ? new b23(i1Var, str) : new d13("Passkey registration was cancelled by the user.");
                } else {
                    f13Var = null;
                }
                if (f13Var != null) {
                    CancellationSignal cancellationSignal12 = e33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = e33Var.g;
                    if (executor7 != null) {
                        executor7.execute(new d33(e33Var, f13Var, b3));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                }
                try {
                    d23 e3 = e33.e(a09Var);
                    CancellationSignal cancellationSignal13 = e33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = e33Var.g;
                    if (executor8 != null) {
                        executor8.execute(new kv2((Object) e33Var, (Object) e3, (byte) 19));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = e33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = e33Var.g;
                    if (executor9 != null) {
                        executor9.execute(new a33(e33Var, e4, b));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = e33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (m33.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = e33Var.g;
                    if (executor10 != null) {
                        executor10.execute(new b33(e33Var, th2, b));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                y13 y13Var4 = new y13(2, z23.a, u23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                j33 j33Var = (j33) this.b;
                Executor executor11 = j33Var.g;
                if (executor11 == null) {
                    us5.e("executor");
                    throw null;
                }
                q23 q23Var3 = j33Var.f;
                if (q23Var3 == null) {
                    us5.e("callback");
                    throw null;
                }
                if (z23.b(bundle, y13Var4, executor11, q23Var3, j33Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) jxd.a(bundle);
                Executor executor12 = j33Var.g;
                if (executor12 == null) {
                    us5.e("executor");
                    throw null;
                }
                q23 q23Var4 = j33Var.f;
                if (q23Var4 != null) {
                    f0f.a(i7, i, intent4, executor12, q23Var4, j33Var.h);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                y13 y13Var5 = new y13(2, z23.a, u23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                tv4 tv4Var = (tv4) this.b;
                Executor executor13 = tv4Var.g;
                if (executor13 == null) {
                    us5.e("executor");
                    throw null;
                }
                q23 q23Var5 = tv4Var.f;
                if (q23Var5 == null) {
                    us5.e("callback");
                    throw null;
                }
                if (z23.b(bundle, y13Var5, executor13, q23Var5, tv4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) jxd.a(bundle);
                Executor executor14 = tv4Var.g;
                if (executor14 == null) {
                    us5.e("executor");
                    throw null;
                }
                q23 q23Var6 = tv4Var.f;
                if (q23Var6 != null) {
                    f0f.a(i8, i, intent5, executor14, q23Var6, tv4Var.h);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                bq6 bq6Var = (bq6) ((WeakReference) this.b).get();
                if (bq6Var == null || bundle == null) {
                    return;
                }
                synchronized (bq6Var.b) {
                    ty6 ty6Var = bq6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = jy6.b;
                    if (binder == null) {
                        ml5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof ml5)) {
                            kl5 kl5Var = new kl5();
                            kl5Var.a = binder;
                            ml5Var = kl5Var;
                        } else {
                            ml5Var = (ml5) queryLocalInterface;
                        }
                    }
                    ty6Var.b(ml5Var);
                    bq6Var.e.c(zz7.b(bundle));
                    ArrayList arrayList = bq6Var.c;
                    if (bq6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                bq6Var.d.put(null, new yp6());
                                throw null;
                            }
                            wtb.o();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z13(z23 z23Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = z23Var;
    }
}
