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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xla(rmb rmbVar, int i, String str, ArrayList arrayList) {
        this.a = (byte) 9;
        this.c = rmbVar;
        this.b = i;
        this.e = str;
        this.d = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:230:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04a1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                zla zlaVar = (zla) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = zlaVar.w;
                if (i2 != zlaVar.E) {
                    return;
                }
                zlaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    qh7.s1(zlaVar.c).k4(webpagepreview.users, false);
                    qh7.s1(zlaVar.c).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, webPage);
                            zlaVar.x = webPage;
                            zla.a(zlaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            zlaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            zlaVar.x = null;
                            if (zlaVar.b != 0) {
                                zlaVar.b = (byte) 0;
                                yla ylaVar = zlaVar.I;
                                if (ylaVar != null) {
                                    ((cj3) ylaVar).g(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                webPage = null;
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                }
            case 1:
                xj.c0(i2, (TLRPC.TL_error) obj2, ((oqa) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 2:
                ((oqa) obj3).R0((k97) obj2, (View) obj, i2, false);
                return;
            case 3:
                ((oqa) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 4:
                kpa kpaVar = (kpa) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str2 = (String) obj;
                oqa oqaVar = kpaVar.w;
                if (kpaVar.h != 0) {
                    if (i2 == kpaVar.n) {
                        int b2 = kpaVar.b();
                        kpaVar.f = arrayList;
                        kpaVar.s--;
                        int b3 = kpaVar.b();
                        if (kpaVar.s == 0 || b3 != 0) {
                            oqaVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            jpa[] jpaVarArr = oqaVar.n0;
                            if (i3 < jpaVarArr.length) {
                                jpa jpaVar = jpaVarArr[i3];
                                if (jpaVar.F == kpaVar.r) {
                                    if (kpaVar.s == 0 && b3 == 0) {
                                        jpaVar.w.d.setText(fg6.a0("NoResultFoundFor", null, 2131747845, str2));
                                        jpaVarArr[i3].w.f.setVisibility(8);
                                        jpaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        oqaVar.j(jpaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                kpaVar.f();
                            }
                        }
                    }
                    kpaVar.h = 0;
                    return;
                }
                return;
            case 5:
                int i4 = this.b;
                m2b m2bVar = new m2b((Context) obj3, i4, uic.h(i4).e(), (nvb) obj2, null);
                m2bVar.i2((TL_stars.SavedStarGift) obj, null);
                m2bVar.show();
                return;
            case 6:
                bbb bbbVar = (bbb) obj3;
                bbbVar.m((Bitmap) obj2, this.b, bbbVar.U, bbbVar.V, (ug8) obj);
                return;
            case 7:
                odb odbVar = (odb) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = odbVar.k;
                int i5 = odbVar.f;
                AbstractSet abstractSet2 = odbVar.l;
                odbVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = odbVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = odbVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(vdb.k0(arrayList2));
                to9.s("}", sb);
                ArrayList arrayList3 = odbVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = odbVar.c;
                qh7.s1(i6).k4(tL_stories_stories.users, false);
                qh7.s1(i6).d4(tL_stories_stories.chats, false);
                gk7.a0(i6).o1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                odbVar.u = false;
                odbVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    odbVar.t((k97) arrayList2.get(i7), false);
                }
                boolean z = abstractSet2.size() >= odbVar.s;
                odbVar.r = z;
                if (z) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            odbVar.u(intValue, false);
                        }
                    }
                } else if (i5 <= 0) {
                    if (i2 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList(abstractSet2);
                            for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                                Integer num2 = (Integer) arrayList4.get(i8);
                                int intValue2 = num2.intValue();
                                if (!arrayList3.contains(num2)) {
                                    i2 = intValue2;
                                }
                            }
                        }
                        i2 = -1;
                    }
                    int n = odbVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            odbVar.u(intValue3, false);
                        }
                    }
                }
                odbVar.d(true);
                if (odbVar.r) {
                    HashMap hashMap2 = odb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        odb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    odbVar.w();
                }
                odbVar.x();
                return;
            case 8:
                rmb rmbVar = (rmb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = rmbVar.a;
                yw6.d0(i9).W(strArr, str3, true, new sg(rmbVar, str3, this.b, hashSet, arrayList5), fma.E && uic.h(i9).p());
                return;
            case 9:
                rmb rmbVar2 = (rmb) obj3;
                String str4 = (String) obj;
                ArrayList arrayList6 = (ArrayList) obj2;
                if (i2 == rmbVar2.L) {
                    rmbVar2.K = str4;
                    rmbVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (arrayList6.isEmpty()) {
                        rmbVar2.y = true;
                        rmbVar2.f();
                        return;
                    }
                    rmbVar2.y = false;
                    rmbVar2.w = false;
                    rmbVar2.b();
                    zfb zfbVar = rmbVar2.d;
                    if (zfbVar != null) {
                        zfbVar.setVisibility(0);
                        rmbVar2.d.invalidate();
                    }
                    rmbVar2.x = arrayList6;
                    v30 v30Var = rmbVar2.f;
                    if (v30Var != null) {
                        v30Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                hg7 hg7Var = (hg7) obj;
                if (i2 != svb.um) {
                    c1Var.run();
                    return;
                } else {
                    svb.im = sparseIntArray;
                    hg7Var.run();
                    return;
                }
            case 11:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.y0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    boolean z2 = !d0Var.e.isEmpty() && arrayList7.isEmpty();
                    r5 = (d0Var.e.isEmpty() && arrayList7.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z2) {
                        editorAlert.v1 = editorAlert.y0();
                    }
                    d0Var.e = arrayList7;
                    d0Var.f = arrayList8;
                    d0Var.f();
                    if (r5 == 0 && !z2 && (i = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 12:
                uyb uybVar = (uyb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((ig2) obj2).b;
                if (drawable instanceof em7) {
                    em7 em7Var = (em7) drawable;
                    em7Var.u(i2, uyb.f(bitmap));
                    em7Var.v(uybVar.M);
                    uybVar.invalidate();
                    return;
                }
                return;
            case 13:
                f1c f1cVar = (f1c) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                gw1 gw1Var = (gw1) obj;
                int i10 = 0;
                while (i10 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i10).id == i2) {
                        tL_messageMediaToDo.todo.list.remove(i10);
                        i10--;
                    }
                    i10++;
                }
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i11).id == i2) {
                        tL_messageMediaToDo.completions.remove(i11);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i11--;
                    }
                    i11++;
                }
                f1cVar.H.k.media = tL_messageMediaToDo;
                gw1Var.getSendMessagesHelper().s(f1cVar.H, null, null, null, null, null, null, null, false, false, null);
                gw1Var.Id(false);
                f1cVar.b(false);
                return;
            case 14:
                u4c u4cVar = (u4c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = u4cVar.d;
                ArrayList arrayList12 = u4cVar.c;
                if (i2 == u4cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    u4cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    j54 j54Var = u4cVar.h.r;
                    if (isEmpty) {
                        j54Var.setVisibility(0);
                        return;
                    } else {
                        j54Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                eb0 eb0Var = (eb0) obj3;
                wb0 wb0Var = (wb0) obj2;
                Runnable runnable = (Runnable) obj;
                fz9 fz9Var = (fz9) eb0Var.f;
                try {
                    try {
                        fz9 fz9Var2 = (fz9) eb0Var.c;
                        Objects.requireNonNull(fz9Var2);
                        fz9Var.f(new kic(fz9Var2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) eb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            fz9Var.f(new qf((Object) eb0Var, (Object) wb0Var, i2, (byte) 20));
                        } else {
                            eb0Var.a(wb0Var, i2);
                        }
                    } catch (iob unused) {
                        ((uo3) eb0Var.d).E(wb0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ xla(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ xla(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ xla(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ xla(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
