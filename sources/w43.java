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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class w43 extends y43 {
    public final Context e;
    public p43 f;
    public Executor g;
    public CancellationSignal h;
    public final y33 i;

    public w43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y33(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dz4 d(eta etaVar) {
        g73 g73Var;
        k60 k60Var;
        g60 g60Var;
        String jSONObject;
        e69 e69Var = etaVar.r;
        String str = etaVar.h;
        String str2 = etaVar.a;
        String str3 = etaVar.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            g73Var = new g73(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = etaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = etaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = etaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = etaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = etaVar.e;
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
                r55 r55Var = new r55("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    jh6.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    jh6.j("idToken should not be empty");
                    throw null;
                }
                g73Var = r55Var;
            } else if (e69Var != null) {
                k60 k60Var2 = e69Var.f;
                i60 i60Var = e69Var.e;
                j60 j60Var = e69Var.d;
                LinkedHashMap linkedHashMap = f69.a;
                JSONObject jSONObject3 = new JSONObject();
                if (j60Var != 0) {
                    k60Var = j60Var;
                } else if (i60Var != 0) {
                    k60Var = i60Var;
                } else {
                    if (k60Var2 == null) {
                        bqb.d("No response set.");
                        return null;
                    }
                    k60Var = k60Var2;
                }
                if (k60Var instanceof k60) {
                    k60 k60Var3 = k60Var;
                    a74 a74Var = k60Var3.a;
                    a74Var.getClass();
                    String str8 = k60Var3.b;
                    i1 i1Var = (i1) f69.a.get(a74Var);
                    if (i1Var == null) {
                        throw new gz4(new i1((byte) 26), k10.i("unknown fido gms exception - ", str8));
                    }
                    if (a74Var != a74.x || str8 == null || rlb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new gz4(i1Var, str8);
                    }
                    throw new xy4("Passkey retrieval was cancelled by the user.");
                }
                if (k60Var instanceof i60) {
                    try {
                        loe loeVar = e69Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (loeVar != null && loeVar.p().length > 0) {
                                jSONObject4.put("rawId", x1e.b(loeVar.p()));
                            }
                            String str9 = e69Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = e69Var.b;
                            if (str10 != null && k60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = e69Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (i60Var != 0) {
                                jSONObject2 = i60Var.b();
                            } else if (j60Var != 0) {
                                jSONObject2 = j60Var.b();
                            } else {
                                if (k60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) k60Var2.a.a);
                                        String str13 = k60Var2.b;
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
                                g60Var = e69Var.h;
                                if (g60Var == null) {
                                    jSONObject4.put("clientExtensionResults", g60Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            g60Var = e69Var.h;
                            if (g60Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new zy4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(k60Var.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                g73Var = new g73(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                g73Var = null;
            }
        }
        if (g73Var != null) {
            return new dz4(g73Var);
        }
        throw new zy4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final p43 e() {
        p43 p43Var = this.f;
        if (p43Var != null) {
            return p43Var;
        }
        hx5.e("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        hx5.e("executor");
        throw null;
    }

    public final void g(cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var) {
        cz4Var.getClass();
        p43Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = p43Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m53.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        pi0 pi0Var = new pi0(false);
        mi0 mi0Var = new mi0(false, null, null, true, null, null, false);
        oi0 oi0Var = new oi0(false, null, null);
        ni0 ni0Var = new ni0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        oi0 oi0Var2 = oi0Var;
        ni0 ni0Var2 = ni0Var;
        boolean z = false;
        for (r43 r43Var : cz4Var.a) {
            if ((r43Var instanceof hz4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = f69.a;
                    ni0Var2 = new ni0(((hz4) r43Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = f69.a;
                    JSONObject jSONObject = new JSONObject(((hz4) r43Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    oi0Var2 = new oi0(true, k6f.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? cz4Var.b : false;
        nhd a = zye.a(context);
        new mi0(false, null, null, true, null, null, false);
        qi0 qi0Var = new qi0(pi0Var, mi0Var, a.l, false, 0, oi0Var2, ni0Var2, z2);
        isb b2 = jsb.b();
        b2.c = new ib4[]{new ib4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new ehd(a, qi0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new nv2(new u43(cancellationSignal, this, b), (byte) 8)).addOnFailureListener(new n92((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
