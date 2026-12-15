// default package

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zha implements id9, kk9, z59 {
    public static zha f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public zha(File file) {
        this.a = (byte) 8;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(Y(bufferedReader));
        ip6 ip6Var = (ip6) hashMap.get("content-type");
        String str = ip6Var == null ? null : (String) ip6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            hp6 hp6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (hp6Var != null) {
                        hp6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(hp6Var);
                        ip6 ip6Var2 = (ip6) hp6Var.a.get("content-location");
                        hashMap2.put(ip6Var2 == null ? null : ip6Var2.a, hp6Var);
                    }
                    hp6Var = new hp6();
                    hp6Var.b = (File) this.b;
                    hp6Var.a.putAll(Y(bufferedReader));
                    hp6Var.c = jArr[0];
                }
            }
            if (hp6Var != null && hp6Var.c != 0 && hp6Var.d != 0) {
                arrayList.add(hp6Var);
                ip6 ip6Var3 = (ip6) hp6Var.a.get("content-location");
                hashMap2.put(ip6Var3 != null ? ip6Var3.a : null, hp6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized zha E() {
        zha zhaVar;
        synchronized (zha.class) {
            zhaVar = f;
            if (zhaVar == null) {
                zhaVar = new zha((byte) 0);
                f = zhaVar;
            }
        }
        return zhaVar;
    }

    public static boolean O() {
        return lj7.e1().getBoolean("voice_field_save_text", true);
    }

    public static void Z(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static void c(String str, String str2, HashMap hashMap) {
        ip6 ip6Var = new ip6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    ip6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = zu2.l(1, 1, trim3);
                    }
                    ip6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), ip6Var);
    }

    public final ArrayList A() {
        ArrayList arrayList = new ArrayList();
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                arrayList.add(uu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final float B() {
        n7 n7Var = ((fyc) this.e).b0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean C(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        fyc fycVar = (fyc) this.e;
        if (fycVar.O != null) {
            ChatActivityEnterView chatActivityEnterView = fycVar.b.a;
            mwa mwaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (mwaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                mwaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > bm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - bm.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - bm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= bm.M(80.0f)) {
                        return false;
                    }
                }
                fycVar.O.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final List D() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final float F() {
        gw1 gw1Var = ((fyc) this.e).b.a.E3;
        if (gw1Var == null) {
            return 0.0f;
        }
        if (gw1Var.T8 != null) {
            return gw1Var.d9 * 0.2f;
        }
        return gw1Var.Z8 * (gw1Var.b9 != null ? gw1Var.c9 : 1.0f);
    }

    public final float G() {
        az1 az1Var = ((fyc) this.e).b.a.F0;
        return az1Var != null ? az1Var.getTextSize() : bm.M(18.0f);
    }

    public final boolean H(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean I() {
        gw1 gw1Var = ((fyc) this.e).b.a.E3;
        return gw1Var == null || !gw1Var.z();
    }

    public final boolean J() {
        return DictationAsr.P() && DictationAsr.R().length > 0;
    }

    public final boolean K(Context context) {
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void L(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = k9d.A0.matcher(trim);
            int i2 = 0;
            while (true) {
                if (!matcher.find()) {
                    break;
                }
                if (matcher.group(0).indexOf(48) == 40) {
                    i2++;
                } else {
                    i2--;
                    if (i2 == 0) {
                        L(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(o40.j("Premature end of parens in ", trim));
            }
        }
        int i3 = 0;
        while (true) {
            String[] strArr = (String[]) this.e;
            if (i3 < strArr.length) {
                String str2 = strArr[i3];
                Locale locale = Locale.US;
                Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                if (matcher2.find()) {
                    L(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        L(i, group, hashMap);
                        return;
                    }
                }
                i3++;
            } else {
                try {
                    Integer.parseInt(trim);
                    return;
                } catch (Exception unused) {
                    Locale locale2 = Locale.US;
                    if (Pattern.compile("(?!if|return|true|false)([a-zA-Z_$][a-zA-Z_$0-9]*)$").matcher(trim).find()) {
                        return;
                    }
                    if (trim.charAt(0) == '\"' && trim.charAt(trim.length() - 1) == '\"') {
                        return;
                    }
                    try {
                        new JSONObject(trim).toString();
                        return;
                    } catch (Exception unused2) {
                        Locale locale3 = Locale.US;
                        Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher3.find()) {
                            matcher3.group(1);
                            L(i - 1, matcher3.group(2), hashMap);
                            return;
                        }
                        Matcher matcher4 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\.([^(]+)|\\[([^]]+)\\])\\s*(?:\\(+([^()]*)\\))?$").matcher(trim);
                        if (matcher4.find()) {
                            String group2 = matcher4.group(1);
                            String group3 = matcher4.group(2);
                            String group4 = matcher4.group(3);
                            if (TextUtils.isEmpty(group3)) {
                                group3 = group4;
                            }
                            group3.replace("\"", "");
                            String group5 = matcher4.group(4);
                            if (hashMap.get(group2) == null) {
                                ArrayList arrayList = (ArrayList) this.c;
                                Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.b);
                                String str3 = null;
                                while (true) {
                                    if (!matcher5.find()) {
                                        break;
                                    }
                                    String group6 = matcher5.group();
                                    String group7 = matcher5.group(2);
                                    if (TextUtils.isEmpty(group7)) {
                                        str3 = group7;
                                    } else {
                                        if (!arrayList.contains(group6)) {
                                            arrayList.add(matcher5.group());
                                        }
                                        str3 = group7;
                                    }
                                }
                                Matcher matcher6 = Pattern.compile("((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+'))\\s*:\\s*function\\(([a-z,]+)\\)\\{([^}]+)\\}").matcher(str3);
                                while (matcher6.find()) {
                                    h(matcher6.group(3), matcher6.group(2).split(","));
                                }
                            }
                            if (group5 != null) {
                                if (trim.charAt(trim.length() - 1) != ')') {
                                    throw new Exception("last char not ')'");
                                }
                                if (group5.length() != 0) {
                                    for (String str4 : group5.split(",")) {
                                        L(i, str4, hashMap);
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Matcher matcher7 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher7.find()) {
                            hashMap.get(matcher7.group(1));
                            L(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.d;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    v(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                M(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(io4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                M(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(io4.q("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public final void M(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = k9d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = k9d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        L(i, trim, hashMap);
    }

    public final boolean N() {
        gw1 gw1Var = ((fyc) this.e).b.a.E3;
        if (gw1Var == null) {
            return false;
        }
        if (gw1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = gw1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final void P(uu4 uu4Var) {
        dt4 dt4Var = uu4Var.c;
        String str = dt4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(dt4Var.e, uu4Var);
        if (hu4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + dt4Var);
        }
    }

    public final void Q(uu4 uu4Var) {
        HashMap hashMap = (HashMap) this.c;
        dt4 dt4Var = uu4Var.c;
        if (dt4Var.T) {
            ((ku4) this.e).f(dt4Var);
        }
        if (hashMap.get(dt4Var.e) == uu4Var && ((uu4) hashMap.put(dt4Var.e, null)) != null && hu4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + dt4Var);
        }
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.e).values().iterator();
        while (it.hasNext()) {
            r((long[]) it.next(), uptimeMillis);
        }
        this.e = new LinkedHashMap();
    }

    public final void U(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((fyc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void V(float f2, float f3) {
        vxc vxcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        fyc fycVar = (fyc) this.e;
        c cVar = fycVar.b;
        vxc vxcVar2 = fycVar.O;
        boolean z = (vxcVar2 == null || vxcVar2.Q) ? false : true;
        if (Float.isNaN(f2) || (vxcVar = fycVar.O) == null || (fycVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        vxcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void W(float f2) {
        fyc fycVar = (fyc) this.e;
        n7 n7Var = fycVar.b0;
        if (n7Var == null || Math.abs(n7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        fycVar.b0.setAlpha(f2);
    }

    public final void X(float f2, float f3, float f4, float f5) {
        fyc fycVar = (fyc) this.e;
        int[] iArr = fycVar.i0;
        int[] iArr2 = fycVar.h0;
        n7 n7Var = fycVar.b0;
        if (n7Var == null || fycVar.O == null) {
            return;
        }
        int max = Math.max(1, Math.round(f4 - f2));
        int max2 = Math.max(1, Math.round(f5 - f3));
        ViewGroup.LayoutParams layoutParams = n7Var.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
            layoutParams.width = max;
            layoutParams.height = max2;
            n7Var.setLayoutParams(layoutParams);
        }
        Rect clipBounds = n7Var.getClipBounds();
        if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
            n7Var.setClipBounds(new Rect(0, 0, max, max2));
        }
        fycVar.O.getLocationInWindow(iArr2);
        n7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - n7Var.getTranslationX();
        float translationY = iArr[1] - n7Var.getTranslationY();
        n7Var.setTranslationX((iArr2[0] + f2) - translationX);
        n7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final HashMap Y(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                }
                if (str == null || sb == null) {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = io4.r(trim3);
                            str = trim2;
                        } else {
                            c(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            c(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            c(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void a(tv7 tv7Var) {
        ((ArrayList) this.c).add(tv7Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a0(rz2 rz2Var) {
        u0a u0aVar;
        int i;
        jq7 jq7Var;
        Throwable th;
        jq7 jq7Var2;
        zha zhaVar;
        try {
            if (rz2Var instanceof u0a) {
                u0aVar = (u0a) rz2Var;
                int i2 = u0aVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    u0aVar.e = i2 - TLObject.FLAG_31;
                    Object obj = u0aVar.c;
                    i = u0aVar.e;
                    mjc mjcVar = mjc.a;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        a9f.b(obj);
                        if (!(((gs2) this.c).v() instanceof qv5)) {
                            return mjcVar;
                        }
                        jq7Var = (jq7) this.b;
                        u0aVar.a = this;
                        u0aVar.b = jq7Var;
                        u0aVar.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jq7Var2 = u0aVar.b;
                            zhaVar = u0aVar.a;
                            try {
                                a9f.b(obj);
                                ((gs2) zhaVar.c).B(mjcVar);
                                jq7Var2.f(null);
                                return mjcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                jq7Var2.f(null);
                                throw th;
                            }
                        }
                        jq7 jq7Var3 = u0aVar.b;
                        zha zhaVar2 = u0aVar.a;
                        a9f.b(obj);
                        jq7Var = jq7Var3;
                        this = zhaVar2;
                    }
                    if (((gs2) this.c).v() instanceof qv5) {
                        jq7Var.f(null);
                        return mjcVar;
                    }
                    u0aVar.a = this;
                    u0aVar.b = jq7Var;
                    u0aVar.e = 2;
                    if (this.l(u0aVar) != m03Var) {
                        zhaVar = this;
                        jq7Var2 = jq7Var;
                        ((gs2) zhaVar.c).B(mjcVar);
                        jq7Var2.f(null);
                        return mjcVar;
                    }
                    return m03Var;
                }
            }
            if (((gs2) this.c).v() instanceof qv5) {
            }
        } catch (Throwable th3) {
            jq7 jq7Var4 = jq7Var;
            th = th3;
            jq7Var2 = jq7Var4;
            jq7Var2.f(null);
            throw th;
        }
        u0aVar = new u0a(this, rz2Var);
        Object obj2 = u0aVar.c;
        i = u0aVar.e;
        mjc mjcVar2 = mjc.a;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
    }

    public final void b(dt4 dt4Var) {
        if (((ArrayList) this.b).contains(dt4Var)) {
            km4.i(dt4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(dt4Var);
        }
        dt4Var.w = true;
    }

    public final gi0 b0(List list) {
        gi0 gi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList e = e(list);
        if (e.size() < 2) {
            return (gi0) l1f.a(e, null);
        }
        Collections.sort(e, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((gi0) e.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= e.size()) {
                break;
            }
            gi0 gi0Var2 = (gi0) e.get(i3);
            if (i2 == gi0Var2.c) {
                arrayList.add(new Pair(gi0Var2.b, Integer.valueOf(gi0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (gi0) e.get(0);
            }
        }
        gi0 gi0Var3 = (gi0) hashMap.get(arrayList);
        if (gi0Var3 != null) {
            return gi0Var3;
        }
        List subList = e.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((gi0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                gi0Var = (gi0) l1f.b(subList);
                break;
            }
            gi0Var = (gi0) subList.get(i);
            i6 += gi0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, gi0Var);
        return gi0Var;
    }

    public final Bundle c0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                zha zhaVar = new zha((byte) 11);
                zhaVar.c = new ArrayList((ArrayList) this.c);
                zhaVar.d = new ArrayList((ArrayList) this.d);
                zhaVar.b = (String) this.b;
                zhaVar.e = (String) this.e;
                return zhaVar;
            default:
                return super.clone();
        }
    }

    @Override // kk9
    public final void d() {
        bm.g3(new ek9((gw1) this.b, (Activity) this.c, (yxb) this.d, (ab7) this.e, (byte) 2), 200L);
    }

    public final ArrayList e(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Z(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Z(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            gi0 gi0Var = (gi0) list.get(i);
            if (!hashMap.containsKey(gi0Var.b) && !hashMap2.containsKey(Integer.valueOf(gi0Var.c))) {
                arrayList.add(gi0Var);
            }
        }
        return arrayList;
    }

    public final a50 f() {
        z57 z57Var;
        if (!((h2c) this.d).p() && (z57Var = (z57) this.e) != null) {
            k7f.f(((h2c) this.d).b(z57Var.a) != -1);
        }
        return new a50(this);
    }

    @Override // kk9
    public final void g() {
        bm.g3(new nn1((gw1) this.b, (ab7) this.e, (byte) 8), 200L);
    }

    @Override // z59
    public final Object get() {
        return new o9d((Executor) ((z59) this.b).get(), (a1a) ((z59) this.c).get(), (lp3) ((bn9) this.d).get(), (a1a) ((z59) this.e).get());
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            M(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final boolean i() {
        ChatActivityEnterView chatActivityEnterView = ((fyc) this.e).b.a;
        return (chatActivityEnterView.P || si3.B(chatActivityEnterView.F3)) ? false : true;
    }

    public final rm0 j(vxc vxcVar) {
        rm0 rm0Var;
        jm0 jm0Var;
        ChatActivityEnterView chatActivityEnterView = ((fyc) this.e).b.a;
        int i = ChatActivityEnterView.U7;
        ac2 F0 = chatActivityEnterView.F0();
        tm0 tm0Var = chatActivityEnterView.K1;
        if (tm0Var == null || F0 == null || (rm0Var = F0.r) == null || (jm0Var = rm0Var.w) == null) {
            return null;
        }
        return tm0Var.c(vxcVar, jm0Var, false);
    }

    @Override // kk9
    public final void k() {
        gw1 gw1Var = (gw1) this.b;
        gw1Var.showDialog(new rt8((e) gw1Var, 3, true));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(rz2 rz2Var) {
        ka3 ka3Var;
        int i;
        f93 f93Var;
        jb3 jb3Var = (jb3) this.e;
        if (rz2Var instanceof ka3) {
            ka3Var = (ka3) rz2Var;
            int i2 = ka3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ka3Var.d = i2 - TLObject.FLAG_31;
                Object obj = ka3Var.b;
                i = ka3Var.d;
                if (i != 0) {
                    a9f.b(obj);
                    List list = (List) this.d;
                    m03 m03Var = m03.a;
                    if (list == null || list.isEmpty()) {
                        ka3Var.a = this;
                        ka3Var.d = 1;
                        obj = jb3Var.h(false, ka3Var);
                    } else {
                        wx5 c = jb3Var.c();
                        na3 na3Var = new na3(jb3Var, this, null);
                        ka3Var.a = this;
                        ka3Var.d = 2;
                        obj = c.c(na3Var, ka3Var);
                    }
                    return m03Var;
                }
                if (i == 1) {
                    this = ka3Var.a;
                    a9f.b(obj);
                    f93Var = (f93) obj;
                } else {
                    if (i != 2) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = ka3Var.a;
                    a9f.b(obj);
                    f93Var = (f93) obj;
                }
                ((jb3) this.e).h.W(f93Var);
                return mjc.a;
            }
        }
        ka3Var = new ka3(this, rz2Var);
        Object obj2 = ka3Var.b;
        i = ka3Var.d;
        if (i != 0) {
        }
        ((jb3) this.e).h.W(f93Var);
        return mjc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // id9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        yd9 yd9Var;
        vd9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        yd9 yd9Var2;
        vd9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 13:
                gw1 gw1Var = (gw1) this.b;
                rg0 K6 = gw1Var.K6(((ab7) this.c).f1(), true);
                if (K6 instanceof yd2) {
                    yd9 yd9Var3 = ((yd2) K6).O;
                    vd9 k3 = yd9Var3.k(xd9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        gw1Var.tb(K6, (ab7) this.c, (jd9) this.d, view, f2, f3, xd9Var, false, (xd9Var == null && xd9Var.a) ? true : z, z2, false);
                        ((dr8) this.e).b(false);
                        break;
                    } else {
                        f10 = yd9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = yd9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(K6 instanceof lm1) || (k = (yd9Var = ((lm1) K6).a0).k(xd9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    gw1Var.tb(K6, (ab7) this.c, (jd9) this.d, view, f2, f3, xd9Var, false, (xd9Var == null && xd9Var.a) ? true : z, z2, false);
                    ((dr8) this.e).b(false);
                } else {
                    f10 = yd9Var.b + k.w + (k.z / 2.0f);
                    f4 = yd9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                gw1Var.tb(K6, (ab7) this.c, (jd9) this.d, view, f2, f3, xd9Var, false, (xd9Var == null && xd9Var.a) ? true : z, z2, false);
                ((dr8) this.e).b(false);
                break;
            default:
                gw1 gw1Var2 = (gw1) this.b;
                rg0 K62 = gw1Var2.K6(((ab7) this.c).f1(), true);
                if (K62 instanceof yd2) {
                    yd9 yd9Var4 = ((yd2) K62).O;
                    vd9 k4 = yd9Var4.k(xd9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        gw1Var2.tb(K62, (ab7) this.c, (jd9) this.d, view, f6, f7, xd9Var, false, (xd9Var == null && xd9Var.a) ? true : z, z2, false);
                        ((s3c) this.e).b(false);
                        break;
                    } else {
                        f10 = yd9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = yd9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(K62 instanceof lm1) || (k2 = (yd9Var2 = ((lm1) K62).a0).k(xd9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    gw1Var2.tb(K62, (ab7) this.c, (jd9) this.d, view, f6, f7, xd9Var, false, (xd9Var == null && xd9Var.a) ? true : z, z2, false);
                    ((s3c) this.e).b(false);
                } else {
                    f10 = yd9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = yd9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                gw1Var2.tb(K62, (ab7) this.c, (jd9) this.d, view, f6, f7, xd9Var, false, (xd9Var == null && xd9Var.a) ? true : z, z2, false);
                ((s3c) this.e).b(false);
                break;
        }
    }

    @Override // id9
    public final boolean n() {
        byte b = this.a;
        return true;
    }

    @Override // id9
    public final boolean o() {
        byte b = this.a;
        return false;
    }

    public final void r(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.c;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                te teVar = (te) this.d;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = teVar.b;
                TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-j2));
                ge4 ge4Var = new ge4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, de4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                ge4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = de4.i(i2);
                if (i3 != null) {
                    de4.e.postRunnable(new wd4(i3, ge4Var, b));
                }
            }
        }
    }

    public final void s(ew7 ew7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                tv7 tv7Var = (tv7) obj;
                IconCompat a = tv7Var.a();
                boolean z = tv7Var.d;
                Bundle bundle2 = tv7Var.a;
                Notification.Action.Builder a2 = pw7.a(a != null ? t0f.a(a, null) : null, tv7Var.h, tv7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    qw7.a(a2, z);
                }
                if (i2 >= 31) {
                    rw7.a(a2, false);
                }
                ow7.a(a2, bundle3);
                si9[] si9VarArr = tv7Var.c;
                if (si9VarArr != null) {
                    for (RemoteInput remoteInput : si9.a(si9VarArr)) {
                        ow7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ow7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = ew7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            ew7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((xl4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // id9
    public final void u() {
        byte b = this.a;
    }

    public final String v(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.b);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            bg4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final dt4 w(String str) {
        uu4 uu4Var = (uu4) ((HashMap) this.c).get(str);
        if (uu4Var != null) {
            return uu4Var.c;
        }
        return null;
    }

    public final dt4 x(String str) {
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                dt4 dt4Var = uu4Var.c;
                if (!str.equals(dt4Var.e)) {
                    dt4Var = dt4Var.M.c.x(str);
                }
                if (dt4Var != null) {
                    return dt4Var;
                }
            }
        }
        return null;
    }

    @Override // id9
    public final boolean y() {
        byte b = this.a;
        return false;
    }

    public final ArrayList z() {
        ArrayList arrayList = new ArrayList();
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                arrayList.add(uu4Var);
            }
        }
        return arrayList;
    }

    private final void S() {
    }

    private final void T() {
    }

    public /* synthetic */ zha(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ zha(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public zha(l03 l03Var, gb3 gb3Var, uj1 uj1Var) {
        this.a = (byte) 15;
        this.b = l03Var;
        this.c = uj1Var;
        this.d = v6e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new akd((byte) 7);
        r16 r16Var = (r16) l03Var.c().get(zl5.c);
        if (r16Var != null) {
            r16Var.invokeOnCompletion(new op7(gb3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ zha(byte b, boolean z) {
        this.a = b;
    }

    public zha(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public zha(ca3 ca3Var, ia3 ia3Var, w68 w68Var) {
        this.a = (byte) 12;
        this.c = ca3Var;
        this.d = ia3Var;
        this.e = w68Var;
    }

    public zha(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 9:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 11:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public zha(String str) {
        this.a = (byte) 19;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public zha(hs4 hs4Var) {
        this.a = (byte) 2;
        this.b = hs4Var;
        this.c = null;
        this.d = h2c.a;
        this.e = null;
    }

    public zha(ii9 ii9Var, nq7 nq7Var, xt4 xt4Var, nq7 nq7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (ii9Var != null) {
            obj = yu5.q(ii9Var);
        } else {
            wu5 wu5Var = yu5.b;
            obj = ii9.e;
        }
        this.b = obj;
        this.c = nq7Var;
        this.d = xt4Var;
        this.e = nq7Var2;
    }

    public zha(vu3 vu3Var, HashSet hashSet, te teVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = vu3Var;
        this.c = hashSet;
        this.d = teVar;
    }

    public zha(jb3 jb3Var, List list) {
        this.a = (byte) 4;
        this.e = jb3Var;
        this.b = new jq7();
        this.c = u9e.a();
        this.d = eo2.k(list);
    }

    public zha(fyc fycVar, ViewGroup viewGroup) {
        this.a = (byte) 18;
        this.e = fycVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
