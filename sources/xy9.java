// default package

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xy9(Object obj, byte b) {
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
                ((iz9) obj).f.setVisibility(8);
                break;
            case 1:
                ((hk3) obj).q();
                break;
            case 2:
                p0a p0aVar = (p0a) obj;
                ArrayList arrayList = p0aVar.f;
                if (!arrayList.isEmpty()) {
                    p0aVar.getMessagesController().Y3(arrayList, null, null, false, 0);
                    arrayList.clear();
                    break;
                }
                break;
            case 3:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((gg8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 4:
                d1a d1aVar = (d1a) ((dr8) obj).b;
                d1aVar.R = true;
                d1aVar.O.invalidate();
                break;
            case 5:
                ((g1a) obj).k();
                break;
            case 6:
                bd2 bd2Var = ((q1a) obj).n;
                if (bd2Var != null) {
                    bd2Var.invalidate();
                    break;
                }
                break;
            case 7:
                v1a v1aVar = (v1a) obj;
                v1aVar.q = false;
                v1aVar.b.run();
                break;
            case 8:
                hm.P3(((x2a) obj).c, true, true);
                break;
            case 9:
                ncc nccVar = ((u4a) obj).d2;
                if (nccVar != null) {
                    nccVar.O(true);
                    break;
                }
                break;
            case 10:
                ((n4a) obj).a();
                break;
            case 11:
                ((n5a) obj).f();
                break;
            case 12:
                new jn8(((n6a) obj).d.L.f, 14, false).show();
                break;
            case 13:
                int i2 = r6a.c0;
                new jn8(((r6a) obj).L.f, 14, false).show();
                break;
            case 14:
                hm.E3(((z6a) obj).m1);
                break;
            case 15:
                hm.c3((i8a) obj);
                break;
            case 16:
                ((a7b) obj).a(null);
                break;
            case 17:
                jaa jaaVar = (jaa) obj;
                jaaVar.getNotificationCenter().a(jaaVar, op7.U1);
                jaaVar.getNotificationCenter().a(jaaVar, op7.W1);
                jaaVar.getNotificationCenter().a(jaaVar, op7.V1);
                jaaVar.getNotificationCenter().a(jaaVar, op7.a2);
                jaaVar.getNotificationCenter().a(jaaVar, op7.b2);
                jaaVar.getNotificationCenter().a(jaaVar, op7.c2);
                jaaVar.getNotificationCenter().a(jaaVar, op7.S1);
                jaaVar.getNotificationCenter().a(jaaVar, op7.R1);
                jaaVar.getNotificationCenter().a(jaaVar, op7.Y1);
                jaaVar.getNotificationCenter().a(jaaVar, op7.Z1);
                break;
            case 18:
                eq eqVar = (eq) obj;
                faa faaVar = (faa) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    faaVar.O(location);
                } else {
                    faaVar.L();
                }
                eqVar.c();
                break;
            case 19:
                ((SessionsActivity) obj).m0();
                break;
            case 20:
                ((jga) obj).b.X0(1);
                break;
            case 21:
                ((ex3) obj).setVisibility(8);
                break;
            case 22:
                mha mhaVar = (mha) obj;
                ex3[] ex3VarArr = mhaVar.a;
                if (mhaVar.b != 1) {
                    for (ex3 ex3Var : ex3VarArr) {
                        yoa yoaVar = (yoa) ex3Var.e;
                        yoaVar.setAlpha(1.0f);
                        yoaVar.setScaleX(1.0f);
                        yoaVar.setScaleY(1.0f);
                        ((yoa) ex3Var.f).setAlpha(0.0f);
                    }
                    mhaVar.F = false;
                    hm.d3(mhaVar.H, 4000L);
                    break;
                } else {
                    mhaVar.F = !mhaVar.F;
                    int length = ex3VarArr.length;
                    while (i < length) {
                        ex3 ex3Var2 = ex3VarArr[i];
                        yoa yoaVar2 = (yoa) ex3Var2.e;
                        yoa yoaVar3 = (yoa) ex3Var2.f;
                        yoaVar2.setPivotX(0.0f);
                        yoaVar3.setPivotX(0.0f);
                        boolean z = mhaVar.F;
                        yoa yoaVar4 = (yoa) ex3Var2.e;
                        if (z) {
                            yoaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                            yoaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else {
                            yoaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                            yoaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        }
                        i++;
                    }
                    hm.d3(mhaVar.H, 4000L);
                    break;
                }
            case 23:
                zla zlaVar = ((wia) obj).H;
                if (zlaVar.F1) {
                    zlaVar.l1(false);
                    break;
                }
                break;
            case 24:
                ((eka) obj).a.z1(false);
                break;
            case 25:
                e eVar = ((lka) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    break;
                }
                break;
            case 26:
                ((xy9) obj).run();
                break;
            case 27:
                kla klaVar = (kla) obj;
                ArrayList arrayList2 = klaVar.f;
                if (klaVar.h) {
                    klaVar.h = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        if (((fw9) arrayList2.get(i)).b) {
                            arrayList3.add(Long.valueOf(((fw9) arrayList2.get(i)).a));
                        }
                        i++;
                    }
                    gw9 G1 = klaVar.y.y1.getMessagesController().G1();
                    ArrayList d = gw9.d(G1.j);
                    int i3 = G1.a;
                    if (arrayList3.size() <= (aec.h(i3).p() ? ye7.t1(i3).m4.q2.f() : ye7.t1(i3).m4.p2.f()) && !gw9.j(d, arrayList3)) {
                        G1.o(arrayList3);
                        break;
                    }
                }
                break;
            case 28:
                ((lla) obj).F();
                break;
            default:
                ((dma) obj).h();
                break;
        }
    }
}
