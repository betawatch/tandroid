// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vc6 {
    public static final Pattern l = Pattern.compile("^[a-z0-9_]{1,32}$");
    public static sz5 m;
    public final LaunchActivity a;
    public final int b;
    public final u11 c;
    public final boolean d;
    public de e;
    public boolean f;
    public boolean g;
    public int h = -1;
    public sz5 i;
    public be7 j;
    public boolean k;

    public vc6(LaunchActivity launchActivity, int i, u11 u11Var, boolean z) {
        this.a = launchActivity;
        this.b = i;
        this.c = u11Var;
        this.d = z;
    }

    public static m41 d() {
        e S = LaunchActivity.S();
        return S == null ? m41.Y() : m41.b0(S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        if (r2.equals("http") != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean q(String str) {
        if ("back".equals(str) || "none".equals(str)) {
            return true;
        }
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            if (scheme == null || uri.getRawSchemeSpecificPart().isEmpty()) {
                return false;
            }
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            switch (lowerCase.hashCode()) {
                case -1183762788:
                    if (lowerCase.equals("intent")) {
                        return false;
                    }
                    return true;
                case 3695:
                    if (lowerCase.equals("tc")) {
                        return false;
                    }
                    return true;
                case 3076010:
                    if (lowerCase.equals("data")) {
                        return false;
                    }
                    return true;
                case 3143036:
                    if (lowerCase.equals("file")) {
                        return false;
                    }
                    return true;
                case 3213448:
                    break;
                case 99617003:
                    if (lowerCase.equals("https")) {
                        if (uri.getHost() == null || uri.getRawUserInfo() != null) {
                            return false;
                        }
                    }
                    return true;
                case 188995949:
                    if (lowerCase.equals("javascript")) {
                        return false;
                    }
                    return true;
                case 951530617:
                    if (lowerCase.equals("content")) {
                        return false;
                    }
                    return true;
                default:
                    return true;
            }
        } catch (URISyntaxException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0140, code lost:
    
        if (r2.equals("joinchat") == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0035, code lost:
    
        if (r3.equals("http") != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014e A[Catch: Exception -> 0x018d, TryCatch #0 {Exception -> 0x018d, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x0014, B:15:0x0026, B:18:0x0037, B:20:0x003d, B:22:0x0057, B:24:0x005f, B:27:0x0069, B:30:0x007a, B:32:0x0086, B:33:0x0089, B:35:0x008f, B:37:0x0096, B:39:0x00a0, B:41:0x00a6, B:43:0x00b2, B:44:0x00b6, B:46:0x0142, B:48:0x014e, B:52:0x00bb, B:55:0x00c5, B:58:0x00cf, B:61:0x00d9, B:64:0x00e3, B:67:0x00ed, B:70:0x00f7, B:73:0x0101, B:76:0x010b, B:79:0x0115, B:82:0x011f, B:85:0x0128, B:88:0x0131, B:91:0x013a, B:93:0x0157, B:95:0x015d, B:98:0x002f, B:100:0x0168, B:102:0x0170, B:104:0x0178, B:106:0x0180), top: B:4:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean r(String str) {
        String path;
        boolean isEmpty;
        String str2;
        if (str != null) {
            try {
                Uri parse = Uri.parse(str);
                String scheme = parse.getScheme();
                if (scheme != null && (path = parse.getPath()) != null) {
                    int hashCode = scheme.hashCode();
                    if (hashCode != 3699) {
                        if (hashCode != 3213448) {
                            if (hashCode == 99617003 && scheme.equals("https")) {
                                if (!path.isEmpty()) {
                                    String lowerCase = parse.getHost().toLowerCase();
                                    boolean find = LaunchActivity.E1.matcher(lowerCase).find();
                                    if (lowerCase.equals("telegram.me") || lowerCase.equals("t.me") || lowerCase.equals("telegram.dog") || find) {
                                        ArrayList arrayList = new ArrayList(parse.getPathSegments());
                                        if (arrayList.size() > 0 && ((String) arrayList.get(0)).equals("s")) {
                                            arrayList.remove(0);
                                        }
                                        if (arrayList.size() > 0 && (arrayList.size() < 3 || !"s".equals(arrayList.get(1)))) {
                                            if (arrayList.size() > 1) {
                                                String str3 = (String) arrayList.get(0);
                                                if (!TextUtils.isEmpty(str3)) {
                                                    switch (str3.hashCode()) {
                                                        case -1401304190:
                                                            break;
                                                        case -1268966290:
                                                            if (str3.equals("folder")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2) && !str2.matches("^\\d+$")) {
                                                                return true;
                                                            }
                                                            break;
                                                        case -1230486459:
                                                            if (str3.equals("addemoji")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                                break;
                                                            }
                                                            break;
                                                        case -1216792120:
                                                            if (str3.equals("addtheme")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case -1147866945:
                                                            if (str3.equals("addlist")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case sv7.j1 /* 99 */:
                                                            if (str3.equals("c")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 108417:
                                                            if (str3.equals("msg")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 93922211:
                                                            if (str3.equals("boost")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 103149417:
                                                            if (str3.equals("login")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 109400031:
                                                            if (str3.equals("share")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 311086522:
                                                            if (str3.equals("setlanguage")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 492791415:
                                                            if (str3.equals("addstickers")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 951526432:
                                                            if (str3.equals("contact")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        case 2112655022:
                                                            if (str3.equals("confirmphone")) {
                                                                break;
                                                            }
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                        default:
                                                            str2 = (String) arrayList.get(1);
                                                            if (TextUtils.isEmpty(str2)) {
                                                            }
                                                            break;
                                                    }
                                                }
                                            } else if (arrayList.size() == 1) {
                                                isEmpty = TextUtils.isEmpty(parse.getQueryParameter("startapp"));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return !isEmpty;
                    }
                    if (scheme.equals("tg") && (str.startsWith("tg:resolve") || str.startsWith("tg://resolve"))) {
                        isEmpty = TextUtils.isEmpty(parse.getQueryParameter("appname"));
                        return !isEmpty;
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static String s(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int i = 960;
        if (bytes.length <= 960) {
            return str;
        }
        while ((bytes[i] & 192) == 128) {
            i--;
        }
        return new String(bytes, 0, i, StandardCharsets.UTF_8);
    }

    public static Uri t(Uri uri) {
        String schemeSpecificPart;
        if (uri == null || !uri.isOpaque()) {
            return uri;
        }
        String scheme = uri.getScheme();
        if (scheme == null || uri.getAuthority() != null || (schemeSpecificPart = uri.getSchemeSpecificPart()) == null) {
            return uri;
        }
        return Uri.parse(scheme + "://" + schemeSpecificPart);
    }

    public final boolean a() {
        if (this.k) {
            return false;
        }
        LaunchActivity launchActivity = this.a;
        return (launchActivity.isFinishing() || launchActivity.isDestroyed() || !LaunchActivity.H1 || hoa.w || hoa.B || glc.t0 != this.b) ? false : true;
    }

    public final void b() {
        sz5 sz5Var = this.i;
        if (sz5Var != null && m == sz5Var) {
            m = null;
        }
        this.k = true;
        be7 be7Var = this.j;
        if (be7Var != null) {
            bm.r(be7Var);
        }
        if (this.h >= 0) {
            ConnectionsManager.getInstance(this.b).cancelRequest(this.h, true);
            this.h = -1;
        }
    }

    public final void c() {
        if (this.g) {
            return;
        }
        de deVar = this.e;
        if (deVar != null) {
            deVar.dismiss();
        }
        u11 u11Var = this.c;
        if (u11Var != null) {
            u11Var.b();
        }
        this.g = true;
    }

    public final gr5 e() {
        return this.a.N();
    }

    public final glc f() {
        return glc.h(this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Object, vc6] */
    /* JADX WARN: Type inference failed for: r1v34, types: [int] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r2v56, types: [bjb, ukb] */
    public final boolean g(Uri uri) {
        String str;
        Uri t;
        List<String> pathSegments;
        int i;
        Long l2;
        boolean z;
        Uri uri2 = uri;
        if (uri2 != null) {
            cg4.b("link manager handle " + uri2);
            String scheme = uri2.getScheme();
            if ("tonsite".equalsIgnoreCase(scheme)) {
                v11.r(this.a, uri2, true, true);
                return true;
            }
            byte b = 24;
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                String host = uri2.getHost();
                if (host != null) {
                    Matcher matcher = LaunchActivity.E1.matcher(host.toLowerCase());
                    boolean find = matcher.find();
                    if ("telegram.me".equalsIgnoreCase(host) || "t.me".equalsIgnoreCase(host) || "telegram.dog".equalsIgnoreCase(host) || find) {
                        if (find) {
                            StringBuilder sb = new StringBuilder("https://t.me/");
                            sb.append(matcher.group(1));
                            String str2 = "";
                            sb.append(TextUtils.isEmpty(uri2.getPath()) ? "" : uri2.getPath());
                            if (!TextUtils.isEmpty(uri2.getQuery())) {
                                str2 = "?" + uri2.getQuery();
                            }
                            sb.append(str2);
                            uri2 = Uri.parse(sb.toString());
                        }
                        String path = uri2.getPath();
                        if (path != null && path.length() > 1) {
                            String substring = path.substring(1);
                            List<String> pathSegments2 = uri2.getPathSegments();
                            if (pathSegments2 != null && !pathSegments2.isEmpty()) {
                                String str3 = pathSegments2.get(0);
                                String str4 = pathSegments2.size() > 1 ? pathSegments2.get(1) : null;
                                if ("sendgrams".equalsIgnoreCase(str3)) {
                                    return l(uri2);
                                }
                                if ("getpremium".equalsIgnoreCase(str3)) {
                                    String queryParameter = uri2.getQueryParameter("ref");
                                    if (queryParameter != null) {
                                        String lowerCase = queryParameter.toLowerCase(Locale.ROOT);
                                        if (l.matcher(lowerCase).matches()) {
                                            str = o40.j("tme_getpremium_", lowerCase);
                                            v(new PremiumPreviewFragment(0, str), false);
                                            return true;
                                        }
                                    }
                                    str = "tme_getpremium";
                                    v(new PremiumPreviewFragment(0, str), false);
                                    return true;
                                }
                                if ("$".equalsIgnoreCase(str3)) {
                                    return i(substring.substring(1));
                                }
                                if ("invoice".equalsIgnoreCase(str3)) {
                                    return i(str4);
                                }
                                if ("addstyle".equalsIgnoreCase(str3)) {
                                    return h(str4);
                                }
                                if ("oauth".equalsIgnoreCase(str3)) {
                                    return k(uri2, uri2.getQueryParameter("startapp"));
                                }
                                if ("newbot".equalsIgnoreCase(str3)) {
                                    if (pathSegments2.size() >= 2) {
                                        j(str4, pathSegments2.size() >= 3 ? pathSegments2.get(2) : null, uri2.getQueryParameter("name"));
                                        return true;
                                    }
                                    return true;
                                }
                                if ("botinvite".equalsIgnoreCase(str3)) {
                                    if (pathSegments2.size() < 2 || TextUtils.isEmpty(str4)) {
                                        return true;
                                    }
                                    p();
                                    mj7.s1(this.b).a2().a(str4, null, new bi3(this, b));
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }
            if (!"tg".equalsIgnoreCase(scheme)) {
                if ("ton".equalsIgnoreCase(scheme)) {
                    if (mj7.s1(this.b).n4.w0.f && (pathSegments = (t = t(uri2)).getPathSegments()) != null) {
                        ArrayList arrayList = new ArrayList(pathSegments);
                        String authority = t.getAuthority();
                        if (TextUtils.isEmpty(authority)) {
                            i = 0;
                        } else {
                            i = 0;
                            arrayList.add(0, authority);
                        }
                        if (!arrayList.isEmpty()) {
                            String str5 = (String) arrayList.get(i);
                            String str6 = arrayList.size() > 1 ? (String) arrayList.get(1) : null;
                            if ("transfer".equalsIgnoreCase(str5)) {
                                if (arrayList.size() == 2 && WalletEngine2.isValidRecipientAddress(str6)) {
                                    try {
                                        l2 = Long.valueOf(Long.parseLong(t.getQueryParameter("amount")));
                                    } catch (Throwable unused) {
                                        l2 = null;
                                    }
                                    String queryParameter2 = t.getQueryParameter("text");
                                    if (TextUtils.isEmpty(queryParameter2)) {
                                        queryParameter2 = t.getQueryParameter("comment");
                                    }
                                    String s = s(queryParameter2);
                                    boolean booleanQueryParameter = t.getBooleanQueryParameter("encrypted", false);
                                    try {
                                        v4d v4dVar = new v4d(str6);
                                        if (l2 != null && l2.longValue() > 0) {
                                            v4dVar.s = l2.longValue();
                                        }
                                        if (!TextUtils.isEmpty(s)) {
                                            v4dVar.h0 = s;
                                            v4dVar.i0 = booleanQueryParameter;
                                        }
                                        v4dVar.g0 = true;
                                        v(v4dVar, false);
                                        return true;
                                    } catch (Throwable th) {
                                        cg4.g(th, true);
                                    }
                                }
                                return true;
                            }
                            return false;
                        }
                        return i;
                    }
                } else if ("tc".equalsIgnoreCase(scheme)) {
                    return o(uri);
                }
                return false;
            }
            LaunchActivity launchActivity = this.a;
            Uri t2 = t(Uri.parse(uri2.toString().replaceFirst("(?i)^tg:(//)?sendgrams&", "tg://sendgrams?")));
            List<String> pathSegments3 = t2.getPathSegments();
            if (pathSegments3 != null) {
                ArrayList arrayList2 = new ArrayList(pathSegments3);
                String authority2 = t2.getAuthority();
                if (!TextUtils.isEmpty(authority2)) {
                    arrayList2.add(0, authority2);
                }
                if (!arrayList2.isEmpty()) {
                    String str7 = (String) arrayList2.get(0);
                    String str8 = arrayList2.size() > 1 ? (String) arrayList2.get(1) : null;
                    if ("sendgrams".equalsIgnoreCase(str7)) {
                        return l(t2);
                    }
                    if ("newbot".equalsIgnoreCase(str7)) {
                        j(t2.getQueryParameter("manager"), t2.getQueryParameter("username"), t2.getQueryParameter("name"));
                        return true;
                    }
                    if ("botinvite".equalsIgnoreCase(str7)) {
                        String queryParameter3 = t2.getQueryParameter("username");
                        if (TextUtils.isEmpty(queryParameter3)) {
                            return true;
                        }
                        p();
                        mj7.s1(this.b).a2().a(queryParameter3, null, new bi3(this, b));
                        return true;
                    }
                    if ("resolve".equalsIgnoreCase(str7)) {
                        List<String> pathSegments4 = t2.getPathSegments();
                        if (pathSegments4 != null) {
                            ArrayList arrayList3 = new ArrayList(pathSegments4);
                            String authority3 = t2.getAuthority();
                            if (TextUtils.isEmpty(authority3)) {
                                i = 0;
                            } else {
                                i = 0;
                                arrayList3.add(0, authority3);
                            }
                            if (!arrayList3.isEmpty()) {
                                arrayList3.remove(i);
                                String queryParameter4 = t2.getQueryParameter("domain");
                                String queryParameter5 = t2.getQueryParameter("startapp");
                                if ("sendgrams".equalsIgnoreCase(queryParameter4)) {
                                    return l(t2);
                                }
                                if ("oauth".equalsIgnoreCase(queryParameter4) && !TextUtils.isEmpty(queryParameter5)) {
                                    return k(t2, queryParameter5);
                                }
                            }
                            return i;
                        }
                    } else {
                        if ("invoice".equalsIgnoreCase(str7)) {
                            return i(t2.getQueryParameter("slug"));
                        }
                        if ("oauth".equalsIgnoreCase(str7)) {
                            return k(t2, t2.getQueryParameter("token"));
                        }
                        if ("settings".equalsIgnoreCase(str7)) {
                            return m(arrayList2.subList(1, arrayList2.size()));
                        }
                        if ("chats".equalsIgnoreCase(str7)) {
                            "search".equalsIgnoreCase(str8);
                            "edit".equalsIgnoreCase(str8);
                            "emoji-status".equalsIgnoreCase(str8);
                        }
                        if ("new".equalsIgnoreCase(str7)) {
                            if ("group".equalsIgnoreCase(str8)) {
                                v(new cj5(new Bundle()), false);
                                return true;
                            }
                            if ("contact".equalsIgnoreCase(str8)) {
                                new fs7(LaunchActivity.S(), launchActivity).show();
                                return true;
                            }
                            if (!"channel".equalsIgnoreCase(str8)) {
                                v(new ContactsActivity(zu2.j("destroyAfterSelect", true)), false);
                                return true;
                            }
                            SharedPreferences e1 = mj7.e1();
                            boolean z2 = o21.a;
                            v(new x8(0), false);
                            e1.edit().putBoolean("channel_intro", true).commit();
                            return true;
                        }
                        if ("post".equalsIgnoreCase(str7)) {
                            ?? r1 = MediaStreamTrack.VIDEO_TRACK_KIND.equalsIgnoreCase(str8);
                            if ("live".equalsIgnoreCase(str8)) {
                                r1 = -1;
                            }
                            xlb D = xlb.D(launchActivity, this.b);
                            if (D.P1 == r1) {
                                z = true;
                            } else {
                                D.P1 = r1;
                                ?? r2 = D.R0;
                                if (r2 != 0) {
                                    r2.a(r1);
                                }
                                z = true;
                                D.i0(r1 == 1, true);
                                qn2 qn2Var = D.J0;
                                if (qn2Var != null) {
                                    qn2Var.a(false, true);
                                }
                                D.m0(false);
                            }
                            D.R(null);
                            return z;
                        }
                        if ("contacts".equalsIgnoreCase(str7)) {
                            if ("new".equalsIgnoreCase(str8)) {
                                new fs7(LaunchActivity.S(), launchActivity).show();
                                return true;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("needPhonebook", true);
                            bundle.putBoolean("needFinishFragment", true);
                            v(new ContactsActivity(bundle), false);
                            "search".equalsIgnoreCase(str8);
                            "sort".equalsIgnoreCase(str8);
                            if ("invite".equalsIgnoreCase(str8)) {
                                y("phonebookRow");
                                return true;
                            }
                            return true;
                        }
                        if ("addstyle".equalsIgnoreCase(str7)) {
                            return h(t2.getQueryParameter("slug"));
                        }
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public final boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TL_aicompose.getTone gettone = new TL_aicompose.getTone();
        TL_aicompose.inputAiComposeToneSlug inputaicomposetoneslug = new TL_aicompose.inputAiComposeToneSlug();
        inputaicomposetoneslug.slug = str;
        gettone.tone = inputaicomposetoneslug;
        p();
        ConnectionsManager.getInstance(this.b).sendRequestTyped(gettone, new tc((byte) 0), new hy4((Object) this, (byte) 14));
        return true;
    }

    public final boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        p();
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
        tL_inputInvoiceSlug.slug = str;
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceSlug;
        this.h = ConnectionsManager.getInstance(this.b).sendRequest(tL_payments_getPaymentForm, new xc5(this, tL_inputInvoiceSlug, str, (byte) 5));
        return true;
    }

    public final void j(String str, String str2, String str3) {
        TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot = new TLRPC.TL_requestPeerTypeCreateBot();
        tL_requestPeerTypeCreateBot.bot_managed = true;
        if (!TextUtils.isEmpty(str3)) {
            tL_requestPeerTypeCreateBot.flags |= 2;
            tL_requestPeerTypeCreateBot.suggested_name = str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            tL_requestPeerTypeCreateBot.flags |= 4;
            tL_requestPeerTypeCreateBot.suggested_username = str2;
        }
        e S = LaunchActivity.S();
        if (S == null || S.getContext() == null) {
            return;
        }
        p();
        TLRPC.User[] userArr = {null};
        mj7.s1(this.b).a2().a(str, null, new rd(this, userArr, new hb5(this, S, userArr, tL_requestPeerTypeCreateBot, (byte) 13), (byte) 26));
    }

    public final boolean k(Uri uri, String str) {
        if (!this.d) {
            return true;
        }
        byte b = 0;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        p();
        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
        tL_messages_requestUrlAuth.flags |= 4;
        tL_messages_requestUrlAuth.url = uri.toString();
        ConnectionsManager.getInstance(this.b).sendRequestTyped(tL_messages_requestUrlAuth, new tc(b), new xg2((Object) this, (Object) tL_messages_requestUrlAuth, (byte) 25));
        return true;
    }

    public final boolean l(Uri uri) {
        Uri uri2;
        long j;
        if (!mj7.s1(this.b).n4.w0.f) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && !pathSegments.isEmpty() && "stake".equalsIgnoreCase((String) ds1.p(1, pathSegments))) {
            n();
            return true;
        }
        String queryParameter = uri.getQueryParameter("startapp");
        if (queryParameter == null || !queryParameter.startsWith("tonconnect-")) {
            uri2 = null;
        } else {
            uri2 = Uri.parse("tc://connect?" + queryParameter.substring(11).replace("--", "%").replace("__", "=").replace("-", "&").replace("%5F", "_").replace("%2D", "-").replace("%2E", "."));
        }
        if (uri2 != null) {
            o(uri2);
            return true;
        }
        String queryParameter2 = uri.getQueryParameter("to");
        String queryParameter3 = uri.getQueryParameter("amount");
        String queryParameter4 = uri.getQueryParameter("text");
        if (TextUtils.isEmpty(queryParameter4)) {
            queryParameter4 = uri.getQueryParameter("comment");
        }
        String s = s(queryParameter4);
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("encrypted", false);
        if (queryParameter3 != null) {
            if (!TextUtils.isEmpty(queryParameter2) && queryParameter3.matches("[0-9]+(?:\\.[0-9]+)?")) {
                try {
                    j = new BigDecimal(queryParameter3).movePointRight(9).longValueExact();
                } catch (ArithmeticException | NumberFormatException unused) {
                }
            }
            return true;
        }
        j = 0;
        long j2 = j;
        if (TextUtils.isEmpty(queryParameter2)) {
            v(new k1d(), false);
            return true;
        }
        if (queryParameter2.startsWith("@") || queryParameter2.matches("[a-zA-Z0-9_]{1,32}")) {
            if (queryParameter2.startsWith("@")) {
                queryParameter2 = queryParameter2.substring(1);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = queryParameter2;
                p();
                this.h = ConnectionsManager.getInstance(this.b).sendRequest(tL_contacts_resolveUsername, new re7(this, j2, s, booleanQueryParameter));
                return true;
            }
        } else if (WalletEngine2.isValidRecipientAddress(queryParameter2)) {
            v4d v4dVar = new v4d(queryParameter2);
            v4dVar.s = j2;
            v4dVar.h0 = s;
            v4dVar.i0 = booleanQueryParameter;
            v4dVar.g0 = true;
            v(v4dVar, false);
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:603:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0a93  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0a9e  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0aab  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0ab8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(List list) {
        boolean z;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        e S;
        zp6 zp6Var;
        if (list == null) {
            return false;
        }
        boolean z2 = true;
        if (list.isEmpty()) {
            u(new ala());
            return true;
        }
        String str3 = (String) list.get(0);
        String str4 = list.size() > 1 ? (String) list.get(1) : null;
        String str5 = list.size() > 2 ? (String) list.get(2) : null;
        String str6 = list.size() > 3 ? (String) list.get(3) : null;
        String str7 = list.size() > 4 ? (String) list.get(4) : null;
        if ("theme".equalsIgnoreCase(str3) || "themes".equalsIgnoreCase(str3)) {
            u(new ThemeActivity(0));
            return true;
        }
        if ("devices".equalsIgnoreCase(str3)) {
            SessionsActivity sessionsActivity = new SessionsActivity(0);
            if ("link-desktop".equalsIgnoreCase(str4)) {
                sessionsActivity.r0();
            }
            u(sessionsActivity);
            if ("terminate-sessions".equalsIgnoreCase(str4)) {
                y("terminateAllSessionsRow");
            }
            if ("auto-terminate".equalsIgnoreCase(str4)) {
                y("ttlRow");
                return true;
            }
        } else {
            byte b = 6;
            if ("folders".equalsIgnoreCase(str3)) {
                FiltersSetupActivity filtersSetupActivity = new FiltersSetupActivity();
                u(new FiltersSetupActivity());
                if ("create".equalsIgnoreCase(str4)) {
                    bm.g3(new a86(this, filtersSetupActivity, b), 300L);
                }
                if ("show-tags".equalsIgnoreCase(str4)) {
                    y("showTagsRow");
                    return true;
                }
            } else {
                if ("change_number".equalsIgnoreCase(str3)) {
                    v(new x8(3), true);
                    return true;
                }
                if (!"language".equalsIgnoreCase(str3)) {
                    if ("auto_delete".equalsIgnoreCase(str3)) {
                        u(new f80());
                        return true;
                    }
                    if ("phone_privacy".equalsIgnoreCase(str3)) {
                        u(new PrivacyControlActivity(6));
                        return true;
                    }
                    if ("premium_sms".equalsIgnoreCase(str3)) {
                        a aVar = a.a;
                    }
                    boolean equalsIgnoreCase = "login_email".equalsIgnoreCase(str3);
                    int i4 = this.b;
                    if (equalsIgnoreCase) {
                        p();
                        this.h = ConnectionsManager.getInstance(i4).sendRequest(new TL_account.getPassword(), new s75(this, b), 10);
                        return true;
                    }
                    if ("chats".equalsIgnoreCase(str3)) {
                        gr5 e = e();
                        int size = e.getFragmentStack().size() - 1;
                        while (true) {
                            z = z2;
                            if (size < 0) {
                                zp6Var = null;
                                break;
                            }
                            if (e.getFragmentStack().get(size) instanceof zp6) {
                                zp6Var = (zp6) e.getFragmentStack().get(size);
                                break;
                            }
                            if (size > 0) {
                                ((ActionBarLayout) e).Z(size);
                            }
                            size++;
                            z2 = z;
                        }
                        if (zp6Var != null && "search".equalsIgnoreCase(str4)) {
                            zp6Var.c.E(2);
                            return z;
                        }
                    } else {
                        z = true;
                    }
                    if ("saved-messages".equalsIgnoreCase(str3)) {
                        u(gw1.da(f().e()));
                        return z;
                    }
                    if ("calls".equalsIgnoreCase(str3)) {
                        if ("start-call".equalsIgnoreCase(str4)) {
                            boolean z3 = z;
                            u(new sc6(this, zu2.j("isCall", z3)));
                            return z3;
                        }
                        boolean z4 = z;
                        u(new wa1());
                        return z4;
                    }
                    if ("qr-code".equalsIgnoreCase(str3)) {
                        if ("scan".equalsIgnoreCase(str4) && (S = LaunchActivity.S()) != null) {
                            w89.e0(S);
                            return z;
                        }
                        if ("share".equalsIgnoreCase(str4)) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", f().e());
                            u(new tc6(bundle));
                            return true;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", f().e());
                        u(new w89(bundle2));
                        return true;
                    }
                    String str8 = str7;
                    if (!"chat".equalsIgnoreCase(str3) || !"browser".equalsIgnoreCase(str4)) {
                        String str9 = str5;
                        if ("edit".equalsIgnoreCase(str3)) {
                            u(new UserInfoActivity());
                            if ("first-name".equalsIgnoreCase(str4)) {
                                y("firstNameRow");
                            }
                            if ("last-name".equalsIgnoreCase(str4)) {
                                y("lastNameRow");
                            }
                            if ("bio".equalsIgnoreCase(str4)) {
                                y("bioRow");
                            }
                            if ("birthday".equalsIgnoreCase(str4)) {
                                y("birthdayRow");
                            }
                            if ("change-number".equalsIgnoreCase(str4)) {
                                y("numberRow");
                            }
                            if ("username".equalsIgnoreCase(str4)) {
                                y("usernameRow");
                            }
                            if ("channel".equalsIgnoreCase(str4)) {
                                y("channelRow");
                            }
                            if ("add-account".equalsIgnoreCase(str4)) {
                                y("addAccountRow");
                            }
                            if ("log-out".equalsIgnoreCase(str4)) {
                                y("logoutRow");
                                return true;
                            }
                        } else {
                            if ("my-profile".equalsIgnoreCase(str3)) {
                                if ("edit".equalsIgnoreCase(str4)) {
                                    u(new UserInfoActivity());
                                    return true;
                                }
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("user_id", f().e());
                                bundle3.putBoolean("my_profile", true);
                                if ("gifts".equalsIgnoreCase(str4)) {
                                    bundle3.putBoolean("open_gifts", true);
                                }
                                ProfileActivity profileActivity = new ProfileActivity(bundle3);
                                if ("gifts".equalsIgnoreCase(str4)) {
                                    profileActivity.whenFullyVisible(new qc6(profileActivity, (byte) 2));
                                }
                                if ("posts".equalsIgnoreCase(str4)) {
                                    profileActivity.whenFullyVisible(new qc6(profileActivity, (byte) 3));
                                }
                                u(profileActivity);
                                return true;
                            }
                            if ("notifications".equalsIgnoreCase(str3)) {
                                if (!TextUtils.isEmpty(str9) && ("private-chats".equalsIgnoreCase(str4) || "groups".equalsIgnoreCase(str4) || "channels".equalsIgnoreCase(str4) || "stories".equalsIgnoreCase(str4) || "reactions".equalsIgnoreCase(str4))) {
                                    if ("private-chats".equalsIgnoreCase(str4)) {
                                        i3 = 1;
                                    } else {
                                        if (!"groups".equalsIgnoreCase(str4)) {
                                            if ("channels".equalsIgnoreCase(str4)) {
                                                i3 = 2;
                                            } else if ("stories".equalsIgnoreCase(str4)) {
                                                i3 = 3;
                                            } else if ("reactions".equalsIgnoreCase(str4)) {
                                                i3 = 4;
                                            }
                                        }
                                        i3 = 0;
                                    }
                                    NotificationsSettingsActivity notificationsSettingsActivity = new NotificationsSettingsActivity();
                                    p();
                                    notificationsSettingsActivity.G0(new sx2(this, notificationsSettingsActivity, i3, str9, (byte) 2));
                                    return true;
                                }
                                u(new NotificationsSettingsActivity());
                                if ("accounts".equalsIgnoreCase(str4)) {
                                    y("accountsAllRow");
                                }
                                if ("private-chats".equalsIgnoreCase(str4)) {
                                    y("privateRow");
                                }
                                if ("groups".equalsIgnoreCase(str4)) {
                                    y("groupRow");
                                }
                                if ("channels".equalsIgnoreCase(str4)) {
                                    y("channelsRow");
                                }
                                if ("stories".equalsIgnoreCase(str4)) {
                                    y("storiesRow");
                                }
                                if ("reactions".equalsIgnoreCase(str4)) {
                                    y("reactionsRow");
                                }
                                if ("in-app-sounds".equalsIgnoreCase(str4)) {
                                    y("inappSoundRow");
                                }
                                if ("in-app-vibrate".equalsIgnoreCase(str4)) {
                                    y("inappVibrateRow");
                                }
                                if ("in-app-preview".equalsIgnoreCase(str4)) {
                                    y("inappPreviewRow");
                                }
                                if ("in-chat-sounds".equalsIgnoreCase(str4)) {
                                    y("inchatSoundRow");
                                }
                                if ("in-app-popup".equalsIgnoreCase(str4)) {
                                    y("inappPriorityRow");
                                }
                                if ("show-badge-icon".equalsIgnoreCase(str4)) {
                                    y("badgeNumberShowRow");
                                }
                                if ("include-muted-chats".equalsIgnoreCase(str4)) {
                                    y("badgeNumberMutedRow");
                                }
                                if ("count-unread-messages".equalsIgnoreCase(str4)) {
                                    y("badgeNumberMessagesRow");
                                }
                                if ("new-contacts".equalsIgnoreCase(str4)) {
                                    y("contactJoinedRow");
                                }
                                if ("pinned-messages".equalsIgnoreCase(str4)) {
                                    y("pinnedMessageRow");
                                }
                                if ("reset".equalsIgnoreCase(str4)) {
                                    y("resetNotificationsRow");
                                    return true;
                                }
                            } else if ("privacy".equalsIgnoreCase(str3)) {
                                if ("data-settings".equalsIgnoreCase(str4) && "delete-cloud-drafts".equalsIgnoreCase(str9)) {
                                    u(new DataSettingsActivity());
                                    y("clearDraftsRow");
                                    return true;
                                }
                                if (!TextUtils.isEmpty(str9) && "blocked".equalsIgnoreCase(str4)) {
                                    u(new rw8());
                                    return true;
                                }
                                if (!TextUtils.isEmpty(str9) && "active-websites".equalsIgnoreCase(str4)) {
                                    u(new SessionsActivity(1));
                                    if (!"disconnect-all".equalsIgnoreCase(str9)) {
                                        return true;
                                    }
                                    y("terminateAllSessionsRow");
                                    return true;
                                }
                                if (!TextUtils.isEmpty(str9) && "passcode".equalsIgnoreCase(str4)) {
                                    oc6 oc6Var = new oc6(this, str9, (byte) 0);
                                    e o0 = PasscodeActivity.o0();
                                    u(o0);
                                    if (o0 instanceof x8) {
                                        ((x8) o0).E = oc6Var;
                                        return true;
                                    }
                                    if (o0 instanceof PasscodeActivity) {
                                        ((PasscodeActivity) o0).V = oc6Var;
                                        return true;
                                    }
                                } else {
                                    if (!TextUtils.isEmpty(str9) && "2sv".equalsIgnoreCase(str4)) {
                                        p();
                                        this.h = ConnectionsManager.getInstance(i4).sendRequest(new TL_account.getPassword(), new oz3(this, str9, (byte) 16), 10);
                                        return true;
                                    }
                                    if (TextUtils.isEmpty(str9) || !"passkey".equalsIgnoreCase(str4)) {
                                        str = "data-settings";
                                        str2 = "birthdayRow";
                                    } else {
                                        str = "data-settings";
                                        str2 = "birthdayRow";
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            p();
                                            byte b2 = 0;
                                            this.h = ConnectionsManager.getInstance(i4).sendRequestTyped(new TL_account.getPasskeys(), new tc(b2), new pc6(this, str9, b2));
                                            return true;
                                        }
                                    }
                                    if (!TextUtils.isEmpty(str9) && "auto-delete".equalsIgnoreCase(str4) && f().q0 >= 0) {
                                        u(new f80());
                                        return true;
                                    }
                                    if (!TextUtils.isEmpty(str9) && ("phone-number".equalsIgnoreCase(str4) || "last-seen".equalsIgnoreCase(str4) || "profile-photos".equalsIgnoreCase(str4) || "bio".equalsIgnoreCase(str4) || "gifts".equalsIgnoreCase(str4) || "birthday".equalsIgnoreCase(str4) || "saved-music".equalsIgnoreCase(str4) || "forwards".equalsIgnoreCase(str4) || "calls".equalsIgnoreCase(str4) || "voice".equalsIgnoreCase(str4) || "messages".equalsIgnoreCase(str4) || "invites".equalsIgnoreCase(str4))) {
                                        if ("phone-number".equalsIgnoreCase(str4)) {
                                            i2 = 6;
                                        } else {
                                            if (!"last-seen".equalsIgnoreCase(str4)) {
                                                if ("profile-photos".equalsIgnoreCase(str4)) {
                                                    i2 = 4;
                                                } else if ("bio".equalsIgnoreCase(str4)) {
                                                    i2 = 9;
                                                } else if ("gifts".equalsIgnoreCase(str4)) {
                                                    i2 = 12;
                                                } else if ("birthday".equalsIgnoreCase(str4)) {
                                                    i2 = 11;
                                                } else if ("saved-music".equalsIgnoreCase(str4)) {
                                                    i2 = 14;
                                                } else if ("forwards".equalsIgnoreCase(str4)) {
                                                    i2 = 5;
                                                } else if ("calls".equalsIgnoreCase(str4)) {
                                                    i2 = "p2p".equalsIgnoreCase(str9) ? 3 : 2;
                                                } else if ("voice".equalsIgnoreCase(str4)) {
                                                    i2 = 8;
                                                } else if ("messages".equalsIgnoreCase(str4)) {
                                                    i2 = 10;
                                                } else if ("invites".equalsIgnoreCase(str4)) {
                                                    i2 = 1;
                                                }
                                            }
                                            i2 = 0;
                                        }
                                        u(new PrivacyControlActivity(i2));
                                        if ("birthday".equalsIgnoreCase(str4) && "add".equalsIgnoreCase(str9)) {
                                            y("setBirthdayRow");
                                        }
                                        if ("always-share".equalsIgnoreCase(str9) || "always-share".equalsIgnoreCase(str6) || "always".equalsIgnoreCase(str9) || "always".equalsIgnoreCase(str6)) {
                                            y("everybodyRow");
                                        }
                                        if ("never-share".equalsIgnoreCase(str9) || "never-share".equalsIgnoreCase(str6) || "never".equalsIgnoreCase(str9) || "never".equalsIgnoreCase(str6)) {
                                            y("nobodyRow");
                                        }
                                        if ("gifts".equalsIgnoreCase(str4) && "show-icon".equalsIgnoreCase(str9)) {
                                            y("showGiftIconRow");
                                        }
                                        if ("gifts".equalsIgnoreCase(str4) && "accepted-types".equalsIgnoreCase(str9)) {
                                            y("giftTypesHeaderRow");
                                        }
                                        if ("messages".equalsIgnoreCase(str4) && "set-price".equalsIgnoreCase(str9)) {
                                            y("priceRow");
                                        }
                                        if ("messages".equalsIgnoreCase(str4) && "remove-fee".equalsIgnoreCase(str9)) {
                                            y("alwaysShareRow");
                                        }
                                        if ("last-seen".equalsIgnoreCase(str4) && "hide-read-time".equalsIgnoreCase(str9)) {
                                            y("readRow");
                                        }
                                        if ("profile-photos".equalsIgnoreCase(str4)) {
                                            if ("set-public".equalsIgnoreCase(str9)) {
                                                y("photoForRestRow");
                                            }
                                            if ("update-public".equalsIgnoreCase(str9)) {
                                                y("photoForRestRow");
                                            }
                                            if ("remove-public".equalsIgnoreCase(str9)) {
                                                y("currentPhotoForRestRow");
                                                return true;
                                            }
                                        }
                                    } else if (mj7.s1(i4).n4.U0.f() || !"archive-and-mute".equalsIgnoreCase(str4)) {
                                        u(new PrivacySettingsActivity());
                                        if ("blocked".equalsIgnoreCase(str4)) {
                                            y("blockedRow");
                                        }
                                        if ("active-websites".equalsIgnoreCase(str4)) {
                                            y("webSessionsRow");
                                        }
                                        if ("passcode".equalsIgnoreCase(str4)) {
                                            y("passcodeRow");
                                        }
                                        if ("2sv".equalsIgnoreCase(str4)) {
                                            y("passwordRow");
                                        }
                                        if ("passkey".equalsIgnoreCase(str4)) {
                                            y("passkeysRow");
                                        }
                                        if ("auto-delete".equalsIgnoreCase(str4)) {
                                            y("autoDeleteMesages");
                                        }
                                        if ("login-email".equalsIgnoreCase(str4)) {
                                            y("emailLoginRow");
                                        }
                                        if ("phone-number".equalsIgnoreCase(str4)) {
                                            y("phoneNumberRow");
                                        }
                                        if ("last-seen".equalsIgnoreCase(str4)) {
                                            y("lastSeenRow");
                                        }
                                        if ("profile-photos".equalsIgnoreCase(str4)) {
                                            y("profilePhotoRow");
                                        }
                                        if ("bio".equalsIgnoreCase(str4)) {
                                            y("bioRow");
                                        }
                                        if ("gifts".equalsIgnoreCase(str4)) {
                                            y("giftsRow");
                                        }
                                        if ("birthday".equalsIgnoreCase(str4)) {
                                            y(str2);
                                        }
                                        if ("saved-music".equalsIgnoreCase(str4)) {
                                            y("musicRow");
                                        }
                                        if ("forwards".equalsIgnoreCase(str4)) {
                                            y("forwardsRow");
                                        }
                                        if ("calls".equalsIgnoreCase(str4)) {
                                            y("callsRow");
                                        }
                                        if ("voice".equalsIgnoreCase(str4)) {
                                            y("voicesRow");
                                        }
                                        if ("messages".equalsIgnoreCase(str4)) {
                                            y("noncontactsRow");
                                        }
                                        if ("invites".equalsIgnoreCase(str4)) {
                                            y("groupsRow");
                                        }
                                        if ("self-destruct".equalsIgnoreCase(str4)) {
                                            y("deleteAccountRow");
                                        }
                                        if ("archive-and-mute".equalsIgnoreCase(str4)) {
                                            y("newChatsRow");
                                        }
                                        if (str.equalsIgnoreCase(str4)) {
                                            if ("sync-contacts".equalsIgnoreCase(str9)) {
                                                y("contactsSyncRow");
                                            }
                                            if ("delete-synced".equalsIgnoreCase(str9)) {
                                                y("contactsDeleteRow");
                                            }
                                            if ("suggest-contacts".equalsIgnoreCase(str9)) {
                                                y("contactsSuggestRow");
                                            }
                                            if ("clear-payment-info".equalsIgnoreCase(str9)) {
                                                y("paymentsClearRow");
                                            }
                                            if ("link-previews".equalsIgnoreCase(str9)) {
                                                y("secretWebpageRow");
                                            }
                                            if ("map-provider".equalsIgnoreCase(str9)) {
                                                y("secretMapRow");
                                                return true;
                                            }
                                        }
                                    }
                                }
                            } else if ("data".equalsIgnoreCase(str3)) {
                                if ("storage".equalsIgnoreCase(str4)) {
                                    "clear-cache".equalsIgnoreCase(str9);
                                    u(new l81());
                                    return true;
                                }
                                if ("usage".equalsIgnoreCase(str4)) {
                                    vb3 vb3Var = new vb3();
                                    u(vb3Var);
                                    if ("mobile".equalsIgnoreCase(str9)) {
                                        vb3Var.b.f(1, 1);
                                    }
                                    if ("wifi".equalsIgnoreCase(str9)) {
                                        vb3Var.b.f(2, 2);
                                    }
                                    if ("roaming".equalsIgnoreCase(str9)) {
                                        vb3Var.b.f(3, 3);
                                    }
                                    if ("reset".equalsIgnoreCase(str9)) {
                                        vb3Var.y0();
                                        return true;
                                    }
                                } else {
                                    if ("auto-download".equalsIgnoreCase(str4)) {
                                        if ("mobile".equalsIgnoreCase(str9) || "wifi".equalsIgnoreCase(str9) || "roaming".equalsIgnoreCase(str9)) {
                                            if (!"mobile".equalsIgnoreCase(str9)) {
                                                if ("wifi".equalsIgnoreCase(str9)) {
                                                    i = 1;
                                                } else if ("roaming".equalsIgnoreCase(str9)) {
                                                    i = 2;
                                                }
                                                u(new DataAutoDownloadActivity(i));
                                                if ("enable".equalsIgnoreCase(str6)) {
                                                    y("autoDownloadRow");
                                                }
                                                if ("usage".equalsIgnoreCase(str6)) {
                                                    y("usageProgressRow");
                                                }
                                                if ("photos".equalsIgnoreCase(str6)) {
                                                    y("photosRow");
                                                }
                                                if ("stories".equalsIgnoreCase(str6)) {
                                                    y("storiesRow");
                                                }
                                                if ("videos".equalsIgnoreCase(str6)) {
                                                    y("videosRow");
                                                }
                                                if ("files".equalsIgnoreCase(str6)) {
                                                    y("filesRow");
                                                    return true;
                                                }
                                            }
                                            i = 0;
                                            u(new DataAutoDownloadActivity(i));
                                            if ("enable".equalsIgnoreCase(str6)) {
                                            }
                                            if ("usage".equalsIgnoreCase(str6)) {
                                            }
                                            if ("photos".equalsIgnoreCase(str6)) {
                                            }
                                            if ("stories".equalsIgnoreCase(str6)) {
                                            }
                                            if ("videos".equalsIgnoreCase(str6)) {
                                            }
                                            if ("files".equalsIgnoreCase(str6)) {
                                            }
                                        } else if ("reset".equalsIgnoreCase(str9)) {
                                            u(new DataSettingsActivity());
                                            y("resetDownloadRow");
                                            return true;
                                        }
                                    }
                                    if (!TextUtils.isEmpty(str6) && "save-to-photos".equalsIgnoreCase(str4)) {
                                        u(new SaveToGallerySettingsActivity(e37.j("groups".equalsIgnoreCase(str9) ? 2 : "channels".equalsIgnoreCase(str9) ? 4 : 1, TeXSymbolParser.TYPE_ATTR)));
                                        if ("max-video-size".equalsIgnoreCase(str6)) {
                                            y("maxVideoSizeRow");
                                        }
                                        if ("add-exception".equalsIgnoreCase(str6)) {
                                            y("addExceptionRow");
                                        }
                                        if ("delete-all".equalsIgnoreCase(str6)) {
                                            y("deleteAllExceptionsRow");
                                            return true;
                                        }
                                    } else if (!TextUtils.isEmpty(str9) && "proxy".equalsIgnoreCase(str4)) {
                                        u(new ProxyListActivity());
                                        if ("use-proxy".equalsIgnoreCase(str9)) {
                                            y("useProxyRow");
                                        }
                                        if ("add-proxy".equalsIgnoreCase(str9)) {
                                            y("proxyAddRow");
                                            return true;
                                        }
                                    } else {
                                        if ("pause-music".equalsIgnoreCase(str4)) {
                                            u(new ThemeActivity(0));
                                            y("pauseOnMediaRow");
                                            return true;
                                        }
                                        if ("pause-music-on-record".equalsIgnoreCase(str4)) {
                                            u(new ThemeActivity(0));
                                            y("pauseOnRecordRow");
                                            return true;
                                        }
                                        if ("raise-to-listen".equalsIgnoreCase(str4)) {
                                            u(new ThemeActivity(0));
                                            y("raiseToListenRow");
                                            return true;
                                        }
                                        if ("raise-to-speak".equalsIgnoreCase(str4)) {
                                            u(new ThemeActivity(0));
                                            y("raiseToSpeakRow");
                                            return true;
                                        }
                                        if ("show-18-contnet".equalsIgnoreCase(str4)) {
                                            u(new ThemeActivity(0));
                                            y("sensitiveContentRow");
                                            return true;
                                        }
                                        u(new DataSettingsActivity());
                                        if ("save-to-photos".equalsIgnoreCase(str4)) {
                                            if ("chats".equalsIgnoreCase(str9)) {
                                                y("saveToGalleryPeerRow");
                                            }
                                            if ("groups".equalsIgnoreCase(str9)) {
                                                y("saveToGalleryGroupsRow");
                                            }
                                            if ("channels".equalsIgnoreCase(str9)) {
                                                y("saveToGalleryChannelsRow");
                                            }
                                        }
                                        if ("use-less-data".equalsIgnoreCase(str4)) {
                                            y("useLessDataForCallsRow");
                                        }
                                        if ("proxy".equalsIgnoreCase(str4)) {
                                            y("proxyRow");
                                            return true;
                                        }
                                    }
                                }
                            } else if ("appearance".equalsIgnoreCase(str3)) {
                                if ("themes".equalsIgnoreCase(str4) || "theme".equalsIgnoreCase(str4)) {
                                    u(new ThemeActivity(3));
                                    if ("create".equalsIgnoreCase(str9)) {
                                        y("createNewThemeRow");
                                        return true;
                                    }
                                } else if (!TextUtils.isEmpty(str9) && ("wallpaper".equalsIgnoreCase(str4) || "wallpapers".equalsIgnoreCase(str4))) {
                                    u(new WallpapersListActivity(0));
                                    if ("set".equalsIgnoreCase(str9) || "choose-photo".equalsIgnoreCase(str9)) {
                                        y("uploadImageRow");
                                        return true;
                                    }
                                } else {
                                    if (!TextUtils.isEmpty(str9) && ("your-color".equalsIgnoreCase(str4) || "color".equalsIgnoreCase(str4))) {
                                        u(new yc8());
                                        return true;
                                    }
                                    if (TextUtils.isEmpty(str9) || !"stickers-and-emoji".equalsIgnoreCase(str4)) {
                                        u(new ThemeActivity(0));
                                        if ("wallpaper".equalsIgnoreCase(str4) || "wallpapers".equalsIgnoreCase(str4)) {
                                            y("backgroundRow");
                                        }
                                        if ("your-color".equalsIgnoreCase(str4) || "color".equalsIgnoreCase(str4)) {
                                            y("changeUserColor");
                                        }
                                        if ("auto-night-mode".equalsIgnoreCase(str4)) {
                                            y("nightThemeRow");
                                        }
                                        if ("text-size".equalsIgnoreCase(str4)) {
                                            y("textSizeRow");
                                        }
                                        if ("message-corners".equalsIgnoreCase(str4)) {
                                            y("bubbleRadiusRow");
                                        }
                                        if ("animations".equalsIgnoreCase(str4)) {
                                            y("liteModeRow");
                                        }
                                        if ("stickers-and-emoji".equalsIgnoreCase(str4)) {
                                            y("stickersRow");
                                        }
                                        if ("app-icon".equalsIgnoreCase(str4)) {
                                            y("appIconSelectorRow");
                                        }
                                        if ("tap-for-next-media".equalsIgnoreCase(str4)) {
                                            y("nextMediaTapRow");
                                            return true;
                                        }
                                    } else {
                                        if (!TextUtils.isEmpty(str6) && "archived".equalsIgnoreCase(str9)) {
                                            u(new gt(0));
                                            return true;
                                        }
                                        if (!"emoji".equalsIgnoreCase(str9) || TextUtils.isEmpty(str6) || "large".equalsIgnoreCase(str6) || "dynamic-order".equalsIgnoreCase(str6)) {
                                            u(new StickersActivity(0, null));
                                            if ("trending".equalsIgnoreCase(str9)) {
                                                y("featuredRow");
                                            }
                                            if ("archived".equalsIgnoreCase(str9)) {
                                                y("archivedRow");
                                            }
                                            if ("emoji".equalsIgnoreCase(str9) && "large".equalsIgnoreCase(str6)) {
                                                y("largeEmojiRow");
                                                return true;
                                            }
                                            if ("emoji".equalsIgnoreCase(str9) && "dynamic-order".equalsIgnoreCase(str6)) {
                                                y("dynamicPackOrder");
                                                return true;
                                            }
                                            if ("emoji".equalsIgnoreCase(str9)) {
                                                y("emojiPacksRow");
                                                return true;
                                            }
                                        } else {
                                            if (!TextUtils.isEmpty(str8) && "archived".equalsIgnoreCase(str6)) {
                                                u(new gt(5));
                                                return true;
                                            }
                                            u(new StickersActivity(5, null));
                                            if ("suggest".equalsIgnoreCase(str6)) {
                                                y("suggestRow");
                                                return true;
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (!"power-saving".equalsIgnoreCase(str3)) {
                                    boolean equalsIgnoreCase2 = "stars".equalsIgnoreCase(str3);
                                    LaunchActivity launchActivity = this.a;
                                    if (equalsIgnoreCase2) {
                                        if ("top-up".equalsIgnoreCase(str4)) {
                                            new a9b(launchActivity, null).show();
                                            return true;
                                        }
                                        if ("stats".equalsIgnoreCase(str4)) {
                                            u(new ju0(0, f().e()));
                                            return true;
                                        }
                                        if ("gift".equalsIgnoreCase(str4)) {
                                            e7b.t(i4).r();
                                            u25.b1(zk0.a(i4).b());
                                            return true;
                                        }
                                        if ("earn".equalsIgnoreCase(str4)) {
                                            u(new zh1(f().e()));
                                            return true;
                                        }
                                        u(new k9b());
                                        return true;
                                    }
                                    if ("premium".equalsIgnoreCase(str3)) {
                                        u(new PremiumPreviewFragment());
                                        return true;
                                    }
                                    if ("business".equalsIgnoreCase(str3)) {
                                        u(new PremiumPreviewFragment(1, "link"));
                                        if (!"do-not-hide-ads".equalsIgnoreCase(str4)) {
                                            return true;
                                        }
                                        y("showAdsRow");
                                        return true;
                                    }
                                    if ("ton".equalsIgnoreCase(str3)) {
                                        u(new yrb());
                                        return true;
                                    }
                                    if ("send-gift".equalsIgnoreCase(str3)) {
                                        if ("self".equalsIgnoreCase(str4)) {
                                            new q35(this.a, this.b, f().e(), null, null).show();
                                            return true;
                                        }
                                        u25.a1(false, zk0.a(i4).b());
                                        return true;
                                    }
                                    if ("ask-question".equalsIgnoreCase(str3) || "ask-a-question".equalsIgnoreCase(str3)) {
                                        dk.R(LaunchActivity.S(), null).show();
                                        return true;
                                    }
                                    if ("faq".equalsIgnoreCase(str3)) {
                                        v11.u(launchActivity, ii6.L0(2131743796));
                                        return true;
                                    }
                                    if ("features".equalsIgnoreCase(str3)) {
                                        v11.u(launchActivity, ii6.L0(2131743794));
                                        return true;
                                    }
                                    if ("privacy-policy".equalsIgnoreCase(str3)) {
                                        v11.u(launchActivity, ii6.L0(2131746425));
                                        return true;
                                    }
                                    u(new ala());
                                    return true;
                                }
                                hf6 hf6Var = new hf6();
                                u(hf6Var);
                                if ("videos".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(1024);
                                }
                                if ("gifs".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(2048);
                                }
                                if ("stickers".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(3);
                                }
                                if ("emoji".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(28700);
                                }
                                if ("effects".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(360928);
                                }
                                if ("call-animations".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(512);
                                }
                                if ("particles".equalsIgnoreCase(str4)) {
                                    hf6Var.b0(131072);
                                }
                                if ("transitions".equalsIgnoreCase(str4)) {
                                    int i5 = 0;
                                    while (true) {
                                        ArrayList arrayList = hf6Var.s;
                                        if (i5 >= arrayList.size()) {
                                            break;
                                        }
                                        if (((bf6) arrayList.get(i5)).f) {
                                            hf6Var.b.j1(new qh((Object) hf6Var, i5, (byte) 10));
                                            return true;
                                        }
                                        i5++;
                                    }
                                }
                            }
                        }
                        return true;
                    }
                    if (TextUtils.isEmpty(str5)) {
                        u(new ThemeActivity(0));
                        y("browserRow");
                        return true;
                    }
                    u(new m8d(null));
                    if ("enable-browser".equalsIgnoreCase(str5)) {
                        y("enableRow");
                    }
                    if ("clear-cookies".equalsIgnoreCase(str5)) {
                        y("clearCookiesRow");
                    }
                    if ("clear-cache".equalsIgnoreCase(str5)) {
                        y("clearCacheRow");
                    }
                    if ("history".equalsIgnoreCase(str5)) {
                        y("historyRow");
                    }
                    if ("clear-history".equalsIgnoreCase(str5)) {
                        y("clearHistoryRow");
                    }
                    if ("never-open".equalsIgnoreCase(str5)) {
                        y("neverOpenRow");
                    }
                    if ("clear-list".equalsIgnoreCase(str5)) {
                        y("clearListRow");
                    }
                    if ("search".equalsIgnoreCase(str5)) {
                        y("searchRow");
                        return true;
                    }
                    return true;
                }
                if ("do-not-translate".equalsIgnoreCase(str4)) {
                    u(new zm9());
                    return true;
                }
                u(new LanguageSelectActivity());
                if ("show-button".equalsIgnoreCase(str4)) {
                    y("manualTranslationPosition");
                }
                if ("translate-chats".equalsIgnoreCase(str4)) {
                    y("autoTranslationPosition");
                    return true;
                }
            }
        }
        return true;
    }

    public final void n() {
        m95 c = m95.c(this.b);
        if (m != null) {
            return;
        }
        byte b = 13;
        byte b2 = 12;
        byte b3 = 1;
        if (!c.e()) {
            c D = c.D(this.b);
            if (!mj7.s1(this.b).n4.A0.f || D.P() || (D.e instanceof TL_wallet.TL_walletStateEmpty)) {
                v(new k1d(), false);
                return;
            }
            sz5 sz5Var = new sz5(this, r4, new rc6(this, b3), b2);
            sz5 sz5Var2 = new sz5(this, r4, sz5Var, b);
            Runnable[] runnableArr = {sz5Var2};
            m = sz5Var2;
            this.i = sz5Var2;
            p();
            D.E0(runnableArr[0]);
            bm.g3(sz5Var, 5000L);
            return;
        }
        a86 a86Var = new a86(this, c, (byte) 5);
        SharedPreferences sharedPreferences = mj7.s1(this.b).a4;
        e S = LaunchActivity.S();
        if (sharedPreferences.getBoolean("walletStakeLinkIntroShown", false) || S == null || S.getContext() == null) {
            a86Var.run();
            return;
        }
        if (c.b() != null) {
            sharedPreferences.edit().putBoolean("walletStakeLinkIntroShown", true).apply();
            o5d.i(S.getContext(), this.b, S.getResourceProvider(), a86Var);
            return;
        }
        sv7 f = sv7.f(this.b);
        ov7[] ov7VarArr = {r1};
        sz5 sz5Var3 = new sz5(this, r0, new sz5(f, ov7VarArr, a86Var, (byte) 10), b2);
        sz5 sz5Var4 = new sz5(this, r0, sz5Var3, b);
        Object[] objArr = {sz5Var4};
        m = sz5Var4;
        this.i = sz5Var4;
        p();
        ib5 ib5Var = new ib5(c, f, ov7VarArr, objArr[0], (byte) 1);
        f.a(ib5Var, sv7.g4);
        c.g(false);
        bm.g3(sz5Var3, 5000L);
    }

    public final boolean o(Uri uri) {
        Uri t = t(uri);
        List<String> pathSegments = t.getPathSegments();
        if (pathSegments != null) {
            ArrayList arrayList = new ArrayList(pathSegments);
            String authority = t.getAuthority();
            if (!TextUtils.isEmpty(authority)) {
                arrayList.add(0, authority);
            }
            if (arrayList.isEmpty() || "connect".equalsIgnoreCase((String) arrayList.get(0))) {
                try {
                    if ("2".equals(t.getQueryParameter("v"))) {
                        String queryParameter = t.getQueryParameter("id");
                        String queryParameter2 = t.getQueryParameter("r");
                        String queryParameter3 = t.getQueryParameter("trace_id");
                        String queryParameter4 = t.getQueryParameter("e");
                        String queryParameter5 = t.getQueryParameter("ret");
                        if (queryParameter5 == null || !q(queryParameter5)) {
                            queryParameter5 = "back";
                        }
                        String str = queryParameter5;
                        if (queryParameter2 != null) {
                            String string = new JSONObject(queryParameter2).getString("manifestUrl");
                            p();
                            c D = c.D(this.b);
                            D.E0(new wo0((Object) this, (Object) D, (Object) queryParameter, (Object) string, (Object) queryParameter2, (Object) queryParameter3, (Object) queryParameter4, (Object) str, (byte) 6));
                            return false;
                        }
                        if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter3)) {
                            p();
                            w(queryParameter, 0, queryParameter3, str);
                            return true;
                        }
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    return false;
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.f || this.g) {
            return;
        }
        u11 u11Var = this.c;
        if (u11Var == null) {
            de deVar = this.e;
            if (deVar == null) {
                deVar = new de(3, null, this.a);
                this.e = deVar;
            }
            deVar.setOnCancelListener(new lt0(this, (byte) 11));
            this.e.r(300L);
        } else {
            u11Var.b = new rc6(this, (byte) 0);
            u11Var.d();
        }
        this.f = true;
    }

    public final void u(e eVar) {
        v(eVar, false);
    }

    public final void v(e eVar, boolean z) {
        LaunchActivity launchActivity = this.a;
        launchActivity.u0(eVar, z, false);
        if (bm.R1()) {
            launchActivity.p0.V(true, true);
            launchActivity.r0.V(true, true);
        }
    }

    public final void w(String str, int i, String str2, String str3) {
        if (!this.k) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                tonconnectgetpending.dapp_client_id = str;
                this.h = ConnectionsManager.getInstance(this.b).sendRequestTyped(tonconnectgetpending, new tc((byte) 0), new la5(this, str, str2, str3, i));
                return;
            }
        }
        c();
    }

    public final void x(String str) {
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed() || "none".equals(str)) {
            return;
        }
        if (!"back".equals(str)) {
            v11.w(launchActivity, str, false);
        } else if (this.d) {
            launchActivity.moveTaskToBack(true);
        }
    }

    public final void y(String str) {
        bm.i3(this.a.N(), str);
    }
}
