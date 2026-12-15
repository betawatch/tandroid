// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zrb(kbc kbcVar, ArrayList arrayList, vc vcVar) {
        this.a = (byte) 15;
        this.b = kbcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kf9 kf9Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((sm3) obj2).a((TLRPC.Chat) obj);
                break;
            case 1:
                uxb uxbVar = (uxb) obj2;
                uxbVar.b((File) obj, uxbVar.i0);
                bm.f3(new ap4(uxbVar, b2));
                break;
            case 2:
                ThemeActivity themeActivity = (ThemeActivity) obj2;
                String str = (String) obj;
                vxb.w = str;
                if (str == null) {
                    vxb.w = String.format("(%.06f, %.06f)", Double.valueOf(vxb.x), Double.valueOf(vxb.y));
                }
                vxb.u1();
                ag9 ag9Var = themeActivity.b;
                if (ag9Var != null && (kf9Var = (kf9) ag9Var.M(themeActivity.Z)) != null) {
                    View view = kf9Var.a;
                    if (view instanceof nwb) {
                        ((nwb) view).c(fi6.M0(2131753767, "AutoNightUpdateLocation"), vxb.w, false, false);
                        break;
                    }
                }
                break;
            case 3:
                ThemeActivity themeActivity2 = (ThemeActivity) obj2;
                View view2 = (View) obj;
                themeActivity2.getMessagesController().T4(true);
                if (view2 instanceof tub) {
                    ((tub) view2).setChecked(themeActivity2.getMessagesController().h5());
                    break;
                }
                break;
            case 4:
                p0c p0cVar = (p0c) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (p0cVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    p0cVar.C0.c(p0cVar.M0[0]);
                    break;
                }
                break;
            case 5:
                ((y0c) obj2).c0((TLRPC.TL_theme) obj);
                break;
            case 6:
                ((y0c) obj2).b0((String) obj);
                break;
            case 7:
                ((f) obj2).G1((uxb) obj);
                break;
            case 8:
                i2c i2cVar = (i2c) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (i2cVar.k && !i2cVar.i) {
                    i2cVar.d.add(new h2c(i2cVar, bitmap));
                    i2cVar.k = false;
                    i2cVar.n.invalidate();
                    break;
                }
                break;
            case 9:
                bm.g((String) obj);
                ((l3c) obj2).b(true);
                break;
            case 10:
                bm.g(xa7.h0(((TLRPC.TodoItem) obj).title, false));
                ((l3c) obj2).b(true);
                break;
            case 11:
                s8c s8cVar = (s8c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i = 0; i < arrayList.size(); i++) {
                    vl7 vl7Var = (vl7) arrayList.get(i);
                    long j = -vl7Var.a;
                    ro6 ro6Var = (ro6) s8cVar.b.f(j);
                    if (ro6Var != null) {
                        ro6Var.l(vl7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) s8cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList2.size()) {
                                break;
                            }
                            if ((s8cVar.getMessagesController().B2(vl7Var.a) ? ri3.n(((TLRPC.TL_forumTopic) arrayList2.get(i2)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i2)).id) == vl7Var.b) {
                                arrayList2.remove(i2);
                                s8cVar.getNotificationCenter().k(ov7.A1, Long.valueOf(-j), Long.valueOf(vl7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s8cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 12:
                Bundle bundle = new Bundle();
                s9c s9cVar = ((a9c) obj2).b;
                bundle.putLong("dialog_id", -s9cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                s9cVar.presentFragment(new b49(bundle, null));
                break;
            case 13:
                o9c o9cVar = (o9c) obj2;
                String str2 = (String) obj;
                ArrayList arrayList3 = o9cVar.f0;
                s9c s9cVar2 = o9cVar.w0;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList5 = s9cVar2.b;
                    if (i3 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        o9cVar.N();
                        if (!arrayList3.isEmpty()) {
                            o9cVar.o0 = false;
                            o9cVar.r0.b(0);
                        }
                        o9cVar.L(str2);
                        break;
                    } else {
                        if (((l9c) arrayList5.get(i3)).c != null && ((l9c) arrayList5.get(i3)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((l9c) arrayList5.get(i3)).c);
                            ((l9c) arrayList5.get(i3)).c.searchQuery = lowerCase;
                        }
                        i3++;
                    }
                }
                break;
            case 14:
                y9c y9cVar = ((u9c) obj2).b.a;
                y9cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                y9cVar.b0();
                break;
            case 15:
                kbc kbcVar = (kbc) obj2;
                ij7.s1(kbcVar.e).j4.d((ArrayList) obj, -kbcVar.f);
                break;
            case 16:
                ij7.s1(((kbc) obj2).e).e3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 17:
                sd2 sd2Var = (sd2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (sd2Var != null) {
                    sd2Var.e0(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 18:
                ov7 ov7Var = (ov7) obj2;
                qcc qccVar = (qcc) obj;
                ov7Var.n(qccVar, ov7.a2);
                ov7Var.n(qccVar, ov7.b2);
                break;
            case 19:
                qdc qdcVar = (qdc) obj2;
                TLObject tLObject = (TLObject) obj;
                rs9 rs9Var = qdcVar.o1;
                qdcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        qdcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (rs9Var != null) {
                            rs9Var.set(richMessage);
                            qdcVar.D1.D(rs9Var);
                            break;
                        }
                    }
                }
                if (qdcVar.K1) {
                    qdcVar.dismiss();
                    ov7.e().k(ov7.U4, 1, fi6.M0(2131743504, null));
                    break;
                } else {
                    c4c.x(null, 2131743504, new m41((FrameLayout) qdcVar.b, qdcVar.H0), null);
                    ldc ldcVar = qdcVar.s1.e;
                    String str3 = qdcVar.r1;
                    qdcVar.q1 = str3;
                    ldcVar.setText(qdc.F0(str3, null, null, false));
                    break;
                }
                break;
            case 20:
                it1 it1Var = (it1) obj2;
                ((o8) obj).d(true);
                eec.a(it1Var.getContext(), it1Var.d);
                break;
            case 21:
                ((afc) obj).K(((it1) obj2).b, false, false);
                break;
            case 22:
                ((TwoStepVerificationActivity) obj2).k0((TL_account.updatePasswordSettings) obj);
                break;
            case 23:
                ((TwoStepVerificationActivity) obj2).r0((TLRPC.TL_error) obj);
                break;
            case 24:
                ((TwoStepVerificationActivity) obj2).s0((byte[]) obj);
                break;
            case 25:
                ((mhc) obj2).o0((String) obj);
                break;
            case 26:
                Runnable runnable = (Runnable) obj;
                for (zm2 zm2Var : ((mhc) obj2).s.f) {
                    zm2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 27:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i4 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            case 28:
                ((zhc) obj2).E.onClick((sub) obj);
                break;
            default:
                wkc wkcVar = (wkc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                wkcVar.getClass();
                if (tLObject3 != null) {
                    wkcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    wkcVar.getNotificationCenter().k(ov7.x5, new Object[0]);
                    wkcVar.r0 = false;
                    wkcVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zrb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
