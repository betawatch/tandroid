// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x23 extends z23 {
    public final Context e;
    public q23 f;
    public Executor g;
    public CancellationSignal h;
    public final z13 i;

    public x23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new z13(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yv4 d(kna knaVar) {
        g53 g53Var;
        c50 c50Var;
        y40 y40Var;
        String jSONObject;
        a09 a09Var = knaVar.r;
        String str = knaVar.h;
        String str2 = knaVar.a;
        String str3 = knaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            g53Var = new g53(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = knaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = knaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = knaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = knaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = knaVar.e;
                if (uri == null) {
                    uri = null;
                }
                str2.getClass();
                str.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", str2);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", str);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str4);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str6);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str5);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str7);
                bundle2.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
                l15 l15Var = new l15("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    kr5.i("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    kr5.i("idToken should not be empty");
                    throw null;
                }
                g53Var = l15Var;
            } else if (a09Var != null) {
                c50 c50Var2 = a09Var.f;
                a50 a50Var = a09Var.e;
                b50 b50Var = a09Var.d;
                LinkedHashMap linkedHashMap = b09.a;
                JSONObject jSONObject3 = new JSONObject();
                if (b50Var != 0) {
                    c50Var = b50Var;
                } else if (a50Var != 0) {
                    c50Var = a50Var;
                } else {
                    if (c50Var2 == null) {
                        wtb.i("No response set.");
                        return null;
                    }
                    c50Var = c50Var2;
                }
                if (c50Var instanceof c50) {
                    c50 c50Var3 = c50Var;
                    z44 z44Var = c50Var3.a;
                    z44Var.getClass();
                    String str8 = c50Var3.b;
                    i1 i1Var = (i1) b09.a.get(z44Var);
                    if (i1Var == null) {
                        throw new bw4(new i1((byte) 26), b00.i("unknown fido gms exception - ", str8));
                    }
                    if (z44Var != z44.x || str8 == null || ufb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new bw4(i1Var, str8);
                    }
                    throw new sv4("Passkey retrieval was cancelled by the user.");
                }
                if (c50Var instanceof a50) {
                    try {
                        die dieVar = a09Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (dieVar != null && dieVar.p().length > 0) {
                                jSONObject4.put("rawId", ivd.b(dieVar.p()));
                            }
                            String str9 = a09Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = a09Var.b;
                            if (str10 != null && c50Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = a09Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (a50Var != 0) {
                                jSONObject2 = a50Var.b();
                            } else if (b50Var != 0) {
                                jSONObject2 = b50Var.b();
                            } else {
                                if (c50Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) c50Var2.a.a);
                                        String str13 = c50Var2.b;
                                        if (str13 != null) {
                                            jSONObject2.put("message", str13);
                                        }
                                        str12 = "error";
                                    } catch (JSONException e) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                                    }
                                }
                                if (jSONObject2 != null) {
                                    jSONObject4.put(str12, jSONObject2);
                                }
                                y40Var = a09Var.h;
                                if (y40Var == null) {
                                    jSONObject4.put("clientExtensionResults", y40Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            y40Var = a09Var.h;
                            if (y40Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new uv4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(c50Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                g53Var = new g53(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                g53Var = null;
            }
        }
        if (g53Var != null) {
            return new yv4(g53Var);
        }
        throw new uv4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final q23 e() {
        q23 q23Var = this.f;
        if (q23Var != null) {
            return q23Var;
        }
        us5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        us5.e("executor");
        throw null;
    }

    public final void g(xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        xv4Var.getClass();
        q23Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = q23Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        hh0 hh0Var = new hh0(false);
        eh0 eh0Var = new eh0(false, null, null, true, null, null, false);
        gh0 gh0Var = new gh0(false, null, null);
        fh0 fh0Var = new fh0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        gh0 gh0Var2 = gh0Var;
        fh0 fh0Var2 = fh0Var;
        boolean z = false;
        for (s23 s23Var : xv4Var.a) {
            if ((s23Var instanceof cw4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = b09.a;
                    fh0Var2 = new fh0(((cw4) s23Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = b09.a;
                    JSONObject jSONObject = new JSONObject(((cw4) s23Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    gh0Var2 = new gh0(true, vze.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? xv4Var.b : false;
        ebd a = hse.a(context);
        new eh0(false, null, null, true, null, null, false);
        ih0 ih0Var = new ih0(hh0Var, eh0Var, a.l, false, 0, gh0Var2, fh0Var2, z2);
        lmb b2 = mmb.b();
        b2.c = new j94[]{new j94("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new r29(a, ih0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new qt2(new v23(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new w72((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
