// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yma(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0510  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        j2d j2dVar;
        int i;
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ana anaVar = (ana) obj3;
                TLObject tLObject = (TLObject) obj;
                String str = (String) obj2;
                HashMap hashMap = anaVar.w;
                if (i3 != anaVar.H) {
                    return;
                }
                anaVar.y = 0;
                if (tLObject instanceof led) {
                    led ledVar = (led) tLObject;
                    gj7.w1(anaVar.c).q4(ledVar.users, false);
                    gj7.w1(anaVar.c).j4(ledVar.chats, false);
                    TLRPC.MessageMedia messageMedia = ledVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        j2dVar = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(j2dVar instanceof k2d)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, j2dVar);
                            anaVar.x = j2dVar;
                            ana.a(anaVar.a[0], j2dVar, str);
                            return;
                        }
                        if (j2dVar instanceof p2d) {
                            anaVar.x = j2dVar;
                            return;
                        }
                        if (j2dVar instanceof l2d) {
                            anaVar.x = null;
                            if (anaVar.b != 0) {
                                anaVar.b = (byte) 0;
                                zma zmaVar = anaVar.L;
                                if (zmaVar != null) {
                                    ((hk3) zmaVar).g(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                j2dVar = null;
                if (!(j2dVar instanceof k2d)) {
                }
            case 1:
                qk.c0(i3, (TLRPC.TL_error) obj, ((uqa) obj3).k1, (cxd) obj2, new Object[0]);
                return;
            case 2:
                ((uqa) obj3).U0((xa7) obj, (View) obj2, i3, false);
                return;
            case 3:
                ((uqa) obj3).I0(i3, (TL_stories.StoryItem) obj, (String) obj2);
                return;
            case 4:
                tpa tpaVar = (tpa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                String str2 = (String) obj2;
                uqa uqaVar = tpaVar.w;
                if (tpaVar.h != 0) {
                    if (i3 == tpaVar.n) {
                        int b2 = tpaVar.b();
                        tpaVar.f = arrayList;
                        tpaVar.s--;
                        int b3 = tpaVar.b();
                        if (tpaVar.s == 0 || b3 != 0) {
                            uqaVar.E1(false);
                        }
                        int i4 = 0;
                        while (true) {
                            spa[] spaVarArr = uqaVar.b0;
                            if (i4 < spaVarArr.length) {
                                spa spaVar = spaVarArr[i4];
                                if (spaVar.y == tpaVar.r) {
                                    if (tpaVar.s == 0 && b3 == 0) {
                                        spaVar.r.d.setText(ki6.a0("NoResultFoundFor", null, 2131747735, str2));
                                        spaVarArr[i4].r.f.setVisibility(8);
                                        spaVarArr[i4].r.e(false, true);
                                    } else if (b2 == 0) {
                                        uqaVar.j(spaVar.h, 0, null);
                                    }
                                }
                                i4++;
                            } else {
                                tpaVar.f();
                            }
                        }
                    }
                    tpaVar.h = 0;
                    return;
                }
                return;
            case 5:
                eta etaVar = (eta) obj3;
                ezc ezcVar = (ezc) obj;
                String str3 = (String) obj2;
                String str4 = etaVar.U;
                etaVar.d = i3 > 0 ? i3 : -1;
                etaVar.f.clear();
                etaVar.h = etaVar.getConnectionsManager().getCurrentTime();
                etaVar.S = "ok";
                etaVar.X = null;
                etaVar.V = true;
                etaVar.b(ezcVar, "bind");
                etaVar.V = false;
                etaVar.D();
                etaVar.i(str3, str4);
                return;
            case 6:
                int i5 = this.b;
                c3b c3bVar = new c3b((Context) obj3, i5, b6f.h(i5).e(), (wie) obj, null);
                c3bVar.m2((dmc) obj2, null);
                c3bVar.show();
                return;
            case 7:
                mbb mbbVar = (mbb) obj3;
                mbbVar.m((Bitmap) obj, this.b, mbbVar.a0, mbbVar.b0, (ni8) obj2);
                return;
            case 8:
                wdb wdbVar = (wdb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                uhd uhdVar = (uhd) obj2;
                AbstractSet abstractSet = wdbVar.k;
                int i6 = wdbVar.f;
                AbstractSet abstractSet2 = wdbVar.l;
                wdbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = wdbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = wdbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(deb.k0(arrayList2));
                g59.r("}", sb);
                ArrayList arrayList3 = wdbVar.g;
                arrayList3.clear();
                arrayList3.addAll(uhdVar.pinned_to_top);
                int i7 = wdbVar.c;
                gj7.w1(i7).q4(uhdVar.users, false);
                gj7.w1(i7).j4(uhdVar.chats, false);
                xl7.b0(i7).r1(uhdVar.users, uhdVar.chats, true, true);
                wdbVar.u = false;
                wdbVar.s = uhdVar.count;
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    wdbVar.t((xa7) arrayList2.get(i8), false);
                }
                boolean z = abstractSet2.size() >= wdbVar.s;
                wdbVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            wdbVar.u(intValue, false);
                        }
                    }
                } else if (i6 <= 0) {
                    if (i3 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList(abstractSet2);
                            for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                                Integer num2 = (Integer) arrayList4.get(i9);
                                int intValue2 = num2.intValue();
                                if (!arrayList3.contains(num2)) {
                                    i = intValue2;
                                    i3 = i;
                                }
                            }
                        }
                        i = -1;
                        i3 = i;
                    }
                    int n = wdbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i3 && intValue3 <= n) {
                            it3.remove();
                            wdbVar.u(intValue3, false);
                        }
                    }
                }
                wdbVar.d(true);
                if (wdbVar.r) {
                    HashMap hashMap2 = wdb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        wdb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i7), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i6))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    wdbVar.w();
                }
                wdbVar.x();
                return;
            case 9:
                ((zfb) obj3).k(i3, (sfb) obj, (bl2) obj2, null);
                return;
            case 10:
                enb enbVar = (enb) obj3;
                String[] strArr = (String[]) obj;
                String str5 = (String) obj2;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i10 = enbVar.a;
                sy6.e0(i10).X(strArr, str5, true, new wh(enbVar, str5, this.b, hashSet, arrayList5), fna.D && b6f.h(i10).p());
                return;
            case 11:
                enb enbVar2 = (enb) obj3;
                String str6 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i3 == enbVar2.O) {
                    enbVar2.N = str6;
                    enbVar2.M = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        enbVar2.y = true;
                        enbVar2.f();
                        return;
                    }
                    enbVar2.y = false;
                    enbVar2.w = false;
                    enbVar2.b();
                    j1b j1bVar = enbVar2.d;
                    if (j1bVar != null) {
                        j1bVar.setVisibility(0);
                        enbVar2.d.invalidate();
                    }
                    enbVar2.x = arrayList6;
                    m82 m82Var = enbVar2.f;
                    if (m82Var != null) {
                        m82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                b1 b1Var = (b1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                ki7 ki7Var = (ki7) obj2;
                if (i3 != aje.om) {
                    b1Var.run();
                    return;
                } else {
                    aje.cm = sparseIntArray;
                    ki7Var.run();
                    return;
                }
            case 13:
                e0 e0Var = (e0) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = (ArrayList) obj2;
                ThemeEditorView.EditorAlert editorAlert = e0Var.r;
                w wVar = editorAlert.l1;
                if (i3 == e0Var.d) {
                    e0 e0Var2 = editorAlert.r1;
                    if (wVar.getAdapter() != e0Var2) {
                        editorAlert.y1 = editorAlert.z0();
                        wVar.setAdapter(e0Var2);
                        e0Var2.f();
                    }
                    boolean z2 = !e0Var.e.isEmpty() && arrayList7.isEmpty();
                    r6 = (e0Var.e.isEmpty() && arrayList7.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z2) {
                        editorAlert.y1 = editorAlert.z0();
                    }
                    e0Var.e = arrayList7;
                    e0Var.f = arrayList8;
                    e0Var.f();
                    if (r6 == 0 && !z2 && (i2 = editorAlert.y1) > 0) {
                        editorAlert.p1.g1(0, -i2);
                        editorAlert.y1 = -1000;
                    }
                    editorAlert.n1.c();
                    return;
                }
                return;
            case 14:
                bme bmeVar = (bme) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Drawable drawable = ((gg2) obj).b;
                if (drawable instanceof wn7) {
                    wn7 wn7Var = (wn7) drawable;
                    wn7Var.v(i3, bme.f(bitmap));
                    wn7Var.w(bmeVar.P);
                    bmeVar.invalidate();
                    return;
                }
                return;
            case 15:
                ooe ooeVar = (ooe) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj;
                yv1 yv1Var = (yv1) obj2;
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i11).id == i3) {
                        tL_messageMediaToDo.todo.list.remove(i11);
                        i11--;
                    }
                    i11++;
                }
                int i12 = 0;
                while (i12 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i12).id == i3) {
                        tL_messageMediaToDo.completions.remove(i12);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i12--;
                    }
                    i12++;
                }
                ooeVar.K.k.media = tL_messageMediaToDo;
                yv1Var.getSendMessagesHelper().s(ooeVar.K, null, null, null, null, null, null, null, false, false, null);
                yv1Var.Zd(false);
                ooeVar.b(false);
                return;
            case 16:
                aga agaVar = (aga) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ArrayList arrayList11 = (ArrayList) agaVar.f;
                ArrayList arrayList12 = (ArrayList) agaVar.e;
                if (i3 == agaVar.d) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    agaVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    g64 g64Var = ((dse) agaVar.n).r;
                    if (isEmpty) {
                        g64Var.setVisibility(0);
                        return;
                    } else {
                        g64Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 17:
                dc0 dc0Var = (dc0) obj3;
                vc0 vc0Var = (vc0) obj;
                Runnable runnable = (Runnable) obj2;
                h0a h0aVar = (h0a) dc0Var.f;
                try {
                    try {
                        h0a h0aVar2 = (h0a) dc0Var.c;
                        Objects.requireNonNull(h0aVar2);
                        h0aVar.i(new s5f(h0aVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) dc0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            h0aVar.i(new tg((Object) dc0Var, (Object) vc0Var, i3, (byte) 20));
                        } else {
                            dc0Var.a(vc0Var, i3);
                        }
                    } catch (wob unused) {
                        ((bl2) dc0Var.d).I(vc0Var, i3 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                String str7 = (String) obj2;
                ((boolean[]) obj3)[0] = true;
                h7f.g().edit().putBoolean(h7f.d(i3, str7).concat("_accepted"), true).apply();
                h7f.h(i3, str7, ((qzc) obj).id);
                return;
        }
    }

    public /* synthetic */ yma(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ yma(Object obj, int i, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.e = str;
        this.d = obj2;
    }

    public /* synthetic */ yma(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ yma(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
