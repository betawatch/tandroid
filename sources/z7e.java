// default package

import android.content.res.Resources;
import android.icu.text.Collator;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import j$.util.Comparator$-CC;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z7e extends ii0 {
    public static final List S = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List T = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet U = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final HashSet P;
    public final HashSet Q;
    public final HashSet R;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final wp7 n;
    public Boolean r;
    public Boolean s;
    public final s05 w;
    public final Set x;
    public final ArrayList y;

    public z7e(wp7 wp7Var) {
        super(wp7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new s05(16, 0.75f, true, (byte) 4);
        this.x = DesugarCollections.synchronizedSet(new HashSet());
        this.y = new ArrayList();
        this.H = new HashSet();
        this.I = new HashSet();
        this.J = new HashMap();
        this.K = new HashMap();
        this.L = new HashSet();
        this.M = new HashMap();
        this.N = new HashMap();
        this.O = new HashSet();
        this.P = new HashSet();
        this.Q = new HashSet();
        this.R = new HashSet();
        this.n = wp7Var;
        an.i3(new u6e(this, (byte) 2), 150L);
    }

    public static String F(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("_")) {
            String[] split = str.split("_", 2);
            return split[0].toLowerCase() + "-" + split[1].toUpperCase();
        }
        if (!str.contains("-")) {
            return str;
        }
        String[] split2 = str.split("-", 2);
        return split2[0].toLowerCase() + "-" + split2[1].toUpperCase();
    }

    public static String j() {
        String str = oo6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = T;
            if (i >= list.size()) {
                break;
            }
            r7e r7eVar = new r7e();
            String str = (String) list.get(i);
            r7eVar.a = str;
            if ("no".equals(str)) {
                r7eVar.a = "nb";
            }
            r7eVar.b = o6e.B0(o6e.G0(r7eVar.a, null, null));
            r7eVar.c = o6e.B0(o6e.O0(r7eVar.a, true));
            if (r7eVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(r7eVar.b);
                sb.append(" ");
                String str2 = r7eVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                r7eVar.d = sb.toString().toLowerCase();
                arrayList.add(r7eVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new k20((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: g7e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((r7e) obj).b, ((r7e) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = U;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(oo6.D0().B.f);
            } catch (Exception e) {
                lk4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(nu9.k0());
            } catch (Exception e3) {
                lk4.g(e3, true);
            }
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                while (it.hasNext()) {
                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true)) {
                        if ("keyboard".equals(inputMethodSubtype.getMode())) {
                            String locale = inputMethodSubtype.getLocale();
                            if (locale != null && locale.contains("_")) {
                                locale = locale.split("_")[0];
                            }
                            if (o6e.G0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                lk4.g(e4, true);
            }
            U = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    r7e r7eVar = new r7e();
                    r7eVar.a = str2;
                    if ("no".equals(str2)) {
                        r7eVar.a = "nb";
                    }
                    r7eVar.b = o6e.B0(o6e.G0(r7eVar.a, null, null));
                    r7eVar.c = o6e.B0(o6e.O0(r7eVar.a, true));
                    if (r7eVar.b != null) {
                        r7eVar.d = (r7eVar.b + " " + r7eVar.c).toLowerCase();
                        arrayList.add(r7eVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean y(hh7 hh7Var) {
        TLRPC.Message message = hh7Var.k;
        if (message == null || message.summary_from_language == null || hh7Var.a4() || hh7Var.G0 || hh7Var.C4()) {
            return false;
        }
        int i = hh7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(hh7Var.k.message) && hh7Var.k.message.length() > 100;
    }

    public static boolean z(hh7 hh7Var) {
        if (hh7Var == null || hh7Var.k == null || hh7Var.a4() || hh7Var.G0 || hh7Var.C4() || (hh7.q1(hh7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = hh7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(hh7Var.k.message) && !(hh7.q1(hh7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = hh7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !hh7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        TLRPC.ChatFull P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (C(hh7.E0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(hh7 hh7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (hh7Var != null && (message = hh7Var.k) != null && message.summarizedOpen) {
            return this.L.contains(Integer.valueOf(Objects.hash(Long.valueOf(hh7.E0(message)), Integer.valueOf(hh7Var.i1()), Integer.valueOf(C(hh7.E0(hh7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (hh7Var != null) {
                TLRPC.Message message2 = hh7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.I : this.H).contains(Integer.valueOf(hh7Var.i1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public final boolean C(long j) {
        if (w(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(r(j)))).booleanValue();
        }
        return false;
    }

    public final void D(hh7 hh7Var) {
        if (hh7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(hh7.E0(hh7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(hh7.E0(hh7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(hh7Var.i1()), hh7Var);
    }

    public final void G(hh7 hh7Var, String str, o7e o7eVar) {
        z7e z7eVar;
        Throwable th;
        t7e t7eVar;
        if (hh7Var == null || hh7Var.i1() < 0) {
            return;
        }
        long E0 = hh7.E0(hh7Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.M.get(Long.valueOf(E0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.M;
                            Long valueOf = Long.valueOf(E0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            z7eVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        t7eVar = new t7e();
                        arrayList.add(t7eVar);
                    } else {
                        t7eVar = (t7e) arrayList.get(arrayList.size() - 1);
                    }
                    if (t7eVar.b.contains(Integer.valueOf(hh7Var.i1()))) {
                        return;
                    }
                    TLRPC.MessageMedia q1 = hh7.q1(hh7Var);
                    if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                        w7e a = w7e.a((TLRPC.TL_messageMediaPoll) q1);
                        w7e w7eVar = hh7Var.k.translatedPoll;
                        try {
                            TLRPC.TL_textWithEntities tL_textWithEntities = a.a;
                            int length = tL_textWithEntities != null ? tL_textWithEntities.text.length() : 0;
                            for (int i = 0; i < a.b.size(); i++) {
                                length += ((TLRPC.PollAnswer) a.b.get(i)).text.text.length();
                            }
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = a.c;
                            if (tL_textWithEntities2 != null) {
                                length += tL_textWithEntities2.text.length();
                            }
                            if (t7eVar.g + length >= 25000 || t7eVar.b.size() + 1 >= 20) {
                                an.r(t7eVar.a);
                                an.h3(t7eVar.a);
                                t7eVar = new t7e();
                                arrayList.add(t7eVar);
                            }
                            oxa oxaVar = t7eVar.a;
                            if (oxaVar != null) {
                                an.r(oxaVar);
                            }
                            this.H.add(Integer.valueOf(hh7Var.i1()));
                            t7eVar.b.add(Integer.valueOf(hh7Var.i1()));
                            lk4.b("pending translation +" + hh7Var.i1() + " poll message");
                            t7eVar.c.add(new Pair(a, w7eVar));
                            t7eVar.d.add(o7eVar);
                            t7eVar.e = str;
                            t7eVar.g = t7eVar.g + length;
                            t7e t7eVar2 = t7eVar;
                            oxa oxaVar2 = new oxa((Object) this, E0, (Object) t7eVar2, (byte) 15);
                            t7eVar2.a = oxaVar2;
                            an.i3(oxaVar2, t7eVar2.f);
                            t7eVar2.f /= 2;
                        } catch (Throwable th3) {
                            z7eVar = this;
                            th = th3;
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                z7eVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void H(hh7 hh7Var, String str, ege egeVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(hh7.E0(hh7Var.k)), Integer.valueOf(hh7Var.i1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        iad iadVar = new iad();
        iadVar.peer = wp7.w1(this.currentAccount).n1(hh7.E0(hh7Var.k));
        iadVar.id = hh7Var.i1();
        if (str != null) {
            iadVar.to_lang = F(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(iadVar, new oc(b), new gq1(this, hash, egeVar, (byte) 4));
    }

    public final void I(hh7 hh7Var, String str, q7e q7eVar) {
        HashMap hashMap;
        HashSet hashSet;
        v7e v7eVar;
        String str2;
        if (hh7Var == null || hh7Var.k == null || hh7Var.i1() < 0) {
            return;
        }
        TLRPC.Message message = hh7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long E0 = hh7.E0(message);
        if (z) {
            hashMap = this.K;
            hashSet = this.I;
        } else {
            hashMap = this.J;
            hashSet = this.H;
        }
        HashMap hashMap2 = hashMap;
        HashSet hashSet2 = hashSet;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = hh7Var.k;
        if (z) {
            String str3 = message2.voiceTranscription;
            tL_textWithEntities.text = str3;
            if (TextUtils.isEmpty(str3)) {
                return;
            }
        } else {
            tL_textWithEntities.text = message2.message;
            tL_textWithEntities.entities = message2.entities;
        }
        synchronized (this) {
            ArrayList arrayList = (ArrayList) hashMap2.get(Long.valueOf(E0));
            if (arrayList == null) {
                Long valueOf = Long.valueOf(E0);
                ArrayList arrayList2 = new ArrayList();
                hashMap2.put(valueOf, arrayList2);
                arrayList = arrayList2;
            }
            if (arrayList.isEmpty()) {
                v7eVar = new v7e();
                arrayList.add(v7eVar);
            } else {
                v7eVar = (v7e) arrayList.get(arrayList.size() - 1);
            }
            if (v7eVar.b.contains(Integer.valueOf(hh7Var.i1()))) {
                return;
            }
            TLRPC.Message message3 = hh7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = hh7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = hh7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (v7eVar.g + i >= 25000 || v7eVar.b.size() + 1 >= 20) {
                an.r(v7eVar.a);
                an.h3(v7eVar.a);
                v7eVar = new v7e();
                arrayList.add(v7eVar);
            }
            v7e v7eVar2 = v7eVar;
            mv0 mv0Var = v7eVar2.a;
            if (mv0Var != null) {
                an.r(mv0Var);
            }
            hashSet2.add(Integer.valueOf(hh7Var.i1()));
            v7eVar2.b.add(Integer.valueOf(hh7Var.i1()));
            lk4.b("pending translation +" + hh7Var.i1() + " message");
            v7eVar2.c.add(tL_textWithEntities);
            v7eVar2.d.add(q7eVar);
            v7eVar2.e = str;
            v7eVar2.g += i;
            mv0 mv0Var2 = new mv0((Object) this, (Object) hashMap2, E0, (Object) v7eVar2, z, (Object) hashSet2, (byte) 11);
            v7eVar2.a = mv0Var2;
            an.i3(mv0Var2, v7eVar2.f);
            v7eVar2.f /= 2;
        }
    }

    public final void J() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.a;
            if (i >= longSparseArray.size()) {
                break;
            }
            try {
                long keyAt = longSparseArray.keyAt(i);
                if (z) {
                    z = false;
                } else {
                    sb.append(";");
                }
                String str = (String) this.e.get(Long.valueOf(keyAt));
                if (str == null) {
                    str = "null";
                }
                String m = m(keyAt);
                String str2 = m != null ? m : "null";
                sb.append(keyAt);
                sb.append("=");
                sb.append(str);
                sb.append(">");
                sb.append(str2);
                if (!((Boolean) longSparseArray.valueAt(i)).booleanValue()) {
                    sb.append("!");
                }
            } catch (Exception unused) {
            }
            i++;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                hashSet.add("" + it.next());
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        wp7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void K(long j, String str) {
        z7e z7eVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (C(j)) {
            z7eVar = this;
            j2 = j;
            str2 = str;
            an.i3(new yi2((Object) z7eVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            z7eVar = this;
            j2 = j;
            str2 = str;
            synchronized (z7eVar) {
                z7eVar.d.put(Long.valueOf(j2), str2);
            }
        }
        z7eVar.c(j2);
        synchronized (z7eVar) {
            LongSparseArray longSparseArray = z7eVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        q28.f(z7eVar.currentAccount).k(q28.R1, Long.valueOf(j2), bool);
        o6e.L0(str2);
    }

    public final void L(long j, boolean z, boolean z2) {
        oad oadVar = new oad();
        oadVar.peer = getMessagesController().n1(j);
        oadVar.disabled = z;
        getConnectionsManager().sendRequest(oadVar, null);
        TLRPC.ChatFull P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().T1(P0, true);
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().q2(c2, true);
        }
        synchronized (this) {
            HashSet hashSet = this.h;
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.a.remove(j);
            } else {
                hashSet.remove(Long.valueOf(j));
            }
        }
        J();
        if (z2) {
            return;
        }
        q28.f(this.currentAccount).k(q28.R1, Long.valueOf(j), Boolean.valueOf(C(j)));
    }

    public final boolean M(long j, boolean z) {
        boolean C = C(j);
        int i = q28.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!C) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                q28.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (C) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                q28.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        J();
        return z2;
    }

    public final void N(hh7 hh7Var, gq8 gq8Var) {
        if (hh7Var == null || hh7Var.k == null) {
            return;
        }
        p41 p41Var = new p41(hh7Var);
        String D0 = o6e.D0();
        TLRPC.Message message = hh7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, D0)) {
            gq8Var.run();
            return;
        }
        HashSet hashSet = this.R;
        if (hashSet.contains(p41Var)) {
            gq8Var.run();
            return;
        }
        hashSet.add(p41Var);
        uad uadVar = new uad();
        uadVar.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = hh7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        uadVar.text.add(tL_textWithEntities);
        uadVar.to_lang = F(D0);
        getConnectionsManager().sendRequest(uadVar, new qm7(this, hh7Var, D0, p41Var, gq8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void O(long j) {
        boolean z;
        if (w(j) && u(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                TLRPC.UserFull c2 = getMessagesController().c2(j);
                z = c2 != null ? c2.translations_disabled : false;
            }
            synchronized (this) {
                HashSet hashSet = this.h;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    this.a.remove(j);
                } else {
                    hashSet.remove(Long.valueOf(j));
                }
            }
            if (contains != z) {
                J();
                q28.f(this.currentAccount).k(q28.R1, Long.valueOf(j), Boolean.valueOf(C(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                s7e s7eVar = (s7e) this.w.get(hh7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(hh7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(s7eVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(s7eVar == null ? 0 : s7eVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(hh7.E0(message)));
                sb.append(" translating=");
                sb.append(C(hh7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (s7eVar != null && s7eVar.a == message.edit_date && ((message.translatedText == null || !s7eVar.c.equals(message.translatedToLanguage)) && s7eVar.c.equals(m(hh7.E0(message))))) {
                    message.translatedText = s7eVar.d;
                    message.translatedToLanguage = s7eVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = s7eVar.b;
                    }
                    getMessagesStorage().d2(hh7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, o6e.D0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(hh7 hh7Var, String str) {
        String str2;
        TLRPC.Message message = hh7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = hh7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || x(hh7Var.k.originalLanguage)) {
            return false;
        }
        return !hh7Var.M2;
    }

    public final void c(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    v7e v7eVar = (v7e) obj;
                    an.r(v7eVar.a);
                    if (v7eVar.h != -1) {
                        getConnectionsManager().cancelRequest(v7eVar.h, true);
                        ArrayList arrayList2 = v7eVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.H.remove((Integer) obj2);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    v7e v7eVar2 = (v7e) obj3;
                    an.r(v7eVar2.a);
                    if (v7eVar2.h != -1) {
                        getConnectionsManager().cancelRequest(v7eVar2.h, true);
                        ArrayList arrayList4 = v7eVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.I.remove((Integer) obj4);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.M.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    t7e t7eVar = (t7e) obj5;
                    an.r(t7eVar.a);
                    if (t7eVar.h != -1) {
                        getConnectionsManager().cancelRequest(t7eVar.h, true);
                        ArrayList arrayList6 = t7eVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.H.remove((Integer) obj6);
                        }
                    }
                }
                this.M.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.N.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    u7e u7eVar = (u7e) obj7;
                    an.r(u7eVar.a);
                    if (u7eVar.f != -1) {
                        getConnectionsManager().cancelRequest(u7eVar.f, true);
                        ArrayList arrayList8 = u7eVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.H.remove((Integer) obj8);
                        }
                    }
                }
                this.N.remove(Long.valueOf(j));
            }
        }
    }

    public final void d(long j) {
        if (w(j)) {
            e(j);
        }
    }

    public final void e(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(r(j)))).booleanValue()) {
            getMessagesStorage().a.b(new i7e(this, j, (byte) 1));
        }
    }

    public final void f(hh7 hh7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (hh7Var == null || (message = hh7Var.k) == null) {
            return;
        }
        long E0 = hh7.E0(message);
        Long valueOf = Long.valueOf(E0);
        HashMap hashMap = this.c;
        y7e y7eVar = (y7e) hashMap.get(valueOf);
        if (y7eVar == null) {
            Long valueOf2 = Long.valueOf(E0);
            y7e y7eVar2 = new y7e();
            y7eVar2.a = new HashSet();
            y7eVar2.b = new HashSet();
            y7eVar2.c = new HashSet();
            hashMap.put(valueOf2, y7eVar2);
            y7eVar = y7eVar2;
        }
        HashSet hashSet = y7eVar.c;
        HashSet hashSet2 = y7eVar.a;
        HashSet hashSet3 = y7eVar.b;
        byte b = 0;
        boolean z = z(hh7Var) && ((str2 = hh7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!z(hh7Var) || (str = hh7Var.k.originalLanguage) == null || "und".equals(str) || x(hh7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(hh7Var.i1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(hh7Var.i1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(E0), hh7Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean r = r(E0);
        if (size3 >= (r ? 2 : 6)) {
            if (r) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (r ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(E0));
                hashMap.remove(Long.valueOf(E0));
                an.i3(new i7e(this, E0, b), 450L);
            }
        }
    }

    public final void g() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && x(str)) {
                    c(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            J();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                q28.f(this.currentAccount).k(q28.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [q7e] */
    /* JADX WARN: Type inference failed for: r0v25, types: [o7e] */
    public final void h(hh7 hh7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final hh7 hh7Var2;
        w7e w7eVar;
        u7e u7eVar;
        w7e w7eVar2;
        hh7 hh7Var3;
        if (hh7Var == null || (message = hh7Var.k) == null) {
            return;
        }
        final long E0 = hh7.E0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = hh7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !C(hh7.E0(message2))) {
                n7e n7eVar = new n7e((Object) this, (Object) hh7Var, E0, (byte) 0);
                E0 = E0;
                H(hh7Var, null, n7eVar);
            }
        }
        if (w(E0)) {
            if (!z2 && (hh7Var3 = hh7Var.C) != null) {
                h(hh7Var3, z, true);
            }
            if (z(hh7Var)) {
                if (!C(E0)) {
                    TLRPC.Message message3 = hh7Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = hh7Var.k.message;
                        } else if (hh7Var.D == 36 && !TextUtils.isEmpty(hh7Var.v)) {
                            str = hh7Var.v.toString();
                        }
                    }
                    if (!z(hh7Var) || hh7Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = hh7Var.k;
                    if (message4.originalLanguage != null) {
                        f(hh7Var);
                        return;
                    }
                    long E02 = hh7.E0(message4);
                    int hash = Objects.hash(Long.valueOf(hh7.E0(hh7Var.k)), Integer.valueOf(hh7Var.i1()));
                    if (u(E02) || this.y.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.y.add(Integer.valueOf(hash));
                    Utilities.d.b(new f7e(this, str, hh7Var, E02, hash, (byte) 0));
                    return;
                }
                if (A(E0)) {
                    return;
                }
                String m = m(E0);
                if (!z2 && hh7Var.D != 36) {
                    TLRPC.Message message5 = hh7Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((w7eVar2 = message5.translatedPoll) != null && !w7e.b(hh7Var, w7eVar2)) || !m.equals(hh7Var.k.translatedToLanguage))) {
                        int i1 = hh7Var.i1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(E0));
                        hh7 hh7Var4 = hashMap != null ? (hh7) hashMap.get(Integer.valueOf(i1)) : null;
                        if (hh7Var4 != null) {
                            TLRPC.Message message6 = hh7Var.k;
                            TLRPC.Message message7 = hh7Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            hh7Var2 = hh7Var4;
                            if (z || !C(E0)) {
                            }
                            int i = hh7Var2.D;
                            TLRPC.Message message8 = hh7Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                        H(hh7Var2, m, new p7e((Object) this, (Object) hh7Var2, (Object) m, E0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((w7eVar = message8.translatedPoll) == null || w7e.b(hh7Var2, w7eVar)) && m.equals(hh7Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        D(hh7Var2);
                                        return;
                                    }
                                    return;
                                }
                                q28.f(this.currentAccount).k(q28.P1, hh7Var2);
                                if (hh7.q1(hh7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                    final byte b = 1;
                                    G(hh7Var2, m, new zfe(this) { // from class: o7e
                                        public final /* synthetic */ z7e b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // zfe
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b2 = b;
                                            long j = E0;
                                            boolean z3 = z2;
                                            hh7 hh7Var5 = hh7Var2;
                                            z7e z7eVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    j6c j6cVar = (j6c) obj2;
                                                    String str2 = (String) obj3;
                                                    if (hh7Var5.i1() != num.intValue()) {
                                                        lk4.d("wtf, asked to translate " + hh7Var5.i1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message9 = hh7Var5.k;
                                                    message9.translatedToLanguage = str2;
                                                    message9.translatedText = null;
                                                    message9.translatedVoiceTranscription = null;
                                                    message9.translatedPoll = null;
                                                    message9.translatedRichMessage = j6cVar;
                                                    if (z3) {
                                                        z7eVar.D(hh7Var5);
                                                    }
                                                    z7eVar.getMessagesStorage().d2(j, hh7Var5.k);
                                                    q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var5);
                                                    ArrayList arrayList = (ArrayList) z7eVar.n.X.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            hh7 hh7Var6 = (hh7) arrayList.get(i2);
                                                            if (hh7Var6 != null && hh7Var6.i1() == hh7Var5.i1()) {
                                                                TLRPC.Message message10 = hh7Var6.k;
                                                                message10.translatedToLanguage = str2;
                                                                message10.translatedRichMessage = j6cVar;
                                                                if (hh7Var6.u6(false)) {
                                                                    q28.f(z7eVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    w7e w7eVar3 = (w7e) obj2;
                                                    String str3 = (String) obj3;
                                                    if (hh7Var5.i1() != num2.intValue()) {
                                                        lk4.d("wtf, asked to translate " + hh7Var5.i1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message11 = hh7Var5.k;
                                                    message11.translatedToLanguage = str3;
                                                    message11.translatedText = null;
                                                    message11.translatedVoiceTranscription = null;
                                                    message11.translatedPoll = w7eVar3;
                                                    if (z3) {
                                                        z7eVar.D(hh7Var5);
                                                    }
                                                    z7eVar.getMessagesStorage().d2(j, hh7Var5.k);
                                                    q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var5);
                                                    ArrayList arrayList2 = (ArrayList) z7eVar.n.X.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            hh7 hh7Var7 = (hh7) arrayList2.get(i3);
                                                            if (hh7Var7 != null && hh7Var7.i1() == hh7Var5.i1()) {
                                                                TLRPC.Message message12 = hh7Var7.k;
                                                                message12.translatedToLanguage = str3;
                                                                message12.translatedText = null;
                                                                message12.translatedVoiceTranscription = null;
                                                                message12.translatedPoll = w7eVar3;
                                                                if (hh7Var7.u6(false)) {
                                                                    q28.f(z7eVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    return;
                                }
                                TLRPC.Message message9 = hh7Var2.k;
                                if ((message9.voiceTranscriptionOpen && message9.voiceTranscriptionFinal) || !a(message9)) {
                                    I(hh7Var2, m, new bge() { // from class: q7e
                                        @Override // bge
                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Boolean bool = (Boolean) obj;
                                            Integer num = (Integer) obj2;
                                            TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                            String str2 = (String) obj4;
                                            hh7 hh7Var5 = hh7Var2;
                                            if (hh7Var5.i1() != num.intValue()) {
                                                lk4.d("wtf, asked to translate " + hh7Var5.i1() + " but got " + num + "!");
                                            }
                                            hh7Var5.k.translatedToLanguage = str2;
                                            boolean booleanValue = bool.booleanValue();
                                            TLRPC.Message message10 = hh7Var5.k;
                                            if (booleanValue) {
                                                message10.translatedVoiceTranscription = tL_textWithEntities;
                                            } else {
                                                message10.translatedText = tL_textWithEntities;
                                            }
                                            message10.translatedPoll = null;
                                            z7e z7eVar = z7e.this;
                                            if (z2) {
                                                z7eVar.D(hh7Var5);
                                            }
                                            ms7 messagesStorage = z7eVar.getMessagesStorage();
                                            TLRPC.Message message11 = hh7Var5.k;
                                            long j = E0;
                                            messagesStorage.d2(j, message11);
                                            q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var5);
                                            ArrayList arrayList = (ArrayList) z7eVar.n.X.f(j);
                                            if (arrayList != null) {
                                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                    hh7 hh7Var6 = (hh7) arrayList.get(i2);
                                                    if (hh7Var6 != null && hh7Var6.i1() == hh7Var5.i1()) {
                                                        hh7Var6.k.translatedToLanguage = str2;
                                                        boolean booleanValue2 = bool.booleanValue();
                                                        TLRPC.Message message12 = hh7Var6.k;
                                                        if (booleanValue2) {
                                                            message12.translatedVoiceTranscription = tL_textWithEntities;
                                                        } else {
                                                            message12.translatedText = tL_textWithEntities;
                                                        }
                                                        message12.translatedPoll = null;
                                                        if (hh7Var6.u6(false)) {
                                                            q28.f(z7eVar.currentAccount).k(2, 0);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    });
                                    return;
                                }
                                if (z2) {
                                    D(hh7Var2);
                                }
                                q28.f(this.currentAccount).k(q28.O1, hh7Var2);
                                return;
                            }
                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                q28.f(this.currentAccount).k(q28.P1, hh7Var2);
                                final byte b2 = 0;
                                zfe zfeVar = new zfe(this) { // from class: o7e
                                    public final /* synthetic */ z7e b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // zfe
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = E0;
                                        boolean z3 = z2;
                                        hh7 hh7Var5 = hh7Var2;
                                        z7e z7eVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                j6c j6cVar = (j6c) obj2;
                                                String str2 = (String) obj3;
                                                if (hh7Var5.i1() != num.intValue()) {
                                                    lk4.d("wtf, asked to translate " + hh7Var5.i1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message92 = hh7Var5.k;
                                                message92.translatedToLanguage = str2;
                                                message92.translatedText = null;
                                                message92.translatedVoiceTranscription = null;
                                                message92.translatedPoll = null;
                                                message92.translatedRichMessage = j6cVar;
                                                if (z3) {
                                                    z7eVar.D(hh7Var5);
                                                }
                                                z7eVar.getMessagesStorage().d2(j, hh7Var5.k);
                                                q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var5);
                                                ArrayList arrayList = (ArrayList) z7eVar.n.X.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        hh7 hh7Var6 = (hh7) arrayList.get(i2);
                                                        if (hh7Var6 != null && hh7Var6.i1() == hh7Var5.i1()) {
                                                            TLRPC.Message message10 = hh7Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = j6cVar;
                                                            if (hh7Var6.u6(false)) {
                                                                q28.f(z7eVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                w7e w7eVar3 = (w7e) obj2;
                                                String str3 = (String) obj3;
                                                if (hh7Var5.i1() != num2.intValue()) {
                                                    lk4.d("wtf, asked to translate " + hh7Var5.i1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = hh7Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = w7eVar3;
                                                if (z3) {
                                                    z7eVar.D(hh7Var5);
                                                }
                                                z7eVar.getMessagesStorage().d2(j, hh7Var5.k);
                                                q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var5);
                                                ArrayList arrayList2 = (ArrayList) z7eVar.n.X.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        hh7 hh7Var7 = (hh7) arrayList2.get(i3);
                                                        if (hh7Var7 != null && hh7Var7.i1() == hh7Var5.i1()) {
                                                            TLRPC.Message message12 = hh7Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = w7eVar3;
                                                            if (hh7Var7.u6(false)) {
                                                                q28.f(z7eVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                if (hh7Var2.k == null || hh7Var2.i1() < 0) {
                                    return;
                                }
                                TLRPC.Message message10 = hh7Var2.k;
                                if (message10.rich_message != null) {
                                    long E03 = hh7.E0(message10);
                                    synchronized (this) {
                                        ArrayList arrayList = (ArrayList) this.N.get(Long.valueOf(E03));
                                        if (arrayList == null) {
                                            HashMap hashMap2 = this.N;
                                            Long valueOf = Long.valueOf(E03);
                                            ArrayList arrayList2 = new ArrayList();
                                            hashMap2.put(valueOf, arrayList2);
                                            arrayList = arrayList2;
                                        }
                                        if (arrayList.isEmpty()) {
                                            u7eVar = new u7e();
                                            arrayList.add(u7eVar);
                                        } else {
                                            u7eVar = (u7e) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (u7eVar.b.contains(Integer.valueOf(hh7Var2.i1()))) {
                                            return;
                                        }
                                        if (u7eVar.b.size() + 1 >= 20) {
                                            an.r(u7eVar.a);
                                            an.h3(u7eVar.a);
                                            u7eVar = new u7e();
                                            arrayList.add(u7eVar);
                                        }
                                        oxa oxaVar = u7eVar.a;
                                        if (oxaVar != null) {
                                            an.r(oxaVar);
                                        }
                                        this.H.add(Integer.valueOf(hh7Var2.i1()));
                                        u7eVar.b.add(Integer.valueOf(hh7Var2.i1()));
                                        lk4.b("pending translation +" + hh7Var2.i1() + " rich message");
                                        u7eVar.c.add(zfeVar);
                                        u7eVar.d = m;
                                        u7e u7eVar2 = u7eVar;
                                        oxa oxaVar2 = new oxa((Object) this, E03, (Object) u7eVar2, (byte) 14);
                                        u7eVar2.a = oxaVar2;
                                        an.i3(oxaVar2, u7eVar2.e);
                                        u7eVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                hh7Var2 = hh7Var;
                if (z) {
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            for (ArrayList arrayList : this.J.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        v7e v7eVar = (v7e) obj;
                        an.r(v7eVar.a);
                        if (v7eVar.h != -1) {
                            getConnectionsManager().cancelRequest(v7eVar.h, true);
                            ArrayList arrayList2 = v7eVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.H.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.K.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        v7e v7eVar2 = (v7e) obj3;
                        an.r(v7eVar2.a);
                        if (v7eVar2.h != -1) {
                            getConnectionsManager().cancelRequest(v7eVar2.h, true);
                            ArrayList arrayList4 = v7eVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.I.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.M.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        t7e t7eVar = (t7e) obj5;
                        an.r(t7eVar.a);
                        if (t7eVar.h != -1) {
                            getConnectionsManager().cancelRequest(t7eVar.h, true);
                            ArrayList arrayList6 = t7eVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.H.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.N.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        u7e u7eVar = (u7e) obj7;
                        an.r(u7eVar.a);
                        if (u7eVar.f != -1) {
                            getConnectionsManager().cancelRequest(u7eVar.f, true);
                            ArrayList arrayList8 = u7eVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.H.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        wp7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void k(hh7 hh7Var, jt2 jt2Var) {
        TLRPC.Message message = hh7Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(hh7Var.k.originalLanguage)) {
            jt2Var.a(hh7Var.k.originalLanguage);
            return;
        }
        p41 p41Var = new p41(hh7Var);
        HashSet hashSet = this.Q;
        if (hashSet.contains(p41Var)) {
            return;
        }
        hashSet.add(p41Var);
        cyg.b(hh7Var.k.message, new e7e(this, hh7Var, p41Var, jt2Var), new e7e(this, hh7Var, p41Var, jt2Var), false);
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        x7e x7eVar = new x7e();
        HashSet hashSet = this.O;
        if (hashSet.contains(x7eVar)) {
            return;
        }
        hashSet.add(x7eVar);
        cyg.b(storyItem.caption, new m7e(this, storyItem, x7eVar), new m7e(this, storyItem, x7eVar), false);
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = o6e.D0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final boolean p(long j) {
        TLRPC.Chat O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (!this.x.contains(Long.valueOf(j))) {
            return false;
        }
        wp7 messagesController = getMessagesController();
        return messagesController.getUserConfig().p() || messagesController.r4.v0.f;
    }

    public final void q(hh7 hh7Var) {
        TLRPC.Message message = hh7Var.k;
        if (message != null) {
            long E0 = hh7.E0(message);
            if (w(E0)) {
                TLRPC.Message message2 = hh7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().d2(E0, hh7Var.k);
                an.h3(new yi2((Object) this, (Object) hh7Var, E0, (byte) 8));
            }
        }
    }

    public final boolean r(long j) {
        TLRPC.Chat O0;
        return u(j) && (O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation;
    }

    public final boolean s() {
        if (!getMessagesController().Q2()) {
            return false;
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_chat_button", true));
            this.r = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t() {
        if (!getMessagesController().R2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_button", wp7.g1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean u(long j) {
        return this.b.contains(Long.valueOf(j)) && w(j) && !cm3.B(j) && getUserConfig().e() != j;
    }

    public final boolean v() {
        return s() && aee.h(this.currentAccount).p();
    }

    public final boolean w(long j) {
        if (s()) {
            return p(j);
        }
        return false;
    }

    public final boolean x(String str) {
        if (getUserConfig().p()) {
            return nu9.k0().contains(str);
        }
        try {
            return TextUtils.equals(oo6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }
}
