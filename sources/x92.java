// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        t36 t36Var = (t36) this.b;
        oy8 oy8Var = (oy8) this.c;
        synchronized (t36Var) {
            if (t36Var.b == null) {
                t36Var.a.add(oy8Var);
            } else {
                t36Var.b.add(oy8Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        he3 he3Var;
        byte b = 8;
        switch (this.a) {
            case 0:
                ba2 ba2Var = (ba2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof zld) {
                    zld zldVar = (zld) tLObject;
                    ba2Var.getMessagesController().h4(zldVar.chats, false);
                    ArrayList<jlb> arrayList = zldVar.chats;
                    ba2Var.w = arrayList;
                    Iterator<jlb> it = arrayList.iterator();
                    while (it.hasNext()) {
                        jlb next = it.next();
                        if (lc2.c0(next) || lc2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                ba2Var.x = false;
                ba2Var.y = true;
                ba2Var.m0();
                return;
            case 1:
                k92 k92Var = (k92) this.b;
                xx5 xx5Var = (xx5) this.c;
                ((ba2) ((st) k92Var.H).e).S = false;
                xx5Var.run();
                return;
            case 2:
                k92 k92Var2 = (k92) this.b;
                wx5 wx5Var = (wx5) this.c;
                ((ba2) ((st) k92Var2.H).e).T = false;
                wx5Var.run();
                return;
            case 3:
                k92 k92Var3 = (k92) this.b;
                Runnable runnable = (Runnable) this.c;
                ba2 ba2Var2 = (ba2) ((st) k92Var3.H).e;
                ba2Var2.S = false;
                ba2Var2.T = false;
                runnable.run();
                return;
            case 4:
                k92 k92Var4 = (k92) this.b;
                ((jlb) this.c).join_request = true;
                k92Var4.h = true;
                k92Var4.c.setChecked(true);
                return;
            case 5:
                nb2 nb2Var = (nb2) this.b;
                n57 n57Var = (n57) this.c;
                if (nb2Var.W5 == n57Var && nb2Var.J8 && nb2Var.Eb != null) {
                    if (((fh8) kh8.b.get(Long.valueOf(n57Var.I0().id))) == null) {
                        nb2Var.Eb.h1(nb2Var, false);
                        return;
                    }
                    nb2Var.O8 = nb2Var.N8;
                    nb2Var.M8 = true;
                    nb2Var.Eb.U1(nb2Var, false);
                    return;
                }
                return;
            case 6:
                ((nb2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((nb2) this.b).post(new va2((nb2) this.c, b));
                return;
            case 8:
                ((ku1) ((sq) this.b).a).getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((be2) ((xy6) this.b).c).H0((ArrayList) this.c);
                return;
            case 10:
                ((be2) ((yg2) this.b).c).H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((bvb) this.c);
                return;
            case 12:
                ((yg2) this.b).onError((bvb) this.c);
                return;
            case 13:
                le2 le2Var = (le2) this.b;
                yg2 yg2Var = (yg2) this.c;
                ke2 ke2Var = le2Var.f;
                ke2Var.b = System.currentTimeMillis();
                ke2Var.c = true;
                yg2Var.onComplete(null);
                return;
            case 14:
                tu0 tu0Var = (tu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                tu0Var.a(bitmap != null ? new b4g(bitmap, 0, null) : null);
                return;
            case 15:
                ((nf2) this.b).getMessagesController().h3(0, ((k8d) this.c).chats.get(0).id, true);
                return;
            case 16:
                ef2 ef2Var = (ef2) this.b;
                w8d w8dVar = (w8d) this.c;
                nf2 nf2Var = ef2Var.a;
                if (d41.a(nf2Var)) {
                    d41.C(w8dVar.first_name, nf2Var).j();
                    return;
                }
                return;
            case 17:
                rf2 rf2Var = (rf2) this.b;
                ff7 ff7Var = (ff7) this.c;
                y41.a(rf2Var.a).b();
                ff7Var.run();
                rf2Var.dismiss();
                return;
            case 18:
                ((ag2) this.b).i0((TLObject) this.c);
                return;
            case 19:
                oi2 oi2Var = (oi2) this.b;
                View view = (View) this.c;
                ni2 ni2Var = (ni2) oi2Var.d;
                if ((oi2Var.a & 2) != 0) {
                    boolean I1 = ni2Var.I1(view, oi2Var.b, oi2Var.c);
                    int i = oi2Var.a;
                    if (!I1) {
                        oi2Var.a = i | 8;
                        return;
                    }
                    oi2Var.a = i & (-3);
                    oi2Var.e = null;
                    view.performHapticFeedback(0);
                    oi2Var.a = (oi2Var.a | 4) & (-11);
                    oi2Var.e = null;
                    return;
                }
                return;
            case 20:
                ((lo2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                vn2 vn2Var = (vn2) this.b;
                pn2 pn2Var = (pn2) this.c;
                vn2Var.getClass();
                vn2Var.presentFragment(ku1.ra(pn2Var.b.id));
                return;
            case 22:
                ((jo2) this.b).s1.presentFragment(ku1.ra(((pn2) this.c).b.id));
                return;
            case 23:
                mx7 mx7Var = (mx7) this.b;
                oy8 oy8Var = (oy8) this.c;
                if (mx7Var.b != mx7.d) {
                    fce.b("provide() can be called only once.");
                    return;
                }
                synchronized (mx7Var) {
                    he3Var = mx7Var.a;
                    mx7Var.a = null;
                    mx7Var.b = oy8Var;
                }
                he3Var.i(oy8Var);
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((k8d) this.c);
                return;
            case 26:
                ((qg2) this.b).o((is2) this.c);
                return;
            case 27:
                ((wu2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                wu2 wu2Var = (wu2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    w8d w8dVar2 = (w8d) entry.getKey();
                    ppb ppbVar = (ppb) entry.getValue();
                    w8dVar2.contact = true;
                    wu2Var.i0.add(ppbVar);
                    wu2Var.j0.put(Long.valueOf(w8dVar2.id), ppbVar);
                }
                wu2Var.d(true);
                jq7 notificationCenter = wu2Var.getNotificationCenter();
                int i2 = rd7.A5;
                notificationCenter.k(2, 1);
                wu2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                wu2 wu2Var2 = (wu2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (wu2Var2.s) {
                    return;
                }
                wu2Var2.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = wu2Var2.H();
                HashMap hashMap2 = new HashMap();
                Iterator it2 = H.entrySet().iterator();
                while (it2.hasNext()) {
                    tu2 tu2Var = (tu2) ((Map.Entry) it2.next()).getValue();
                    for (int i3 = 0; i3 < tu2Var.g.size(); i3++) {
                        hashMap2.put((String) tu2Var.g.get(i3), tu2Var.b);
                    }
                }
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    tu2 tu2Var2 = (tu2) sparseArray.valueAt(i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= tu2Var2.g.size()) {
                            break;
                        }
                        String str = (String) hashMap2.get((String) tu2Var2.g.get(i5));
                        if (str != null) {
                            tu2Var2.b = str;
                            hashMap.put(str, tu2Var2);
                        } else {
                            i5++;
                        }
                    }
                }
                if (i21.a) {
                    xc4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                wu2Var2.getMessagesStorage().f1(hashMap, true, false);
                return;
        }
    }
}
