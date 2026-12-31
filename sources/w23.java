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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w23 extends y23 {
    public final Context e;
    public p23 f;
    public Executor g;
    public CancellationSignal h;
    public final y13 i;

    public w23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y13(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ey4 d(qna qnaVar) {
        g53 g53Var;
        z60 z60Var;
        v60 v60Var;
        String jSONObject;
        s29 s29Var = qnaVar.r;
        String str = qnaVar.h;
        String str2 = qnaVar.a;
        String str3 = qnaVar.f;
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
                String str4 = qnaVar.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = qnaVar.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = qnaVar.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = qnaVar.n;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = qnaVar.e;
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
                g55 g55Var = new g55("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    qf6.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    qf6.j("idToken should not be empty");
                    throw null;
                }
                g53Var = g55Var;
            } else if (s29Var != null) {
                z60 z60Var2 = s29Var.f;
                x60 x60Var = s29Var.e;
                y60 y60Var = s29Var.d;
                LinkedHashMap linkedHashMap = t29.a;
                JSONObject jSONObject3 = new JSONObject();
                if (y60Var != 0) {
                    z60Var = y60Var;
                } else if (x60Var != 0) {
                    z60Var = x60Var;
                } else {
                    if (z60Var2 == null) {
                        une.b("No response set.");
                        return null;
                    }
                    z60Var = z60Var2;
                }
                if (z60Var instanceof z60) {
                    z60 z60Var3 = z60Var;
                    w54 w54Var = z60Var3.a;
                    w54Var.getClass();
                    String str8 = z60Var3.b;
                    h1 h1Var = (h1) t29.a.get(w54Var);
                    if (h1Var == null) {
                        throw new hy4(new h1((byte) 26), c50.i("unknown fido gms exception - ", str8));
                    }
                    if (w54Var != w54.x || str8 == null || zfb.f(0, 2, str8, "Unable to get sync account") < 0) {
                        throw new hy4(h1Var, str8);
                    }
                    throw new yx4("Passkey retrieval was cancelled by the user.");
                }
                if (z60Var instanceof x60) {
                    try {
                        znh znhVar = s29Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (znhVar != null && znhVar.p().length > 0) {
                                jSONObject4.put("rawId", u2h.b(znhVar.p()));
                            }
                            String str9 = s29Var.n;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = s29Var.b;
                            if (str10 != null && z60Var2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = s29Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (x60Var != 0) {
                                jSONObject2 = x60Var.b();
                            } else if (y60Var != 0) {
                                jSONObject2 = y60Var.b();
                            } else {
                                if (z60Var2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) z60Var2.a.a);
                                        String str13 = z60Var2.b;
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
                                v60Var = s29Var.h;
                                if (v60Var == null) {
                                    jSONObject4.put("clientExtensionResults", v60Var.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            v60Var = s29Var.h;
                            if (v60Var == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new ay4("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(z60Var.getClass().getName()));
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
            return new ey4(g53Var);
        }
        throw new ay4("When attempting to convert get response, null credential found", (byte) 2);
    }

    public final p23 e() {
        p23 p23Var = this.f;
        if (p23Var != null) {
            return p23Var;
        }
        lv5.f("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        lv5.f("executor");
        throw null;
    }

    public final void g(dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        dy4Var.getClass();
        p23Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = p23Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (m33.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        aj0 aj0Var = new aj0(false);
        xi0 xi0Var = new xi0(false, null, null, true, null, null, false);
        zi0 zi0Var = new zi0(false, null, null);
        yi0 yi0Var = new yi0(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        zi0 zi0Var2 = zi0Var;
        yi0 yi0Var2 = yi0Var;
        boolean z = false;
        for (r23 r23Var : dy4Var.a) {
            if ((r23Var instanceof iy4) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = t29.a;
                    yi0Var2 = new yi0(((iy4) r23Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = t29.a;
                    JSONObject jSONObject = new JSONObject(((iy4) r23Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    zi0Var2 = new zi0(true, n7i.a(jSONObject), optString);
                }
                z = true;
            }
        }
        boolean z2 = j > 241217000 ? dy4Var.b : false;
        lhg a = t0i.a(context);
        new xi0(false, null, null, true, null, null, false);
        bj0 bj0Var = new bj0(aj0Var, xi0Var, a.l, false, 0, zi0Var2, yi0Var2, z2);
        wqe b2 = xqe.b();
        b2.c = new sa4[]{new sa4("auth_api_credentials_begin_sign_in", 8L)};
        b2.a = new w6b(a, bj0Var);
        b2.b = false;
        b2.d = (char) 1553;
        a.e(0, b2.a()).addOnSuccessListener(new mm2(new u23(cancellationSignal, this, b), (byte) 9)).addOnFailureListener(new y72((Object) this, (Object) cancellationSignal, (byte) 13));
    }
}
