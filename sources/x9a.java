// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x9a(wza wzaVar, boolean[] zArr, zec zecVar) {
        this.a = (byte) 28;
        this.b = zArr;
        this.c = zecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        TLRPC.Chat M0;
        y57 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        byte b2 = 4;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                z9a z9aVar = (z9a) this.b;
                String str = (String) this.c;
                HashMap hashMap = z9aVar.a;
                hashMap.remove(str);
                z9aVar.o.getNotificationCenter().k(ep7.w1, z9aVar.e);
                if (hashMap.isEmpty()) {
                    z9aVar.b();
                    break;
                }
                break;
            case 1:
                oaa oaaVar = (oaa) this.b;
                cv1 cv1Var = (cv1) this.c;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    oaaVar.dismiss();
                    break;
                }
                break;
            case 2:
                ((WindowManager) this.c).removeView(((oaa) this.b).B);
                break;
            case 3:
                gea geaVar = (gea) this.b;
                gl.g((String) this.c);
                e31.b0(geaVar).k(false).j();
                break;
            case 4:
                ((gea) this.b).e0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 5:
                xga xgaVar = (xga) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    xgaVar.f2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    xgaVar.W0();
                    if (xgaVar.h2) {
                        xgaVar.G0();
                    }
                }
                xgaVar.g2 = false;
                break;
            case 6:
                nka nkaVar = (nka) this.b;
                ot8 ot8Var = (ot8) this.c;
                nkaVar.G = null;
                nkaVar.H = null;
                ot8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new zq9((Object) ot8Var, (byte) 12)).start();
                break;
            case 7:
                nza nzaVar = (nza) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                nzaVar.e = !nzaVar.e;
                runnableArr[0].run();
                nzaVar.k(true);
                break;
            case 8:
                sla slaVar = (sla) this.b;
                m8b m8bVar = (m8b) this.c;
                tia tiaVar = slaVar.c0;
                if (tiaVar != null) {
                    int i = m8bVar.a;
                    tiaVar.b.e(i, tiaVar.d.i(i));
                    break;
                }
                break;
            case 9:
                e31.b0(((eka) this.b).f.y1).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131742459, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 10:
                pka pkaVar = (pka) this.b;
                String str2 = (String) this.c;
                if (!pkaVar.w.w1[pkaVar.r].a.isEmpty() && ((b = pkaVar.r) == 1 || b == 4)) {
                    y57 y57Var = (y57) b00.g(1, pkaVar.w.w1[b].a);
                    int e1 = y57Var.e1();
                    long B0 = y57.B0(y57Var.k);
                    sla slaVar2 = pkaVar.w;
                    pkaVar.F(e1, B0, slaVar2.m1 == slaVar2.y1.getUserConfig().e() ? y57Var.P1() : 0L, str2);
                } else if (pkaVar.r == 3) {
                    sla slaVar3 = pkaVar.w;
                    pkaVar.F(0, slaVar3.m1, slaVar3.G, str2);
                }
                byte b3 = pkaVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList2 = new ArrayList(pkaVar.w.w1[pkaVar.r].a);
                    pkaVar.s++;
                    Utilities.g.c(new hp9((Object) pkaVar, (Object) str2, (Object) arrayList2, (byte) 24));
                    break;
                }
                break;
            case 11:
                pka pkaVar2 = (pka) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                sla slaVar4 = pkaVar2.w;
                boolean z = slaVar4.Y0;
                nka[] nkaVarArr = slaVar4.n0;
                if (z) {
                    pkaVar2.s--;
                    int b4 = pkaVar2.b();
                    pkaVar2.d = arrayList3;
                    int b5 = pkaVar2.b();
                    if (pkaVar2.s == 0 || b5 != 0) {
                        slaVar4.z1(false);
                    }
                    for (int i2 = 0; i2 < nkaVarArr.length; i2++) {
                        nka nkaVar2 = nkaVarArr[i2];
                        if (nkaVar2.F == pkaVar2.r) {
                            if (pkaVar2.s == 0 && b5 == 0) {
                                nkaVar2.w.d.setText(sc6.M0(2131747890, "NoResult"));
                                nkaVarArr[i2].w.f.setVisibility(8);
                                nkaVarArr[i2].w.e(false, true);
                            } else if (b4 == 0) {
                                slaVar4.i(nkaVar2.h, 0, null);
                            }
                        }
                    }
                    pkaVar2.f();
                    break;
                }
                break;
            case 12:
                ira iraVar = (ira) this.b;
                hra hraVar = (hra) this.c;
                View view = hraVar.h0;
                View view2 = iraVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    ww4 ww4Var = new ww4(iraVar.getParentActivity(), view, iraVar.getResourceProvider(), new qia(iraVar, b2));
                    ww4Var.M = gl.M(220.0f);
                    ww4Var.n = gl.M(292.0f);
                    ww4Var.L = 0;
                    ww4Var.b0 = true;
                    int v0 = pqb.v0(pqb.G6, iraVar.getResourceProvider());
                    String i0 = DictationAsr.i0(hraVar.h, hraVar.a);
                    for (String str3 : hraVar.g0) {
                        ww4Var.a(new k7(iraVar.getParentActivity(), ln3.R(str3), null, v0, str3.equals(i0)), 44, new x9a((Object) hraVar, (Object) str3, (byte) 13));
                    }
                    ww4Var.setFocusableInTouchMode(true);
                    ww4Var.setOnKeyListener(new ey1(ww4Var, (byte) 4));
                    viewGroup.addView(ww4Var, new FrameLayout.LayoutParams(-1, -1));
                    ww4Var.requestFocus();
                    ww4Var.g();
                    break;
                }
                break;
            case 13:
                hra hraVar2 = (hra) this.b;
                DictationAsr.d0(hraVar2.a, (String) this.c);
                hraVar2.e();
                break;
            case 14:
                e eVar = (e) this.b;
                new eta(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 15:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                kt5 kt5Var = (kt5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                kt5Var.a(0L);
                break;
            case 16:
                kxa kxaVar = (kxa) this.b;
                Long l = (Long) this.c;
                String str4 = (l.longValue() >= 0 || (M0 = ce7.s1(kxaVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                w21 Q = kxaVar.j().Q(R.raw.contact_check, 36, gl.T2(TextUtils.isEmpty(str4) ? sc6.M0(2131749397, null) : sc6.a0(null, null, 2131749398, str4)));
                Q.u = true;
                Q.j();
                break;
            case 17:
                kxa kxaVar2 = (kxa) this.b;
                if (((wza) this.c).e) {
                    kxaVar2.f2.setLoading(false);
                    kxaVar2.m1();
                    break;
                } else {
                    w21 Q2 = kxaVar2.j().Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 18:
                ((kxa) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 19:
                ce7.s1(((kxa) this.b).a).Y3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 20:
                kxa kxaVar3 = (kxa) this.b;
                e31.b0((cv1) this.c).L(R.raw.gift, sc6.M0(2131744745, null), gl.T2(sc6.a0(null, null, 2131744743, fg3.s(kxaVar3.S1))), sc6.M0(2131744744, null), new vta(kxaVar3, (byte) 10)).k(true);
                break;
            case 21:
                kxa kxaVar4 = (kxa) this.b;
                ((boolean[]) this.c)[0] = true;
                kxaVar4.f2.setLoading(false);
                kxaVar4.m1();
                break;
            case 22:
                kxa kxaVar5 = (kxa) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                b00.v(sc6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), kxaVar5.j(), R.raw.ic_delete, 36);
                break;
            case 23:
                ((kxa) this.b).u2((CharSequence) this.c);
                break;
            case 24:
                ((kxa) this.b).K1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 25:
                hd hdVar = (hd) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                hdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ks2.v(null, 2131743528, e31.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        ks2.v(null, 2131743527, e31.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 26:
                zxa zxaVar = (zxa) this.b;
                cv1 cv1Var2 = (cv1) this.c;
                jf0 jf0Var = zxaVar.b;
                if (jf0Var != null) {
                    try {
                        jf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    zxaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    jf0 jf0Var2 = zxaVar.b;
                    if (jf0Var2 instanceof ec2) {
                        messageObject = ((ec2) jf0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((jf0Var2 instanceof fl1) && (messageObject = ((fl1) jf0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    uza uzaVar = wza.v(messageObject.K1, false).B;
                    if (uzaVar != null) {
                        uzaVar.b();
                    }
                    TLRPC.ChatFull chatFull = cv1Var2.r8;
                    y57 y57Var2 = messageObject;
                    s2b s2bVar = new s2b(zxaVar.getContext(), cv1Var2.getCurrentAccount(), cv1Var2.a(), cv1Var2, y57Var2, arrayList4, chatFull == null || chatFull.paid_reactions_available, false, 0L, cv1Var2.getResourceProvider());
                    y57Var2.e1();
                    jf0 jf0Var3 = zxaVar.b;
                    s2bVar.P1 = cv1Var2;
                    s2bVar.Q1 = jf0Var3;
                    s2bVar.show();
                    break;
                }
                break;
            case 27:
                TLObject tLObject2 = (TLObject) this.b;
                ak9 ak9Var = (ak9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    ak9Var.a((TL_stars.StarGifts) tLObject2);
                    break;
                } else {
                    ak9Var.a(null);
                    break;
                }
            case 28:
                boolean[] zArr = (boolean[]) this.b;
                zec zecVar = (zec) this.c;
                if (!zArr[0]) {
                    zecVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                nza nzaVar2 = (nza) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList5 = nzaVar2.l;
                int i3 = nzaVar2.a;
                if (tLObject3 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject3;
                    ce7.s1(i3).j4(tL_payments_savedStarGifts.users, false);
                    ce7.s1(i3).c4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i4 = 0;
                        while (i4 < arrayList5.size() && ((TL_stars.SavedStarGift) arrayList5.get(i4)).pinned_to_top) {
                            i4++;
                        }
                        arrayList5.add(i4, savedStarGift);
                        ep7.f(i3).k(ep7.I3, Long.valueOf(nzaVar2.b), nzaVar2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ x9a(xga xgaVar, TLObject tLObject, Context context) {
        this.a = (byte) 5;
        this.b = xgaVar;
        this.c = tLObject;
    }

    public /* synthetic */ x9a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
