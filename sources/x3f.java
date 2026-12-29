// default package

import android.content.SharedPreferences;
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
import java.lang.Character;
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
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x3f extends ph0 {
    public static final List W = Arrays.asList("en", "ar", "zh", "fr", "de", "it", "ja", "ko", "pt", "ru", "es", "uk");
    public static final List X = Arrays.asList("af", "sq", "am", "ar", "hy", "az", "eu", "be", "bn", "bs", "bg", "ca", "ceb", "zh-cn", "zh", "zh-tw", "co", "hr", "cs", "da", "nl", "en", "eo", "et", "fi", "fr", "fy", "gl", "ka", "de", "el", "gu", "ht", "ha", "haw", "he", "hi", "hmn", "hu", "is", "ig", "id", "ga", "it", "ja", "jv", "kn", "kk", "km", "rw", "ko", "ku", "ky", "lo", "la", "lv", "lt", "lb", "mk", "mg", "ms", "ml", "mt", "mi", "mr", "mn", "my", "ne", "no", "ny", "or", "ps", "fa", "pl", "pt", "pt-br", "pa", "ro", "ru", "sm", "gd", "sr", "st", "sn", "sd", "si", "sk", "sl", "so", "es", "su", "sw", "sv", "tl", "tg", "ta", "tt", "te", "th", "tr", "tk", "uk", "ur", "ug", "uz", "vi", "cy", "xh", "yi", "yo", "zu");
    public static LinkedHashSet Y = null;
    public final HashSet H;
    public final HashSet I;
    public final HashMap J;
    public final HashMap K;
    public final HashSet L;
    public final HashMap M;
    public final HashMap N;
    public final HashSet O;
    public final uw4 P;
    public final HashMap Q;
    public final HashMap R;
    public final HashSet S;
    public final HashSet T;
    public final HashSet U;
    public final HashSet V;
    public final LongSparseArray a;
    public final HashSet b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public final HashMap f;
    public final HashSet h;
    public final mk7 n;
    public final Boolean[] r;
    public final Boolean[] s;
    public final uw4 w;
    public final Set x;
    public final ArrayList y;

    public x3f(mk7 mk7Var) {
        super(mk7Var.currentAccount);
        this.a = new LongSparseArray();
        this.b = new HashSet();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.h = new HashSet();
        this.r = new Boolean[2];
        this.s = new Boolean[2];
        this.w = new uw4(16, 0.75f, true, (byte) 4);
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
        this.P = new uw4(16, 0.75f, true, (byte) 5);
        this.Q = new HashMap();
        this.R = new HashMap();
        this.S = new HashSet();
        this.T = new HashSet();
        this.U = new HashSet();
        this.V = new HashSet();
        this.n = mk7Var;
        nm.i3(new axe(this, (byte) 9), 150L);
    }

    public static boolean B(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var == null || (message = dc7Var.k) == null || message.summary_from_language == null || dc7Var.c4() || dc7Var.G0 || dc7Var.E4()) {
            return false;
        }
        int i = dc7Var.D;
        return (i == 0 || i == 3 || i == 1 || i == 9 || i == 14 || i == 17) && !TextUtils.isEmpty(dc7Var.k.message) && dc7Var.k.message.length() > 100;
    }

    public static boolean C(dc7 dc7Var) {
        if (dc7Var == null || dc7Var.k == null || dc7Var.c4() || dc7Var.G0 || dc7Var.E4() || (dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaWidget)) {
            return false;
        }
        int i = dc7Var.D;
        if (i != 0 && i != 3 && i != 1 && i != 2 && i != 5 && i != 9 && i != 14 && i != 17 && i != 36) {
            return false;
        }
        if (TextUtils.isEmpty(dc7Var.k.message) && !(dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.Message message = dc7Var.k;
            if (message.rich_message == null && (!message.voiceTranscriptionOpen || TextUtils.isEmpty(message.voiceTranscription) || !dc7Var.k.voiceTranscriptionFinal)) {
                return false;
            }
        }
        return true;
    }

    public static String I(dc7 dc7Var) {
        return dc7.E0(dc7Var.k) + "_" + dc7Var.j1();
    }

    public static String J(String str) {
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

    public static String V(int i, String str) {
        return i == 1 ? str.concat("_on_device") : str;
    }

    public static String l() {
        String str = fj6.D0().B.f;
        return str != null ? str.split("_")[0] : str;
    }

    public static ArrayList p() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            List list = X;
            if (i >= list.size()) {
                break;
            }
            p3f p3fVar = new p3f();
            String str = (String) list.get(i);
            p3fVar.a = str;
            if ("no".equals(str)) {
                p3fVar.a = "nb";
            }
            p3fVar.b = h2f.B0(h2f.H0(p3fVar.a, null, null));
            p3fVar.c = h2f.B0(h2f.T0(p3fVar.a, true));
            if (p3fVar.b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(p3fVar.b);
                sb.append(" ");
                String str2 = p3fVar.c;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                p3fVar.d = sb.toString().toLowerCase();
                arrayList.add(p3fVar);
            }
            i++;
        }
        if (Build.VERSION.SDK_INT < 24) {
            Collections.sort(arrayList, Comparator$-CC.comparing(new v10((byte) 16)));
            return arrayList;
        }
        final Collator collator = Collator.getInstance(Locale.getDefault());
        Collections.sort(arrayList, new Comparator() { // from class: b3f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = collator.compare(((p3f) obj).b, ((p3f) obj2).b);
                return compare;
            }
        });
        return arrayList;
    }

    public static ArrayList q(String str) {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = Y;
        if (linkedHashSet == null) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                linkedHashSet2.add(fj6.D0().B.f);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            try {
                linkedHashSet2.add(Resources.getSystem().getConfiguration().locale.getLanguage());
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            try {
                linkedHashSet2.addAll(zn9.k0());
            } catch (Exception e3) {
                ug4.g(e3, true);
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
                            if (h2f.H0(locale, null, null) != null) {
                                linkedHashSet2.add(locale);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                ug4.g(e4, true);
            }
            Y = linkedHashSet2;
            linkedHashSet = linkedHashSet2;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            if (!TextUtils.equals(str2, str) && (!"no".equals(str) || !"nb".equals(str2))) {
                if (!"nb".equals(str) || !"no".equals(str2)) {
                    p3f p3fVar = new p3f();
                    p3fVar.a = str2;
                    if ("no".equals(str2)) {
                        p3fVar.a = "nb";
                    }
                    p3fVar.b = h2f.B0(h2f.H0(p3fVar.a, null, null));
                    p3fVar.c = h2f.B0(h2f.T0(p3fVar.a, true));
                    if (p3fVar.b != null) {
                        p3fVar.d = (p3fVar.b + " " + p3fVar.c).toLowerCase();
                        arrayList.add(p3fVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean A(String str) {
        if (getUserConfig().p() || LocalTranslate.g()) {
            return zn9.k0().contains(str);
        }
        try {
            return TextUtils.equals(fj6.D0().B.f, str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean D(long j) {
        if (this.h.contains(Long.valueOf(j))) {
            return true;
        }
        dxb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            return P0.translations_disabled;
        }
        l2d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            return c2.translations_disabled;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (F(dc7.E0(r8.k)) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(dc7 dc7Var) {
        TLRPC.Message message;
        boolean z = true;
        if (dc7Var != null && (message = dc7Var.k) != null && message.summarizedOpen) {
            return this.L.contains(Integer.valueOf(Objects.hash(Long.valueOf(dc7.E0(message)), Integer.valueOf(dc7Var.j1()), Integer.valueOf(F(dc7.E0(dc7Var.k)) ? 1 : 0))));
        }
        synchronized (this) {
            if (dc7Var != null) {
                TLRPC.Message message2 = dc7Var.k;
                if (message2 != null) {
                    if (((message2.voiceTranscriptionOpen && message2.voiceTranscriptionFinal) ? this.I : this.H).contains(Integer.valueOf(dc7Var.j1()))) {
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public final boolean F(long j) {
        if (z(j)) {
            return ((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue();
        }
        return false;
    }

    public final void G(dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        Long valueOf = Long.valueOf(dc7.E0(dc7Var.k));
        HashMap hashMap = this.f;
        HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
        if (hashMap2 == null) {
            Long valueOf2 = Long.valueOf(dc7.E0(dc7Var.k));
            HashMap hashMap3 = new HashMap();
            hashMap.put(valueOf2, hashMap3);
            hashMap2 = hashMap3;
        }
        hashMap2.put(Integer.valueOf(dc7Var.j1()), dc7Var);
    }

    public final void K() {
        d();
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        hashMap.clear();
        LongSparseArray longSparseArray = this.a;
        for (int size2 = longSparseArray.size() - 1; size2 >= 0; size2--) {
            long keyAt = longSparseArray.keyAt(size2);
            if (((Boolean) longSparseArray.valueAt(size2)).booleanValue()) {
                ex7.f(this.currentAccount).k(ex7.R1, Long.valueOf(keyAt), Boolean.valueOf(F(keyAt)));
            }
        }
    }

    public final void L(dc7 dc7Var, String str, j3f j3fVar) {
        x3f x3fVar;
        Throwable th;
        r3f r3fVar;
        if (dc7Var == null || dc7Var.j1() < 0) {
            return;
        }
        long E0 = dc7.E0(dc7Var.k);
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) this.Q.get(Long.valueOf(E0));
                    if (arrayList == null) {
                        try {
                            HashMap hashMap = this.Q;
                            Long valueOf = Long.valueOf(E0);
                            ArrayList arrayList2 = new ArrayList();
                            hashMap.put(valueOf, arrayList2);
                            arrayList = arrayList2;
                        } catch (Throwable th2) {
                            th = th2;
                            x3fVar = this;
                            throw th;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        r3fVar = new r3f();
                        arrayList.add(r3fVar);
                    } else {
                        r3fVar = (r3f) arrayList.get(arrayList.size() - 1);
                    }
                    if (r3fVar.b.contains(Integer.valueOf(dc7Var.j1()))) {
                        return;
                    }
                    TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
                    if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                        u3f a = u3f.a((TLRPC.TL_messageMediaPoll) r1);
                        u3f u3fVar = dc7Var.k.translatedPoll;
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
                            if (r3fVar.g + length >= 25000 || r3fVar.b.size() + 1 >= 20) {
                                nm.r(r3fVar.a);
                                nm.h3(r3fVar.a);
                                r3fVar = new r3f();
                                arrayList.add(r3fVar);
                            }
                            l3a l3aVar = r3fVar.a;
                            if (l3aVar != null) {
                                nm.r(l3aVar);
                            }
                            this.H.add(Integer.valueOf(dc7Var.j1()));
                            r3fVar.b.add(Integer.valueOf(dc7Var.j1()));
                            ug4.b("pending translation +" + dc7Var.j1() + " poll message");
                            r3fVar.c.add(new Pair(a, u3fVar));
                            r3fVar.d.add(j3fVar);
                            r3fVar.e = str;
                            r3fVar.g = r3fVar.g + length;
                            r3f r3fVar2 = r3fVar;
                            l3a l3aVar2 = new l3a((Object) this, E0, (Object) r3fVar2, (byte) 16);
                            r3fVar2.a = l3aVar2;
                            nm.i3(l3aVar2, r3fVar2.f);
                            r3fVar2.f /= 2;
                        } catch (Throwable th3) {
                            x3fVar = this;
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
                x3fVar = this;
                th = th;
                throw th;
            }
        }
    }

    public final void M(dc7 dc7Var, String str, ubf ubfVar) {
        byte b = 0;
        int hash = Objects.hash(Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()), Integer.valueOf(str != null ? 1 : 0));
        Integer valueOf = Integer.valueOf(hash);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(hash));
        n6e n6eVar = new n6e();
        n6eVar.peer = mk7.w1(this.currentAccount).n1(dc7.E0(dc7Var.k));
        n6eVar.id = dc7Var.j1();
        if (str != null) {
            n6eVar.to_lang = J(str);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(n6eVar, new lc(b), new ap1((Object) this, hash, (Object) ubfVar, (byte) 4));
    }

    public final void N(dc7 dc7Var, String str, l3f l3fVar) {
        HashMap hashMap;
        HashSet hashSet;
        t3f t3fVar;
        String str2;
        if (dc7Var == null || dc7Var.k == null || dc7Var.j1() < 0) {
            return;
        }
        TLRPC.Message message = dc7Var.k;
        int i = 0;
        boolean z = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long E0 = dc7.E0(message);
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
        TLRPC.Message message2 = dc7Var.k;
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
                t3fVar = new t3f();
                arrayList.add(t3fVar);
            } else {
                t3fVar = (t3f) arrayList.get(arrayList.size() - 1);
            }
            if (t3fVar.b.contains(Integer.valueOf(dc7Var.j1()))) {
                return;
            }
            TLRPC.Message message3 = dc7Var.k;
            if (z) {
                String str4 = message3.voiceTranscription;
                if (str4 != null) {
                    i = str4.length();
                }
            } else if (message3 == null || (str2 = message3.message) == null) {
                CharSequence charSequence = dc7Var.z;
                if (charSequence != null) {
                    i = charSequence.length();
                } else {
                    CharSequence charSequence2 = dc7Var.v;
                    if (charSequence2 != null) {
                        i = charSequence2.length();
                    }
                }
            } else {
                i = str2.length();
            }
            if (t3fVar.g + i >= 25000 || t3fVar.b.size() + 1 >= 20) {
                nm.r(t3fVar.a);
                nm.h3(t3fVar.a);
                t3fVar = new t3f();
                arrayList.add(t3fVar);
            }
            t3f t3fVar2 = t3fVar;
            mu0 mu0Var = t3fVar2.a;
            if (mu0Var != null) {
                nm.r(mu0Var);
            }
            hashSet2.add(Integer.valueOf(dc7Var.j1()));
            t3fVar2.b.add(Integer.valueOf(dc7Var.j1()));
            ug4.b("pending translation +" + dc7Var.j1() + " message");
            t3fVar2.c.add(tL_textWithEntities);
            t3fVar2.d.add(l3fVar);
            t3fVar2.e = str;
            t3fVar2.g += i;
            mu0 mu0Var2 = new mu0((Object) this, (Object) hashMap2, E0, (Object) t3fVar2, z, (Object) hashSet2, (byte) 11);
            t3fVar2.a = mu0Var2;
            nm.i3(mu0Var2, t3fVar2.f);
            t3fVar2.f /= 2;
        }
    }

    public final void O(dc7 dc7Var, String str, boolean z) {
        String str2;
        o3f o3fVar;
        String str3;
        String str4;
        String str5;
        n3f n3fVar;
        String str6;
        int i;
        int i2;
        int i3;
        Float valueOf = Float.valueOf(1.0f);
        if (dc7Var == null || dc7Var.k == null || dc7Var.j1() < 0) {
            return;
        }
        String I = I(dc7Var);
        HashMap hashMap = this.M;
        if (hashMap.containsKey(I)) {
            return;
        }
        TLRPC.Message message = dc7Var.k;
        boolean z2 = message.voiceTranscription != null && message.voiceTranscriptionFinal && message.voiceTranscriptionOpen;
        long E0 = dc7.E0(message);
        int j1 = dc7Var.j1();
        HashSet hashSet = z2 ? this.I : this.H;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = dc7Var.k;
        if (z2) {
            str2 = message2.voiceTranscription;
            tL_textWithEntities.text = str2;
        } else {
            String str7 = message2.message;
            tL_textWithEntities.text = str7;
            tL_textWithEntities.entities = message2.entities;
            str2 = str7;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String i4 = LocalTranslate.i(str);
        if (i4 == null) {
            U(E0, false);
            return;
        }
        String d = e66.d(tL_textWithEntities.text, tL_textWithEntities.entities);
        if (d.isEmpty()) {
            return;
        }
        Long valueOf2 = Long.valueOf(E0);
        uw4 uw4Var = this.P;
        o3f o3fVar2 = (o3f) uw4Var.get(valueOf2);
        if (o3fVar2 == null) {
            Long valueOf3 = Long.valueOf(E0);
            o3fVar = new o3f();
            uw4Var.put(valueOf3, o3fVar);
        } else {
            o3fVar = o3fVar2;
        }
        HashMap hashMap2 = o3fVar.c;
        HashMap hashMap3 = o3fVar.b;
        HashMap hashMap4 = o3fVar.a;
        ArrayList arrayList = new ArrayList(hashMap4.values());
        int size = arrayList.size();
        int i5 = 0;
        boolean z3 = false;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            n3f n3fVar2 = (n3f) obj;
            ArrayList arrayList2 = arrayList;
            if (n3fVar2.d) {
                arrayList = arrayList2;
            } else {
                if (n3fVar2.c) {
                    i2 = size;
                    i3 = i5;
                } else {
                    n3fVar2.c = true;
                    i2 = size;
                    i3 = i5;
                    LocalTranslate.b(new fh7(n3fVar2, o3fVar, (byte) 19), n3fVar2.a);
                }
                arrayList = arrayList2;
                size = i2;
                i5 = i3;
                z3 = true;
            }
        }
        if (z3) {
            if (hashMap3.containsKey(Integer.valueOf(j1))) {
                return;
            }
            hashMap3.put(Integer.valueOf(j1), new c81((Object) this, E0, (Object) dc7Var, z, (byte) 10));
            return;
        }
        int i6 = j1;
        boolean z4 = z2;
        int i7 = 0;
        boolean z5 = d.codePointCount(0, d.length()) < 16;
        HashMap hashMap5 = new HashMap();
        Iterator it = hashMap4.values().iterator();
        int i8 = 0;
        String str8 = null;
        while (it.hasNext()) {
            Iterator it2 = it;
            n3f n3fVar3 = (n3f) it.next();
            int i9 = i6;
            String str9 = n3fVar3.e;
            if (str9 == null) {
                i6 = i9;
                it = it2;
            } else {
                Integer num = (Integer) hashMap5.get(str9);
                int intValue = (num == null ? 0 : num.intValue()) + 1;
                String str10 = d;
                HashMap hashMap6 = hashMap4;
                hashMap5.put(n3fVar3.e, Integer.valueOf(intValue));
                i7++;
                if (intValue > i8) {
                    str8 = n3fVar3.e;
                    i8 = intValue;
                }
                i6 = i9;
                it = it2;
                d = str10;
                hashMap4 = hashMap6;
            }
        }
        int i10 = i6;
        String str11 = d;
        HashMap hashMap7 = hashMap4;
        byte b = 5;
        String str12 = (i8 < 5 || ((float) i8) < ((float) i7) * 0.8f) ? null : str8;
        if (str12 != null) {
            Character.UnicodeScript b2 = o3f.b(str11);
            for (n3f n3fVar4 : hashMap7.values()) {
                if (str12.equals(n3fVar4.e) && n3fVar4.b == b2) {
                    str3 = str12;
                    break;
                }
            }
        }
        str3 = null;
        if ((str3 == null || !z5) && hashMap2.containsKey(Integer.valueOf(i10)) && (((str4 = (String) hashMap2.get(Integer.valueOf(i10))) == null || !(str4.equals(i4) || qi6.b(qi6.o(str4, i4)))) && !o3fVar.a(str4))) {
            return;
        }
        boolean z6 = !z4 && ((i = dc7Var.D) == 0 || i == 19);
        boolean[] zArr = new boolean[1];
        Runnable[] runnableArr = new Runnable[1];
        xma xmaVar = new xma((Object) this, (Object) I, (Object) hashSet, i10, (byte) 18);
        o3f o3fVar3 = o3fVar;
        qz6 qz6Var = new qz6(this, I, dc7Var, b);
        hashMap.put(I, new pg((Object) this, (Object) zArr, (Object) runnableArr, (Object) hashSet, i10, (Object) qz6Var, (byte) 14));
        String str13 = str3;
        boolean z7 = z5;
        x2f x2fVar = new x2f(this, zArr, z7, i4, o3fVar3, str13, z4, i10, xmaVar, dc7Var, tL_textWithEntities, str, z, hashSet, runnableArr, z6, I, qz6Var, E0);
        if (z4) {
            str5 = null;
            n3fVar = null;
        } else {
            n3f n3fVar5 = (n3f) hashMap7.get(Integer.valueOf(i10));
            str5 = dc7Var.k.originalLanguage;
            n3fVar = n3fVar5;
        }
        if (z7 && str13 != null) {
            x2fVar.a(str13, valueOf);
            return;
        }
        if (n3fVar != null && (str6 = n3fVar.e) != null) {
            dc7Var.k.originalLanguage = str6;
            x2fVar.a(str6, Float.valueOf(n3fVar.f));
        } else if (TextUtils.isEmpty(str5) || "und".equals(str5)) {
            LocalTranslate.b(new mg2(z4, dc7Var, x2fVar), str11);
        } else {
            x2fVar.a(str5, valueOf);
        }
    }

    public final void P() {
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
                String o = o(keyAt);
                String str2 = o != null ? o : "null";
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
                ug4.g(e, true);
            }
        }
        mk7.w1(this.currentAccount).d4.edit().putString("translating_dialog_languages2", sb.toString()).putStringSet("hidden_translation_at", hashSet).apply();
    }

    public final void Q(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_chat_button");
        this.r[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void R(boolean z) {
        boolean g = LocalTranslate.g();
        SharedPreferences.Editor edit = this.n.d4.edit();
        String V = V(g ? 1 : 0, "translate_button");
        this.s[g ? 1 : 0] = Boolean.valueOf(z);
        edit.putBoolean(V, z).apply();
    }

    public final void S(long j, String str) {
        x3f x3fVar;
        long j2;
        String str2;
        Boolean bool;
        if (TextUtils.equals(o(j), str)) {
            return;
        }
        if (F(j)) {
            x3fVar = this;
            j2 = j;
            str2 = str;
            nm.i3(new og2((Object) x3fVar, j2, (Object) str2, (byte) 9), 150L);
        } else {
            x3fVar = this;
            j2 = j;
            str2 = str;
            synchronized (x3fVar) {
                x3fVar.d.put(Long.valueOf(j2), str2);
            }
        }
        x3fVar.e(j2);
        synchronized (x3fVar) {
            LongSparseArray longSparseArray = x3fVar.a;
            bool = Boolean.FALSE;
            longSparseArray.put(j2, bool);
        }
        ex7.f(x3fVar.currentAccount).k(ex7.R1, Long.valueOf(j2), bool);
        h2f.P0(str2);
    }

    public final void T(long j, boolean z, boolean z2) {
        t6e t6eVar = new t6e();
        t6eVar.peer = getMessagesController().n1(j);
        t6eVar.disabled = z;
        getConnectionsManager().sendRequest(t6eVar, null);
        dxb P0 = getMessagesController().P0(-j);
        if (P0 != null) {
            P0.translations_disabled = z;
            getMessagesStorage().U1(P0, true);
        }
        l2d c2 = getMessagesController().c2(j);
        if (c2 != null) {
            c2.translations_disabled = z;
            getMessagesStorage().r2(c2, true);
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
        P();
        if (z2) {
            return;
        }
        ex7.f(this.currentAccount).k(ex7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
    }

    public final boolean U(long j, boolean z) {
        boolean F = F(j);
        int i = ex7.R1;
        boolean z2 = true;
        LongSparseArray longSparseArray = this.a;
        if (z) {
            if (!F) {
                Boolean bool = Boolean.TRUE;
                longSparseArray.put(j, bool);
                ex7.f(this.currentAccount).k(i, Long.valueOf(j), bool);
            }
            z2 = false;
        } else {
            if (F) {
                Boolean bool2 = Boolean.FALSE;
                longSparseArray.put(j, bool2);
                ex7.f(this.currentAccount).k(i, Long.valueOf(j), bool2);
                e(j);
            }
            z2 = false;
        }
        P();
        return z2;
    }

    public final void W(dc7 dc7Var, pk8 pk8Var) {
        if (dc7Var == null || dc7Var.k == null) {
            return;
        }
        p31 p31Var = new p31(dc7Var);
        String E0 = h2f.E0();
        TLRPC.Message message = dc7Var.k;
        if (message.translatedText != null && TextUtils.equals(message.translatedToLanguage, E0)) {
            pk8Var.run();
            return;
        }
        HashSet hashSet = this.V;
        if (hashSet.contains(p31Var)) {
            pk8Var.run();
            return;
        }
        hashSet.add(p31Var);
        z6e z6eVar = new z6e();
        z6eVar.flags |= 2;
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        TLRPC.Message message2 = dc7Var.k;
        tL_textWithEntities.text = message2.message;
        ArrayList<TLRPC.MessageEntity> arrayList = message2.entities;
        tL_textWithEntities.entities = arrayList;
        if (arrayList == null) {
            tL_textWithEntities.entities = new ArrayList<>();
        }
        z6eVar.text.add(tL_textWithEntities);
        z6eVar.to_lang = J(E0);
        getConnectionsManager().sendRequest(z6eVar, new mf7(this, dc7Var, E0, p31Var, pk8Var, System.currentTimeMillis(), tL_textWithEntities));
    }

    public final void X(long j) {
        boolean z;
        if (z(j) && x(j)) {
            boolean contains = this.h.contains(Long.valueOf(j));
            dxb P0 = getMessagesController().P0(-j);
            if (P0 != null) {
                z = P0.translations_disabled;
            } else {
                l2d c2 = getMessagesController().c2(j);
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
                P();
                ex7.f(this.currentAccount).k(ex7.R1, Long.valueOf(j), Boolean.valueOf(F(j)));
            }
        }
    }

    public final void a(dc7 dc7Var, boolean z, TLRPC.TL_textWithEntities tL_textWithEntities, int i, String str, boolean z2, boolean z3) {
        long E0 = dc7.E0(dc7Var.k);
        TLRPC.Message message = dc7Var.k;
        message.translatedToLanguage = str;
        if (z) {
            message.translatedVoiceTranscription = tL_textWithEntities;
        } else {
            message.translatedText = tL_textWithEntities;
            message.translatedUntranslatedStart = i;
        }
        message.translatedPoll = null;
        if (z2) {
            G(dc7Var);
        }
        if (z3) {
            getMessagesStorage().e2(E0, dc7Var.k);
        }
        ex7.f(this.currentAccount).k(ex7.O1, dc7Var);
        ArrayList arrayList = (ArrayList) this.n.X.f(E0);
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dc7 dc7Var2 = (dc7) arrayList.get(i2);
                if (dc7Var2 != null && dc7Var2.j1() == dc7Var.j1() && dc7Var2 != dc7Var) {
                    if (i < 0) {
                        TLRPC.Message message2 = dc7Var2.k;
                        message2.translatedToLanguage = str;
                        if (z) {
                            message2.translatedVoiceTranscription = tL_textWithEntities;
                        } else {
                            message2.translatedText = tL_textWithEntities;
                            message2.translatedUntranslatedStart = -1;
                        }
                        message2.translatedPoll = null;
                        if (dc7Var2.w6(false)) {
                            ex7.f(this.currentAccount).k(2, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final boolean b(TLRPC.Message message) {
        if (message != null && message.id > 0) {
            synchronized (this.w) {
                if (this.w.isEmpty()) {
                    return false;
                }
                q3f q3fVar = (q3f) this.w.get(dc7.E0(message) + "_" + message.id);
                StringBuilder sb = new StringBuilder("apply ");
                sb.append(dc7.E0(message));
                sb.append("_");
                sb.append(message.id);
                sb.append(" found=");
                sb.append(q3fVar != null);
                sb.append(" edit=");
                sb.append(message.edit_date);
                sb.append("/");
                sb.append(q3fVar == null ? 0 : q3fVar.a);
                sb.append(" has=");
                sb.append(message.translatedText != null);
                sb.append(" tlang=");
                sb.append(message.translatedToLanguage);
                sb.append(" chatTo=");
                sb.append(o(dc7.E0(message)));
                sb.append(" translating=");
                sb.append(F(dc7.E0(message)));
                Log.d("NEWSTR", sb.toString());
                if (q3fVar != null && q3fVar.a == message.edit_date && ((message.translatedText == null || !q3fVar.c.equals(message.translatedToLanguage)) && q3fVar.c.equals(o(dc7.E0(message))))) {
                    message.translatedText = q3fVar.d;
                    message.translatedToLanguage = q3fVar.c;
                    message.translatedPoll = null;
                    if (message.originalLanguage == null) {
                        message.originalLanguage = q3fVar.b;
                    }
                    getMessagesStorage().e2(dc7.E0(message), message);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (android.text.TextUtils.equals(r0.translatedToLanguage, h2f.E0()) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(dc7 dc7Var, String str) {
        String str2;
        TLRPC.Message message = dc7Var.k;
        if (message != null && (str2 = message.originalLanguage) != null) {
            str = str2;
        }
        if (message == null || TextUtils.isEmpty(message.message)) {
            return false;
        }
        if (str == null) {
            TLRPC.Message message2 = dc7Var.k;
            if (message2.translatedText != null) {
            }
        }
        if (str == null || A(dc7Var.k.originalLanguage)) {
            return false;
        }
        return !dc7Var.M2;
    }

    public final void d() {
        ArrayList arrayList = new ArrayList(this.M.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        this.M.clear();
        synchronized (this) {
            for (ArrayList arrayList2 : this.J.values()) {
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        t3f t3fVar = (t3f) obj2;
                        nm.r(t3fVar.a);
                        if (t3fVar.h != -1) {
                            getConnectionsManager().cancelRequest(t3fVar.h, true);
                            ArrayList arrayList3 = t3fVar.b;
                            int size3 = arrayList3.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList3.get(i3);
                                i3++;
                                this.H.remove((Integer) obj3);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList4 : this.K.values()) {
                if (arrayList4 != null) {
                    int size4 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        t3f t3fVar2 = (t3f) obj4;
                        nm.r(t3fVar2.a);
                        if (t3fVar2.h != -1) {
                            getConnectionsManager().cancelRequest(t3fVar2.h, true);
                            ArrayList arrayList5 = t3fVar2.b;
                            int size5 = arrayList5.size();
                            int i5 = 0;
                            while (i5 < size5) {
                                Object obj5 = arrayList5.get(i5);
                                i5++;
                                this.I.remove((Integer) obj5);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList6 : this.Q.values()) {
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size6) {
                        Object obj6 = arrayList6.get(i6);
                        i6++;
                        r3f r3fVar = (r3f) obj6;
                        nm.r(r3fVar.a);
                        if (r3fVar.h != -1) {
                            getConnectionsManager().cancelRequest(r3fVar.h, true);
                            ArrayList arrayList7 = r3fVar.b;
                            int size7 = arrayList7.size();
                            int i7 = 0;
                            while (i7 < size7) {
                                Object obj7 = arrayList7.get(i7);
                                i7++;
                                this.H.remove((Integer) obj7);
                            }
                        }
                    }
                }
            }
            for (ArrayList arrayList8 : this.R.values()) {
                if (arrayList8 != null) {
                    int size8 = arrayList8.size();
                    int i8 = 0;
                    while (i8 < size8) {
                        Object obj8 = arrayList8.get(i8);
                        i8++;
                        s3f s3fVar = (s3f) obj8;
                        nm.r(s3fVar.a);
                        if (s3fVar.f != -1) {
                            getConnectionsManager().cancelRequest(s3fVar.f, true);
                            ArrayList arrayList9 = s3fVar.b;
                            int size9 = arrayList9.size();
                            int i9 = 0;
                            while (i9 < size9) {
                                Object obj9 = arrayList9.get(i9);
                                i9++;
                                this.H.remove((Integer) obj9);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void e(long j) {
        Runnable runnable;
        String str = j + "_";
        HashMap hashMap = this.M;
        ArrayList arrayList = new ArrayList(hashMap.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.startsWith(str) && (runnable = (Runnable) hashMap.remove(str2)) != null) {
                runnable.run();
            }
        }
        synchronized (this) {
            ArrayList arrayList2 = (ArrayList) this.J.get(Long.valueOf(j));
            if (arrayList2 != null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    t3f t3fVar = (t3f) obj2;
                    nm.r(t3fVar.a);
                    if (t3fVar.h != -1) {
                        getConnectionsManager().cancelRequest(t3fVar.h, true);
                        ArrayList arrayList3 = t3fVar.b;
                        int size3 = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj3 = arrayList3.get(i3);
                            i3++;
                            this.H.remove((Integer) obj3);
                        }
                    }
                }
                this.J.remove(Long.valueOf(j));
            }
            ArrayList arrayList4 = (ArrayList) this.K.get(Long.valueOf(j));
            if (arrayList4 != null) {
                int size4 = arrayList4.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    t3f t3fVar2 = (t3f) obj4;
                    nm.r(t3fVar2.a);
                    if (t3fVar2.h != -1) {
                        getConnectionsManager().cancelRequest(t3fVar2.h, true);
                        ArrayList arrayList5 = t3fVar2.b;
                        int size5 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            this.I.remove((Integer) obj5);
                        }
                    }
                }
                this.K.remove(Long.valueOf(j));
            }
            ArrayList arrayList6 = (ArrayList) this.Q.get(Long.valueOf(j));
            if (arrayList6 != null) {
                int size6 = arrayList6.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList6.get(i6);
                    i6++;
                    r3f r3fVar = (r3f) obj6;
                    nm.r(r3fVar.a);
                    if (r3fVar.h != -1) {
                        getConnectionsManager().cancelRequest(r3fVar.h, true);
                        ArrayList arrayList7 = r3fVar.b;
                        int size7 = arrayList7.size();
                        int i7 = 0;
                        while (i7 < size7) {
                            Object obj7 = arrayList7.get(i7);
                            i7++;
                            this.H.remove((Integer) obj7);
                        }
                    }
                }
                this.Q.remove(Long.valueOf(j));
            }
            ArrayList arrayList8 = (ArrayList) this.R.get(Long.valueOf(j));
            if (arrayList8 != null) {
                int size8 = arrayList8.size();
                int i8 = 0;
                while (i8 < size8) {
                    Object obj8 = arrayList8.get(i8);
                    i8++;
                    s3f s3fVar = (s3f) obj8;
                    nm.r(s3fVar.a);
                    if (s3fVar.f != -1) {
                        getConnectionsManager().cancelRequest(s3fVar.f, true);
                        ArrayList arrayList9 = s3fVar.b;
                        int size9 = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size9) {
                            Object obj9 = arrayList9.get(i9);
                            i9++;
                            this.H.remove((Integer) obj9);
                        }
                    }
                }
                this.R.remove(Long.valueOf(j));
            }
        }
    }

    public final void f(long j) {
        if (z(j)) {
            g(j);
        }
    }

    public final void g(long j) {
        if (((Boolean) this.a.get(j, Boolean.valueOf(u(j)))).booleanValue()) {
            getMessagesStorage().a.b(new e3f(this, j, (byte) 1));
        }
    }

    public final void h(dc7 dc7Var) {
        TLRPC.Message message;
        String str;
        String str2;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return;
        }
        long E0 = dc7.E0(message);
        Long valueOf = Long.valueOf(E0);
        HashMap hashMap = this.c;
        w3f w3fVar = (w3f) hashMap.get(valueOf);
        if (w3fVar == null) {
            Long valueOf2 = Long.valueOf(E0);
            w3f w3fVar2 = new w3f();
            w3fVar2.a = new HashSet();
            w3fVar2.b = new HashSet();
            w3fVar2.c = new HashSet();
            hashMap.put(valueOf2, w3fVar2);
            w3fVar = w3fVar2;
        }
        HashSet hashSet = w3fVar.c;
        HashSet hashSet2 = w3fVar.a;
        HashSet hashSet3 = w3fVar.b;
        byte b = 0;
        boolean z = C(dc7Var) && ((str2 = dc7Var.k.originalLanguage) == null || "und".equals(str2));
        boolean z2 = (!C(dc7Var) || (str = dc7Var.k.originalLanguage) == null || "und".equals(str) || A(dc7Var.k.originalLanguage)) ? false : true;
        if (z) {
            hashSet3.add(Integer.valueOf(dc7Var.j1()));
        } else {
            (z2 ? hashSet2 : hashSet).add(Integer.valueOf(dc7Var.j1()));
        }
        if (!z) {
            this.e.put(Long.valueOf(E0), dc7Var.k.originalLanguage);
        }
        int size = hashSet2.size();
        int size2 = hashSet3.size();
        int size3 = size + size2 + hashSet.size();
        boolean u = u(E0);
        if (size3 >= (u ? 2 : 6)) {
            if (u) {
                if (size < 2.0f) {
                    return;
                }
            } else if (size / (size + r4) < 0.6f) {
                return;
            }
            if (size2 / size3 < (u ? 0.8f : 0.65f)) {
                this.b.add(Long.valueOf(E0));
                hashMap.remove(Long.valueOf(E0));
                nm.i3(new e3f(this, E0, b), 450L);
            }
        }
    }

    public final void i() {
        synchronized (this) {
            this.c.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                String str = (String) this.e.get(l);
                if (str != null && A(str)) {
                    e(longValue);
                    this.a.remove(longValue);
                    arrayList.add(l);
                }
            }
            this.b.clear();
            P();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l2 = (Long) obj;
                l2.getClass();
                ex7.f(this.currentAccount).k(ex7.R1, l2, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Type inference failed for: r0v28, types: [l3f] */
    /* JADX WARN: Type inference failed for: r0v29, types: [j3f] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(dc7 dc7Var, boolean z, final boolean z2) {
        TLRPC.Message message;
        final dc7 dc7Var2;
        u3f u3fVar;
        s3f s3fVar;
        u3f u3fVar2;
        String str;
        dc7 dc7Var3;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return;
        }
        final long E0 = dc7.E0(message);
        if (z) {
            TLRPC.Message message2 = dc7Var.k;
            if (message2.summarizedOpen && message2.summaryText == null && (!F(E0) || !r(E0))) {
                i3f i3fVar = new i3f((Object) this, (Object) dc7Var, E0, (byte) 0);
                E0 = E0;
                M(dc7Var, null, i3fVar);
            }
        }
        if (z(E0)) {
            if (!z2 && (dc7Var3 = dc7Var.C) != null) {
                j(dc7Var3, z, true);
            }
            if (C(dc7Var)) {
                if (LocalTranslate.g() && !TextUtils.isEmpty(dc7Var.k.message)) {
                    long E02 = dc7.E0(dc7Var.k);
                    uw4 uw4Var = this.P;
                    o3f o3fVar = (o3f) uw4Var.get(Long.valueOf(E02));
                    if (o3fVar == null) {
                        Long valueOf = Long.valueOf(E02);
                        o3fVar = new o3f();
                        uw4Var.put(valueOf, o3fVar);
                    }
                    HashMap hashMap = o3fVar.a;
                    if (!hashMap.containsKey(Integer.valueOf(dc7Var.j1()))) {
                        TLRPC.Message message3 = dc7Var.k;
                        String d = e66.d(message3.message, message3.entities);
                        if (d.codePointCount(0, d.length()) >= 16) {
                            if (d.length() > 300) {
                                d = d.substring(0, d.offsetByCodePoints(0, d.codePointCount(0, ex7.W4)));
                            }
                            hashMap.put(Integer.valueOf(dc7Var.j1()), new n3f(d));
                        }
                    }
                }
                if (!F(E0)) {
                    Pattern pattern = e66.a;
                    TLRPC.Message message4 = dc7Var.k;
                    if (message4 != null) {
                        if (!TextUtils.isEmpty(message4.message)) {
                            str = dc7Var.k.message;
                        } else if (dc7Var.D == 36 && !TextUtils.isEmpty(dc7Var.v)) {
                            str = dc7Var.v.toString();
                        }
                        TLRPC.Message message5 = dc7Var.k;
                        String d2 = e66.d(str, message5 != null ? message5.entities : null);
                        if (C(dc7Var) || dc7Var.k == null || TextUtils.isEmpty(d2)) {
                            return;
                        }
                        TLRPC.Message message6 = dc7Var.k;
                        if (message6.originalLanguage != null) {
                            h(dc7Var);
                            return;
                        }
                        long E03 = dc7.E0(message6);
                        int hash = Objects.hash(Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()));
                        if (x(E03) || this.y.contains(Integer.valueOf(hash))) {
                            return;
                        }
                        this.y.add(Integer.valueOf(hash));
                        Utilities.d.b(new a3f(this, d2, dc7Var, E03, hash, (byte) 0));
                        return;
                    }
                    str = null;
                    TLRPC.Message message52 = dc7Var.k;
                    String d22 = e66.d(str, message52 != null ? message52.entities : null);
                    if (C(dc7Var)) {
                        return;
                    } else {
                        return;
                    }
                }
                if (D(E0)) {
                    return;
                }
                if (r(E0) || !(dc7Var.D == 36 || dc7Var.k.summarizedOpen || (dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaPoll))) {
                    String o = o(E0);
                    if (!z2 && dc7Var.D != 36) {
                        TLRPC.Message message7 = dc7Var.k;
                        if ((((message7.voiceTranscriptionOpen && message7.voiceTranscriptionFinal) ? message7.translatedVoiceTranscription : message7.translatedText) == null && message7.translatedPoll == null) || ((message7.translatedUntranslatedStart >= 0 && !this.M.containsKey(I(dc7Var))) || (((u3fVar2 = dc7Var.k.translatedPoll) != null && !u3f.b(dc7Var, u3fVar2)) || !o.equals(dc7Var.k.translatedToLanguage)))) {
                            int j1 = dc7Var.j1();
                            HashMap hashMap2 = (HashMap) this.f.get(Long.valueOf(E0));
                            dc7 dc7Var4 = hashMap2 != null ? (dc7) hashMap2.get(Integer.valueOf(j1)) : null;
                            if (dc7Var4 != null) {
                                TLRPC.Message message8 = dc7Var.k;
                                TLRPC.Message message9 = dc7Var4.k;
                                message8.translatedToLanguage = message9.translatedToLanguage;
                                message8.translatedText = message9.translatedText;
                                message8.translatedPoll = message9.translatedPoll;
                                dc7Var2 = dc7Var4;
                                if (z || !F(E0)) {
                                }
                                int i = dc7Var2.D;
                                TLRPC.Message message10 = dc7Var2.k;
                                if (i != 36) {
                                    if (message10.summarizedOpen) {
                                        if (message10.translatedSummaryText == null || !o.equals(message10.translatedSummaryLanguage)) {
                                            M(dc7Var2, o, new k3f((Object) this, (Object) dc7Var2, (Object) o, E0, (byte) 0));
                                            return;
                                        }
                                        return;
                                    }
                                    if (!(((message10.voiceTranscriptionOpen && message10.voiceTranscriptionFinal) ? message10.translatedVoiceTranscription : message10.translatedText) == null && message10.translatedPoll == null) && ((message10.translatedUntranslatedStart < 0 || this.M.containsKey(I(dc7Var2))) && (((u3fVar = dc7Var2.k.translatedPoll) == null || u3f.b(dc7Var2, u3fVar)) && o.equals(dc7Var2.k.translatedToLanguage)))) {
                                        if (z2) {
                                            G(dc7Var2);
                                            return;
                                        }
                                        return;
                                    }
                                    ex7.f(this.currentAccount).k(ex7.P1, dc7Var2);
                                    if (dc7.r1(dc7Var2) instanceof TLRPC.TL_messageMediaPoll) {
                                        final byte b = 1;
                                        L(dc7Var2, o, new pbf(this) { // from class: j3f
                                            public final /* synthetic */ x3f b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // pbf
                                            public final void a(Object obj, Object obj2, Object obj3) {
                                                byte b2 = b;
                                                long j = E0;
                                                boolean z3 = z2;
                                                dc7 dc7Var5 = dc7Var2;
                                                x3f x3fVar = this.b;
                                                switch (b2) {
                                                    case 0:
                                                        Integer num = (Integer) obj;
                                                        qoc qocVar = (qoc) obj2;
                                                        String str2 = (String) obj3;
                                                        if (dc7Var5.j1() != num.intValue()) {
                                                            ug4.d("wtf, asked to translate " + dc7Var5.j1() + " rich message but got " + num + "!");
                                                        }
                                                        TLRPC.Message message11 = dc7Var5.k;
                                                        message11.translatedToLanguage = str2;
                                                        message11.translatedText = null;
                                                        message11.translatedVoiceTranscription = null;
                                                        message11.translatedPoll = null;
                                                        message11.translatedRichMessage = qocVar;
                                                        if (z3) {
                                                            x3fVar.G(dc7Var5);
                                                        }
                                                        x3fVar.getMessagesStorage().e2(j, dc7Var5.k);
                                                        ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var5);
                                                        ArrayList arrayList = (ArrayList) x3fVar.n.X.f(j);
                                                        if (arrayList != null) {
                                                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                                dc7 dc7Var6 = (dc7) arrayList.get(i2);
                                                                if (dc7Var6 != null && dc7Var6.j1() == dc7Var5.j1()) {
                                                                    TLRPC.Message message12 = dc7Var6.k;
                                                                    message12.translatedToLanguage = str2;
                                                                    message12.translatedRichMessage = qocVar;
                                                                    if (dc7Var6.w6(false)) {
                                                                        ex7.f(x3fVar.currentAccount).k(2, 0);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        Integer num2 = (Integer) obj;
                                                        u3f u3fVar3 = (u3f) obj2;
                                                        String str3 = (String) obj3;
                                                        if (dc7Var5.j1() != num2.intValue()) {
                                                            ug4.d("wtf, asked to translate " + dc7Var5.j1() + " poll but got " + num2 + "!");
                                                        }
                                                        TLRPC.Message message13 = dc7Var5.k;
                                                        message13.translatedToLanguage = str3;
                                                        message13.translatedText = null;
                                                        message13.translatedVoiceTranscription = null;
                                                        message13.translatedPoll = u3fVar3;
                                                        if (z3) {
                                                            x3fVar.G(dc7Var5);
                                                        }
                                                        x3fVar.getMessagesStorage().e2(j, dc7Var5.k);
                                                        ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var5);
                                                        ArrayList arrayList2 = (ArrayList) x3fVar.n.X.f(j);
                                                        if (arrayList2 != null) {
                                                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                                dc7 dc7Var7 = (dc7) arrayList2.get(i3);
                                                                if (dc7Var7 != null && dc7Var7.j1() == dc7Var5.j1()) {
                                                                    TLRPC.Message message14 = dc7Var7.k;
                                                                    message14.translatedToLanguage = str3;
                                                                    message14.translatedText = null;
                                                                    message14.translatedVoiceTranscription = null;
                                                                    message14.translatedPoll = u3fVar3;
                                                                    if (dc7Var7.w6(false)) {
                                                                        ex7.f(x3fVar.currentAccount).k(2, 0);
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
                                    TLRPC.Message message11 = dc7Var2.k;
                                    if (!(message11.voiceTranscriptionOpen && message11.voiceTranscriptionFinal) && b(message11)) {
                                        if (z2) {
                                            G(dc7Var2);
                                        }
                                        ex7.f(this.currentAccount).k(ex7.O1, dc7Var2);
                                        return;
                                    } else if (LocalTranslate.g()) {
                                        O(dc7Var2, o, z2);
                                        return;
                                    } else {
                                        N(dc7Var2, o, new rbf() { // from class: l3f
                                            @Override // rbf
                                            public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
                                                Boolean bool = (Boolean) obj;
                                                Integer num = (Integer) obj2;
                                                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                                                String str2 = (String) obj4;
                                                dc7 dc7Var5 = dc7Var2;
                                                if (dc7Var5.j1() != num.intValue()) {
                                                    ug4.d("wtf, asked to translate " + dc7Var5.j1() + " but got " + num + "!");
                                                }
                                                dc7Var5.k.translatedToLanguage = str2;
                                                boolean booleanValue = bool.booleanValue();
                                                TLRPC.Message message12 = dc7Var5.k;
                                                if (booleanValue) {
                                                    message12.translatedVoiceTranscription = tL_textWithEntities;
                                                } else {
                                                    message12.translatedText = tL_textWithEntities;
                                                }
                                                message12.translatedPoll = null;
                                                x3f x3fVar = x3f.this;
                                                if (z2) {
                                                    x3fVar.G(dc7Var5);
                                                }
                                                cn7 messagesStorage = x3fVar.getMessagesStorage();
                                                TLRPC.Message message13 = dc7Var5.k;
                                                long j = E0;
                                                messagesStorage.e2(j, message13);
                                                ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var5);
                                                ArrayList arrayList = (ArrayList) x3fVar.n.X.f(j);
                                                if (arrayList != null) {
                                                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                        dc7 dc7Var6 = (dc7) arrayList.get(i2);
                                                        if (dc7Var6 != null && dc7Var6.j1() == dc7Var5.j1()) {
                                                            dc7Var6.k.translatedToLanguage = str2;
                                                            boolean booleanValue2 = bool.booleanValue();
                                                            TLRPC.Message message14 = dc7Var6.k;
                                                            if (booleanValue2) {
                                                                message14.translatedVoiceTranscription = tL_textWithEntities;
                                                            } else {
                                                                message14.translatedText = tL_textWithEntities;
                                                            }
                                                            message14.translatedPoll = null;
                                                            if (dc7Var6.w6(false)) {
                                                                ex7.f(x3fVar.currentAccount).k(2, 0);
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
                                }
                                if (message10.translatedRichMessage == null || !o.equals(message10.translatedToLanguage)) {
                                    ex7.f(this.currentAccount).k(ex7.P1, dc7Var2);
                                    final byte b2 = 0;
                                    pbf pbfVar = new pbf(this) { // from class: j3f
                                        public final /* synthetic */ x3f b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // pbf
                                        public final void a(Object obj, Object obj2, Object obj3) {
                                            byte b22 = b2;
                                            long j = E0;
                                            boolean z3 = z2;
                                            dc7 dc7Var5 = dc7Var2;
                                            x3f x3fVar = this.b;
                                            switch (b22) {
                                                case 0:
                                                    Integer num = (Integer) obj;
                                                    qoc qocVar = (qoc) obj2;
                                                    String str2 = (String) obj3;
                                                    if (dc7Var5.j1() != num.intValue()) {
                                                        ug4.d("wtf, asked to translate " + dc7Var5.j1() + " rich message but got " + num + "!");
                                                    }
                                                    TLRPC.Message message112 = dc7Var5.k;
                                                    message112.translatedToLanguage = str2;
                                                    message112.translatedText = null;
                                                    message112.translatedVoiceTranscription = null;
                                                    message112.translatedPoll = null;
                                                    message112.translatedRichMessage = qocVar;
                                                    if (z3) {
                                                        x3fVar.G(dc7Var5);
                                                    }
                                                    x3fVar.getMessagesStorage().e2(j, dc7Var5.k);
                                                    ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var5);
                                                    ArrayList arrayList = (ArrayList) x3fVar.n.X.f(j);
                                                    if (arrayList != null) {
                                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                                            dc7 dc7Var6 = (dc7) arrayList.get(i2);
                                                            if (dc7Var6 != null && dc7Var6.j1() == dc7Var5.j1()) {
                                                                TLRPC.Message message12 = dc7Var6.k;
                                                                message12.translatedToLanguage = str2;
                                                                message12.translatedRichMessage = qocVar;
                                                                if (dc7Var6.w6(false)) {
                                                                    ex7.f(x3fVar.currentAccount).k(2, 0);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    Integer num2 = (Integer) obj;
                                                    u3f u3fVar3 = (u3f) obj2;
                                                    String str3 = (String) obj3;
                                                    if (dc7Var5.j1() != num2.intValue()) {
                                                        ug4.d("wtf, asked to translate " + dc7Var5.j1() + " poll but got " + num2 + "!");
                                                    }
                                                    TLRPC.Message message13 = dc7Var5.k;
                                                    message13.translatedToLanguage = str3;
                                                    message13.translatedText = null;
                                                    message13.translatedVoiceTranscription = null;
                                                    message13.translatedPoll = u3fVar3;
                                                    if (z3) {
                                                        x3fVar.G(dc7Var5);
                                                    }
                                                    x3fVar.getMessagesStorage().e2(j, dc7Var5.k);
                                                    ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var5);
                                                    ArrayList arrayList2 = (ArrayList) x3fVar.n.X.f(j);
                                                    if (arrayList2 != null) {
                                                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                                            dc7 dc7Var7 = (dc7) arrayList2.get(i3);
                                                            if (dc7Var7 != null && dc7Var7.j1() == dc7Var5.j1()) {
                                                                TLRPC.Message message14 = dc7Var7.k;
                                                                message14.translatedToLanguage = str3;
                                                                message14.translatedText = null;
                                                                message14.translatedVoiceTranscription = null;
                                                                message14.translatedPoll = u3fVar3;
                                                                if (dc7Var7.w6(false)) {
                                                                    ex7.f(x3fVar.currentAccount).k(2, 0);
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
                                    if (dc7Var2.k == null || dc7Var2.j1() < 0) {
                                        return;
                                    }
                                    TLRPC.Message message12 = dc7Var2.k;
                                    if (message12.rich_message != null) {
                                        long E04 = dc7.E0(message12);
                                        synchronized (this) {
                                            ArrayList arrayList = (ArrayList) this.R.get(Long.valueOf(E04));
                                            if (arrayList == null) {
                                                HashMap hashMap3 = this.R;
                                                Long valueOf2 = Long.valueOf(E04);
                                                ArrayList arrayList2 = new ArrayList();
                                                hashMap3.put(valueOf2, arrayList2);
                                                arrayList = arrayList2;
                                            }
                                            if (arrayList.isEmpty()) {
                                                s3fVar = new s3f();
                                                arrayList.add(s3fVar);
                                            } else {
                                                s3fVar = (s3f) arrayList.get(arrayList.size() - 1);
                                            }
                                            if (s3fVar.b.contains(Integer.valueOf(dc7Var2.j1()))) {
                                                return;
                                            }
                                            if (s3fVar.b.size() + 1 >= 20) {
                                                nm.r(s3fVar.a);
                                                nm.h3(s3fVar.a);
                                                s3fVar = new s3f();
                                                arrayList.add(s3fVar);
                                            }
                                            l3a l3aVar = s3fVar.a;
                                            if (l3aVar != null) {
                                                nm.r(l3aVar);
                                            }
                                            this.H.add(Integer.valueOf(dc7Var2.j1()));
                                            s3fVar.b.add(Integer.valueOf(dc7Var2.j1()));
                                            ug4.b("pending translation +" + dc7Var2.j1() + " rich message");
                                            s3fVar.c.add(pbfVar);
                                            s3fVar.d = o;
                                            s3f s3fVar2 = s3fVar;
                                            l3a l3aVar2 = new l3a((Object) this, E04, (Object) s3fVar2, (byte) 15);
                                            s3fVar2.a = l3aVar2;
                                            nm.i3(l3aVar2, s3fVar2.e);
                                            s3fVar2.e /= 2;
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    dc7Var2 = dc7Var;
                    if (z) {
                    }
                }
            }
        }
    }

    public final void k() {
        d();
        mk7.w1(this.currentAccount).d4.edit().remove("translating_dialog_languages2").remove("hidden_translation_at").apply();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.P.clear();
        this.f.clear();
        this.h.clear();
        this.x.clear();
        this.H.clear();
        this.I.clear();
    }

    public final void m(dc7 dc7Var, wq2 wq2Var) {
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            Pattern pattern = e66.a;
            if (TextUtils.isEmpty(message.message)) {
                return;
            }
            if (!TextUtils.isEmpty(dc7Var.k.originalLanguage)) {
                wq2Var.a(dc7Var.k.originalLanguage);
                return;
            }
            p31 p31Var = new p31(dc7Var);
            HashSet hashSet = this.U;
            if (hashSet.contains(p31Var)) {
                return;
            }
            hashSet.add(p31Var);
            e66.b(dc7Var.k.message, new y2f(this, dc7Var, p31Var, wq2Var), new y2f(this, dc7Var, p31Var, wq2Var), false);
        }
    }

    public final void n(TL_stories.StoryItem storyItem) {
        String str;
        if (storyItem == null || storyItem.detectedLng != null || (str = storyItem.caption) == null || str.length() == 0) {
            return;
        }
        Pattern pattern = e66.a;
        v3f v3fVar = new v3f();
        HashSet hashSet = this.S;
        if (hashSet.contains(v3fVar)) {
            return;
        }
        hashSet.add(v3fVar);
        e66.b(storyItem.caption, new h3f(this, storyItem, v3fVar), new h3f(this, storyItem, v3fVar), false);
    }

    public final String o(long j) {
        String str = (String) this.d.get(Long.valueOf(j));
        if (str == null && ((str = h2f.E0()) == null || str.equals((String) this.e.get(Long.valueOf(j))))) {
            str = l();
        }
        return "nb".equals(str) ? "no" : str;
    }

    public final boolean r(long j) {
        bxb O0;
        if (getUserConfig().p() || ((O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation)) {
            return true;
        }
        if (!this.x.contains(Long.valueOf(j))) {
            return false;
        }
        mk7 messagesController = getMessagesController();
        return messagesController.getUserConfig().p() || messagesController.r4.w0.f;
    }

    public final boolean s(long j) {
        return LocalTranslate.g() || r(j);
    }

    public final void t(dc7 dc7Var) {
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            long E0 = dc7.E0(message);
            if (z(E0)) {
                TLRPC.Message message2 = dc7Var.k;
                message2.translatedToLanguage = null;
                message2.translatedText = null;
                message2.translatedVoiceTranscription = null;
                message2.translatedPoll = null;
                message2.summaryText = null;
                message2.translatedSummaryText = null;
                message2.translatedSummaryLanguage = null;
                getMessagesStorage().e2(E0, dc7Var.k);
                nm.h3(new og2((Object) this, (Object) dc7Var, E0, (byte) 8));
            }
        }
    }

    public final boolean u(long j) {
        bxb O0;
        return x(j) && (O0 = getMessagesController().O0(Long.valueOf(-j))) != null && O0.autotranslation;
    }

    public final boolean v() {
        if ("disabled".equals((String) getMessagesController().r4.c3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean[] boolArr = this.r;
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_chat_button"), true));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean w() {
        Boolean[] boolArr = this.s;
        if ("disabled".equals((String) getMessagesController().r4.b3.g)) {
            return false;
        }
        boolean g = LocalTranslate.g();
        Boolean bool = boolArr[g ? 1 : 0];
        if (bool == null) {
            bool = Boolean.valueOf(this.n.d4.getBoolean(V(g ? 1 : 0, "translate_button"), g || mk7.g1().getBoolean("translate_button", false)));
            boolArr[g ? 1 : 0] = bool;
        }
        return bool.booleanValue();
    }

    public final boolean x(long j) {
        return this.b.contains(Long.valueOf(j)) && z(j) && !gj3.B(j) && getUserConfig().e() != j;
    }

    public final boolean y() {
        if (v()) {
            return t9f.h(this.currentAccount).p() || LocalTranslate.g();
        }
        return false;
    }

    public final boolean z(long j) {
        if (v()) {
            return s(j);
        }
        return false;
    }
}
