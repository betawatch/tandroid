// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vu6 extends e implements m28 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public kr6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public TLRPC.TL_auth_sentCode M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public l5e Q;
    public py4 R;
    public sg8 S;
    public int T;
    public final boolean[] U;
    public df V;
    public tb1 W;
    public lu6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final i5b[] b;
    public rd9 b0;
    public ca3 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public ye6 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public ku6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public jn3 k0;
    public TextView l0;
    public boolean m0;
    public Dialog n;
    public boolean n0;
    public final boolean[] o0;
    public final Runnable[] p0;
    public final boolean[] q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public Space s0;
    public View t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public a56 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public TLRPC.TL_help_termsOfService y0;
    public int z0;

    static {
        G0 = pwa.o() <= 1 ? (short) 150 : (short) 100;
    }

    public vu6(int i) {
        super(null);
        this.b = new i5b[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static void B1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void C1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(fqd.d0(i, 1, -1));
            } else if (i != i2) {
                fqd.G1(background, i, true);
            }
        }
    }

    public static String E1(Exception exc) {
        if (exc == null) {
            return "NULL";
        }
        String simpleName = exc.getClass().getSimpleName();
        if (exc.getMessage() != null) {
            if (simpleName.length() > 0) {
                simpleName = simpleName.concat(" ");
            }
            simpleName = simpleName + exc.getMessage();
        }
        return simpleName.toUpperCase().replaceAll(" ", "_");
    }

    public static Bundle N1(int i, boolean z) {
        try {
            Bundle bundle = new Bundle();
            Context context = a.b;
            String str = z ? "_" + i : "";
            for (Map.Entry<String, ?> entry : context.getSharedPreferences("logininfo2".concat(str), 0).getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                String[] split = key.split("_\\|_");
                if (split.length == 1) {
                    if (value instanceof String) {
                        bundle.putString(key, (String) value);
                    } else if (value instanceof Integer) {
                        bundle.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean(key, ((Boolean) value).booleanValue());
                    }
                } else if (split.length == 2) {
                    Bundle bundle2 = bundle.getBundle(split[0]);
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(split[0], bundle2);
                    }
                    if (value instanceof String) {
                        bundle2.putString(split[1], (String) value);
                    } else if (value instanceof Integer) {
                        bundle2.putInt(split[1], ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle2.putBoolean(split[1], ((Boolean) value).booleanValue());
                    }
                }
            }
            return bundle;
        } catch (Exception e) {
            lk4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, s63 s63Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        df dfVar = alertDialog$Builder.a;
        if (z) {
            dfVar.V = oo6.M0(2131745632, null);
            dfVar.X = oo6.M0(2131753679, "BannedPhoneNumber");
        } else if (s63Var == null || (list = (List) s63Var.c) == null || list.isEmpty() || ((v23) s63Var.b) == null) {
            dfVar.V = oo6.M0(2131745632, null);
            dfVar.X = oo6.M0(2131748821, null);
        } else {
            Iterator it = ((List) s63Var.c).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (wm8.i(str, false).length() - ((v23) s63Var.b).c.length() < i) {
                dfVar.V = oo6.M0(2131742203, null);
                dfVar.X = an.X2(oo6.a0("ShortNumberInfo", null, 2131744912, ((v23) s63Var.b).a, (String) s63Var.d));
            } else {
                dfVar.V = oo6.M0(2131745632, null);
                dfVar.X = oo6.M0(2131748821, null);
            }
        }
        alertDialog$Builder.h(oo6.M0(2131753016, "BotHelp"), new vi(str, eVar, z));
        alertDialog$Builder.j(oo6.M0(2131747396, "OK"), null);
        eVar.showDialog(dfVar);
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        an.F3(3.5f, view, null);
        if (z && (view instanceof y98)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            y98 y98Var = (y98) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = y98Var.getAttachedEditText();
            f10 f10Var = new f10(attachedEditText, atomicReference, false, (byte) 5);
            y98Var.a(1.0f);
            mi5 mi5Var = new mi5((Object) y98Var, (Object) view, (Object) attachedEditText, (Object) f10Var, (byte) 14);
            atomicReference.set(mi5Var);
            view.postDelayed(mi5Var, 2000L);
            view.setTag(R.id.timeout_callback, mi5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(f10Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(cz6.n(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(cz6.n(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(cz6.n(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                X1((Bundle) obj, editor, str2);
            }
        }
    }

    public final void D1() {
        String str;
        Context context = a.b;
        if (this.y) {
            str = "_" + this.currentAccount;
        } else {
            str = "";
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("logininfo2".concat(str), 0).edit();
        edit.clear();
        edit.commit();
    }

    public final void F1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        final byte b = 1;
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            a2(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        byte b2 = 14;
        final byte b3 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.x0) {
            if (!b.b.hasServices()) {
                lk4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                Y1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
            R1(0, true);
            this.x0 = true;
            String string = bundle.getString("phoneFormated");
            if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                lk4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new nr6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: or6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b4 = b3;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        vu6 vu6Var = this.b;
                        switch (b4) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + vu6.E1(exc);
                                lk4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                vu6Var.Y1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                lk4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + vu6.E1(exc);
                                lk4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                vu6Var.Y1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            zi4 zi4Var = new zi4(a.b, l9a.a, null, new yn2(b2));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = z31.f;
            icf icfVar = zi4Var.i;
            xag xagVar = new xag(icfVar, bArr, str2);
            icfVar.b.d(0, xagVar);
            smf.a(xagVar, new h8a((Object) new m9a(), (byte) 19)).addOnSuccessListener(new nr6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: or6
                public final /* synthetic */ vu6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b4 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    vu6 vu6Var = this.b;
                    switch (b4) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + vu6.E1(exc);
                            lk4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            vu6Var.Y1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            lk4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + vu6.E1(exc);
                            lk4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            vu6Var.Y1(bundle2, auth_sentcode2, str3);
                            break;
                    }
                }
            });
            return;
        }
        bundle.putString("phoneHash", auth_sentcode.phone_code_hash);
        zgc zgcVar = auth_sentcode.next_type;
        if (zgcVar == zgc.a) {
            bundle.putInt("nextType", 4);
        } else if (zgcVar == zgc.b) {
            bundle.putInt("nextType", 3);
        } else if (zgcVar == zgc.e) {
            bundle.putInt("nextType", 2);
        } else if (zgcVar == zgc.d) {
            bundle.putInt("nextType", 11);
        } else if (zgcVar == zgc.c) {
            bundle.putInt("nextType", 15);
        }
        if (auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeApp) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            bundle.putInt("length", auth_sentcode.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = z31.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", auth_sentcode.type.length);
            a2(4, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            a2(3, z, bundle, false);
            return;
        }
        if ((auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) || (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            a2(2, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", auth_sentcode.type.url);
            bundle.putInt("length", auth_sentcode.type.length);
            a2(15, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putString("prefix", auth_sentcode.type.prefix);
            a2(11, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            a2(12, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
            bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
            a2(14, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
            String str3 = auth_sentcodetype2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            a2(16, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
            String str4 = auth_sentcodetype2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            a2(17, z, bundle, false);
        }
    }

    public final HashSet G1() {
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            SubscriptionManager from = SubscriptionManager.from(getParentActivity());
            int i = Build.VERSION.SDK_INT;
            List<SubscriptionInfo> completeActiveSubscriptionInfoList = i >= 30 ? from.getCompleteActiveSubscriptionInfoList() : null;
            if ((completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) && i >= 28) {
                completeActiveSubscriptionInfoList = from.getAccessibleSubscriptionInfoList();
            }
            if (completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) {
                completeActiveSubscriptionInfoList = from.getActiveSubscriptionInfoList();
            }
            if (completeActiveSubscriptionInfoList != null) {
                for (int i2 = 0; i2 < completeActiveSubscriptionInfoList.size(); i2++) {
                    String number = completeActiveSubscriptionInfoList.get(i2).getNumber();
                    if (!TextUtils.isEmpty(number)) {
                        hashSet.add(number);
                    }
                }
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        return this.b[this.a].a() && !an.E1();
    }

    public final boolean I1() {
        return this.J == 4 && !getConnectionsManager().isTestBackend();
    }

    public final void J1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            lk4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        kvc kvcVar = new kvc();
        kvcVar.phone_number = str;
        kvcVar.phone_code_hash = auth_sentcode.phone_code_hash;
        kvcVar.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(kvcVar, new qr6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void K1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, m9a m9aVar) {
        vu6 vu6Var;
        boolean optBoolean;
        boolean optBoolean2;
        jff jffVar = ((mhh) ((ru9) m9aVar.a)).b;
        String str2 = jffVar == null ? null : jffVar.a;
        if (str2 == null) {
            lk4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            Y1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
            return;
        }
        kvc kvcVar = new kvc();
        kvcVar.phone_number = str;
        kvcVar.phone_code_hash = auth_sentcode.phone_code_hash;
        kvcVar.safety_net_token = str2;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            lk4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            vu6Var = null;
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            optBoolean = jSONObject.optBoolean("basicIntegrity");
            optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
        } catch (JSONException e) {
            e = e;
            vu6Var = this;
        }
        try {
            if (!optBoolean) {
                if (optBoolean2) {
                    lk4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                    Y1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                    return;
                } else {
                    lk4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                    Y1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                    return;
                }
            }
            if (optBoolean2) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(kvcVar, new qr6((byte) 0, this, bundle, auth_sentcode, z), 10);
            } else {
                if (optBoolean2) {
                    return;
                }
                lk4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                Y1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
            }
        } catch (JSONException e2) {
            e = e2;
            lk4.g(e, true);
            lk4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
            vu6Var.Y1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
        }
    }

    public final void L1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        O1(false, true);
        if (tL_error == null) {
            if (str == null || str2 == null || str3 == null) {
                a2(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            a2(5, true, bundle, false);
            return;
        }
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            P1(oo6.M0(2131745632, null), oo6.M0(2131745676, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            P1(oo6.M0(2131745632, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        a2(8, true, bundle2, false);
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        lqc lqcVar = new lqc();
        lqcVar.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(lqcVar, new rw0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        df dfVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (dfVar = this.V) != null) {
            dfVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        alertDialog$Builder.j(oo6.M0(2131747396, "OK"), null);
        showDialog(dfVar);
    }

    public final void R1(int i, boolean z) {
        byte b = this.J;
        if ((b != 1 && b != 4) || i != 0) {
            this.T = i;
            c2(true, z, false);
        } else {
            if (this.V != null || getParentActivity() == null || getParentActivity().isFinishing()) {
                return;
            }
            df dfVar = new df(3, null, getParentActivity());
            this.V = dfVar;
            dfVar.m0 = false;
            dfVar.show();
        }
    }

    public final void S1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        wp7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        aee.h(this.currentAccount).b();
        wp7.w1(this.currentAccount).O();
        aee.h(this.currentAccount).Y = this.H;
        aee.h(this.currentAccount).v(tL_auth_authorization.user);
        aee.h(this.currentAccount).u(true);
        ms7 b0 = ms7.b0(this.currentAccount);
        b0.a.b(new lr7(b0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        ms7.b0(this.currentAccount).r1(arrayList, null, true, true);
        wp7.w1(this.currentAccount).p4(tL_auth_authorization.user, false, false);
        a03 r = a03.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new fz2(r, (byte) 0));
        Utilities.d.b(new in7(wp7.w1(this.currentAccount), (byte) 10));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        d3b n = d3b.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new ln3(n, j, z, z2, str, i));
        wp7.w1(this.currentAccount).e3(true);
        wp7.w1(this.currentAccount).u3();
        wp7.w1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z3 = z31.a;
            lk4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = i70.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, tL_auth_authorization);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((TLRPC.TL_auth_authorization) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((TLRPC.TL_auth_authorization) arrayList2.get(i3)).getObjectSize());
                    ((TLRPC.TL_auth_authorization) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            lk4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            wp7 w1 = wp7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        c57.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = tL_auth_authorization.setup_password_required;
        int i4 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            an.p3(getParentActivity(), false);
        }
        D1();
        if (!(getParentActivity() instanceof LaunchActivity)) {
            if (getParentActivity() instanceof ExternalActionActivity) {
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
                externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
                externalActionActivity.c.Z();
                ActionBarLayout actionBarLayout = externalActionActivity.d;
                if (actionBarLayout != null) {
                    actionBarLayout.Z();
                }
                c5b c5bVar = externalActionActivity.e;
                if (c5bVar != null) {
                    c5bVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.u0 = true;
            ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new jd4((byte) 2, z));
            this.u0 = false;
            finishFragment();
            return;
        }
        if (z && z4) {
            mae maeVar = new mae(6, null);
            maeVar.M = i4;
            maeVar.N = true;
            presentFragment(maeVar, true);
        } else {
            Bundle m = rw2.m("afterSignup", z);
            jw6 jw6Var = new jw6();
            jw6Var.B0(m);
            presentFragment(jw6Var, true);
        }
        q28.f(this.currentAccount).k(q28.l0, new Object[0]);
        oo6.D0().V0(this.currentAccount, true);
        nu9.h0(true);
    }

    public final void T1() {
        if (this.U[this.N ? 1 : 0]) {
            if (this.Z.getTag() == null) {
                this.b[this.a].h(null);
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131744285, "StopLoadingTitle");
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131744286, "StopLoading");
            alertDialog$Builder.j(oo6.M0(2131742658, "WaitMore"), null);
            alertDialog$Builder.g(oo6.M0(2131744294, "Stop"), new mr6(this, (byte) 0));
            showDialog(dfVar);
        }
    }

    public final void V1() {
        int i = this.i0;
        if (i > 0) {
            i--;
            this.i0 = i;
        }
        if (i > 0 || !this.h0) {
            return;
        }
        this.h0 = false;
        int i2 = this.a;
        if (i2 == 0) {
            i5b i5bVar = this.b[i2];
            if (i5bVar instanceof uu6) {
                int i3 = uu6.n0;
                ((uu6) i5bVar).s();
            }
        }
    }

    public final void W1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.w0 = new a56((Object) this, (Object) str, (Object) auth_sentcode, (byte) 25);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, auth_sentcode, true);
    }

    public final void Y1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (this.x0) {
            O1(false, true);
            this.x0 = false;
            lvc lvcVar = new lvc();
            lvcVar.phone_number = bundle.getString("phoneFormated");
            lvcVar.phone_code_hash = auth_sentcode.phone_code_hash;
            lvcVar.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(lvcVar, new k34(this, bundle, (byte) 20), 10);
        }
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        byte b = 0;
        if (an.E1()) {
            z = false;
        }
        if (z) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(c93.f);
            this.d.addUpdateListener(new lr6(this, b));
            this.d.addListener(new ur6(this, b));
            this.d.start();
            return;
        }
        an.D2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(sz3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new lr6(this, b2));
        this.d.addListener(new ur6(this, b2));
        this.d.start();
    }

    public final void a2(int i, boolean z, Bundle bundle, boolean z2) {
        byte b = 6;
        boolean z3 = i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12 || i == 17 || i == 16;
        if (i == this.a) {
            z = false;
        }
        if (z3) {
            if (i == 0) {
                this.w = true;
                this.x = true;
            }
            this.N = true;
            b2(false, z);
            c2(false, z, false);
            this.N = false;
            c2(false, z, false);
            if (!z) {
                b2(true, false);
            }
        } else {
            this.N = false;
            b2(false, z);
            c2(false, z, false);
            if (i != 8) {
                this.N = true;
            }
        }
        i5b[] i5bVarArr = this.b;
        if (!z) {
            this.Y.setVisibility((i5bVarArr[i].b() || this.y) ? 0 : 8);
            i5bVarArr[this.a].setVisibility(8);
            i5bVarArr[this.a].f();
            this.a = i;
            i5bVarArr[i].m(bundle, false);
            i5bVarArr[i].setVisibility(0);
            setParentActivityTitle(i5bVarArr[i].getHeaderName());
            i5bVarArr[i].j();
            Z1(i5bVarArr[i].a(), false);
            return;
        }
        i5b i5bVar = i5bVarArr[this.a];
        i5b i5bVar2 = i5bVarArr[i];
        this.a = i;
        this.Y.setVisibility((i5bVar2.b() || this.y) ? 0 : 8);
        i5bVar2.m(bundle, false);
        setParentActivityTitle(i5bVar2.getHeaderName());
        i5bVar2.j();
        Point point = an.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        i5bVar2.setX(i2);
        i5bVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new oy(this, z3, i5bVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, i3), ObjectAnimator.ofFloat(i5bVar2, (Property<i5b, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        Z1(i5bVar2.a(), true);
    }

    public final void b2(boolean z, boolean z2) {
        TimeInterpolator timeInterpolator;
        boolean z3 = this.N;
        boolean z4 = !z3;
        boolean[] zArr = this.U;
        if (zArr[z3 ? 1 : 0] != z) {
            AnimatorSet[] animatorSetArr = this.O;
            AnimatorSet animatorSet = animatorSetArr[z3 ? 1 : 0];
            if (animatorSet != null) {
                if (z2) {
                    animatorSet.removeAllListeners();
                }
                animatorSetArr[this.N ? 1 : 0].cancel();
            }
            boolean z5 = this.N;
            zArr[z5 ? 1 : 0] = z;
            if (!z2) {
                if (z3) {
                    return;
                }
                this.R.e(z, z2);
                return;
            }
            animatorSetArr[z5 ? 1 : 0] = new AnimatorSet();
            if (!z3) {
                this.R.e(z, z2);
            }
            animatorSetArr[this.N ? 1 : 0].addListener(new y5(this, z4, z, (byte) 4));
            int i = q28.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = an.F;
                i = q28.d3;
            } else {
                timeInterpolator = an.G;
            }
            animatorSetArr[this.N ? 1 : 0].setDuration(i);
            animatorSetArr[this.N ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.N ? 1 : 0].start();
        }
    }

    public final void c2(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.o0;
        if (z2 && zArr[this.N ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            an.h3(new pr6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.N;
        boolean[] zArr2 = this.q0;
        if (z3 || !z4) {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        } else {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.p0;
                if (z5) {
                    an.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    pr6 pr6Var = new pr6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = pr6Var;
                    an.i3(pr6Var, 2000L);
                    zArr2[this.N ? 1 : 0] = true;
                    return;
                }
            }
        }
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z4) {
            this.R.b.a(z, z2);
            return;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            this.P = new AnimatorSet();
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addListener(new op4((byte) 11, this, z));
            ofFloat.addUpdateListener(new lr6(this, (byte) 2));
            this.P.playTogether(ofFloat);
            this.P.setDuration(150L);
            this.P.start();
            return;
        }
        RadialProgressView radialProgressView = this.Z;
        if (z) {
            radialProgressView.setVisibility(0);
            this.Z.setScaleX(1.0f);
            this.Z.setScaleY(1.0f);
            this.Z.setAlpha(1.0f);
            return;
        }
        radialProgressView.setTag(null);
        this.Z.setVisibility(4);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setAlpha(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
            if (this.u0) {
                this.t0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.u0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03da  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        i5b[] i5bVarArr;
        int i;
        i5b[] i5bVarArr2;
        byte b;
        a56 a56Var;
        int i2;
        View view = this.t0;
        if (view != null) {
            this.fragmentView = view;
            this.t0 = null;
            return view;
        }
        final byte b2 = 0;
        this.actionBar.setAddToContainer(false);
        byte b3 = 5;
        this.actionBar.setActionBarMenuOnItemClick(new r46(this, b3));
        this.N = false;
        boolean[] zArr = this.U;
        final byte b4 = 1;
        zArr[0] = true;
        zArr[1] = false;
        tb1 tb1Var = new tb1(b3, context, this);
        this.W = tb1Var;
        tb1Var.setDelegate(new oy0(this, b4));
        this.fragmentView = this.W;
        le leVar = new le(this, context, (byte) 4);
        leVar.setFillViewport(true);
        this.W.addView(leVar, hyg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c0 = linearLayout;
        linearLayout.setOrientation(1);
        leVar.addView(this.c0, hyg.x(-1, -2, 51));
        Space space = new Space(context);
        this.s0 = space;
        space.setMinimumHeight(an.S1() ? 0 : an.m);
        this.c0.addView(this.s0);
        ye6 ye6Var = new ye6(b4, context, this);
        this.d0 = ye6Var;
        this.c0.addView(ye6Var, hyg.l(1.0f, -1, 0));
        ca3 ca3Var = new ca3(context);
        this.c = ca3Var;
        ca3Var.setViewToFindFocus(this.d0);
        this.c0.addView(this.c, hyg.o(-1, q28.G3));
        uu6 uu6Var = new uu6(this, context);
        i5b[] i5bVarArr3 = this.b;
        i5bVarArr3[0] = uu6Var;
        i5bVarArr3[1] = new au6(this, context, 1);
        final byte b5 = 2;
        i5bVarArr3[2] = new au6(this, context, 2);
        i5bVarArr3[3] = new au6(this, context, 3);
        i5bVarArr3[4] = new au6(this, context, 4);
        i5bVarArr3[5] = new ht6(this, context);
        byte b6 = 6;
        i5bVarArr3[6] = new ps6(this, context);
        i5bVarArr3[7] = new zs6(this, context);
        i5bVarArr3[8] = new it6(this, context);
        i5bVarArr3[9] = new ms6(this, context, 0);
        i5bVarArr3[10] = new ms6(this, context, 1);
        i5bVarArr3[11] = new au6(this, context, 11);
        i5bVarArr3[12] = new kt6(this, context);
        i5bVarArr3[13] = new hs6(this, context, true);
        i5bVarArr3[14] = new hs6(this, context, false);
        i5bVarArr3[15] = new au6(this, context, 15);
        i5bVarArr3[16] = new ws6(this, context, 16);
        i5bVarArr3[17] = new ws6(this, context, 17);
        int i3 = 18;
        i5bVarArr3[18] = new fu6(this, context);
        int i4 = 0;
        while (i4 < i5bVarArr3.length) {
            i5bVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.d0.addView(i5bVarArr3[i4], hyg.d(-1, -1.0f, 17, an.S1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, an.S1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle N1 = this.J == 0 ? N1(this.currentAccount, this.y) : null;
        if (N1 != null && ((i2 = N1.getInt("currentViewNum", 0)) < 0 || i2 >= i5bVarArr3.length)) {
            N1 = null;
        }
        if (N1 != null) {
            this.a = N1.getInt("currentViewNum", 0);
            this.H = N1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                i5bVarArr = i5bVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((zs6) i5bVarArr[7]).h == null) {
                        this.a = 0;
                        D1();
                        N1 = null;
                    }
                    py4 py4Var = new py4(this.resourceProvider, context, false);
                    this.R = py4Var;
                    py4Var.e(zArr[0], false);
                    this.S = new sg8(this.R);
                    this.W.addView(this.R, hyg.d(56, 56.0f, (!oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.R.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                        public final /* synthetic */ vu6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b2;
                            vu6 vu6Var = this.b;
                            switch (b7) {
                                case 0:
                                    vu6Var.T1();
                                    break;
                                case 1:
                                    if (vu6Var.onBackPressed(true)) {
                                        vu6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    jn3 jn3Var = vu6Var.k0;
                                    if (jn3Var != null) {
                                        jn3Var.run();
                                    }
                                    vu6Var.finishFragment();
                                    break;
                                default:
                                    vu6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((a8b) this.S.c).b(new y30(this, b6));
                    ImageView imageView = new ImageView(context);
                    this.Y = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                        public final /* synthetic */ vu6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b4;
                            vu6 vu6Var = this.b;
                            switch (b7) {
                                case 0:
                                    vu6Var.T1();
                                    break;
                                case 1:
                                    if (vu6Var.onBackPressed(true)) {
                                        vu6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    jn3 jn3Var = vu6Var.k0;
                                    if (jn3Var != null) {
                                        jn3Var.run();
                                    }
                                    vu6Var.finishFragment();
                                    break;
                                default:
                                    vu6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.Y.setContentDescription(oo6.M0(2131754874, null));
                    int M = an.M(4.0f);
                    this.Y.setPadding(M, M, M, M);
                    this.W.addView(this.Y, hyg.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.k0 != null) {
                        TextView textView = new TextView(context);
                        this.l0 = textView;
                        textView.setGravity(19);
                        this.l0.setTextSize(1, 15.0f);
                        this.l0.setLineSpacing(an.M(2.0f), 1.0f);
                        this.l0.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                        this.l0.setText(oo6.M0(2131742163, null));
                        hrd.X(this.l0, fqd.k6, null);
                        this.W.addView(this.l0, hyg.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                            public final /* synthetic */ vu6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b7 = b5;
                                vu6 vu6Var = this.b;
                                switch (b7) {
                                    case 0:
                                        vu6Var.T1();
                                        break;
                                    case 1:
                                        if (vu6Var.onBackPressed(true)) {
                                            vu6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        jn3 jn3Var = vu6Var.k0;
                                        if (jn3Var != null) {
                                            jn3Var.run();
                                        }
                                        vu6Var.finishFragment();
                                        break;
                                    default:
                                        vu6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.a0 = imageView2;
                    rd9 rd9Var = new rd9(context);
                    this.b0 = rd9Var;
                    imageView2.setImageDrawable(rd9Var);
                    final byte b7 = 3;
                    this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                        public final /* synthetic */ vu6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b7;
                            vu6 vu6Var = this.b;
                            switch (b72) {
                                case 0:
                                    vu6Var.T1();
                                    break;
                                case 1:
                                    if (vu6Var.onBackPressed(true)) {
                                        vu6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    jn3 jn3Var = vu6Var.k0;
                                    if (jn3Var != null) {
                                        jn3Var.run();
                                    }
                                    vu6Var.finishFragment();
                                    break;
                                default:
                                    vu6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.a0.setAlpha(0.0f);
                    this.a0.setVisibility(8);
                    this.W.addView(this.a0, hyg.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    h2(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.Z = radialProgressView;
                    radialProgressView.setSize(an.M(20.0f));
                    this.Z.setAlpha(0.0f);
                    this.Z.setScaleX(0.1f);
                    this.Z.setScaleY(0.1f);
                    this.W.addView(this.Z, hyg.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    l5e l5eVar = new l5e(context);
                    this.Q = l5eVar;
                    l5eVar.setTransformType(0);
                    this.Q.setProgress(1.0f);
                    this.Q.setDrawBackground(false);
                    this.R.setContentDescription(oo6.M0(2131751277, null));
                    this.R.addView(this.Q, hyg.e(56, 56, 17));
                    this.R.a(this.Q);
                    if (N1 != null) {
                    }
                    i = 0;
                    i5bVarArr2 = i5bVarArr;
                    while (i < i5bVarArr2.length) {
                    }
                    this.f = false;
                    g2();
                    b = this.J;
                    if (b != 1) {
                    }
                    F1(this.L, this.M, false);
                    a56Var = this.w0;
                    if (a56Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((ps6) i5bVarArr[6]).n == null) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                py4 py4Var2 = new py4(this.resourceProvider, context, false);
                this.R = py4Var2;
                py4Var2.e(zArr[0], false);
                this.S = new sg8(this.R);
                this.W.addView(this.R, hyg.d(56, 56.0f, (!oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b2;
                        vu6 vu6Var = this.b;
                        switch (b72) {
                            case 0:
                                vu6Var.T1();
                                break;
                            case 1:
                                if (vu6Var.onBackPressed(true)) {
                                    vu6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                jn3 jn3Var = vu6Var.k0;
                                if (jn3Var != null) {
                                    jn3Var.run();
                                }
                                vu6Var.finishFragment();
                                break;
                            default:
                                vu6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((a8b) this.S.c).b(new y30(this, b6));
                ImageView imageView3 = new ImageView(context);
                this.Y = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b4;
                        vu6 vu6Var = this.b;
                        switch (b72) {
                            case 0:
                                vu6Var.T1();
                                break;
                            case 1:
                                if (vu6Var.onBackPressed(true)) {
                                    vu6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                jn3 jn3Var = vu6Var.k0;
                                if (jn3Var != null) {
                                    jn3Var.run();
                                }
                                vu6Var.finishFragment();
                                break;
                            default:
                                vu6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(oo6.M0(2131754874, null));
                int M2 = an.M(4.0f);
                this.Y.setPadding(M2, M2, M2, M2);
                this.W.addView(this.Y, hyg.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null && !this.m0 && this.n0) {
                    TextView textView2 = new TextView(context);
                    this.l0 = textView2;
                    textView2.setGravity(19);
                    this.l0.setTextSize(1, 15.0f);
                    this.l0.setLineSpacing(an.M(2.0f), 1.0f);
                    this.l0.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                    this.l0.setText(oo6.M0(2131742163, null));
                    hrd.X(this.l0, fqd.k6, null);
                    this.W.addView(this.l0, hyg.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                        public final /* synthetic */ vu6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b5;
                            vu6 vu6Var = this.b;
                            switch (b72) {
                                case 0:
                                    vu6Var.T1();
                                    break;
                                case 1:
                                    if (vu6Var.onBackPressed(true)) {
                                        vu6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    jn3 jn3Var = vu6Var.k0;
                                    if (jn3Var != null) {
                                        jn3Var.run();
                                    }
                                    vu6Var.finishFragment();
                                    break;
                                default:
                                    vu6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.a0 = imageView22;
                rd9 rd9Var2 = new rd9(context);
                this.b0 = rd9Var2;
                imageView22.setImageDrawable(rd9Var2);
                final byte b72 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b72;
                        vu6 vu6Var = this.b;
                        switch (b722) {
                            case 0:
                                vu6Var.T1();
                                break;
                            case 1:
                                if (vu6Var.onBackPressed(true)) {
                                    vu6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                jn3 jn3Var = vu6Var.k0;
                                if (jn3Var != null) {
                                    jn3Var.run();
                                }
                                vu6Var.finishFragment();
                                break;
                            default:
                                vu6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, hyg.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.Z = radialProgressView2;
                radialProgressView2.setSize(an.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, hyg.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                l5e l5eVar2 = new l5e(context);
                this.Q = l5eVar2;
                l5eVar2.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(oo6.M0(2131751277, null));
                this.R.addView(this.Q, hyg.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                    this.f = true;
                }
                i = 0;
                i5bVarArr2 = i5bVarArr;
                while (i < i5bVarArr2.length) {
                    i5b i5bVar = i5bVarArr2[i];
                    if (N1 != null) {
                        if (i < 1 || i > 4) {
                            i5bVar.k(N1);
                        } else if (i == this.a) {
                            i5bVar.k(N1);
                        }
                    }
                    if (this.a == i) {
                        this.Y.setVisibility((i5bVar.b() || this.y || this.J == 2) ? 0 : 8);
                        i5bVar.setVisibility(0);
                        i5bVar.j();
                        Z1(i5bVar.a(), false);
                        this.N = false;
                        b2(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.N = true;
                        }
                    } else if (i5bVar.getVisibility() != 8) {
                        i5bVar.setVisibility(8);
                        i5bVar.f();
                    }
                    i++;
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1 || b == 4) {
                    F1(this.L, this.M, false);
                }
                a56Var = this.w0;
                if (a56Var != null) {
                    this.w0 = null;
                    a56Var.run();
                }
                return this.fragmentView;
            }
            int i6 = N1.getInt("open");
            if (i6 != 0) {
                i5bVarArr = i5bVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                py4 py4Var22 = new py4(this.resourceProvider, context, false);
                this.R = py4Var22;
                py4Var22.e(zArr[0], false);
                this.S = new sg8(this.R);
                this.W.addView(this.R, hyg.d(56, 56.0f, (!oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b2;
                        vu6 vu6Var = this.b;
                        switch (b722) {
                            case 0:
                                vu6Var.T1();
                                break;
                            case 1:
                                if (vu6Var.onBackPressed(true)) {
                                    vu6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                jn3 jn3Var = vu6Var.k0;
                                if (jn3Var != null) {
                                    jn3Var.run();
                                }
                                vu6Var.finishFragment();
                                break;
                            default:
                                vu6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((a8b) this.S.c).b(new y30(this, b6));
                ImageView imageView32 = new ImageView(context);
                this.Y = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b4;
                        vu6 vu6Var = this.b;
                        switch (b722) {
                            case 0:
                                vu6Var.T1();
                                break;
                            case 1:
                                if (vu6Var.onBackPressed(true)) {
                                    vu6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                jn3 jn3Var = vu6Var.k0;
                                if (jn3Var != null) {
                                    jn3Var.run();
                                }
                                vu6Var.finishFragment();
                                break;
                            default:
                                vu6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(oo6.M0(2131754874, null));
                int M22 = an.M(4.0f);
                this.Y.setPadding(M22, M22, M22, M22);
                this.W.addView(this.Y, hyg.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.a0 = imageView222;
                rd9 rd9Var22 = new rd9(context);
                this.b0 = rd9Var22;
                imageView222.setImageDrawable(rd9Var22);
                final byte b722 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
                    public final /* synthetic */ vu6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b7222 = b722;
                        vu6 vu6Var = this.b;
                        switch (b7222) {
                            case 0:
                                vu6Var.T1();
                                break;
                            case 1:
                                if (vu6Var.onBackPressed(true)) {
                                    vu6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                jn3 jn3Var = vu6Var.k0;
                                if (jn3Var != null) {
                                    jn3Var.run();
                                }
                                vu6Var.finishFragment();
                                break;
                            default:
                                vu6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, hyg.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.Z = radialProgressView22;
                radialProgressView22.setSize(an.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, hyg.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                l5e l5eVar22 = new l5e(context);
                this.Q = l5eVar22;
                l5eVar22.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(oo6.M0(2131751277, null));
                this.R.addView(this.Q, hyg.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                }
                i = 0;
                i5bVarArr2 = i5bVarArr;
                while (i < i5bVarArr2.length) {
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1) {
                }
                F1(this.L, this.M, false);
                a56Var = this.w0;
                if (a56Var != null) {
                }
                return this.fragmentView;
            }
        }
        i5bVarArr = i5bVarArr3;
        py4 py4Var222 = new py4(this.resourceProvider, context, false);
        this.R = py4Var222;
        py4Var222.e(zArr[0], false);
        this.S = new sg8(this.R);
        this.W.addView(this.R, hyg.d(56, 56.0f, (!oo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
            public final /* synthetic */ vu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b2;
                vu6 vu6Var = this.b;
                switch (b7222) {
                    case 0:
                        vu6Var.T1();
                        break;
                    case 1:
                        if (vu6Var.onBackPressed(true)) {
                            vu6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        jn3 jn3Var = vu6Var.k0;
                        if (jn3Var != null) {
                            jn3Var.run();
                        }
                        vu6Var.finishFragment();
                        break;
                    default:
                        vu6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((a8b) this.S.c).b(new y30(this, b6));
        ImageView imageView322 = new ImageView(context);
        this.Y = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
            public final /* synthetic */ vu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b4;
                vu6 vu6Var = this.b;
                switch (b7222) {
                    case 0:
                        vu6Var.T1();
                        break;
                    case 1:
                        if (vu6Var.onBackPressed(true)) {
                            vu6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        jn3 jn3Var = vu6Var.k0;
                        if (jn3Var != null) {
                            jn3Var.run();
                        }
                        vu6Var.finishFragment();
                        break;
                    default:
                        vu6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.Y.setContentDescription(oo6.M0(2131754874, null));
        int M222 = an.M(4.0f);
        this.Y.setPadding(M222, M222, M222, M222);
        this.W.addView(this.Y, hyg.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.k0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.a0 = imageView2222;
        rd9 rd9Var222 = new rd9(context);
        this.b0 = rd9Var222;
        imageView2222.setImageDrawable(rd9Var222);
        final byte b7222 = 3;
        this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: sr6
            public final /* synthetic */ vu6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b72222 = b7222;
                vu6 vu6Var = this.b;
                switch (b72222) {
                    case 0:
                        vu6Var.T1();
                        break;
                    case 1:
                        if (vu6Var.onBackPressed(true)) {
                            vu6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        jn3 jn3Var = vu6Var.k0;
                        if (jn3Var != null) {
                            jn3Var.run();
                        }
                        vu6Var.finishFragment();
                        break;
                    default:
                        vu6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.a0.setAlpha(0.0f);
        this.a0.setVisibility(8);
        this.W.addView(this.a0, hyg.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        h2(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.Z = radialProgressView222;
        radialProgressView222.setSize(an.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.W.addView(this.Z, hyg.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        l5e l5eVar222 = new l5e(context);
        this.Q = l5eVar222;
        l5eVar222.setTransformType(0);
        this.Q.setProgress(1.0f);
        this.Q.setDrawBackground(false);
        this.R.setContentDescription(oo6.M0(2131751277, null));
        this.R.addView(this.Q, hyg.e(56, 56, 17));
        this.R.a(this.Q);
        if (N1 != null) {
        }
        i = 0;
        i5bVarArr2 = i5bVarArr;
        while (i < i5bVarArr2.length) {
        }
        this.f = false;
        g2();
        b = this.J;
        if (b != 1) {
        }
        F1(this.L, this.M, false);
        a56Var = this.w0;
        if (a56Var != null) {
        }
        return this.fragmentView;
    }

    public final boolean d2(View view) {
        if (H1()) {
            return true;
        }
        return an.J3(view);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V1) {
            h2(true, false);
            return;
        }
        if (i == q28.u1 && this.n0) {
            wp7 messagesController = getMessagesController();
            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL") || messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        kr6 kr6Var = this.F0;
        if (kr6Var != null) {
            an.r(kr6Var);
            this.F0 = null;
        }
        this.E0 = z;
        this.a0.clearAnimation();
        ImageView imageView = this.a0;
        if (z2) {
            imageView.setVisibility(0);
            this.a0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new zde((byte) 26, this, z)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.a0.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void f2(String str, String str2, String str3) {
        if (this.Z.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131745658, "ResetMyAccountWarningText");
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = oo6.M0(2131745660, "ResetMyAccountWarning");
        alertDialog$Builder.j(oo6.M0(2131745659, "ResetMyAccountWarningReset"), new mv((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
        showDialog(dfVar);
    }

    public final void g2() {
        this.fragmentView.setBackgroundColor(fqd.v0(null, fqd.X5, false));
        ImageView imageView = this.Y;
        int i = fqd.A6;
        int v0 = fqd.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = fqd.c6;
        int v02 = fqd.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = fqd.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = fqd.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = fqd.J9;
        radialProgressView.setProgressColor(fqd.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(fqd.v0(null, fqd.I9, false));
        this.Q.setBackgroundColor(fqd.v0(null, i3, false));
        for (i5b i5bVar : this.b) {
            i5bVar.updateColors();
        }
        ca3 ca3Var = this.c;
        aa3 aa3Var = ca3Var.a;
        int v05 = fqd.v0(null, fqd.A6, false);
        if (v05 != ca3Var.s || aa3Var.getColorFilter() == null) {
            ca3Var.s = v05;
            aa3Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = fqd.v0(null, fqd.c6, false);
        int p = fr2.p(v06, 30);
        boolean z = v06 != ca3Var.w;
        ca3Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = ca3Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    ca3.a(i4, view);
                } else if (z) {
                    fqd.G1(view.getBackground(), v06, false);
                    fqd.G1(view.getBackground(), p, true);
                }
                if (view instanceof ba3) {
                    ((ba3) view).updateColors();
                }
            }
            i4++;
        }
        ku6 ku6Var = this.f0;
        if (ku6Var != null) {
            int i5 = ku6.J;
            ku6Var.b();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 9), fqd.A6, fqd.x6, fqd.B6, fqd.c6, fqd.J9, fqd.I9, fqd.e6, fqd.f6, fqd.C6, fqd.k7, fqd.s6, fqd.c7, fqd.k6, fqd.Fi, fqd.K9, fqd.j7, fqd.D6, fqd.S6, fqd.Q6, fqd.R6, fqd.b5, fqd.k5, fqd.d5);
    }

    public final void h2(boolean z, boolean z2) {
        if (this.b0 != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.D0 != connectionState || z2) {
                this.D0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                byte b = 1;
                boolean z3 = sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(sharedPreferences.getString("proxy_ip", ""));
                int i = this.D0;
                boolean z4 = i == 3 || i == 5;
                boolean z5 = i == 1 || i == 2 || i == 4;
                if (z3) {
                    this.b0.b(true, z4, z);
                    e2(true, z);
                    return;
                }
                if ((!getMessagesController().q3 || pwa.v1.isEmpty()) && !z5) {
                    e2(false, z);
                    return;
                }
                this.b0.b(true, z4, z);
                if (this.E0) {
                    return;
                }
                kr6 kr6Var = this.F0;
                if (kr6Var != null) {
                    an.r(kr6Var);
                }
                this.E0 = true;
                kr6 kr6Var2 = new kr6(this, b);
                this.F0 = kr6Var2;
                an.i3(kr6Var2, 5000L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fr2.h(fqd.v0(null, fqd.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.n0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        ht6 ht6Var = (ht6) this.b[5];
        if (ht6Var != null) {
            ht6Var.R.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            i5b[] i5bVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (i5b i5bVar : i5bVarArr) {
                        if (i5bVar != null) {
                            i5bVar.e();
                        }
                    }
                    D1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    i5bVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    i5bVarArr[i].c(true);
                    a2(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && i5bVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((ht6) i5bVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    i5bVarArr[i].c(true);
                    a2(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    i5bVarArr[i].c(true);
                    a2(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    i5bVarArr[i].c(true);
                    a2(12, true, null, true);
                    return false;
                }
            } else if (z && i5bVarArr[i].c(true)) {
                a2(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        ku6 ku6Var = this.f0;
        if (ku6Var != null) {
            int i = ku6.J;
            ku6Var.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        byte b = 0;
        if (dialog == this.h) {
            ArrayList arrayList = this.r;
            if (!arrayList.isEmpty() && getParentActivity() != null) {
                try {
                    getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
        if (dialog == this.n) {
            ArrayList arrayList2 = this.s;
            if (arrayList2.isEmpty() || getParentActivity() == null) {
                return;
            }
            an.i3(new kr6(this, b), 200L);
            this.i0++;
            try {
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            } catch (Exception unused2) {
                V1();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.V1);
        getNotificationCenter().b(this, q28.u1);
        if (this.J == 0) {
            wp7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new j1d(), new ak7(messagesController, (byte) 24), 10);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            i5b[] i5bVarArr = this.b;
            if (i >= i5bVarArr.length) {
                break;
            }
            i5b i5bVar = i5bVarArr[i];
            if (i5bVar != null) {
                i5bVar.e();
            }
            i++;
        }
        df dfVar = this.V;
        if (dfVar != null) {
            dfVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                an.r(runnable);
            }
        }
        getNotificationCenter().n(this, q28.V1);
        getNotificationCenter().n(this, q28.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        an.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            V1();
            return;
        }
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        if (i == 241) {
            int i2 = this.a;
            if (i2 == 0) {
                uu6 uu6Var = (uu6) this.b[i2];
                int i3 = uu6.n0;
                Activity parentActivity = uu6Var.m0.getParentActivity();
                if (parentActivity != null) {
                    if (i3b.b(a.b)) {
                        uu6Var.R = true;
                        uu6Var.h(null);
                        return;
                    } else {
                        if (uu6Var.b0 || parentActivity.shouldShowRequestPermissionRationale(i3b.c())) {
                            return;
                        }
                        try {
                            parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            return;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (i == 6) {
            this.w = false;
            int i4 = this.a;
            if (i4 == 0) {
                i5b i5bVar = this.b[i4];
                ((uu6) i5bVar).R = true;
                i5bVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i5 = this.a;
            if (i5 == 0) {
                ((uu6) this.b[i5]).p();
            }
            V1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((ht6) this.b[5]).R.l();
            }
        } else if (i == 151 && z) {
            ht6 ht6Var = (ht6) this.b[5];
            ht6Var.post(new tr6(ht6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        i5b i5bVar;
        int i;
        i5b[] i5bVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        an.a3(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                i5b i5bVar2 = i5bVarArr[i2];
                if ((i5bVar2 instanceof au6) && (i = ((au6) i5bVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    i5bVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (i5bVar = i5bVarArr[i3]) != null) {
            i5bVar.j();
        }
        if (H1()) {
            an.x1(this.fragmentView);
            an.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= i5bVarArr.length) {
            return;
        }
        i5bVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.Y == null || this.b0 == null || this.a0 == null || this.Z == null || this.R == null || this.Q == null || this.c == null) {
                return;
            }
            for (i5b i5bVar : this.b) {
                if (i5bVar == null) {
                    return;
                }
            }
            g2();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.H ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                i5b i5bVar = this.b[i];
                if (i5bVar != null) {
                    i5bVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            X1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public vu6() {
        super(null);
        this.b = new i5b[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
    }
}
