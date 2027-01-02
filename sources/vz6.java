// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vz6(hb9 hb9Var, boolean z, boolean z2, Bitmap[] bitmapArr, CountDownLatch countDownLatch) {
        this.a = (byte) 3;
        this.d = hb9Var;
        this.b = z;
        this.c = z2;
        this.e = bitmapArr;
        this.f = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xjf xjfVar;
        boolean z;
        byte b = this.a;
        byte b2 = 4;
        boolean z2 = this.c;
        boolean z3 = this.b;
        final byte b3 = 1;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ey6 ey6Var = (ey6) obj;
                gz6 gz6Var = ((yz6) ((s24) obj3).e).j;
                gz6Var.t();
                ej8 ej8Var = gz6Var.t;
                c4i.b(ej8Var, (fy6) obj2);
                int h = ej8Var.h();
                if (z3) {
                    if (h == 1) {
                        if (ej8Var.m0(2)) {
                            ej8Var.a();
                        }
                    } else if (h == 4 && ej8Var.m0(4)) {
                        ej8Var.E();
                    }
                }
                if (z2 && ej8Var.m0(1)) {
                    ej8Var.k();
                }
                oi8 oi8Var = new oi8();
                oi8Var.a.g(31, 2);
                oi8Var.a(1, z2);
                oi8Var.b();
                gz6Var.n(ey6Var);
                break;
            case 1:
                jr5 jr5Var = (jr5) obj;
                ((a18) obj3).l((p48) obj2, z3, z2);
                if (jr5Var != null) {
                    jr5Var.run();
                    break;
                }
                break;
            case 2:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj3).b3((w8d) obj2, (String) obj, z3, z2);
                break;
            case 3:
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                a18 a18Var = ((hb9) obj3).H.c;
                ala alaVar = a18Var.g;
                cu3 h2 = a18Var.h(new RectF(0.0f, 0.0f, alaVar.a, alaVar.b), false, z3, z2);
                if (h2 != null) {
                    bitmapArr[0] = (Bitmap) h2.b;
                }
                countDownLatch.countDown();
                break;
            case 4:
                final d1a d1aVar = (d1a) obj3;
                final String str = (String) obj2;
                String[] strArr = (String[]) obj;
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                final HashMap hashMap = ut6.e0(d1aVar.c0).r;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                boolean d = lw3.d(str);
                final ArrayList arrayList3 = new ArrayList();
                HashMap hashMap2 = new HashMap();
                final ArrayList arrayList4 = new ArrayList();
                final boolean z4 = this.b;
                final boolean z5 = this.c;
                xjf xjfVar2 = new xjf() { // from class: mz9
                    @Override // xjf
                    public final void a(Object obj4) {
                        final d1a d1aVar2 = d1a.this;
                        final String str2 = str;
                        final boolean z6 = z4;
                        final ArrayList arrayList5 = arrayList;
                        final HashMap hashMap3 = hashMap;
                        final ArrayList arrayList6 = arrayList2;
                        final LinkedHashSet linkedHashSet3 = linkedHashSet;
                        final LinkedHashSet linkedHashSet4 = linkedHashSet2;
                        final ArrayList arrayList7 = arrayList4;
                        final ArrayList arrayList8 = arrayList3;
                        final boolean z7 = z5;
                        pm.h3(new Runnable() { // from class: qz9
                            @Override // java.lang.Runnable
                            public final void run() {
                                d1a d1aVar3 = d1a.this;
                                iz9 iz9Var = d1aVar3.N1;
                                if (iz9Var != null) {
                                    pm.r(iz9Var);
                                    d1aVar3.N1 = null;
                                }
                                String str3 = d1aVar3.E1;
                                String str4 = str2;
                                if (str4 != str3) {
                                    return;
                                }
                                d1aVar3.D1 = true;
                                d1aVar3.y(true, z6);
                                wz9 wz9Var = d1aVar3.j0;
                                if (wz9Var != null) {
                                    wz9Var.d(true);
                                }
                                ArrayList arrayList9 = d1aVar3.F1;
                                if (arrayList9 == null) {
                                    d1aVar3.F1 = new ArrayList();
                                } else {
                                    arrayList9.clear();
                                }
                                ArrayList arrayList10 = d1aVar3.I1;
                                if (arrayList10 == null) {
                                    d1aVar3.I1 = new ArrayList();
                                } else {
                                    arrayList10.clear();
                                }
                                ArrayList arrayList11 = d1aVar3.H1;
                                if (arrayList11 == null) {
                                    d1aVar3.H1 = new ArrayList();
                                } else {
                                    arrayList11.clear();
                                }
                                ArrayList arrayList12 = d1aVar3.G1;
                                if (arrayList12 == null) {
                                    d1aVar3.G1 = new ArrayList();
                                } else {
                                    arrayList12.clear();
                                }
                                int i = 0;
                                d1aVar3.m0.B0(0);
                                int i2 = d1aVar3.d0;
                                if (i2 == 1 || i2 == 14 || i2 == 11 || i2 == 2) {
                                    ArrayList arrayList13 = arrayList5;
                                    if (arrayList13.isEmpty()) {
                                        tfb tfbVar = (tfb) hashMap3.get(str4);
                                        if (tfbVar != null) {
                                            d1aVar3.F1.add(a69.b(tfbVar));
                                        }
                                    } else {
                                        d1aVar3.F1.addAll(arrayList13);
                                    }
                                    ArrayList arrayList14 = arrayList6;
                                    if (!arrayList14.isEmpty()) {
                                        d1aVar3.G1.addAll(arrayList14);
                                    }
                                }
                                Iterator it = linkedHashSet3.iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) it.next();
                                    l.getClass();
                                    ArrayList arrayList15 = d1aVar3.F1;
                                    a69 a69Var = new a69();
                                    long longValue = l.longValue();
                                    a69Var.g = longValue;
                                    a69Var.h = longValue;
                                    arrayList15.add(a69Var);
                                }
                                Iterator it2 = linkedHashSet4.iterator();
                                while (it2.hasNext()) {
                                    d1aVar3.F1.add(a69.c((String) it2.next()));
                                }
                                d1aVar3.I1.addAll(arrayList7);
                                ArrayList arrayList16 = arrayList8;
                                int size = arrayList16.size();
                                while (i < size) {
                                    Object obj5 = arrayList16.get(i);
                                    i++;
                                    d1aVar3.H1.addAll((ArrayList) obj5);
                                }
                                d1aVar3.u0.E(!z7);
                            }
                        });
                    }
                };
                int i = d1aVar.d0;
                if (i == 13) {
                    final byte b4 = 0;
                    Utilities.v(0, new xjf() { // from class: nz9
                        @Override // xjf
                        public final void a(Object obj4) {
                            byte b5 = 5;
                            switch (b4) {
                                case 0:
                                    d1a d1aVar2 = d1aVar;
                                    ut6.e0(d1aVar2.c0).Y(d1a.f2, str, false, new qo9(linkedHashSet2, (Runnable) obj4, b5), false, false, false, false, 0);
                                    break;
                                default:
                                    d1a d1aVar3 = d1aVar;
                                    String str2 = str;
                                    ut6 e0 = ut6.e0(d1aVar3.c0);
                                    pz9 pz9Var = new pz9(linkedHashSet2, (Runnable) obj4, (byte) 0);
                                    if (str2 != null) {
                                        Utilities.g.b(new x95(str2, (Serializable) e0.u0(5), (Serializable) e0.w0[1], (Object) pz9Var, (byte) 29));
                                        break;
                                    } else {
                                        pz9Var.a(new ArrayList());
                                        break;
                                    }
                            }
                        }
                    }, xjfVar2);
                    break;
                } else if (i == 14) {
                    if (d) {
                        final byte b5 = 0;
                        xjfVar = new xjf() { // from class: oz9
                            @Override // xjf
                            public final void a(Object obj4) {
                                switch (b5) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        gld G0 = rd7.w1(d1aVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    sfb sfbVar = G0.effects.get(i2);
                                                    if (str2.contains(sfbVar.emoticon)) {
                                                        (sfbVar.effect_animation_id == 0 ? arrayList2 : arrayList).add(a69.d(sfbVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        break;
                                    default:
                                        d1a d1aVar2 = d1aVar;
                                        ut6.e0(d1aVar2.c0).Y(d1a.f2, str, false, new zu((Object) d1aVar2, (Object) arrayList2, (Object) arrayList, obj4, (byte) 19), false, false, false, false, 0);
                                        break;
                                }
                            }
                        };
                    } else {
                        final byte b6 = 1;
                        xjfVar = new xjf() { // from class: oz9
                            @Override // xjf
                            public final void a(Object obj4) {
                                switch (b6) {
                                    case 0:
                                        String str2 = str;
                                        Runnable runnable = (Runnable) obj4;
                                        gld G0 = rd7.w1(d1aVar.c0).G0();
                                        if (G0 != null) {
                                            for (int i2 = 0; i2 < G0.effects.size(); i2++) {
                                                try {
                                                    sfb sfbVar = G0.effects.get(i2);
                                                    if (str2.contains(sfbVar.emoticon)) {
                                                        (sfbVar.effect_animation_id == 0 ? arrayList2 : arrayList).add(a69.d(sfbVar));
                                                    }
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                        runnable.run();
                                        break;
                                    default:
                                        d1a d1aVar2 = d1aVar;
                                        ut6.e0(d1aVar2.c0).Y(d1a.f2, str, false, new zu((Object) d1aVar2, (Object) arrayList2, (Object) arrayList, obj4, (byte) 19), false, false, false, false, 0);
                                        break;
                                }
                            }
                        };
                    }
                    Utilities.v(0, xjfVar, xjfVar2);
                    break;
                } else {
                    Utilities.v(0, new w42(d, str, linkedHashSet, b2), new xjf() { // from class: nz9
                        @Override // xjf
                        public final void a(Object obj4) {
                            byte b52 = 5;
                            switch (b3) {
                                case 0:
                                    d1a d1aVar2 = d1aVar;
                                    ut6.e0(d1aVar2.c0).Y(d1a.f2, str, false, new qo9(linkedHashSet, (Runnable) obj4, b52), false, false, false, false, 0);
                                    break;
                                default:
                                    d1a d1aVar3 = d1aVar;
                                    String str2 = str;
                                    ut6 e0 = ut6.e0(d1aVar3.c0);
                                    pz9 pz9Var = new pz9(linkedHashSet, (Runnable) obj4, (byte) 0);
                                    if (str2 != null) {
                                        Utilities.g.b(new x95(str2, (Serializable) e0.u0(5), (Serializable) e0.w0[1], (Object) pz9Var, (byte) 29));
                                        break;
                                    } else {
                                        pz9Var.a(new ArrayList());
                                        break;
                                    }
                            }
                        }
                    }, new mv0((Object) d1aVar, (Object) strArr, (Object) str, (Object) linkedHashSet, (byte) 20), new er8(d1aVar, d, linkedHashSet, str, hashMap, arrayList), new mv0((Object) d1aVar, str, (Object) arrayList3, (Object) hashMap2, (byte) 21), new rq6(d1aVar, str, arrayList4), xjfVar2);
                    break;
                }
            case 5:
                o3b o3bVar = (o3b) obj3;
                ome omeVar = (ome) obj2;
                TLObject tLObject = (TLObject) obj;
                int i2 = o3bVar.a;
                SharedPreferences sharedPreferences = o3bVar.l;
                if (z3) {
                    o3bVar.r = false;
                } else {
                    o3bVar.q = false;
                }
                xc4.b("StoriesController loaded stories from server state=" + omeVar.state + " more=" + omeVar.next + "  " + tLObject);
                if (tLObject instanceof itd) {
                    itd itdVar = (itd) tLObject;
                    hg7.c0(i2).s1(itdVar.users, null, true, true);
                    int i3 = itdVar.count;
                    if (z3) {
                        o3bVar.v = i3;
                        o3bVar.z = itdVar.has_more;
                        o3bVar.y = itdVar.state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", o3bVar.y).putBoolean("last_stories_has_more_hidden", o3bVar.z).putInt("total_stores_hidden", o3bVar.v).apply();
                    } else {
                        o3bVar.u = i3;
                        o3bVar.p = itdVar.has_more;
                        o3bVar.o = itdVar.state;
                        sharedPreferences.edit().putString("last_stories_state", o3bVar.o).putBoolean("last_stories_has_more", o3bVar.p).putInt("total_stores", o3bVar.u).apply();
                    }
                    o3bVar.a0(itdVar, z3, false, z2);
                    break;
                } else if (tLObject instanceof jtd) {
                    if (z3) {
                        o3bVar.z = sharedPreferences.getBoolean("last_stories_has_more_hidden", false);
                        o3bVar.y = ((jtd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state_hidden", o3bVar.y).apply();
                        z = o3bVar.z;
                    } else {
                        o3bVar.p = sharedPreferences.getBoolean("last_stories_has_more", false);
                        o3bVar.o = ((jtd) tLObject).state;
                        sharedPreferences.edit().putString("last_stories_state", o3bVar.o).apply();
                        z = o3bVar.p;
                    }
                    if (z) {
                        jq7.f(i2).k(jq7.E5, new Object[0]);
                        break;
                    }
                }
                break;
            default:
                z3b z3bVar = (z3b) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ud udVar = (ud) obj;
                int i4 = z3bVar.a;
                hg7 hg7Var = z3bVar.b;
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    nmc nmcVar = (nmc) arrayList5.get(i5);
                    long n = pth.n(nmcVar.peer);
                    try {
                        ArrayList<i0d> arrayList6 = nmcVar.stories;
                        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                            if (arrayList6.get(i6) instanceof m0d) {
                                i0d e = z3bVar.e(arrayList6.get(i6).id, n);
                                if (e instanceof k0d) {
                                    arrayList6.set(i6, e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                }
                if (!z3) {
                    try {
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                        ArrayList arrayList7 = new ArrayList();
                        while (queryFinalized.next()) {
                            long longValue = queryFinalized.longValue(0);
                            if (longValue > 0) {
                                w8d b22 = rd7.w1(i4).b2(Long.valueOf(longValue));
                                if (b22 == null) {
                                    b22 = hg7.c0(i4).k0(longValue);
                                }
                                if (b22 == null || (b22.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            } else {
                                long j = -longValue;
                                jlb O0 = rd7.w1(i4).O0(Long.valueOf(j));
                                if (O0 == null) {
                                    O0 = hg7.c0(i4).R(j);
                                }
                                if (O0 == null || (O0.stories_hidden == z2 && !arrayList7.contains(Long.valueOf(longValue)))) {
                                    arrayList7.add(Long.valueOf(longValue));
                                }
                            }
                        }
                        if (i21.a) {
                            xc4.b("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList7));
                        }
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id IN(" + TextUtils.join(",", arrayList7) + ")").stepThis().dispose();
                    } catch (Throwable th) {
                        hg7Var.p(th, true);
                    }
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    nmc nmcVar2 = (nmc) arrayList5.get(i7);
                    z3bVar.g(pth.n(nmcVar2.peer), nmcVar2);
                }
                pm.h3(udVar);
                break;
        }
    }

    public /* synthetic */ vz6(o3b o3bVar, boolean z, ome omeVar, TLObject tLObject, boolean z2) {
        this.a = (byte) 5;
        this.d = o3bVar;
        this.b = z;
        this.e = omeVar;
        this.f = tLObject;
        this.c = z2;
    }

    public /* synthetic */ vz6(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public /* synthetic */ vz6(ProfileActivity profileActivity, w8d w8dVar, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = w8dVar;
        this.f = str;
        this.b = z;
        this.c = z2;
    }
}
