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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yja implements gf9, im9, w79 {
    public static yja f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public yja(File file) {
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
        zp6 zp6Var = (zp6) hashMap.get("content-type");
        String str = zp6Var == null ? null : (String) zp6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            yp6 yp6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (yp6Var != null) {
                        yp6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(yp6Var);
                        zp6 zp6Var2 = (zp6) yp6Var.a.get("content-location");
                        hashMap2.put(zp6Var2 == null ? null : zp6Var2.a, yp6Var);
                    }
                    yp6Var = new yp6();
                    yp6Var.b = (File) this.b;
                    yp6Var.a.putAll(Y(bufferedReader));
                    yp6Var.c = jArr[0];
                }
            }
            if (yp6Var != null && yp6Var.c != 0 && yp6Var.d != 0) {
                arrayList.add(yp6Var);
                zp6 zp6Var3 = (zp6) yp6Var.a.get("content-location");
                hashMap2.put(zp6Var3 != null ? zp6Var3.a : null, yp6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized yja E() {
        yja yjaVar;
        synchronized (yja.class) {
            yjaVar = f;
            if (yjaVar == null) {
                yjaVar = new yja((byte) 0);
                f = yjaVar;
            }
        }
        return yjaVar;
    }

    public static boolean O() {
        return pk7.e1().getBoolean("voice_field_save_text", true);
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

    public static void f(String str, String str2, HashMap hashMap) {
        zp6 zp6Var = new zp6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    zp6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = xu2.l(1, 1, trim3);
                    }
                    zp6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), zp6Var);
    }

    public final float A() {
        n7 n7Var = ((q1d) this.e).b0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override // gf9
    public final boolean B() {
        byte b = this.a;
        return false;
    }

    public final boolean C(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        q1d q1dVar = (q1d) this.e;
        if (q1dVar.O != null) {
            ChatActivityEnterView chatActivityEnterView = q1dVar.b.a;
            oya oyaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (oyaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                oyaVar.getLocationInWindow(iArr4);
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
                q1dVar.O.getLocationInWindow(iArr2);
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
        zv1 zv1Var = ((q1d) this.e).b.a.E3;
        if (zv1Var == null) {
            return 0.0f;
        }
        if (zv1Var.V8 != null) {
            return zv1Var.f9 * 0.2f;
        }
        return zv1Var.b9 * (zv1Var.d9 != null ? zv1Var.e9 : 1.0f);
    }

    public final float G() {
        ty1 ty1Var = ((q1d) this.e).b.a.F0;
        return ty1Var != null ? ty1Var.getTextSize() : bm.M(18.0f);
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
        zv1 zv1Var = ((q1d) this.e).b.a.E3;
        return zv1Var == null || !zv1Var.z();
    }

    public final boolean J() {
        return DictationAsr.a0() && DictationAsr.c0().length > 0;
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
            Matcher matcher = tcd.A0.matcher(trim);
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
                                    j(matcher6.group(3), matcher6.group(2).split(","));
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
                                    t(matcher8.group(1));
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
                                    throw new Exception(ho4.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                M(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(ho4.q("Premature right-side return of ", str5, " in ", trim));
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
        Matcher matcher = tcd.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = tcd.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        L(i, trim, hashMap);
    }

    public final boolean N() {
        zv1 zv1Var = ((q1d) this.e).b.a.E3;
        if (zv1Var == null) {
            return false;
        }
        if (zv1Var.k9 != null) {
            return true;
        }
        Dialog visibleDialog = zv1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final void P(uu4 uu4Var) {
        et4 et4Var = uu4Var.c;
        String str = et4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(et4Var.e, uu4Var);
        if (hu4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + et4Var);
        }
    }

    public final void Q(uu4 uu4Var) {
        HashMap hashMap = (HashMap) this.c;
        et4 et4Var = uu4Var.c;
        if (et4Var.T) {
            ((ku4) this.e).f(et4Var);
        }
        if (hashMap.get(et4Var.e) == uu4Var && ((uu4) hashMap.put(et4Var.e, null)) != null && hu4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + et4Var);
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
        ChatActivityEnterView chatActivityEnterView = ((q1d) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void V(float f2, float f3) {
        h1d h1dVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        q1d q1dVar = (q1d) this.e;
        c cVar = q1dVar.b;
        h1d h1dVar2 = q1dVar.O;
        boolean z = (h1dVar2 == null || h1dVar2.Q) ? false : true;
        if (Float.isNaN(f2) || (h1dVar = q1dVar.O) == null || (q1dVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        h1dVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void W(float f2) {
        q1d q1dVar = (q1d) this.e;
        n7 n7Var = q1dVar.b0;
        if (n7Var == null || Math.abs(n7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        q1dVar.b0.setAlpha(f2);
    }

    public final void X(float f2, float f3, float f4, float f5) {
        q1d q1dVar = (q1d) this.e;
        int[] iArr = q1dVar.i0;
        int[] iArr2 = q1dVar.h0;
        n7 n7Var = q1dVar.b0;
        if (n7Var == null || q1dVar.O == null) {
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
        q1dVar.O.getLocationInWindow(iArr2);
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
                            sb = ho4.r(trim3);
                            str = trim2;
                        } else {
                            f(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            f(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            f(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void a(zw7 zw7Var) {
        ((ArrayList) this.c).add(zw7Var);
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
    public final Object a0(oz2 oz2Var) {
        r2a r2aVar;
        int i;
        or7 or7Var;
        Throwable th;
        or7 or7Var2;
        yja yjaVar;
        try {
            if (oz2Var instanceof r2a) {
                r2aVar = (r2a) oz2Var;
                int i2 = r2aVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    r2aVar.e = i2 - TLObject.FLAG_31;
                    Object obj = r2aVar.c;
                    i = r2aVar.e;
                    emc emcVar = emc.a;
                    j03 j03Var = j03.a;
                    if (i != 0) {
                        jcf.b(obj);
                        if (!(((es2) this.c).v() instanceof dw5)) {
                            return emcVar;
                        }
                        or7Var = (or7) this.b;
                        r2aVar.a = this;
                        r2aVar.b = or7Var;
                        r2aVar.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            or7Var2 = r2aVar.b;
                            yjaVar = r2aVar.a;
                            try {
                                jcf.b(obj);
                                ((es2) yjaVar.c).B(emcVar);
                                or7Var2.f(null);
                                return emcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                or7Var2.f(null);
                                throw th;
                            }
                        }
                        or7 or7Var3 = r2aVar.b;
                        yja yjaVar2 = r2aVar.a;
                        jcf.b(obj);
                        or7Var = or7Var3;
                        this = yjaVar2;
                    }
                    if (((es2) this.c).v() instanceof dw5) {
                        or7Var.f(null);
                        return emcVar;
                    }
                    r2aVar.a = this;
                    r2aVar.b = or7Var;
                    r2aVar.e = 2;
                    if (this.n(r2aVar) != j03Var) {
                        yjaVar = this;
                        or7Var2 = or7Var;
                        ((es2) yjaVar.c).B(emcVar);
                        or7Var2.f(null);
                        return emcVar;
                    }
                    return j03Var;
                }
            }
            if (((es2) this.c).v() instanceof dw5) {
            }
        } catch (Throwable th3) {
            or7 or7Var4 = or7Var;
            th = th3;
            or7Var2 = or7Var4;
            or7Var2.f(null);
            throw th;
        }
        r2aVar = new r2a(this, oz2Var);
        Object obj2 = r2aVar.c;
        i = r2aVar.e;
        emc emcVar2 = emc.a;
        j03 j03Var2 = j03.a;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // gf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        wf9 wf9Var;
        tf9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        wf9 wf9Var2;
        tf9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 13:
                zv1 zv1Var = (zv1) this.b;
                rg0 K6 = zv1Var.K6(((fc7) this.c).i1(), true);
                if (K6 instanceof yd2) {
                    wf9 wf9Var3 = ((yd2) K6).O;
                    tf9 k3 = wf9Var3.k(vf9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        zv1Var.vb(K6, (fc7) this.c, (hf9) this.d, view, f2, f3, vf9Var, false, (vf9Var == null && vf9Var.a) ? true : z, z2, false);
                        ((ws8) this.e).b(false);
                        break;
                    } else {
                        f10 = wf9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = wf9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(K6 instanceof im1) || (k = (wf9Var = ((im1) K6).a0).k(vf9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    zv1Var.vb(K6, (fc7) this.c, (hf9) this.d, view, f2, f3, vf9Var, false, (vf9Var == null && vf9Var.a) ? true : z, z2, false);
                    ((ws8) this.e).b(false);
                } else {
                    f10 = wf9Var.b + k.w + (k.z / 2.0f);
                    f4 = wf9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                zv1Var.vb(K6, (fc7) this.c, (hf9) this.d, view, f2, f3, vf9Var, false, (vf9Var == null && vf9Var.a) ? true : z, z2, false);
                ((ws8) this.e).b(false);
                break;
            default:
                zv1 zv1Var2 = (zv1) this.b;
                rg0 K62 = zv1Var2.K6(((fc7) this.c).i1(), true);
                if (K62 instanceof yd2) {
                    wf9 wf9Var4 = ((yd2) K62).O;
                    tf9 k4 = wf9Var4.k(vf9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        zv1Var2.vb(K62, (fc7) this.c, (hf9) this.d, view, f6, f7, vf9Var, false, (vf9Var == null && vf9Var.a) ? true : z, z2, false);
                        ((m6c) this.e).b(false);
                        break;
                    } else {
                        f10 = wf9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = wf9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(K62 instanceof im1) || (k2 = (wf9Var2 = ((im1) K62).a0).k(vf9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    zv1Var2.vb(K62, (fc7) this.c, (hf9) this.d, view, f6, f7, vf9Var, false, (vf9Var == null && vf9Var.a) ? true : z, z2, false);
                    ((m6c) this.e).b(false);
                } else {
                    f10 = wf9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = wf9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                zv1Var2.vb(K62, (fc7) this.c, (hf9) this.d, view, f6, f7, vf9Var, false, (vf9Var == null && vf9Var.a) ? true : z, z2, false);
                ((m6c) this.e).b(false);
                break;
        }
    }

    public final gi0 b0(List list) {
        gi0 gi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList h2 = h(list);
        if (h2.size() < 2) {
            return (gi0) t4f.a(h2, null);
        }
        Collections.sort(h2, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((gi0) h2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= h2.size()) {
                break;
            }
            gi0 gi0Var2 = (gi0) h2.get(i3);
            if (i2 == gi0Var2.c) {
                arrayList.add(new Pair(gi0Var2.b, Integer.valueOf(gi0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (gi0) h2.get(0);
            }
        }
        gi0 gi0Var3 = (gi0) hashMap.get(arrayList);
        if (gi0Var3 != null) {
            return gi0Var3;
        }
        List subList = h2.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((gi0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                gi0Var = (gi0) t4f.b(subList);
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

    @Override // gf9
    public final boolean c() {
        byte b = this.a;
        return true;
    }

    public final Bundle c0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                yja yjaVar = new yja((byte) 11);
                yjaVar.c = new ArrayList((ArrayList) this.c);
                yjaVar.d = new ArrayList((ArrayList) this.d);
                yjaVar.b = (String) this.b;
                yjaVar.e = (String) this.e;
                return yjaVar;
            default:
                return super.clone();
        }
    }

    @Override // im9
    public final void d() {
        bm.h3(new cm9((zv1) this.b, (Activity) this.c, (k0c) this.d, (fc7) this.e, (byte) 2), 200L);
    }

    public final void e(et4 et4Var) {
        if (((ArrayList) this.b).contains(et4Var)) {
            nm4.i(et4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(et4Var);
        }
        et4Var.w = true;
    }

    @Override // im9
    public final void g() {
        bm.h3(new kn1((zv1) this.b, (fc7) this.e, (byte) 8), 200L);
    }

    @Override // w79
    public final Object get() {
        return new xcd((Executor) ((w79) this.b).get(), (w2a) ((w79) this.c).get(), (ue3) ((on9) this.d).get(), (w2a) ((w79) this.e).get());
    }

    public final ArrayList h(List list) {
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

    public final a50 i() {
        f77 f77Var;
        if (!((y4c) this.d).p() && (f77Var = (f77) this.e) != null) {
            vaf.f(((y4c) this.d).b(f77Var.a) != -1);
        }
        return new a50(this);
    }

    public final void j(String str, String[] strArr) {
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

    public final boolean k() {
        ChatActivityEnterView chatActivityEnterView = ((q1d) this.e).b.a;
        return (chatActivityEnterView.P || qi3.B(chatActivityEnterView.F3)) ? false : true;
    }

    @Override // im9
    public final void l() {
        zv1 zv1Var = (zv1) this.b;
        zv1Var.showDialog(new lv8((e) zv1Var, 3, true));
    }

    public final qm0 m(h1d h1dVar) {
        qm0 qm0Var;
        im0 im0Var;
        ChatActivityEnterView chatActivityEnterView = ((q1d) this.e).b.a;
        int i = ChatActivityEnterView.V7;
        zb2 G0 = chatActivityEnterView.G0();
        sm0 sm0Var = chatActivityEnterView.K1;
        if (sm0Var == null || G0 == null || (qm0Var = G0.r) == null || (im0Var = qm0Var.w) == null) {
            return null;
        }
        return sm0Var.c(h1dVar, im0Var, false);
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
    public final Object n(oz2 oz2Var) {
        fa3 fa3Var;
        int i;
        a93 a93Var;
        eb3 eb3Var = (eb3) this.e;
        if (oz2Var instanceof fa3) {
            fa3Var = (fa3) oz2Var;
            int i2 = fa3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fa3Var.d = i2 - TLObject.FLAG_31;
                Object obj = fa3Var.b;
                i = fa3Var.d;
                if (i != 0) {
                    jcf.b(obj);
                    List list = (List) this.d;
                    j03 j03Var = j03.a;
                    if (list == null || list.isEmpty()) {
                        fa3Var.a = this;
                        fa3Var.d = 1;
                        obj = eb3Var.h(false, fa3Var);
                    } else {
                        ky5 c = eb3Var.c();
                        ia3 ia3Var = new ia3(eb3Var, this, null);
                        fa3Var.a = this;
                        fa3Var.d = 2;
                        obj = c.c(ia3Var, fa3Var);
                    }
                    return j03Var;
                }
                if (i == 1) {
                    this = fa3Var.a;
                    jcf.b(obj);
                    a93Var = (a93) obj;
                } else {
                    if (i != 2) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = fa3Var.a;
                    jcf.b(obj);
                    a93Var = (a93) obj;
                }
                ((eb3) this.e).h.W(a93Var);
                return emc.a;
            }
        }
        fa3Var = new fa3(this, oz2Var);
        Object obj2 = fa3Var.b;
        i = fa3Var.d;
        if (i != 0) {
        }
        ((eb3) this.e).h.W(a93Var);
        return emc.a;
    }

    @Override // gf9
    public final boolean p() {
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
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j2));
                ee4 ee4Var = new ee4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, be4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                ee4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = be4.i(i2);
                if (i3 != null) {
                    be4.e.postRunnable(new ud4(i3, ee4Var, b));
                }
            }
        }
    }

    public final void s(kx7 kx7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                zw7 zw7Var = (zw7) obj;
                IconCompat a = zw7Var.a();
                boolean z = zw7Var.d;
                Bundle bundle2 = zw7Var.a;
                Notification.Action.Builder a2 = vx7.a(a != null ? e4f.a(a, null) : null, zw7Var.h, zw7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    wx7.a(a2, z);
                }
                if (i2 >= 31) {
                    xx7.a(a2, false);
                }
                ux7.a(a2, bundle3);
                qk9[] qk9VarArr = zw7Var.c;
                if (qk9VarArr != null) {
                    for (RemoteInput remoteInput : qk9.a(qk9VarArr)) {
                        ux7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ux7.c(a2));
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
        Bundle bundle4 = kx7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            kx7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String t(String str) {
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
                j(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            zf4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((gm3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final et4 u(String str) {
        uu4 uu4Var = (uu4) ((HashMap) this.c).get(str);
        if (uu4Var != null) {
            return uu4Var.c;
        }
        return null;
    }

    public final et4 v(String str) {
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                et4 et4Var = uu4Var.c;
                if (!str.equals(et4Var.e)) {
                    et4Var = et4Var.M.c.v(str);
                }
                if (et4Var != null) {
                    return et4Var;
                }
            }
        }
        return null;
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (uu4 uu4Var : ((HashMap) this.c).values()) {
            if (uu4Var != null) {
                arrayList.add(uu4Var);
            }
        }
        return arrayList;
    }

    @Override // gf9
    public final void y() {
        byte b = this.a;
    }

    public final ArrayList z() {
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

    private final void S() {
    }

    private final void T() {
    }

    public /* synthetic */ yja(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ yja(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public yja(i03 i03Var, bb3 bb3Var, rj1 rj1Var) {
        this.a = (byte) 15;
        this.b = i03Var;
        this.c = rj1Var;
        this.d = aae.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new mnd((byte) 7);
        f26 f26Var = (f26) i03Var.c().get(nm5.c);
        if (f26Var != null) {
            f26Var.invokeOnCompletion(new tq7(bb3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ yja(byte b, boolean z) {
        this.a = b;
    }

    public yja(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public yja(x93 x93Var, da3 da3Var, q88 q88Var) {
        this.a = (byte) 12;
        this.c = x93Var;
        this.d = da3Var;
        this.e = q88Var;
    }

    public yja(byte b) {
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

    public yja(String str) {
        this.a = (byte) 19;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public yja(is4 is4Var) {
        this.a = (byte) 2;
        this.b = is4Var;
        this.c = null;
        this.d = y4c.a;
        this.e = null;
    }

    public yja(gk9 gk9Var, sr7 sr7Var, xq4 xq4Var, sr7 sr7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (gk9Var != null) {
            obj = lv5.q(gk9Var);
        } else {
            jv5 jv5Var = lv5.b;
            obj = gk9.e;
        }
        this.b = obj;
        this.c = sr7Var;
        this.d = xq4Var;
        this.e = sr7Var2;
    }

    public yja(xu3 xu3Var, HashSet hashSet, te teVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = xu3Var;
        this.c = hashSet;
        this.d = teVar;
    }

    public yja(eb3 eb3Var, List list) {
        this.a = (byte) 4;
        this.e = eb3Var;
        this.b = new or7();
        this.c = uce.a();
        this.d = co2.k(list);
    }

    public yja(q1d q1dVar, ViewGroup viewGroup) {
        this.a = (byte) 18;
        this.e = q1dVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
