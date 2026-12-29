// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class zw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zw2(qe1 qe1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = qe1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        ch9 ch9Var;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((jx2) this.b).a((k2d) this.c);
                return;
            case 1:
                jx2 jx2Var = (jx2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (jx2Var.s) {
                    return;
                }
                jx2Var.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = jx2Var.H();
                HashMap hashMap2 = new HashMap();
                Iterator it = H.entrySet().iterator();
                while (it.hasNext()) {
                    gx2 gx2Var = (gx2) ((Map.Entry) it.next()).getValue();
                    for (int i2 = 0; i2 < gx2Var.g.size(); i2++) {
                        hashMap2.put((String) gx2Var.g.get(i2), gx2Var.b);
                    }
                }
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    gx2 gx2Var2 = (gx2) sparseArray.valueAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= gx2Var2.g.size()) {
                            break;
                        }
                        String str3 = (String) hashMap2.get((String) gx2Var2.g.get(i4));
                        if (str3 != null) {
                            gx2Var2.b = str3;
                            hashMap.put(str3, gx2Var2);
                        } else {
                            i4++;
                        }
                    }
                }
                if (z21.a) {
                    ug4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                jx2Var.getMessagesStorage().f1(hashMap, true, false);
                return;
            case 2:
                ch9 ch9Var2 = (ch9) this.b;
                Object obj = this.c;
                if (ch9Var2 != null) {
                    ch9Var2.setOnItemClickListener((qg9) obj);
                    return;
                }
                return;
            case 3:
                u42 u42Var = (u42) this.b;
                String lowerCase = ((String) this.c).trim().toLowerCase();
                byte b = 4;
                if (lowerCase.length() == 0) {
                    nm.h3(new zw2(u42Var, new ArrayList(), b));
                    return;
                }
                String N3 = nm.N3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = u42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    d03 d03Var = (d03) obj2;
                    String str4 = d03Var.a;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = nm.N3(d03Var.a).toLowerCase();
                    String str5 = d03Var.b;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = nm.N3(d03Var.b).toLowerCase();
                    String str6 = d03Var.c;
                    if (str6 == null) {
                        str6 = str;
                    }
                    String concat = TextUtils.isEmpty(str6) ? str : "+".concat(str6);
                    if (lowerCase2.startsWith(lowerCase)) {
                        str2 = str;
                    } else {
                        str2 = str;
                        str = (lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(N3) || lowerCase5.contains(" ".concat(N3)) || str6.startsWith(lowerCase) || concat.startsWith(lowerCase)) ? "" : str2;
                    }
                    arrayList.add(d03Var);
                }
                nm.h3(new zw2((Object) u42Var, (Object) arrayList, (byte) 4));
                return;
            case 4:
                u42 u42Var2 = (u42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                h03 h03Var = (h03) u42Var2.n;
                if (h03Var.f) {
                    u42Var2.e = arrayList3;
                    if (h03Var.e && (ch9Var = h03Var.a) != null) {
                        gh9 adapter = ch9Var.getAdapter();
                        u42 u42Var3 = h03Var.d;
                        if (adapter != u42Var3) {
                            h03Var.a.setAdapter(u42Var3);
                            h03Var.a.setFastScrollVisible(false);
                        }
                    }
                    u42Var2.f();
                    return;
                }
                return;
            case 5:
                ((u03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                qe1 qe1Var = (qe1) this.b;
                String str7 = (String) this.c;
                bi4 bi4Var = ((u03) qe1Var.f).d;
                String b2 = s46.b(1024, str7);
                synchronized (((AtomicMarkableReference) bi4Var.h)) {
                    String str8 = (String) ((AtomicMarkableReference) bi4Var.h).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str8);
                    } else if (str8 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) bi4Var.h).set(b2, true);
                    ((e23) ((d57) bi4Var.c).c).a(new axe(bi4Var, (byte) 18));
                    return;
                }
            case 7:
                qe1 qe1Var2 = (qe1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                u03 u03Var = (u03) qe1Var2.f;
                Thread currentThread = Thread.currentThread();
                u03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                d23 d23Var = u03Var.n;
                if (d23Var == null || !d23Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = u03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    n84 n84Var = new n84(e, j, map);
                    fka fkaVar = u03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    fkaVar.g(th, currentThread, "error", n84Var, false);
                    return;
                }
                return;
            case 8:
                dz0 dz0Var = (dz0) this.b;
                Context context = (Context) this.c;
                dz0Var.dismiss();
                f21.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                qx3 qx3Var = (qx3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = qx3Var.getText().toString();
                String str9 = (q23.a(charSequence, "bot") || q23.c(charSequence, treeSet) != null) ? "" : "bot";
                px3 px3Var = qx3Var.d;
                px3Var.setRightText(str9);
                px3Var.setPadding(0, nm.M(15.0f), nm.M(TextUtils.isEmpty(str9) ? 21.0f : 63.0f), nm.M(15.0f));
                return;
            case 10:
                mk7.w1(((f33) this.b).a).d4((y1d) this.c, false);
                return;
            case 11:
                ((d43) this.b).onResult((q33) this.c);
                return;
            case 12:
                n33 n33Var = (n33) this.b;
                a33 a33Var = (a33) this.c;
                d43 d43Var = n33Var.f;
                if (d43Var != null) {
                    d43Var.onResult(a33Var);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            case 13:
                ((d43) this.b).r((t23) this.c);
                return;
            case 14:
                u33 u33Var = (u33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof ljd)) {
                    return;
                }
                ljd ljdVar = (ljd) tLObject;
                u33Var.V1 = ljdVar.url;
                u33Var.W1 = ljdVar.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u33Var.W1);
                u33Var.X1 = spannableStringBuilder;
                oke okeVar = new oke();
                okeVar.a |= 256;
                okeVar.b = 0;
                okeVar.c = spannableStringBuilder.length();
                u33Var.X1.setSpan(new pke(okeVar, 0), 0, u33Var.X1.length(), 0);
                u33Var.Y1.O(false);
                return;
            case 15:
                ((l43) this.b).e().r((q05) this.c);
                return;
            case 16:
                ((l43) this.b).e().onResult((u05) this.c);
                return;
            case 17:
                ((l43) this.b).e().r(((mi9) this.c).a);
                return;
            case 18:
                ((d43) this.b).r(this.c);
                return;
            case 19:
                s43 s43Var = (s43) this.b;
                q33 q33Var = (q33) this.c;
                d43 d43Var2 = s43Var.f;
                if (d43Var2 != null) {
                    d43Var2.onResult(q33Var);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((d43) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((d43) this.b, (mi9) this.c);
                return;
            case 22:
                c73 c73Var = (c73) this.b;
                ne9 ne9Var = (ne9) this.c;
                c73Var.l = true;
                c73Var.a.invalidate();
                ne9Var.g1 = false;
                ne9Var.invalidate();
                c73Var.c(true);
                return;
            case 23:
                k73 k73Var = (k73) this.b;
                ra raVar = (ra) this.c;
                k73Var.getText().delete(k73Var.getText().getSpanStart(raVar), k73Var.getText().getSpanEnd(raVar));
                k73Var.setCursorVisible(true);
                k73Var.setLongClickable(true);
                return;
            case 24:
                o73 o73Var = (o73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(o73Var.c);
                StrictMode.ThreadPolicy threadPolicy = o73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                kb3 kb3Var = (kb3) this.b;
                sp6 sp6Var = (sp6) this.c;
                lb3 lb3Var = kb3Var.T2;
                v41.x(lb3Var.getParentActivity(), lb3Var.b, sp6Var.m(), sp6Var.m() == 1 ? ((g0c) sp6Var.n(0)).id : 0L, yle.u0(yle.oj, kb3Var.K0), yle.u0(yle.qj, kb3Var.K0)).j();
                return;
            case 26:
                gd3 gd3Var = (gd3) this.b;
                et4 et4Var = (et4) this.c;
                hd3 hd3Var = gd3Var.d;
                if (hd3Var.I == 0 || gd3Var.c) {
                    return;
                }
                Looper looper = hd3Var.M;
                looper.getClass();
                gd3Var.b = hd3Var.c(looper, gd3Var.a, et4Var, false);
                hd3Var.y.add(gd3Var);
                return;
            case 27:
                de3 de3Var = (de3) this.b;
                Uri uri = (Uri) this.c;
                de3Var.s = false;
                if (de3Var.a.equals(de3Var.y.L) || de3Var.x) {
                    de3Var.b(uri);
                    return;
                }
                return;
            case 28:
                tf3 tf3Var = (tf3) this.b;
                e eVar = (e) this.c;
                vf3 vf3Var = (vf3) tf3Var.c;
                vf3Var.a();
                vf3Var.c();
                int v0 = yle.v0(null, yle.k6, false);
                ic9 ic9Var = vf3Var.d;
                ic9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = yle.j1();
                pie pieVar = vf3Var.e;
                if (j1) {
                    pieVar.p(fj6.M0(2131744989, null), ic9Var, true);
                    pieVar.y += 2;
                } else {
                    pieVar.p(fj6.M0(2131744990, null), ic9Var, true);
                    pieVar.y += 2;
                }
                yle.M1(eVar);
                return;
            default:
                ((xg3) this.b).h.k(((wg3) this.c).b.F);
                return;
        }
    }

    public /* synthetic */ zw2(kb3 kb3Var, sp6 sp6Var, int i) {
        this.a = (byte) 25;
        this.b = kb3Var;
        this.c = sp6Var;
    }

    public /* synthetic */ zw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
