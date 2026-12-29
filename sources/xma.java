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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xma(pfb pfbVar, ArrayList arrayList, okd okdVar, int i) {
        this.a = (byte) 9;
        this.c = pfbVar;
        this.e = arrayList;
        this.d = okdVar;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05fd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        d5d d5dVar;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                ana anaVar = (ana) this.c;
                vma vmaVar = (vma) this.d;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                ArrayList arrayList2 = anaVar.c;
                boolean z = vmaVar != null;
                anaVar.d = z;
                if (!z || i3 < 0 || i3 >= arrayList2.size()) {
                    anaVar.i = arrayList;
                } else {
                    anaVar.a++;
                    ((zma) arrayList2.get(i3)).c++;
                    anaVar.g.edit().putInt(mob.j(i3, "score"), ((zma) arrayList2.get(i3)).c).putInt("scoreall", anaVar.a).apply();
                    anaVar.i = null;
                }
                anaVar.e.a(vmaVar);
                return;
            case 1:
                voa voaVar = (voa) this.c;
                int i4 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str = (String) this.e;
                HashMap hashMap = voaVar.w;
                if (i4 != voaVar.H) {
                    return;
                }
                voaVar.y = 0;
                if (tLObject instanceof fhd) {
                    fhd fhdVar = (fhd) tLObject;
                    mk7.w1(voaVar.c).o4(fhdVar.users, false);
                    mk7.w1(voaVar.c).h4(fhdVar.chats, false);
                    TLRPC.MessageMedia messageMedia = fhdVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        d5dVar = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(d5dVar instanceof e5d)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, d5dVar);
                            voaVar.x = d5dVar;
                            voa.a(voaVar.a[0], d5dVar, str);
                            return;
                        }
                        if (d5dVar instanceof j5d) {
                            voaVar.x = d5dVar;
                            return;
                        }
                        if (d5dVar instanceof f5d) {
                            voaVar.x = null;
                            if (voaVar.b != 0) {
                                voaVar.b = (byte) 0;
                                uoa uoaVar = voaVar.L;
                                if (uoaVar != null) {
                                    ((ik3) uoaVar).g(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                d5dVar = null;
                if (!(d5dVar instanceof e5d)) {
                }
            case 2:
                qk.c0(this.b, (TLRPC.TL_error) this.d, ((nsa) this.c).k1, (xzd) this.e, new Object[0]);
                return;
            case 3:
                ((nsa) this.c).U0((dc7) this.d, (View) this.e, this.b, false);
                return;
            case 4:
                ((nsa) this.c).I0(this.b, (TL_stories.StoryItem) this.d, (String) this.e);
                return;
            case 5:
                mra mraVar = (mra) this.c;
                int i5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str2 = (String) this.d;
                nsa nsaVar = mraVar.w;
                if (mraVar.h != 0) {
                    if (i5 == mraVar.n) {
                        int b = mraVar.b();
                        mraVar.f = arrayList3;
                        mraVar.s--;
                        int b2 = mraVar.b();
                        if (mraVar.s == 0 || b2 != 0) {
                            nsaVar.E1(false);
                        }
                        int i6 = 0;
                        while (true) {
                            lra[] lraVarArr = nsaVar.b0;
                            if (i6 < lraVarArr.length) {
                                lra lraVar = lraVarArr[i6];
                                if (lraVar.y == mraVar.r) {
                                    if (mraVar.s == 0 && b2 == 0) {
                                        lraVar.r.d.setText(fj6.a0("NoResultFoundFor", null, 2131747702, str2));
                                        lraVarArr[i6].r.f.setVisibility(8);
                                        lraVarArr[i6].r.e(false, true);
                                    } else if (b == 0) {
                                        nsaVar.j(lraVar.h, 0, null);
                                    }
                                }
                                i6++;
                            } else {
                                mraVar.f();
                            }
                        }
                    }
                    mraVar.h = 0;
                    return;
                }
                return;
            case 6:
                yua yuaVar = (yua) this.c;
                int i7 = this.b;
                y1d y1dVar = (y1d) this.d;
                String str3 = (String) this.e;
                String str4 = yuaVar.U;
                yuaVar.d = i7 > 0 ? i7 : -1;
                yuaVar.f.clear();
                yuaVar.h = yuaVar.getConnectionsManager().getCurrentTime();
                yuaVar.S = "ok";
                yuaVar.X = null;
                yuaVar.V = true;
                yuaVar.b(y1dVar, "bind");
                yuaVar.V = false;
                yuaVar.D();
                yuaVar.i(str3, str4);
                return;
            case 7:
                int i8 = this.b;
                Context context = (Context) this.c;
                ule uleVar = (ule) this.d;
                voc vocVar = (voc) this.e;
                v4b v4bVar = new v4b(context, i8, t9f.h(i8).e(), uleVar, null);
                v4bVar.m2(vocVar, null);
                v4bVar.show();
                return;
            case 8:
                fdb fdbVar = (fdb) this.c;
                fdbVar.m((Bitmap) this.d, this.b, fdbVar.a0, fdbVar.b0, (fk8) this.e);
                return;
            case 9:
                pfb pfbVar = (pfb) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                okd okdVar = (okd) this.d;
                int i9 = this.b;
                AbstractSet abstractSet = pfbVar.k;
                int i10 = pfbVar.f;
                AbstractSet abstractSet2 = pfbVar.l;
                pfbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = pfbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j = pfbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(xfb.k0(arrayList4));
                y69.r("}", sb);
                ArrayList arrayList5 = pfbVar.g;
                arrayList5.clear();
                arrayList5.addAll(okdVar.pinned_to_top);
                int i11 = pfbVar.c;
                mk7.w1(i11).o4(okdVar.users, false);
                mk7.w1(i11).h4(okdVar.chats, false);
                cn7.c0(i11).s1(okdVar.users, okdVar.chats, true, true);
                pfbVar.u = false;
                pfbVar.s = okdVar.count;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    pfbVar.t((dc7) arrayList4.get(i12), false);
                }
                boolean z2 = abstractSet2.size() >= pfbVar.s;
                pfbVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            pfbVar.u(intValue, false);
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
                    int n = pfbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i9 && intValue3 <= n) {
                            it3.remove();
                            pfbVar.u(intValue3, false);
                        }
                    }
                }
                pfbVar.d(true);
                if (pfbVar.r) {
                    HashMap hashMap2 = pfb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        pfb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i11), Integer.valueOf(b3), Long.valueOf(j), Integer.valueOf(i10))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    pfbVar.w();
                }
                pfbVar.x();
                return;
            case 10:
                ((uhb) this.c).m(this.b, (mhb) this.d, (cl2) this.e, null);
                return;
            case 11:
                mpb mpbVar = (mpb) this.c;
                String[] strArr = (String[]) this.d;
                String str5 = (String) this.e;
                int i14 = this.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i15 = mpbVar.a;
                zz6.e0(i15).X(strArr, str5, true, new wh(mpbVar, str5, i14, hashSet, arrayList7), apa.D && t9f.h(i15).p());
                return;
            case 12:
                mpb mpbVar2 = (mpb) this.c;
                int i16 = this.b;
                String str6 = (String) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (i16 == mpbVar2.O) {
                    mpbVar2.N = str6;
                    mpbVar2.M = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        mpbVar2.y = true;
                        mpbVar2.f();
                        return;
                    }
                    mpbVar2.y = false;
                    mpbVar2.w = false;
                    mpbVar2.b();
                    c3b c3bVar = mpbVar2.d;
                    if (c3bVar != null) {
                        c3bVar.setVisibility(0);
                        mpbVar2.d.invalidate();
                    }
                    mpbVar2.x = arrayList8;
                    n82 n82Var = mpbVar2.f;
                    if (n82Var != null) {
                        n82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i17 = this.b;
                b1 b1Var = (b1) this.c;
                SparseIntArray sparseIntArray = (SparseIntArray) this.d;
                pj7 pj7Var = (pj7) this.e;
                if (i17 != yle.om) {
                    b1Var.run();
                    return;
                } else {
                    yle.cm = sparseIntArray;
                    pj7Var.run();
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
                zoe zoeVar = (zoe) this.c;
                hg2 hg2Var = (hg2) this.d;
                int i19 = this.b;
                Bitmap bitmap = (Bitmap) this.e;
                Drawable drawable = hg2Var.b;
                if (drawable instanceof bp7) {
                    bp7 bp7Var = (bp7) drawable;
                    bp7Var.v(i19, zoe.f(bitmap));
                    bp7Var.w(zoeVar.P);
                    zoeVar.invalidate();
                    return;
                }
                return;
            case 16:
                pre preVar = (pre) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                int i20 = this.b;
                yv1 yv1Var = (yv1) this.e;
                int i21 = 0;
                while (i21 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i21).id == i20) {
                        tL_messageMediaToDo.todo.list.remove(i21);
                        i21--;
                    }
                    i21++;
                }
                int i22 = 0;
                while (i22 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i22).id == i20) {
                        tL_messageMediaToDo.completions.remove(i22);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i22--;
                    }
                    i22++;
                }
                preVar.K.k.media = tL_messageMediaToDo;
                yv1Var.getSendMessagesHelper().s(preVar.K, null, null, null, null, null, null, null, false, false, null);
                yv1Var.be(false);
                preVar.b(false);
                return;
            case 17:
                tha thaVar = (tha) this.c;
                int i23 = this.b;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) thaVar.f;
                ArrayList arrayList14 = (ArrayList) thaVar.e;
                if (i23 == thaVar.d) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    thaVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    h64 h64Var = ((eve) thaVar.n).r;
                    if (isEmpty) {
                        h64Var.setVisibility(0);
                        return;
                    } else {
                        h64Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 18:
                x3f x3fVar = (x3f) this.c;
                String str7 = (String) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                int i24 = this.b;
                x3fVar.M.remove(str7);
                synchronized (x3fVar) {
                    hashSet2.remove(Integer.valueOf(i24));
                }
                return;
            case 19:
                a4f a4fVar = (a4f) this.c;
                int i25 = this.b;
                String str8 = (String) this.d;
                y3f y3fVar = (y3f) this.e;
                if (i25 != qi6.v(str8)) {
                    if (str8 != null) {
                        mk7.g1().edit().putInt("ltr_variant_".concat(str8), i25).apply();
                    }
                    a4fVar.getMessagesController().o4.K();
                    y3fVar.e();
                }
                if (str8.equals(LocalTranslate.i(h2f.E0()))) {
                    return;
                }
                a4fVar.l0(str8);
                return;
            case 20:
                dc0 dc0Var = (dc0) this.c;
                vc0 vc0Var = (vc0) this.d;
                int i26 = this.b;
                Runnable runnable = (Runnable) this.e;
                a2a a2aVar = (a2a) dc0Var.f;
                try {
                    try {
                        a2a a2aVar2 = (a2a) dc0Var.c;
                        Objects.requireNonNull(a2aVar2);
                        a2aVar.i(new k9f(a2aVar2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) dc0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            a2aVar.i(new tg((Object) dc0Var, (Object) vc0Var, i26, (byte) 20));
                        } else {
                            dc0Var.a(vc0Var, i26);
                        }
                    } catch (erb unused) {
                        ((cl2) dc0Var.d).I(vc0Var, i26 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                int i27 = this.b;
                String str9 = (String) this.d;
                k2d k2dVar = (k2d) this.e;
                zArr[0] = true;
                zaf.g().edit().putBoolean(zaf.d(i27, str9).concat("_accepted"), true).apply();
                zaf.h(i27, str9, k2dVar.id);
                return;
        }
    }

    public /* synthetic */ xma(bh9 bh9Var, int i, ArrayList arrayList, Serializable serializable, byte b) {
        this.a = b;
        this.c = bh9Var;
        this.b = i;
        this.e = arrayList;
        this.d = serializable;
    }

    public /* synthetic */ xma(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ xma(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ xma(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ xma(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
