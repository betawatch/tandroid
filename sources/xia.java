// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yia) obj).a();
                return;
            case 1:
                ((aka) obj).f();
                return;
            case 2:
                new w09(((ala) obj).d.O.f, 14, false).show();
                return;
            case 3:
                int i2 = ela.f0;
                new w09(((ela) obj).O.f, 14, false).show();
                return;
            case 4:
                an.J3(((mla) obj).l1);
                return;
            case 5:
                an.h3((zma) obj);
                return;
            case 6:
                ((omb) obj).a(null);
                return;
            case 7:
                xoa xoaVar = (xoa) obj;
                xoaVar.getNotificationCenter().a(xoaVar, q28.W1);
                xoaVar.getNotificationCenter().a(xoaVar, q28.Y1);
                xoaVar.getNotificationCenter().a(xoaVar, q28.X1);
                xoaVar.getNotificationCenter().a(xoaVar, q28.c2);
                xoaVar.getNotificationCenter().a(xoaVar, q28.d2);
                xoaVar.getNotificationCenter().a(xoaVar, q28.e2);
                xoaVar.getNotificationCenter().a(xoaVar, q28.U1);
                xoaVar.getNotificationCenter().a(xoaVar, q28.T1);
                xoaVar.getNotificationCenter().a(xoaVar, q28.a2);
                xoaVar.getNotificationCenter().a(xoaVar, q28.b2);
                return;
            case 8:
                dr drVar = (dr) obj;
                toa toaVar = (toa) drVar.a;
                Location location = (Location) drVar.f;
                if (location != null) {
                    toaVar.F1(location);
                } else {
                    toaVar.p1();
                }
                drVar.c();
                return;
            case 9:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((ppa) obj).i(createBitmap);
                return;
            case 10:
                ((npa) obj).a();
                return;
            case 11:
                opa opaVar = (opa) obj;
                try {
                    if (opaVar.d.v) {
                        return;
                    }
                    opaVar.d.h();
                    opaVar.c += opaVar.d.x;
                    opaVar.d.n.release();
                    ppa ppaVar = opaVar.d;
                    ppaVar.l = false;
                    int i3 = ppaVar.m + 1;
                    ppaVar.m = i3;
                    up9 up9Var = ppaVar.a;
                    if (i3 == up9Var.d) {
                        ppaVar.m = 0;
                        ppaVar.r++;
                    } else {
                        i = i3;
                    }
                    k14 k14Var = (k14) up9Var.get(i);
                    ppa ppaVar2 = opaVar.d;
                    ts4 ts4Var = ppaVar2.c;
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    ppa ppaVar3 = opaVar.d;
                    ppaVar2.n = ts4Var.l(k14Var, myLooper, ppaVar3, ppaVar3.d);
                    opaVar.d.n.start();
                    return;
                } catch (RuntimeException e) {
                    opaVar.d.a(pe4.a(1000, e));
                    return;
                }
            case 12:
                ((SessionsActivity) obj).u0();
                return;
            case 13:
                ((hva) obj).b.S0(1);
                return;
            case 14:
                ((x24) obj).setVisibility(8);
                return;
            case 15:
                kwa kwaVar = (kwa) obj;
                x24[] x24VarArr = kwaVar.a;
                if (kwaVar.b != 1) {
                    for (x24 x24Var : x24VarArr) {
                        j4b j4bVar = (j4b) x24Var.e;
                        j4bVar.setAlpha(1.0f);
                        j4bVar.setScaleX(1.0f);
                        j4bVar.setScaleY(1.0f);
                        ((j4b) x24Var.f).setAlpha(0.0f);
                    }
                    kwaVar.I = false;
                    an.i3(kwaVar.K, 4000L);
                    return;
                }
                kwaVar.I = !kwaVar.I;
                int length = x24VarArr.length;
                while (i < length) {
                    x24 x24Var2 = x24VarArr[i];
                    j4b j4bVar2 = (j4b) x24Var2.e;
                    j4b j4bVar3 = (j4b) x24Var2.f;
                    j4bVar2.setPivotX(0.0f);
                    j4bVar3.setPivotX(0.0f);
                    boolean z = kwaVar.I;
                    j4b j4bVar4 = (j4b) x24Var2.e;
                    if (z) {
                        j4bVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        j4bVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        j4bVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        j4bVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                an.i3(kwaVar.K, 4000L);
                return;
            case 16:
                t0b t0bVar = ((uxa) obj).L;
                if (t0bVar.r1) {
                    t0bVar.r1(false);
                    return;
                }
                return;
            case 17:
                ((aza) obj).a.D1(false);
                return;
            case 18:
                e eVar = ((gza) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 19:
                ((xia) obj).run();
                return;
            case 20:
                e0b e0bVar = (e0b) obj;
                ArrayList arrayList = e0bVar.f;
                if (e0bVar.h) {
                    e0bVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((iaa) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((iaa) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    jaa J1 = e0bVar.y.k1.getMessagesController().J1();
                    ArrayList d = jaa.d(J1.j);
                    int i4 = J1.a;
                    if (arrayList2.size() > (aee.h(i4).p() ? wp7.w1(i4).r4.y2.f() : wp7.w1(i4).r4.x2.f()) || jaa.j(d, arrayList2)) {
                        return;
                    }
                    J1.o(arrayList2);
                    return;
                }
                return;
            case 21:
                ((f0b) obj).F();
                return;
            case 22:
                ((w0b) obj).i();
                return;
            case 23:
                sg8 sg8Var = (sg8) obj;
                synchronized (((ArrayDeque) sg8Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) sg8Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) sg8Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 24:
                fl2 fl2Var = (fl2) obj;
                ((l4b) fl2Var.c).d.a(fl2Var.b);
                return;
            case 25:
                ((c5b) obj).E();
                return;
            case 26:
                ((z6b) obj).f();
                return;
            case 27:
                ((j9b) obj).onBackPressed();
                return;
            case 28:
                jve jveVar = (jve) obj;
                gye gyeVar = jveVar.c.s0;
                if (gyeVar != null) {
                    TL_wallet.nftItem nftitem = jveVar.b;
                    if (gyeVar.B()) {
                        gyeVar.e0(gyeVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            default:
                kve kveVar = (kve) obj;
                gye gyeVar2 = kveVar.b.s0;
                if (gyeVar2 != null) {
                    gyeVar2.d0(kveVar.a);
                    return;
                }
                return;
        }
    }
}
