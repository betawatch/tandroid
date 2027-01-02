// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yba(g3b g3bVar, ArrayList arrayList, ntd ntdVar, int i) {
        this.a = (byte) 9;
        this.c = g3bVar;
        this.e = arrayList;
        this.d = ntdVar;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05fd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xcd xcdVar;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                bca bcaVar = (bca) this.c;
                wba wbaVar = (wba) this.d;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                ArrayList arrayList2 = bcaVar.c;
                boolean z = wbaVar != null;
                bcaVar.d = z;
                if (!z || i3 < 0 || i3 >= arrayList2.size()) {
                    bcaVar.i = arrayList;
                } else {
                    bcaVar.a++;
                    ((aca) arrayList2.get(i3)).c++;
                    bcaVar.g.edit().putInt(dja.j(i3, "score"), ((aca) arrayList2.get(i3)).c).putInt("scoreall", bcaVar.a).apply();
                    bcaVar.i = null;
                }
                bcaVar.e.a(wbaVar);
                return;
            case 1:
                tda tdaVar = (tda) this.c;
                int i4 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str = (String) this.e;
                HashMap hashMap = tdaVar.w;
                if (i4 != tdaVar.H) {
                    return;
                }
                tdaVar.y = 0;
                if (tLObject instanceof ypd) {
                    ypd ypdVar = (ypd) tLObject;
                    rd7.w1(tdaVar.c).o4(ypdVar.users, false);
                    rd7.w1(tdaVar.c).h4(ypdVar.chats, false);
                    fec fecVar = ypdVar.media;
                    if (fecVar instanceof ifc) {
                        xcdVar = ((ifc) fecVar).webpage;
                        if (!(xcdVar instanceof hdd)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, xcdVar);
                            tdaVar.x = xcdVar;
                            tda.a(tdaVar.a[0], xcdVar, str);
                            return;
                        }
                        if (xcdVar instanceof mdd) {
                            tdaVar.x = xcdVar;
                            return;
                        }
                        if (xcdVar instanceof idd) {
                            tdaVar.x = null;
                            if (tdaVar.b != 0) {
                                tdaVar.b = (byte) 0;
                                sda sdaVar = tdaVar.L;
                                if (sdaVar != null) {
                                    ((oh3) sdaVar).e(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                xcdVar = null;
                if (!(xcdVar instanceof hdd)) {
                }
            case 2:
                sk.c0(this.b, (bvb) this.d, ((yga) this.c).k1, (d9e) this.e, new Object[0]);
                return;
            case 3:
                ((yga) this.c).U0((n57) this.d, (View) this.e, this.b, false);
                return;
            case 4:
                ((yga) this.c).I0(this.b, (i0d) this.d, (String) this.e);
                return;
            case 5:
                fga fgaVar = (fga) this.c;
                int i5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str2 = (String) this.d;
                yga ygaVar = fgaVar.w;
                if (fgaVar.h != 0) {
                    if (i5 == fgaVar.n) {
                        int b = fgaVar.b();
                        fgaVar.f = arrayList3;
                        fgaVar.s--;
                        int b2 = fgaVar.b();
                        if (fgaVar.s == 0 || b2 != 0) {
                            ygaVar.E1(false);
                        }
                        int i6 = 0;
                        while (true) {
                            ega[] egaVarArr = ygaVar.b0;
                            if (i6 < egaVarArr.length) {
                                ega egaVar = egaVarArr[i6];
                                if (egaVar.y == fgaVar.r) {
                                    if (fgaVar.s == 0 && b2 == 0) {
                                        egaVar.r.d.setText(md6.a0("NoResultFoundFor", null, 2131747702, str2));
                                        egaVarArr[i6].r.f.setVisibility(8);
                                        egaVarArr[i6].r.e(false, true);
                                    } else if (b == 0) {
                                        ygaVar.j(egaVar.h, 0, null);
                                    }
                                }
                                i6++;
                            } else {
                                fgaVar.f();
                            }
                        }
                    }
                    fgaVar.h = 0;
                    return;
                }
                return;
            case 6:
                lja ljaVar = (lja) this.c;
                int i7 = this.b;
                k8d k8dVar = (k8d) this.d;
                String str3 = (String) this.e;
                String str4 = ljaVar.U;
                ljaVar.d = i7 > 0 ? i7 : -1;
                ljaVar.f.clear();
                ljaVar.h = ljaVar.getConnectionsManager().getCurrentTime();
                ljaVar.S = "ok";
                ljaVar.X = null;
                ljaVar.V = true;
                ljaVar.b(k8dVar, "bind");
                ljaVar.V = false;
                ljaVar.D();
                ljaVar.i(str3, str4);
                return;
            case 7:
                int i8 = this.b;
                Context context = (Context) this.c;
                ave aveVar = (ave) this.d;
                btc btcVar = (btc) this.e;
                bta btaVar = new bta(context, i8, yhf.h(i8).e(), aveVar, null);
                btaVar.n2(btcVar, null);
                btaVar.show();
                return;
            case 8:
                e1b e1bVar = (e1b) this.c;
                e1bVar.m((Bitmap) this.d, this.b, e1bVar.a0, e1bVar.b0, (rc8) this.e);
                return;
            case 9:
                g3b g3bVar = (g3b) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                ntd ntdVar = (ntd) this.d;
                int i9 = this.b;
                AbstractSet abstractSet = g3bVar.k;
                int i10 = g3bVar.f;
                AbstractSet abstractSet2 = g3bVar.l;
                g3bVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = g3bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j = g3bVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(o3b.k0(arrayList4));
                s98.q("}", sb);
                ArrayList arrayList5 = g3bVar.g;
                arrayList5.clear();
                arrayList5.addAll(ntdVar.pinned_to_top);
                int i11 = g3bVar.c;
                rd7.w1(i11).o4(ntdVar.users, false);
                rd7.w1(i11).h4(ntdVar.chats, false);
                hg7.c0(i11).s1(ntdVar.users, ntdVar.chats, true, true);
                g3bVar.u = false;
                g3bVar.s = ntdVar.count;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    g3bVar.t((n57) arrayList4.get(i12), false);
                }
                boolean z2 = abstractSet2.size() >= g3bVar.s;
                g3bVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            g3bVar.u(intValue, false);
                        }
                    }
                } else if (i10 <= 0) {
                    if (i9 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList6 = new ArrayList(abstractSet2);
                            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                Integer num2 = (Integer) arrayList6.get(i13);
                                int intValue2 = num2.intValue();
                                if (!arrayList5.contains(num2)) {
                                    i = intValue2;
                                    i9 = i;
                                }
                            }
                        }
                        i = -1;
                        i9 = i;
                    }
                    int n = g3bVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i9 && intValue3 <= n) {
                            it3.remove();
                            g3bVar.u(intValue3, false);
                        }
                    }
                }
                g3bVar.d(true);
                if (g3bVar.r) {
                    HashMap hashMap2 = g3b.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        g3b.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i11), Integer.valueOf(b3), Long.valueOf(j), Integer.valueOf(i10))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    g3bVar.w();
                }
                g3bVar.x();
                return;
            case 10:
                ((j5b) this.c).m(this.b, (b5b) this.d, (qg2) this.e, null);
                return;
            case 11:
                tcb tcbVar = (tcb) this.c;
                String[] strArr = (String[]) this.d;
                String str5 = (String) this.e;
                int i14 = this.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i15 = tcbVar.a;
                ut6.e0(i15).X(strArr, str5, true, new zh(tcbVar, str5, i14, hashSet, arrayList7), yda.D && yhf.h(i15).p());
                return;
            case 12:
                tcb tcbVar2 = (tcb) this.c;
                int i16 = this.b;
                String str6 = (String) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (i16 == tcbVar2.O) {
                    tcbVar2.N = str6;
                    tcbVar2.M = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        tcbVar2.y = true;
                        tcbVar2.f();
                        return;
                    }
                    tcbVar2.y = false;
                    tcbVar2.w = false;
                    tcbVar2.b();
                    nia niaVar = tcbVar2.d;
                    if (niaVar != null) {
                        niaVar.setVisibility(0);
                        tcbVar2.d.invalidate();
                    }
                    tcbVar2.x = arrayList8;
                    aaa aaaVar = tcbVar2.f;
                    if (aaaVar != null) {
                        aaaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i17 = this.b;
                b1 b1Var = (b1) this.c;
                SparseIntArray sparseIntArray = (SparseIntArray) this.d;
                uc7 uc7Var = (uc7) this.e;
                if (i17 != eve.om) {
                    b1Var.run();
                    return;
                } else {
                    eve.cm = sparseIntArray;
                    uc7Var.run();
                    return;
                }
            case 14:
                e0 e0Var = (e0) this.c;
                int i18 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.d;
                ThemeEditorView.EditorAlert editorAlert = e0Var.r;
                w wVar = editorAlert.l1;
                if (i18 == e0Var.d) {
                    e0 e0Var2 = editorAlert.r1;
                    if (wVar.getAdapter() != e0Var2) {
                        editorAlert.y1 = editorAlert.z0();
                        wVar.setAdapter(e0Var2);
                        e0Var2.f();
                    }
                    boolean z3 = !e0Var.e.isEmpty() && arrayList9.isEmpty();
                    r6 = (e0Var.e.isEmpty() && arrayList9.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z3) {
                        editorAlert.y1 = editorAlert.z0();
                    }
                    e0Var.e = arrayList9;
                    e0Var.f = arrayList10;
                    e0Var.f();
                    if (r6 == 0 && !z3 && (i2 = editorAlert.y1) > 0) {
                        editorAlert.p1.g1(0, -i2);
                        editorAlert.y1 = -1000;
                    }
                    editorAlert.n1.c();
                    return;
                }
                return;
            case 15:
                zxe zxeVar = (zxe) this.c;
                ae2 ae2Var = (ae2) this.d;
                int i19 = this.b;
                Bitmap bitmap = (Bitmap) this.e;
                Drawable drawable = ae2Var.b;
                if (drawable instanceof gi7) {
                    gi7 gi7Var = (gi7) drawable;
                    gi7Var.v(i19, zxe.f(bitmap));
                    gi7Var.w(zxeVar.P);
                    zxeVar.invalidate();
                    return;
                }
                return;
            case 16:
                p0f p0fVar = (p0f) this.c;
                efc efcVar = (efc) this.d;
                int i20 = this.b;
                ku1 ku1Var = (ku1) this.e;
                int i21 = 0;
                while (i21 < efcVar.todo.list.size()) {
                    if (efcVar.todo.list.get(i21).id == i20) {
                        efcVar.todo.list.remove(i21);
                        i21--;
                    }
                    i21++;
                }
                int i22 = 0;
                while (i22 < efcVar.completions.size()) {
                    if (efcVar.completions.get(i22).id == i20) {
                        efcVar.completions.remove(i22);
                        if (efcVar.completions.isEmpty()) {
                            efcVar.flags &= -2;
                        }
                        i22--;
                    }
                    i22++;
                }
                p0fVar.K.k.media = efcVar;
                ku1Var.getSendMessagesHelper().s(p0fVar.K, null, null, null, null, null, null, null, false, false, null);
                ku1Var.be(false);
                p0fVar.b(false);
                return;
            case 17:
                z6a z6aVar = (z6a) this.c;
                int i23 = this.b;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) z6aVar.f;
                ArrayList arrayList14 = (ArrayList) z6aVar.e;
                if (i23 == z6aVar.d) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    z6aVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    q24 q24Var = ((e4f) z6aVar.n).r;
                    if (isEmpty) {
                        q24Var.setVisibility(0);
                        return;
                    } else {
                        q24Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 18:
                fcf fcfVar = (fcf) this.c;
                String str7 = (String) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                int i24 = this.b;
                fcfVar.M.remove(str7);
                synchronized (fcfVar) {
                    hashSet2.remove(Integer.valueOf(i24));
                }
                return;
            case 19:
                icf icfVar = (icf) this.c;
                int i25 = this.b;
                String str8 = (String) this.d;
                gcf gcfVar = (gcf) this.e;
                if (i25 != xc6.v(str8)) {
                    if (str8 != null) {
                        rd7.g1().edit().putInt("ltr_variant_".concat(str8), i25).apply();
                    }
                    icfVar.getMessagesController().o4.K();
                    gcfVar.e();
                }
                if (str8.equals(LocalTranslate.i(qaf.E0()))) {
                    return;
                }
                icfVar.j0(str8);
                return;
            case 20:
                xb0 xb0Var = (xb0) this.c;
                pc0 pc0Var = (pc0) this.d;
                int i26 = this.b;
                Runnable runnable = (Runnable) this.e;
                ur9 ur9Var = (ur9) xb0Var.f;
                try {
                    try {
                        ur9 ur9Var2 = (ur9) xb0Var.c;
                        Objects.requireNonNull(ur9Var2);
                        ur9Var.i(new nhf(ur9Var2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) xb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ur9Var.i(new xg((Object) xb0Var, (Object) pc0Var, i26, (byte) 20));
                        } else {
                            xb0Var.a(pc0Var, i26);
                        }
                    } catch (leb unused) {
                        ((qg2) xb0Var.d).L(pc0Var, i26 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                int i27 = this.b;
                String str9 = (String) this.d;
                w8d w8dVar = (w8d) this.e;
                zArr[0] = true;
                bjf.g().edit().putBoolean(bjf.d(i27, str9).concat("_accepted"), true).apply();
                bjf.h(i27, str9, w8dVar.id);
                return;
        }
    }

    public /* synthetic */ yba(z79 z79Var, int i, ArrayList arrayList, Serializable serializable, byte b) {
        this.a = b;
        this.c = z79Var;
        this.b = i;
        this.e = arrayList;
        this.d = serializable;
    }

    public /* synthetic */ yba(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ yba(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ yba(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ yba(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
