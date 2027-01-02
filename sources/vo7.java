// default package

import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vo7 {
    public static final vo7[] j = new vo7[4];
    public static final String[] k = {"ai", "psychology", "politics", "crypto", "biotech", "games", "sport", "health", "inspiration"};
    public boolean c;
    public boolean d;
    public String e;
    public HashSet f;
    public ejd h;
    public boolean i;
    public boolean a = true;
    public final HashSet b = new HashSet();
    public final ArrayList g = new ArrayList();

    public static void a(int i, svb svbVar) {
        if (svbVar != null) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                pm.h3(new ff7(i, (Object) svbVar, (byte) 3));
                return;
            }
            if (svbVar.exclude_archive && !rd7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
                rd7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            if (!svbVar.filter_ids.isEmpty() && !rd7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
                rd7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
            }
            if (!TextUtils.isEmpty(svbVar.for_you_translate_to_lang) && !rd7.w1(i).d4.getBoolean("news_tr_answered", false)) {
                rd7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            vo7 e = e(i);
            boolean z = !svbVar.exclude_archive;
            HashSet hashSet = new HashSet(svbVar.filter_ids);
            String str = svbVar.for_you_translate_to_lang;
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean z2 = !isEmpty;
            HashSet hashSet2 = svbVar.for_you_do_not_translate_langs == null ? null : new HashSet(svbVar.for_you_do_not_translate_langs);
            boolean z3 = e.a;
            HashSet hashSet3 = e.b;
            if (z == z3 && hashSet.equals(hashSet3) && svbVar.open_added == e.c && z2 == e.d && (isEmpty || str.equals(e.e))) {
                HashSet hashSet4 = e.f;
                if (hashSet2 == null) {
                    if (hashSet4 == null) {
                        return;
                    }
                } else if (hashSet2.equals(hashSet4)) {
                    return;
                }
            }
            e.a = z;
            hashSet3.clear();
            hashSet3.addAll(hashSet);
            e.c = svbVar.open_added;
            e.d = z2;
            if (!isEmpty) {
                e.e = str;
            }
            e.f = hashSet2;
            e.q(i);
            jq7.f(i).k(jq7.R, new Object[0]);
        }
    }

    public static int b(int i) {
        rd7 w1 = rd7.w1(i);
        ArrayList Y0 = w1.Y0(1);
        int size = Y0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = Y0.get(i3);
            i3++;
            krb krbVar = (krb) obj;
            if (krbVar != null) {
                long j2 = krbVar.id;
                if (j2 < 0) {
                    jlb O0 = w1.O0(Long.valueOf(-j2));
                    if (lc2.V(O0) && !lc2.r0(O0)) {
                        i2++;
                    }
                }
            }
        }
        return i2;
    }

    public static HashSet c(int i) {
        HashSet hashSet = new HashSet();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
            Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
            while (it.hasNext()) {
                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                        String i2 = jp7.i((Build.VERSION.SDK_INT < 24 || TextUtils.isEmpty(inputMethodSubtype.getLanguageTag())) ? inputMethodSubtype.getLocale() : inputMethodSubtype.getLanguageTag());
                        if (!i2.isEmpty() && qaf.H0(i2, null, null) != null) {
                            hashSet.add(i2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (hashSet.isEmpty()) {
            String language = Locale.getDefault().getLanguage();
            hashSet.add(TextUtils.isEmpty(language) ? "en" : language.toLowerCase());
        }
        hashSet.remove(jp7.l(i));
        return hashSet;
    }

    public static ArrayList d(int i) {
        rd7 w1 = rd7.w1(i);
        l5 a = l5.a(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(w1.y);
        ArrayList V0 = w1.V0();
        int size = V0.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            xc7 xc7Var = (xc7) V0.get(i2);
            if (i(xc7Var)) {
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        int i5 = i4 + 1;
                        krb krbVar = (krb) arrayList2.get(i4);
                        if (krbVar != null) {
                            long j2 = krbVar.id;
                            if (j2 < 0 && lc2.V(w1.O0(Long.valueOf(-j2))) && xc7Var.b(a, krbVar.id, krbVar, true)) {
                                arrayList.add(xc7Var);
                                break;
                            }
                        }
                        i4 = i5;
                    }
                }
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static vo7 e(int i) {
        vo7[] vo7VarArr = j;
        if (vo7VarArr[i] == null) {
            vo7 vo7Var = new vo7();
            vo7VarArr[i] = vo7Var;
            String string = rd7.w1(i).d4.getString("news_settings_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    vo7Var.a = serializedData.readBool(false);
                    int readInt32 = serializedData.readInt32(false);
                    for (int i2 = 0; i2 < readInt32; i2++) {
                        vo7Var.b.add(Integer.valueOf(serializedData.readInt32(false)));
                    }
                    vo7Var.c = serializedData.readBool(false);
                    vo7Var.d = serializedData.readBool(false);
                    String readString = serializedData.readString(false);
                    vo7Var.e = readString.isEmpty() ? null : readString;
                    if (serializedData.readBool(false)) {
                        vo7Var.f = new HashSet();
                        int readInt322 = serializedData.readInt32(false);
                        for (int i3 = 0; i3 < readInt322; i3++) {
                            vo7Var.f.add(serializedData.readString(false));
                        }
                    }
                    serializedData.cleanup();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
        return vo7VarArr[i];
    }

    public static ejd f(int i) {
        vo7 e = e(i);
        if (!e.i) {
            e.i = true;
            String string = rd7.w1(i).d4.getString("news_interests_cache", null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    djd a = djd.a(serializedData, serializedData.readInt32(false), false);
                    if (a instanceof ejd) {
                        e.h = (ejd) a;
                    }
                    serializedData.cleanup();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            }
        }
        return e.h;
    }

    public static HashSet g(int i) {
        HashSet hashSet = e(i).f;
        if (hashSet == null) {
            return null;
        }
        return new HashSet(hashSet);
    }

    public static boolean h(int i, long j2) {
        krb krbVar;
        rd7 w1 = rd7.w1(i);
        jlb O0 = w1.O0(Long.valueOf(-j2));
        if (O0 != null && !O0.in_news && (krbVar = (krb) w1.W.f(j2)) != null) {
            if (krbVar.folder_id != 1 || e(i).a) {
                HashSet hashSet = e(i).b;
                if (!hashSet.isEmpty()) {
                    l5 a = l5.a(i);
                    ArrayList V0 = w1.V0();
                    int size = V0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        xc7 xc7Var = (xc7) V0.get(i2);
                        if (xc7Var != null && hashSet.contains(Integer.valueOf(xc7Var.a))) {
                            long j3 = j2;
                            if (!xc7Var.b(a, j3, krbVar, true)) {
                                j2 = j3;
                            }
                        }
                        i2 = i3;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i(xc7 xc7Var) {
        if (xc7Var == null || xc7Var.d() || xc7Var.p) {
            return false;
        }
        return (xc7Var.g & (rd7.B5 | 96)) == 0;
    }

    public static ArrayList j(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list);
        for (int i = 0; i < 9; i++) {
            String str = k[i];
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    break;
                }
                gjd gjdVar = (gjd) arrayList2.get(i2);
                String str2 = gjdVar.title;
                if (str2 != null && str2.trim().equalsIgnoreCase(str)) {
                    arrayList.add(gjdVar);
                    arrayList2.remove(i2);
                    break;
                }
                i2++;
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static void k(int i, xjf xjfVar) {
        vo7 e = e(i);
        n6e n6eVar = new n6e();
        if (e.d) {
            n6eVar.translate_to_lang = jp7.l(i);
        }
        n6eVar.do_not_translate_langs = e.f == null ? new ArrayList<>() : new ArrayList<>(e.f);
        ConnectionsManager.getInstance(i).sendRequest(n6eVar, new to7(i, xjfVar, (byte) 1));
    }

    public static void l(int i, xjf xjfVar) {
        vo7 e = e(i);
        f6e f6eVar = new f6e();
        f6eVar.filter_id = 0;
        f6eVar.limit = 1;
        tvb tvbVar = new tvb();
        f6eVar.settings = tvbVar;
        tvbVar.exclude_archive = !e.a;
        tvbVar.filter_ids = new ArrayList<>(e.b);
        ConnectionsManager.getInstance(i).sendRequest(f6eVar, new to7(i, xjfVar, (byte) 0));
    }

    public static void m(int i, long j2, xjf xjfVar, boolean z) {
        jlb S;
        if (z) {
            ArrayList arrayList = e(i).g;
            arrayList.remove(Long.valueOf(j2));
            arrayList.add(0, Long.valueOf(j2));
        } else {
            e(i).g.remove(Long.valueOf(j2));
        }
        rd7 w1 = rd7.w1(i);
        if (w1.O0(Long.valueOf(j2)) == null && (S = hg7.c0(i).S(j2)) != null) {
            w1.f4(true, S);
        }
        hyb j1 = w1.j1(j2);
        if (j1 instanceof jyb) {
            xjfVar.a(null);
            return;
        }
        m6e m6eVar = new m6e();
        m6eVar.channel = j1;
        m6eVar.hidden = z;
        ConnectionsManager.getInstance(i).sendRequest(m6eVar, new v26(i, j2, xjfVar, z));
    }

    public static void n(int i, HashSet hashSet, HashSet hashSet2) {
        if (!rd7.w1(i).d4.getBoolean("news_src_folders_answered", false)) {
            rd7.w1(i).d4.edit().putBoolean("news_src_folders_answered", true).apply();
        }
        HashSet hashSet3 = new HashSet(hashSet2);
        if (hashSet3.containsAll(hashSet)) {
            hashSet3.clear();
        }
        vo7 e = e(i);
        e.b.clear();
        e.b.addAll(hashSet3);
        e.q(i);
    }

    public static void o(int i, HashSet hashSet) {
        vo7 e = e(i);
        e.f = new HashSet(hashSet);
        e.q(i);
    }

    public static svb p(xid xidVar) {
        if (xidVar instanceof yid) {
            return ((yid) xidVar).settings;
        }
        if (xidVar instanceof zid) {
            return ((zid) xidVar).settings;
        }
        return null;
    }

    public final void q(int i) {
        SerializedData serializedData = new SerializedData();
        tm6.c(serializedData, this.a);
        HashSet hashSet = this.b;
        serializedData.writeInt32(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            serializedData.writeInt32(((Integer) it.next()).intValue());
        }
        tm6.c(serializedData, this.c);
        tm6.c(serializedData, this.d);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        tm6.c(serializedData, this.f != null);
        HashSet hashSet2 = this.f;
        if (hashSet2 != null) {
            serializedData.writeInt32(hashSet2.size());
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                serializedData.writeString((String) it2.next());
            }
        }
        rd7.w1(i).d4.edit().putString("news_settings_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }

    public final void r(int i) {
        SerializedData serializedData = new SerializedData();
        this.h.serializeToStream(serializedData);
        rd7.w1(i).d4.edit().putString("news_interests_cache", Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
        serializedData.cleanup();
    }
}
