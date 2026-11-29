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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w23 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w23(vq6 vq6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(vq6Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        j23 a;
        String string;
        Bundle bundle2;
        b23 a2;
        boolean z;
        b23 b23Var;
        hm5 hm5Var;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                v23 v23Var = new v23(2, x33.a, s33.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                x23 x23Var = (x23) this.b;
                Executor executor = x23Var.g;
                if (executor == null) {
                    pt5.e("executor");
                    throw null;
                }
                o33 o33Var = x23Var.f;
                if (o33Var == null) {
                    pt5.e("callback");
                    throw null;
                }
                if (x33.b(bundle, v23Var, executor, o33Var, x23Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) byd.a(bundle);
                boolean z2 = x33.c;
                if (i2 != z2) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                a2 a2Var = new a2(x23Var, b3);
                CancellationSignal cancellationSignal = x23Var.h;
                if (i != -1) {
                    hb9 hb9Var = new hb9();
                    hb9Var.a = new a23(rie.a(i), (byte) 2);
                    if (i == 0) {
                        hb9Var.a = new z13("activity is cancelled by the user.");
                    }
                    w33 w33Var = new w33(a2Var, hb9Var, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!k43.a(cancellationSignal)) {
                        w33Var.invoke();
                    }
                    b = 1;
                }
                if (b == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = x23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (k43.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = x23Var.g;
                        if (executor2 != null) {
                            executor2.execute(new r23(x23Var, b3));
                            return;
                        } else {
                            pt5.e("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : aie.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = x23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (k43.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = x23Var.g;
                        if (executor3 != null) {
                            executor3.execute(new hw2((Object) x23Var, (Object) a, (byte) 13));
                            return;
                        } else {
                            pt5.e("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = u4.a(intent);
                    } else {
                        int i4 = b23.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                no5.i("Bundle was missing exception type.");
                                return;
                            }
                            a2 = k2e.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = x23Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = x23Var.g;
                    if (executor4 != null) {
                        executor4.execute(new t23(x23Var, a2, b3));
                        return;
                    } else {
                        pt5.e("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                v23 v23Var2 = new v23(2, x33.a, s33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                v33 v33Var = (v33) this.b;
                if (x33.b(bundle, v23Var2, v33Var.f(), v33Var.e(), v33Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = x33.c;
                if (i5 != z3) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                a2 a2Var2 = new a2(v33Var, b2);
                CancellationSignal cancellationSignal5 = v33Var.h;
                if (i != -1) {
                    hb9 hb9Var2 = new hb9();
                    hb9Var2.a = new pw4(rie.a(i), (byte) 2);
                    if (i == 0) {
                        hb9Var2.a = new nw4("activity is cancelled by the user.");
                    }
                    w33 w33Var2 = new w33(a2Var2, hb9Var2, b3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal5)) {
                        return;
                    }
                    w33Var2.invoke();
                    return;
                }
                byte b4 = 16;
                try {
                    yse.a(v33Var.e);
                    tw4 d = v33Var.d(rbd.f(intent2));
                    CancellationSignal cancellationSignal6 = v33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal6)) {
                        return;
                    }
                    v33Var.f().execute(new hw2((Object) v33Var, (Object) d, (byte) 17));
                    return;
                } catch (bp e) {
                    hb9 hb9Var3 = new hb9();
                    hb9Var3.a = new pw4(e.getMessage(), (byte) 2);
                    if (e.getStatusCode() == 16) {
                        hb9Var3.a = new nw4(e.getMessage());
                    } else if (x33.b.contains(Integer.valueOf(e.getStatusCode()))) {
                        hb9Var3.a = new rw4(e.getMessage());
                    }
                    CancellationSignal cancellationSignal7 = v33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal7)) {
                        return;
                    }
                    v33Var.f().execute(new hw2((Object) v33Var, (Object) hb9Var3, (byte) 18));
                    return;
                } catch (qw4 e2) {
                    CancellationSignal cancellationSignal8 = v33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal8)) {
                        return;
                    }
                    v33Var.f().execute(new u33(v33Var, e2, b3));
                    return;
                } catch (Throwable th) {
                    pw4 pw4Var = new pw4(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = v33Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal9)) {
                        return;
                    }
                    v33Var.f().execute(new hw2(v33Var, pw4Var, b4));
                    return;
                }
            case 2:
                bundle.getClass();
                v23 v23Var3 = new v23(2, x33.a, s33.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                c43 c43Var = (c43) this.b;
                Executor executor5 = c43Var.g;
                if (executor5 == null) {
                    pt5.e("executor");
                    throw null;
                }
                o33 o33Var2 = c43Var.f;
                if (o33Var2 == null) {
                    pt5.e("callback");
                    throw null;
                }
                if (x33.b(bundle, v23Var3, executor5, o33Var2, c43Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = x33.c;
                if (i6 != z4) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                a2 a2Var3 = new a2((Object) c43Var, (byte) 3);
                CancellationSignal cancellationSignal10 = c43Var.h;
                if (i != -1) {
                    hb9 hb9Var4 = new hb9();
                    hb9Var4.a = new a23(rie.a(i), (byte) 2);
                    if (i == 0) {
                        hb9Var4.a = new z13("activity is cancelled by the user.");
                    }
                    w33 w33Var3 = new w33(a2Var3, hb9Var4, b);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!k43.a(cancellationSignal10)) {
                        w33Var3.invoke();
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
                    k43 k43Var = CredentialProviderPlayServicesImpl.Companion;
                    CancellationSignal cancellationSignal11 = c43Var.h;
                    k43Var.getClass();
                    if (k43.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = c43Var.g;
                    if (executor6 != null) {
                        executor6.execute(new a43(c43Var, b3));
                        return;
                    } else {
                        pt5.e("executor");
                        throw null;
                    }
                }
                i09 i09Var = (i09) n1f.a(byteArrayExtra, i09.CREATOR);
                i09Var.getClass();
                LinkedHashMap linkedHashMap = j09.a;
                b60 b60Var = i09Var.d;
                Object obj = b60Var;
                if (b60Var == null) {
                    a60 a60Var = i09Var.e;
                    obj = a60Var;
                    if (a60Var == null) {
                        c60 c60Var = i09Var.f;
                        obj = c60Var;
                        if (c60Var == null) {
                            okb.g("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof c60) {
                    c60 c60Var2 = (c60) obj;
                    v54 v54Var = c60Var2.a;
                    v54Var.getClass();
                    i1 i1Var = (i1) j09.a.get(v54Var);
                    String str = c60Var2.b;
                    b23Var = i1Var == null ? new y23(new i1((byte) 26), b10.i("unknown fido gms exception - ", str)) : (v54Var != v54.x || str == null || egb.f(0, 2, str, "Unable to get sync account") < 0) ? new y23(i1Var, str) : new z13("Passkey registration was cancelled by the user.");
                } else {
                    b23Var = null;
                }
                if (b23Var != null) {
                    CancellationSignal cancellationSignal12 = c43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = c43Var.g;
                    if (executor7 != null) {
                        executor7.execute(new b43(c43Var, b23Var, b3));
                        return;
                    } else {
                        pt5.e("executor");
                        throw null;
                    }
                }
                try {
                    a33 e3 = c43.e(i09Var);
                    CancellationSignal cancellationSignal13 = c43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = c43Var.g;
                    if (executor8 != null) {
                        executor8.execute(new hw2((Object) c43Var, (Object) e3, (byte) 20));
                        return;
                    } else {
                        pt5.e("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = c43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = c43Var.g;
                    if (executor9 != null) {
                        executor9.execute(new y33(c43Var, e4, b));
                        return;
                    } else {
                        pt5.e("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = c43Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (k43.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = c43Var.g;
                    if (executor10 != null) {
                        executor10.execute(new z33(c43Var, th2, b));
                        return;
                    } else {
                        pt5.e("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                v23 v23Var4 = new v23(2, x33.a, s33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                h43 h43Var = (h43) this.b;
                Executor executor11 = h43Var.g;
                if (executor11 == null) {
                    pt5.e("executor");
                    throw null;
                }
                o33 o33Var3 = h43Var.f;
                if (o33Var3 == null) {
                    pt5.e("callback");
                    throw null;
                }
                if (x33.b(bundle, v23Var4, executor11, o33Var3, h43Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) byd.a(bundle);
                Executor executor12 = h43Var.g;
                if (executor12 == null) {
                    pt5.e("executor");
                    throw null;
                }
                o33 o33Var4 = h43Var.f;
                if (o33Var4 != null) {
                    r0f.a(i7, i, intent4, executor12, o33Var4, h43Var.h);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                v23 v23Var5 = new v23(2, x33.a, s33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                ow4 ow4Var = (ow4) this.b;
                Executor executor13 = ow4Var.g;
                if (executor13 == null) {
                    pt5.e("executor");
                    throw null;
                }
                o33 o33Var5 = ow4Var.f;
                if (o33Var5 == null) {
                    pt5.e("callback");
                    throw null;
                }
                if (x33.b(bundle, v23Var5, executor13, o33Var5, ow4Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) byd.a(bundle);
                Executor executor14 = ow4Var.g;
                if (executor14 == null) {
                    pt5.e("executor");
                    throw null;
                }
                o33 o33Var6 = ow4Var.f;
                if (o33Var6 != null) {
                    r0f.a(i8, i, intent5, executor14, o33Var6, ow4Var.h);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                vq6 vq6Var = (vq6) ((WeakReference) this.b).get();
                if (vq6Var == null || bundle == null) {
                    return;
                }
                synchronized (vq6Var.b) {
                    mz6 mz6Var = vq6Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = cz6.b;
                    if (binder == null) {
                        hm5Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof hm5)) {
                            fm5 fm5Var = new fm5();
                            fm5Var.a = binder;
                            hm5Var = fm5Var;
                        } else {
                            hm5Var = (hm5) queryLocalInterface;
                        }
                    }
                    mz6Var.b(hm5Var);
                    vq6Var.e.c(l08.b(bundle));
                    ArrayList arrayList = vq6Var.c;
                    if (vq6Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                vq6Var.d.put(null, new sq6());
                                throw null;
                            }
                            xjc.d();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w23(x33 x33Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = x33Var;
    }
}
