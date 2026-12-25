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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_summarizeText;
import org.telegram.tlgen.TLMethod_messages_togglePeerTranslations;
import org.telegram.tlgen.TLMethod_messages_translateText;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yoc extends li0 {
    public static final List R = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List S = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet T = null;
    public final HashSet H;
    public final HashMap I;
    public final HashMap J;
    public final HashSet K;
    public final HashMap L;
    public final HashMap M;
    public final HashSet N;
    public final HashSet O;
    public final HashSet P;
    public final HashSet Q;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final cq7 n;
    public Boolean r;
    public Boolean s;
    public final x05 w;
    public final ArrayList x;
    public final HashSet y;

    public yoc(cq7 cq7Var) {
        super(cq7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.w = new x05(16, 0.75f, true, (byte) 4);
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new HashSet();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new HashSet();
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = new HashSet();
        this.O = new HashSet();
        this.P = new HashSet();
        this.Q = new HashSet();
        this.n = cq7Var;
        cn.h3(new ulc(this, (byte) 4), 150L);
    }

    public static String E(String str) {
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
        String str = uo6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList n() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = S;
            if (i >= list.size()) {
                break;
            }
            qoc qocVar = new qoc();
            String str = (String) list.get(i);
            qocVar.a = str;
            if ("no".equals(str)) {
                qocVar.a = "nb";
            }
            qocVar.b = onc.B0(onc.G0(qocVar.a, null, null));
            qocVar.c = onc.B0(onc.O0(qocVar.a, true));
            if (qocVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(qocVar.b);
                sb.append(" ");
                String str2 = qocVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                qocVar.d = sb.toString().toLowerCase();
                arrayList.add(qocVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new m20((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: foc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((qoc) obj).b, ((qoc) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList o(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = T;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(uo6.D0().B.f);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(ru9.j0());
            } catch (Exception e3) {
                rk4.g(e3, true);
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
                            if (onc.G0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                rk4.g(e4, true);
            }
            T = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    qoc qocVar = new qoc();
                    qocVar.a = str2;
                    if ("no".equals(str2)) {
                        qocVar.a = "nb";
                    }
                    qocVar.b = onc.B0(onc.G0(qocVar.a, null, null));
                    qocVar.c = onc.B0(onc.O0(qocVar.a, true));
                    if (qocVar.b != null) {
                        qocVar.d = (qocVar.b + " " + qocVar.c).toLowerCase();
                        arrayList.add(qocVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean x(qh7 qh7Var) {
        TLRPC.Message message;
        if (qh7Var == null || (message = qh7Var.k) == null || message.summary_from_language == null || qh7Var.a4() || qh7Var.G0 || qh7Var.C4()) {
            return false;
        }
        int i = qh7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(qh7Var.k.message) && qh7Var.k.message.length() > 100;
    }

    public static boolean y(qh7 qh7Var) {
        if (qh7Var == null || qh7Var.k == null || qh7Var.a4() || qh7Var.G0 || qh7Var.C4() || (qh7.q1(qh7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = qh7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(qh7Var.k.message) && !(qh7.q1(qh7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = qh7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !qh7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (B(qh7.E0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(qh7 qh7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (qh7Var != null && (message = qh7Var.k) != null && message.summarizedOpen) {
            return this.K.contains(Integer.valueOf(Objects.hash(Long.valueOf(qh7.E0(message)), Integer.valueOf(qh7Var.i1()), Integer.valueOf(B(qh7.E0(qh7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (qh7Var != null) {
                TLRPC.Message message2 = qh7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.H : this.y).contains(Integer.valueOf(qh7Var.i1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public final boolean B(long j) {
        if (v(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(q(j)))).booleanValue();
        }
        return false;
    }

    public final void C(qh7 qh7Var) {
        if (qh7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(qh7.E0(qh7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(qh7.E0(qh7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(qh7Var.i1()), qh7Var);
    }

    public final void F(qh7 qh7Var, String str, noc nocVar) {
        yoc yocVar;
        Throwable th;
        soc socVar;
        if (qh7Var == null || qh7Var.i1() < 0) {
            return;
        }
        long E0 = qh7.E0(qh7Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.L.get(Long.valueOf(E0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.L;
                            Long valueOf = Long.valueOf(E0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            yocVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        socVar = new soc();
                        arrayList.add(socVar);
                    } else {
                        socVar = (soc) arrayList.get(arrayList.size() - 1);
                    }
                    if (socVar.b.contains(Integer.valueOf(qh7Var.i1()))) {
                        return;
                    }
                    TLRPC.MessageMedia q1 = qh7.q1(qh7Var);
                    if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                        voc a = voc.a((TLRPC.TL_messageMediaPoll) q1);
                        voc vocVar = qh7Var.k.translatedPoll;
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
                            if (socVar.g + length >= 25000 || socVar.b.size() + 1 >= 20) {
                                cn.r(socVar.a);
                                cn.g3(socVar.a);
                                socVar = new soc();
                                arrayList.add(socVar);
                            }
                            wxa wxaVar = socVar.a;
                            if (wxaVar != null) {
                                cn.r(wxaVar);
                            }
                            this.y.add(Integer.valueOf(qh7Var.i1()));
                            socVar.b.add(Integer.valueOf(qh7Var.i1()));
                            rk4.b("pending translation +" + qh7Var.i1() + " poll message");
                            socVar.c.add(new Pair(a, vocVar));
                            socVar.d.add(nocVar);
                            socVar.e = str;
                            socVar.g = socVar.g + length;
                            soc socVar2 = socVar;
                            wxa wxaVar2 = new wxa((Object) this, E0, (Object) socVar2, (byte) 15);
                            socVar2.a = wxaVar2;
                            cn.h3(wxaVar2, socVar2.f);
                            socVar2.f /= 2;
                        } catch (Throwable th3) {
                            yocVar = this;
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
                yocVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void G(qh7 qh7Var, String str, cxc cxcVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(qh7Var.i1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.K;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        TLMethod_messages_summarizeText tLMethod_messages_summarizeText = new TLMethod_messages_summarizeText();
        tLMethod_messages_summarizeText.peer = cq7.w1(this.currentAccount).n1(qh7.E0(qh7Var.k));
        tLMethod_messages_summarizeText.id = qh7Var.i1();
        if (str != null) {
            tLMethod_messages_summarizeText.to_lang = E(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod_messages_summarizeText, new oc(b), new lq1(this, hash, cxcVar, (byte) 4));
    }

    public final void H(qh7 qh7Var, String str, poc pocVar) {
        HashMap hashMap;
        HashSet hashSet;
        uoc uocVar;
        String str2;
        if (qh7Var == null || qh7Var.k == null || qh7Var.i1() < 0) {
            return;
        }
        TLRPC.Message message = qh7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long E0 = qh7.E0(message);
        if (z) {
            hashMap = this.J;
            hashSet = this.H;
        } else {
            hashMap = this.I;
            hashSet = this.y;
        }
        HashMap hashMap2 = hashMap;
        HashSet hashSet2 = hashSet;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = qh7Var.k;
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
                uocVar = new uoc();
                arrayList.add(uocVar);
            } else {
                uocVar = (uoc) arrayList.get(arrayList.size() - 1);
            }
            if (uocVar.b.contains(Integer.valueOf(qh7Var.i1()))) {
                return;
            }
            TLRPC.Message message3 = qh7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = qh7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = qh7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (uocVar.g + i >= 25000 || uocVar.b.size() + 1 >= 20) {
                cn.r(uocVar.a);
                cn.g3(uocVar.a);
                uocVar = new uoc();
                arrayList.add(uocVar);
            }
            uoc uocVar2 = uocVar;
            qv0 qv0Var = uocVar2.a;
            if (qv0Var != null) {
                cn.r(qv0Var);
            }
            hashSet2.add(Integer.valueOf(qh7Var.i1()));
            uocVar2.b.add(Integer.valueOf(qh7Var.i1()));
            rk4.b("pending translation +" + qh7Var.i1() + " message");
            uocVar2.c.add(tL_textWithEntities);
            uocVar2.d.add(pocVar);
            uocVar2.e = str;
            uocVar2.g += i;
            qv0 qv0Var2 = new qv0((Object) this, (Object) hashMap2, E0, (Object) uocVar2, z, (Object) hashSet2, (byte) 11);
            uocVar2.a = qv0Var2;
            cn.h3(qv0Var2, uocVar2.f);
            uocVar2.f /= 2;
        }
    }

    public final void I() {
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
                rk4.g(e, true);
            }
        }
        cq7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void J(long j, String str) {
        yoc yocVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(m(j), str)) {
            return;
        }
        if (B(j)) {
            yocVar = this;
            j2 = j;
            str2 = str;
            cn.h3(new gj2((Object) yocVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            yocVar = this;
            j2 = j;
            str2 = str;
            synchronized (yocVar) {
                yocVar.d.put(Long.valueOf(j2), str2);
            }
        }
        yocVar.c(j2);
        synchronized (yocVar) {
            LongSparseArray longSparseArray = yocVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        v28.f(yocVar.currentAccount).k(v28.R1, Long.valueOf(j2), bool);
        onc.L0(str2);
    }

    public final void K(long j, boolean z, boolean z2) {
        TLMethod_messages_togglePeerTranslations tLMethod_messages_togglePeerTranslations = new TLMethod_messages_togglePeerTranslations();
        tLMethod_messages_togglePeerTranslations.peer = getMessagesController().n1(j);
        tLMethod_messages_togglePeerTranslations.disabled = z;
        getConnectionsManager().sendRequest(tLMethod_messages_togglePeerTranslations, null);
        TLRPC.ChatFull P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().S1(P0, true);
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().p2(c2, true);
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
        I();
        if (z2) {
            return;
        }
        v28.f(this.currentAccount).k(v28.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
    }

    public final boolean L(long j, boolean z) {
        boolean B = B(j);
        int i = v28.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!B) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                v28.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (B) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                v28.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                c(j);
            }
            z2 = false;
        }
        I();
        return z2;
    }

    public final void M(qh7 qh7Var, lq8 lq8Var) {
        if (qh7Var == null || qh7Var.k == null) {
            return;
        }
        u41 u41Var = new u41(qh7Var);
        String D0 = onc.D0();
        TLRPC.Message message = qh7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, D0)) {
            lq8Var.run();
            return;
        }
        HashSet hashSet = this.Q;
        if (hashSet.contains(u41Var)) {
            lq8Var.run();
            return;
        }
        hashSet.add(u41Var);
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = qh7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        tLMethod_messages_translateText.text.add(tL_textWithEntities);
        tLMethod_messages_translateText.to_lang = E(D0);
        getConnectionsManager().sendRequest(tLMethod_messages_translateText, new zm7(this, qh7Var, D0, u41Var, lq8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void N(long j) {
        boolean z;
        if (v(j) && t(j)) {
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
                I();
                v28.f(this.currentAccount).k(v28.R1, Long.valueOf(j), Boolean.valueOf(B(j)));
            }
        }
    }

    public final boolean a(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                roc rocVar = (roc) this.w.get(qh7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(qh7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(rocVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(rocVar == null ? 0 : rocVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(m(qh7.E0(message)));
                sb.append(" translating=");
                sb.append(B(qh7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (rocVar != null && rocVar.a == message.edit_date && ((message.translatedText == null || !rocVar.c.equals(message.translatedToLanguage)) && rocVar.c.equals(m(qh7.E0(message))))) {
                    message.translatedText = rocVar.d;
                    message.translatedToLanguage = rocVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = rocVar.b;
                    }
                    getMessagesStorage().c2(qh7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, onc.D0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(qh7 qh7Var, String str) {
        String str2;
        TLRPC.Message message = qh7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = qh7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || w(qh7Var.k.originalLanguage)) {
            return false;
        }
        return !qh7Var.M2;
    }

    public final void c(long j) {
        synchronized (this) {
            ArrayList arrayList = (ArrayList) this.I.get(Long.valueOf(j));
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uoc uocVar = (uoc) obj;
                    cn.r(uocVar.a);
                    if (uocVar.h != -1) {
                        getConnectionsManager().cancelRequest(uocVar.h, true);
                        ArrayList arrayList2 = uocVar.b;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            this.y.remove((Integer) obj2);
                        }
                    }
                }
                this.I.remove(Long.valueOf(j));
            }
            ArrayList arrayList3 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    uoc uocVar2 = (uoc) obj3;
                    cn.r(uocVar2.a);
                    if (uocVar2.h != -1) {
                        getConnectionsManager().cancelRequest(uocVar2.h, true);
                        ArrayList arrayList4 = uocVar2.b;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            this.H.remove((Integer) obj4);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList5 = (ArrayList) this.L.get(Long.valueOf(j));
            if (arrayList5 != null) {
                int size5 = arrayList5.size();
                int i5 = 0;
                while (i5 < size5) {
                    Object obj5 = arrayList5.get(i5);
                    i5++;
                    soc socVar = (soc) obj5;
                    cn.r(socVar.a);
                    if (socVar.h != -1) {
                        getConnectionsManager().cancelRequest(socVar.h, true);
                        ArrayList arrayList6 = socVar.b;
                        int size6 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size6) {
                            Object obj6 = arrayList6.get(i6);
                            i6++;
                            this.y.remove((Integer) obj6);
                        }
                    }
                }
                this.L.remove(Long.valueOf(j));
            }
            ArrayList arrayList7 = (ArrayList) this.M.get(Long.valueOf(j));
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList7.get(i7);
                    i7++;
                    toc tocVar = (toc) obj7;
                    cn.r(tocVar.a);
                    if (tocVar.f != -1) {
                        getConnectionsManager().cancelRequest(tocVar.f, true);
                        ArrayList arrayList8 = tocVar.b;
                        int size8 = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size8) {
                            Object obj8 = arrayList8.get(i8);
                            i8++;
                            this.y.remove((Integer) obj8);
                        }
                    }
                }
                this.M.remove(Long.valueOf(j));
            }
        }
    }

    public final void d(long j) {
        if (v(j)) {
            e(j);
        }
    }

    public final void e(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(q(j)))).booleanValue()) {
            getMessagesStorage().a.b(new hoc(this, j, (byte) 1));
        }
    }

    public final void f(qh7 qh7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (qh7Var == null || (message = qh7Var.k) == null) {
            return;
        }
        long E0 = qh7.E0(message);
        Long valueOf = Long.valueOf(E0);
        HashMap hashMap = this.c;
        xoc xocVar = (xoc) hashMap.get(valueOf);
        if (xocVar == null) {
            Long valueOf2 = Long.valueOf(E0);
            xoc xocVar2 = new xoc();
            xocVar2.a = new HashSet();
            xocVar2.b = new HashSet();
            xocVar2.c = new HashSet();
            hashMap.put(valueOf2, xocVar2);
            xocVar = xocVar2;
        }
        HashSet hashSet = xocVar.c;
        HashSet hashSet2 = xocVar.a;
        HashSet hashSet3 = xocVar.b;
        byte b = 0;
        boolean z = y(qh7Var) && ((str2 = qh7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!y(qh7Var) || (str = qh7Var.k.originalLanguage) == null || "und".equals(str) || w(qh7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(qh7Var.i1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(qh7Var.i1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(E0), qh7Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean q = q(E0);
        if (size3 >= (q ? 2 : 6)) {
            if (q) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (q ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(E0));
                hashMap.remove(Long.valueOf(E0));
                cn.h3(new hoc(this, E0, b), 450L);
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
                if (str != null && w(str)) {
                    c(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                v28.f(this.currentAccount).k(v28.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [poc] */
    /* JADX WARN: Type inference failed for: r0v25, types: [noc] */
    public final void h(qh7 qh7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final qh7 qh7Var2;
        voc vocVar;
        toc tocVar;
        voc vocVar2;
        qh7 qh7Var3;
        if (qh7Var == null || (message = qh7Var.k) == null) {
            return;
        }
        final long E0 = qh7.E0(message);
        r7 = null;
        r7 = null;
        String str = null;
        if (z) {
            TLRPC.Message message2 = qh7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && !B(qh7.E0(message2))) {
                moc mocVar = new moc((Object) this, (Object) qh7Var, E0, (byte) 0);
                E0 = E0;
                G(qh7Var, null, mocVar);
            }
        }
        if (v(E0)) {
            if (!z2 && (qh7Var3 = qh7Var.C) != null) {
                h(qh7Var3, z, true);
            }
            if (y(qh7Var)) {
                if (!B(E0)) {
                    TLRPC.Message message3 = qh7Var.k;
                    if (message3 != null) {
                        if (!TextUtils.isEmpty(message3.message)) {
                            str = qh7Var.k.message;
                        } else if (qh7Var.D == 36 && !TextUtils.isEmpty(qh7Var.v)) {
                            str = qh7Var.v.toString();
                        }
                    }
                    if (!y(qh7Var) || qh7Var.k == null || TextUtils.isEmpty(str)) {
                        return;
                    }
                    TLRPC.Message message4 = qh7Var.k;
                    if (message4.originalLanguage != null) {
                        f(qh7Var);
                        return;
                    }
                    long E02 = qh7.E0(message4);
                    int hash = Objects.hash(Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(qh7Var.i1()));
                    if (t(E02) || this.x.contains(Integer.valueOf(hash))) {
                        return;
                    }
                    this.x.add(Integer.valueOf(hash));
                    Utilities.d.b(new eoc(this, str, qh7Var, E02, hash, (byte) 0));
                    return;
                }
                if (z(E0)) {
                    return;
                }
                String m = m(E0);
                if (!z2 && qh7Var.D != 36) {
                    TLRPC.Message message5 = qh7Var.k;
                    if ((((message5.voiceTranscriptionOpen && message5.voiceTranscriptionFinal) ? message5.translatedVoiceTranscription : message5.translatedText) == null && message5.translatedPoll == null) || (((vocVar2 = message5.translatedPoll) != null && !voc.b(qh7Var, vocVar2)) || !m.equals(qh7Var.k.translatedToLanguage))) {
                        int i1 = qh7Var.i1();
                        HashMap hashMap = (HashMap) this.f.get(Long.valueOf(E0));
                        qh7 qh7Var4 = hashMap != null ? (qh7) hashMap.get(Integer.valueOf(i1)) : null;
                        if (qh7Var4 != null) {
                            TLRPC.Message message6 = qh7Var.k;
                            TLRPC.Message message7 = qh7Var4.k;
                            message6.translatedToLanguage = message7.translatedToLanguage;
                            message6.translatedText = message7.translatedText;
                            message6.translatedPoll = message7.translatedPoll;
                            qh7Var2 = qh7Var4;
                            if (z || !B(E0)) {
                            }
                            int i = qh7Var2.D;
                            TLRPC.Message message8 = qh7Var2.k;
                            if (i != 36) {
                                if (message8.summarizedOpen) {
                                    if (message8.translatedSummaryText == null || !m.equals(message8.translatedSummaryLanguage)) {
                                        G(qh7Var2, m, new ooc((Object) this, (Object) qh7Var2, (Object) m, E0, (byte) 0));
                                        return;
                                    }
                                    return;
                                }
                                if (!(((message8.voiceTranscriptionOpen && message8.voiceTranscriptionFinal) ? message8.translatedVoiceTranscription : message8.translatedText) == null && message8.translatedPoll == null) && (((vocVar = message8.translatedPoll) == null || voc.b(qh7Var2, vocVar)) && m.equals(qh7Var2.k.translatedToLanguage))) {
                                    if (z2) {
                                        C(qh7Var2);
                                        return;
                                    }
                                    return;
                                }
                                v28.f(this.currentAccount).k(v28.P1, qh7Var2);
                                if (qh7.q1(qh7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                    final byte b = 1;
                                    F(qh7Var2, m, new xwc(this) { // from class: noc
                                        public final /* synthetic */ yoc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // xwc
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b2 = b;
                                            long j = E0;
                                            boolean z3 = z2;
                                            qh7 qh7Var5 = qh7Var2;
                                            yoc yocVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                    String str2 = (String) obj3;
                                                    if (qh7Var5.i1() != num.intValue()) {
                                                        rk4.d("wtf, asked to translate " + qh7Var5.i1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message9 = qh7Var5.k;
                                                    message9.translatedToLanguage = str2;
                                                    message9.translatedText = null;
                                                    message9.translatedVoiceTranscription = null;
                                                    message9.translatedPoll = null;
                                                    message9.translatedRichMessage = richMessage;
                                                    if (z3) {
                                                        yocVar.C(qh7Var5);
                                                    }
                                                    yocVar.getMessagesStorage().c2(j, qh7Var5.k);
                                                    v28.f(yocVar.currentAccount).k(v28.O1, qh7Var5);
                                                    ArrayList arrayList = (ArrayList) yocVar.n.X.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            qh7 qh7Var6 = (qh7) arrayList.get(i2);
                                                            if (qh7Var6 != null && qh7Var6.i1() == qh7Var5.i1()) {
                                                                TLRPC.Message message10 = qh7Var6.k;
                                                                message10.translatedToLanguage = str2;
                                                                message10.translatedRichMessage = richMessage;
                                                                if (qh7Var6.u6(false)) {
                                                                    v28.f(yocVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    voc vocVar3 = (voc) obj2;
                                                    String str3 = (String) obj3;
                                                    if (qh7Var5.i1() != num2.intValue()) {
                                                        rk4.d("wtf, asked to translate " + qh7Var5.i1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message11 = qh7Var5.k;
                                                    message11.translatedToLanguage = str3;
                                                    message11.translatedText = null;
                                                    message11.translatedVoiceTranscription = null;
                                                    message11.translatedPoll = vocVar3;
                                                    if (z3) {
                                                        yocVar.C(qh7Var5);
                                                    }
                                                    yocVar.getMessagesStorage().c2(j, qh7Var5.k);
                                                    v28.f(yocVar.currentAccount).k(v28.O1, qh7Var5);
                                                    ArrayList arrayList2 = (ArrayList) yocVar.n.X.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            qh7 qh7Var7 = (qh7) arrayList2.get(i3);
                                                            if (qh7Var7 != null && qh7Var7.i1() == qh7Var5.i1()) {
                                                                TLRPC.Message message12 = qh7Var7.k;
                                                                message12.translatedToLanguage = str3;
                                                                message12.translatedText = null;
                                                                message12.translatedVoiceTranscription = null;
                                                                message12.translatedPoll = vocVar3;
                                                                if (qh7Var7.u6(false)) {
                                                                    v28.f(yocVar.currentAccount).k(2, 0);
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
                                TLRPC.Message message9 = qh7Var2.k;
                                if ((message9.voiceTranscriptionOpen && message9.voiceTranscriptionFinal) || !a(message9)) {
                                    H(qh7Var2, m, new zwc() { // from class: poc
                                        @Override // zwc
                                        public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                            Boolean bool = (Boolean) obj;
                                            Integer num = (Integer) obj2;
                                            TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                            String str2 = (String) obj4;
                                            qh7 qh7Var5 = qh7Var2;
                                            if (qh7Var5.i1() != num.intValue()) {
                                                rk4.d("wtf, asked to translate " + qh7Var5.i1() + " but got " + num + "!");
                                            }
                                            qh7Var5.k.translatedToLanguage = str2;
                                            boolean booleanValue = bool.booleanValue();
                                            TLRPC.Message message10 = qh7Var5.k;
                                            if (booleanValue) {
                                                message10.translatedVoiceTranscription = tL_textWithEntities;
                                            } else {
                                                message10.translatedText = tL_textWithEntities;
                                            }
                                            message10.translatedPoll = null;
                                            yoc yocVar = yoc.this;
                                            if (z2) {
                                                yocVar.C(qh7Var5);
                                            }
                                            qs7 messagesStorage = yocVar.getMessagesStorage();
                                            TLRPC.Message message11 = qh7Var5.k;
                                            long j = E0;
                                            messagesStorage.c2(j, message11);
                                            v28.f(yocVar.currentAccount).k(v28.O1, qh7Var5);
                                            ArrayList arrayList = (ArrayList) yocVar.n.X.f(j);
                                            if (arrayList != null) {
                                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                    qh7 qh7Var6 = (qh7) arrayList.get(i2);
                                                    if (qh7Var6 != null && qh7Var6.i1() == qh7Var5.i1()) {
                                                        qh7Var6.k.translatedToLanguage = str2;
                                                        boolean booleanValue2 = bool.booleanValue();
                                                        TLRPC.Message message12 = qh7Var6.k;
                                                        if (booleanValue2) {
                                                            message12.translatedVoiceTranscription = tL_textWithEntities;
                                                        } else {
                                                            message12.translatedText = tL_textWithEntities;
                                                        }
                                                        message12.translatedPoll = null;
                                                        if (qh7Var6.u6(false)) {
                                                            v28.f(yocVar.currentAccount).k(2, 0);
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
                                    C(qh7Var2);
                                }
                                v28.f(this.currentAccount).k(v28.O1, qh7Var2);
                                return;
                            }
                            if (message8.translatedRichMessage == null || !m.equals(message8.translatedToLanguage)) {
                                v28.f(this.currentAccount).k(v28.P1, qh7Var2);
                                final byte b2 = 0;
                                xwc xwcVar = new xwc(this) { // from class: noc
                                    public final /* synthetic */ yoc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // xwc
                                    public final void a(Object obj, Object obj2, Object obj3) {
                                        byte b22 = b2;
                                        long j = E0;
                                        boolean z3 = z2;
                                        qh7 qh7Var5 = qh7Var2;
                                        yoc yocVar = this.b;
                                        switch (b22) {
                                            case 0:
                                                Integer num = (Integer) obj;
                                                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj2;
                                                String str2 = (String) obj3;
                                                if (qh7Var5.i1() != num.intValue()) {
                                                    rk4.d("wtf, asked to translate " + qh7Var5.i1() + " rich message but got " + num + "!");
                                                }
                                                TLRPC.Message message92 = qh7Var5.k;
                                                message92.translatedToLanguage = str2;
                                                message92.translatedText = null;
                                                message92.translatedVoiceTranscription = null;
                                                message92.translatedPoll = null;
                                                message92.translatedRichMessage = richMessage;
                                                if (z3) {
                                                    yocVar.C(qh7Var5);
                                                }
                                                yocVar.getMessagesStorage().c2(j, qh7Var5.k);
                                                v28.f(yocVar.currentAccount).k(v28.O1, qh7Var5);
                                                ArrayList arrayList = (ArrayList) yocVar.n.X.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        qh7 qh7Var6 = (qh7) arrayList.get(i2);
                                                        if (qh7Var6 != null && qh7Var6.i1() == qh7Var5.i1()) {
                                                            TLRPC.Message message10 = qh7Var6.k;
                                                            message10.translatedToLanguage = str2;
                                                            message10.translatedRichMessage = richMessage;
                                                            if (qh7Var6.u6(false)) {
                                                                v28.f(yocVar.currentAccount).k(2, 0);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                                break;
                                            default:
                                                Integer num2 = (Integer) obj;
                                                voc vocVar3 = (voc) obj2;
                                                String str3 = (String) obj3;
                                                if (qh7Var5.i1() != num2.intValue()) {
                                                    rk4.d("wtf, asked to translate " + qh7Var5.i1() + " poll but got " + num2 + "!");
                                                }
                                                TLRPC.Message message11 = qh7Var5.k;
                                                message11.translatedToLanguage = str3;
                                                message11.translatedText = null;
                                                message11.translatedVoiceTranscription = null;
                                                message11.translatedPoll = vocVar3;
                                                if (z3) {
                                                    yocVar.C(qh7Var5);
                                                }
                                                yocVar.getMessagesStorage().c2(j, qh7Var5.k);
                                                v28.f(yocVar.currentAccount).k(v28.O1, qh7Var5);
                                                ArrayList arrayList2 = (ArrayList) yocVar.n.X.f(j);
                                                if (arrayList2 != null) {
                                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                        qh7 qh7Var7 = (qh7) arrayList2.get(i3);
                                                        if (qh7Var7 != null && qh7Var7.i1() == qh7Var5.i1()) {
                                                            TLRPC.Message message12 = qh7Var7.k;
                                                            message12.translatedToLanguage = str3;
                                                            message12.translatedText = null;
                                                            message12.translatedVoiceTranscription = null;
                                                            message12.translatedPoll = vocVar3;
                                                            if (qh7Var7.u6(false)) {
                                                                v28.f(yocVar.currentAccount).k(2, 0);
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
                                if (qh7Var2.k == null || qh7Var2.i1() < 0) {
                                    return;
                                }
                                TLRPC.Message message10 = qh7Var2.k;
                                if (message10.rich_message != null) {
                                    long E03 = qh7.E0(message10);
                                    synchronized (this) {
                                        ArrayList arrayList = (ArrayList) this.M.get(Long.valueOf(E03));
                                        if (arrayList == null) {
                                            HashMap hashMap2 = this.M;
                                            Long valueOf = Long.valueOf(E03);
                                            ArrayList arrayList2 = new ArrayList();
                                            hashMap2.put(valueOf, arrayList2);
                                            arrayList = arrayList2;
                                        }
                                        if (arrayList.isEmpty()) {
                                            tocVar = new toc();
                                            arrayList.add(tocVar);
                                        } else {
                                            tocVar = (toc) arrayList.get(arrayList.size() - 1);
                                        }
                                        if (tocVar.b.contains(Integer.valueOf(qh7Var2.i1()))) {
                                            return;
                                        }
                                        if (tocVar.b.size() + 1 >= 20) {
                                            cn.r(tocVar.a);
                                            cn.g3(tocVar.a);
                                            tocVar = new toc();
                                            arrayList.add(tocVar);
                                        }
                                        wxa wxaVar = tocVar.a;
                                        if (wxaVar != null) {
                                            cn.r(wxaVar);
                                        }
                                        this.y.add(Integer.valueOf(qh7Var2.i1()));
                                        tocVar.b.add(Integer.valueOf(qh7Var2.i1()));
                                        rk4.b("pending translation +" + qh7Var2.i1() + " rich message");
                                        tocVar.c.add(xwcVar);
                                        tocVar.d = m;
                                        toc tocVar2 = tocVar;
                                        wxa wxaVar2 = new wxa((Object) this, E03, (Object) tocVar2, (byte) 14);
                                        tocVar2.a = wxaVar2;
                                        cn.h3(wxaVar2, tocVar2.e);
                                        tocVar2.e /= 2;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                qh7Var2 = qh7Var;
                if (z) {
                }
            }
        }
    }

    public final void i() {
        synchronized (this) {
            for (ArrayList arrayList : this.I.values()) {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uoc uocVar = (uoc) obj;
                        cn.r(uocVar.a);
                        if (uocVar.h != -1) {
                            getConnectionsManager().cancelRequest(uocVar.h, true);
                            ArrayList arrayList2 = uocVar.b;
                            int size2 = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                this.y.remove((Integer) obj2);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList3 : this.J.values()) {
                if (arrayList3 != null) {
                    int size3 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        uoc uocVar2 = (uoc) obj3;
                        cn.r(uocVar2.a);
                        if (uocVar2.h != -1) {
                            getConnectionsManager().cancelRequest(uocVar2.h, true);
                            ArrayList arrayList4 = uocVar2.b;
                            int size4 = arrayList4.size();
                            int i4 = 0;
                            while (i4 < size4) {
                                Object obj4 = arrayList4.get(i4);
                                i4++;
                                this.H.remove((Integer) obj4);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList5 : this.L.values()) {
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList5.get(i5);
                        i5++;
                        soc socVar = (soc) obj5;
                        cn.r(socVar.a);
                        if (socVar.h != -1) {
                            getConnectionsManager().cancelRequest(socVar.h, true);
                            ArrayList arrayList6 = socVar.b;
                            int size6 = arrayList6.size();
                            int i6 = 0;
                            while (i6 < size6) {
                                Object obj6 = arrayList6.get(i6);
                                i6++;
                                this.y.remove((Integer) obj6);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList7 : this.M.values()) {
                if (arrayList7 != null) {
                    int size7 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size7) {
                        Object obj7 = arrayList7.get(i7);
                        i7++;
                        toc tocVar = (toc) obj7;
                        cn.r(tocVar.a);
                        if (tocVar.f != -1) {
                            getConnectionsManager().cancelRequest(tocVar.f, true);
                            ArrayList arrayList8 = tocVar.b;
                            int size8 = arrayList8.size();
                            int i8 = 0;
                            while (i8 < size8) {
                                Object obj8 = arrayList8.get(i8);
                                i8++;
                                this.y.remove((Integer) obj8);
                            }
                        }
                    }
                }
            }
        }
        cq7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.y.clear();
        this.H.clear();
    }

    public final void k(qh7 qh7Var, qt2 qt2Var) {
        TLRPC.Message message = qh7Var.k;
        if (message == null || TextUtils.isEmpty(message.message)) {
            return;
        }
        if (!TextUtils.isEmpty(qh7Var.k.originalLanguage)) {
            qt2Var.a(qh7Var.k.originalLanguage);
            return;
        }
        u41 u41Var = new u41(qh7Var);
        HashSet hashSet = this.P;
        if (hashSet.contains(u41Var)) {
            return;
        }
        hashSet.add(u41Var);
        yef.b(qh7Var.k.message, new doc(this, qh7Var, u41Var, qt2Var), new doc(this, qh7Var, u41Var, qt2Var), false);
    }

    public final void l(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        woc wocVar = new woc();
        HashSet hashSet = this.N;
        if (hashSet.contains(wocVar)) {
            return;
        }
        hashSet.add(wocVar);
        yef.b(storyItem.caption, new loc(this, storyItem, wocVar), new loc(this, storyItem, wocVar), false);
    }

    public final String m(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = onc.D0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = j();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final void p(qh7 qh7Var) {
        TLRPC.Message message = qh7Var.k;
        if (message != null) {
            long E0 = qh7.E0(message);
            if (v(E0)) {
                TLRPC.Message message2 = qh7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().c2(E0, qh7Var.k);
                cn.g3(new gj2((Object) this, (Object) qh7Var, E0, (byte) 8));
            }
        }
    }

    public final boolean q(long j) {
        TLRPC.Chat O0;
        return t(j) && (O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation;
    }

    public final boolean r() {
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

    public final boolean s() {
        if (!getMessagesController().R2()) {
            return false;
        }
        Boolean bool = this.s;
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean("translate_button", cq7.g1().getBoolean("translate_button", false)));
            this.s = bool;
        }
        return bool.booleanValue();
    }

    public final boolean t(long j) {
        return this.b.contains(Long.valueOf(j)) && v(j) && !im3.B(j) && getUserConfig().e() != j;
    }

    public final boolean u() {
        return r() && yuc.h(this.currentAccount).p();
    }

    public final boolean v(long j) {
        if (!r()) {
            return false;
        }
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (yuc.h(this.currentAccount).p()) {
            return true;
        }
        return O0 != null && O0.autotranslation;
    }

    public final boolean w(String str) {
        if (getUserConfig().p()) {
            return ru9.j0().contains(str);
        }
        try {
            return TextUtils.equals(uo6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean z(long j) {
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
}
