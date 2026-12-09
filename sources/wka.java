// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.Serializable;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wka(keb kebVar, ArrayList arrayList, TL_stories.TL_stories_stories tL_stories_stories, int i) {
        this.a = (byte) 8;
        this.c = kebVar;
        this.e = arrayList;
        this.d = tL_stories_stories;
        this.b = i;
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
                zka zkaVar = (zka) obj3;
                uka ukaVar = (uka) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = zkaVar.c;
                boolean z = ukaVar != null;
                zkaVar.d = z;
                if (!z || i2 < 0 || i2 >= arrayList2.size()) {
                    zkaVar.i = arrayList;
                } else {
                    zkaVar.a++;
                    ((yka) arrayList2.get(i2)).c++;
                    zkaVar.g.edit().putInt(op9.k(i2, "score"), ((yka) arrayList2.get(i2)).c).putInt("scoreall", zkaVar.a).apply();
                    zkaVar.i = null;
                }
                zkaVar.e.a(ukaVar);
                return;
            case 1:
                vma vmaVar = (vma) obj3;
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                HashMap hashMap = vmaVar.w;
                if (i2 != vmaVar.E) {
                    return;
                }
                vmaVar.y = 0;
                if (tLObject instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject;
                    xi7.s1(vmaVar.c).k4(webpagepreview.users, false);
                    xi7.s1(vmaVar.c).d4(webpagepreview.chats, false);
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
                            vmaVar.x = webPage;
                            vma.a(vmaVar.a[0], webPage, str);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            vmaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            vmaVar.x = null;
                            if (vmaVar.b != 0) {
                                vmaVar.b = (byte) 0;
                                uma umaVar = vmaVar.I;
                                if (umaVar != null) {
                                    ((hj3) umaVar).h(0);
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
            case 2:
                dk.c0(i2, (TLRPC.TL_error) obj2, ((kra) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 3:
                ((kra) obj3).R0((pa7) obj2, (View) obj, i2, false);
                return;
            case 4:
                ((kra) obj3).F0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 5:
                gqa gqaVar = (gqa) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                String str2 = (String) obj2;
                kra kraVar = gqaVar.w;
                if (gqaVar.h != 0) {
                    if (i2 == gqaVar.n) {
                        int b2 = gqaVar.b();
                        gqaVar.f = arrayList3;
                        gqaVar.s--;
                        int b3 = gqaVar.b();
                        if (gqaVar.s == 0 || b3 != 0) {
                            kraVar.E1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            eqa[] eqaVarArr = kraVar.n0;
                            if (i3 < eqaVarArr.length) {
                                eqa eqaVar = eqaVarArr[i3];
                                if (eqaVar.F == gqaVar.r) {
                                    if (gqaVar.s == 0 && b3 == 0) {
                                        eqaVar.w.d.setText(kh6.a0("NoResultFoundFor", null, 2131747836, str2));
                                        eqaVarArr[i3].w.f.setVisibility(8);
                                        eqaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        kraVar.j(eqaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                gqaVar.f();
                            }
                        }
                    }
                    gqaVar.h = 0;
                    return;
                }
                return;
            case 6:
                int i4 = this.b;
                h3b h3bVar = new h3b((Context) obj3, i4, njc.h(i4).e(), (iwb) obj2, null);
                h3bVar.i2((TL_stars.SavedStarGift) obj, null);
                h3bVar.show();
                return;
            case 7:
                wbb wbbVar = (wbb) obj3;
                wbbVar.m((Bitmap) obj2, this.b, wbbVar.U, wbbVar.V, (zh8) obj);
                return;
            case 8:
                keb kebVar = (keb) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj2;
                AbstractSet abstractSet = kebVar.k;
                int i5 = kebVar.f;
                AbstractSet abstractSet2 = kebVar.l;
                kebVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = kebVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = kebVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(reb.k0(arrayList4));
                op9.s("}", sb);
                ArrayList arrayList5 = kebVar.g;
                arrayList5.clear();
                arrayList5.addAll(tL_stories_stories.pinned_to_top);
                int i6 = kebVar.c;
                xi7.s1(i6).k4(tL_stories_stories.users, false);
                xi7.s1(i6).d4(tL_stories_stories.chats, false);
                ml7.a0(i6).o1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                kebVar.u = false;
                kebVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    kebVar.t((pa7) arrayList4.get(i7), false);
                }
                boolean z2 = abstractSet2.size() >= kebVar.s;
                kebVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            kebVar.u(intValue, false);
                        }
                    }
                } else if (i5 <= 0) {
                    if (i2 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList6 = new ArrayList(abstractSet2);
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                Integer num2 = (Integer) arrayList6.get(i8);
                                int intValue2 = num2.intValue();
                                if (!arrayList5.contains(num2)) {
                                    i2 = intValue2;
                                }
                            }
                        }
                        i2 = -1;
                    }
                    int n = kebVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i2 && intValue3 <= n) {
                            it3.remove();
                            kebVar.u(intValue3, false);
                        }
                    }
                }
                kebVar.d(true);
                if (kebVar.r) {
                    HashMap hashMap2 = keb.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        keb.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    kebVar.w();
                }
                kebVar.x();
                return;
            case 9:
                nnb nnbVar = (nnb) obj3;
                String[] strArr = (String[]) obj2;
                String str3 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i9 = nnbVar.a;
                dy6.d0(i9).W(strArr, str3, true, new yg(nnbVar, str3, this.b, hashSet, arrayList7), bna.E && njc.h(i9).p());
                return;
            case 10:
                nnb nnbVar2 = (nnb) obj3;
                String str4 = (String) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                if (i2 == nnbVar2.L) {
                    nnbVar2.K = str4;
                    nnbVar2.J = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        nnbVar2.y = true;
                        nnbVar2.f();
                        return;
                    }
                    nnbVar2.y = false;
                    nnbVar2.w = false;
                    nnbVar2.b();
                    rcb rcbVar = nnbVar2.d;
                    if (rcbVar != null) {
                        rcbVar.setVisibility(0);
                        nnbVar2.d.invalidate();
                    }
                    nnbVar2.x = arrayList8;
                    a40 a40Var = nnbVar2.f;
                    if (a40Var != null) {
                        a40Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                nh7 nh7Var = (nh7) obj;
                if (i2 != nwb.um) {
                    c1Var.run();
                    return;
                } else {
                    nwb.im = sparseIntArray;
                    nh7Var.run();
                    return;
                }
            case 12:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList9 = (ArrayList) obj;
                ArrayList arrayList10 = (ArrayList) obj2;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.i1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.o1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.v1 = editorAlert.y0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    boolean z3 = !d0Var.e.isEmpty() && arrayList9.isEmpty();
                    r5 = (d0Var.e.isEmpty() && arrayList9.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z3) {
                        editorAlert.v1 = editorAlert.y0();
                    }
                    d0Var.e = arrayList9;
                    d0Var.f = arrayList10;
                    d0Var.f();
                    if (r5 == 0 && !z3 && (i = editorAlert.v1) > 0) {
                        editorAlert.m1.g1(0, -i);
                        editorAlert.v1 = -1000;
                    }
                    editorAlert.k1.c();
                    return;
                }
                return;
            case 13:
                ozb ozbVar = (ozb) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((mg2) obj2).b;
                if (drawable instanceof kn7) {
                    kn7 kn7Var = (kn7) drawable;
                    kn7Var.u(i2, ozb.f(bitmap));
                    kn7Var.v(ozbVar.M);
                    ozbVar.invalidate();
                    return;
                }
                return;
            case 14:
                z1c z1cVar = (z1c) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                kw1 kw1Var = (kw1) obj;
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
                z1cVar.H.k.media = tL_messageMediaToDo;
                kw1Var.getSendMessagesHelper().s(z1cVar.H, null, null, null, null, null, null, null, false, false, null);
                kw1Var.Id(false);
                z1cVar.b(false);
                return;
            case 15:
                o5c o5cVar = (o5c) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                ArrayList arrayList12 = (ArrayList) obj2;
                ArrayList arrayList13 = o5cVar.d;
                ArrayList arrayList14 = o5cVar.c;
                if (i2 == o5cVar.f) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    o5cVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    n54 n54Var = o5cVar.h.r;
                    if (isEmpty) {
                        n54Var.setVisibility(0);
                        return;
                    } else {
                        n54Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                jb0 jb0Var = (jb0) obj3;
                bc0 bc0Var = (bc0) obj2;
                Runnable runnable = (Runnable) obj;
                a0a a0aVar = (a0a) jb0Var.f;
                try {
                    try {
                        a0a a0aVar2 = (a0a) jb0Var.c;
                        Objects.requireNonNull(a0aVar2);
                        a0aVar.f(new djc(a0aVar2, r5));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) jb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            a0aVar.f(new wf((Object) jb0Var, (Object) bc0Var, i2, (byte) 20));
                        } else {
                            jb0Var.a(bc0Var, i2);
                        }
                    } catch (epb unused) {
                        ((xo3) jb0Var.d).E(bc0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ wka(gf9 gf9Var, int i, ArrayList arrayList, Serializable serializable, byte b) {
        this.a = b;
        this.c = gf9Var;
        this.b = i;
        this.e = arrayList;
        this.d = serializable;
    }

    public /* synthetic */ wka(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ wka(FrameLayout frameLayout, int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
        this.d = obj;
        this.e = obj2;
    }

    public /* synthetic */ wka(FrameLayout frameLayout, Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.d = obj;
        this.e = obj2;
        this.b = i;
    }

    public /* synthetic */ wka(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }
}
