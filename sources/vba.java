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
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vba(jja jjaVar, TLObject tLObject, Context context) {
        this.a = (byte) 7;
        this.b = jjaVar;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b;
        TLRPC.Chat M0;
        z77 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        byte b2 = 3;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                oca ocaVar = (oca) this.b;
                z77 z77Var = (z77) this.c;
                if (z77Var != null && (message = z77Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        ocaVar.getNotificationCenter().k(50, Long.valueOf(z77.B0(z77Var.k)), nf4.u(z77Var));
                        break;
                    }
                }
                break;
            case 1:
                dca dcaVar = (dca) this.b;
                String str = (String) this.c;
                fca fcaVar = dcaVar.b;
                HashSet hashSet = fcaVar.c;
                hashSet.remove(str);
                oca ocaVar2 = fcaVar.q;
                ocaVar2.getNotificationCenter().k(or7.v1, Long.valueOf(fcaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = fcaVar.g;
                    tL_messages_startHistoryImport.import_id = fcaVar.k;
                    ocaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new eca(fcaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 2:
                jca jcaVar = (jca) this.b;
                String str2 = (String) this.c;
                HashMap hashMap = jcaVar.a;
                hashMap.remove(str2);
                jcaVar.o.getNotificationCenter().k(or7.w1, jcaVar.e);
                if (hashMap.isEmpty()) {
                    jcaVar.b();
                    break;
                }
                break;
            case 3:
                yca ycaVar = (yca) this.b;
                ov1 ov1Var = (ov1) this.c;
                if (ov1Var != null) {
                    ov1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ycaVar.dismiss();
                    break;
                }
                break;
            case 4:
                ((WindowManager) this.c).removeView(((yca) this.b).B);
                break;
            case 5:
                rga rgaVar = (rga) this.b;
                gl.g((String) this.c);
                p31.b0(rgaVar).k(false).j();
                break;
            case 6:
                ((rga) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 7:
                jja jjaVar = (jja) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    jjaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    jjaVar.Q0();
                    if (jjaVar.d2) {
                        jjaVar.A0();
                    }
                }
                jjaVar.c2 = false;
                break;
            case 8:
                zma zmaVar = (zma) this.b;
                bw8 bw8Var = (bw8) this.c;
                zmaVar.G = null;
                zmaVar.H = null;
                bw8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new za9((Object) bw8Var, (byte) 14)).start();
                break;
            case 9:
                a2b a2bVar = (a2b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                a2bVar.e = !a2bVar.e;
                runnableArr[0].run();
                a2bVar.k(true);
                break;
            case 10:
                foa foaVar = (foa) this.b;
                yab yabVar = (yab) this.c;
                fla flaVar = foaVar.c0;
                if (flaVar != null) {
                    int i = yabVar.a;
                    flaVar.b.e(i, flaVar.d.i(i));
                    break;
                }
                break;
            case 11:
                p31.b0(((qma) this.b).f.y1).Q(R.raw.contact_check, 36, ue6.a0(null, null, 2131742384, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 12:
                bna bnaVar = (bna) this.b;
                String str3 = (String) this.c;
                if (!bnaVar.w.w1[bnaVar.r].a.isEmpty() && ((b = bnaVar.r) == 1 || b == 4)) {
                    z77 z77Var2 = (z77) m00.g(1, bnaVar.w.w1[b].a);
                    int e1 = z77Var2.e1();
                    long B0 = z77.B0(z77Var2.k);
                    foa foaVar2 = bnaVar.w;
                    bnaVar.F(e1, B0, foaVar2.m1 == foaVar2.y1.getUserConfig().e() ? z77Var2.P1() : 0L, str3);
                } else if (bnaVar.r == 3) {
                    foa foaVar3 = bnaVar.w;
                    bnaVar.F(0, foaVar3.m1, foaVar3.G, str3);
                }
                byte b3 = bnaVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList2 = new ArrayList(bnaVar.w.w1[bnaVar.r].a);
                    bnaVar.s++;
                    Utilities.g.c(new sr9((Object) bnaVar, (Object) str3, (Object) arrayList2, (byte) 24));
                    break;
                }
                break;
            case 13:
                bna bnaVar2 = (bna) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                foa foaVar4 = bnaVar2.w;
                boolean z = foaVar4.Y0;
                zma[] zmaVarArr = foaVar4.n0;
                if (z) {
                    bnaVar2.s--;
                    int b4 = bnaVar2.b();
                    bnaVar2.d = arrayList3;
                    int b5 = bnaVar2.b();
                    if (bnaVar2.s == 0 || b5 != 0) {
                        foaVar4.z1(false);
                    }
                    for (int i2 = 0; i2 < zmaVarArr.length; i2++) {
                        zma zmaVar2 = zmaVarArr[i2];
                        if (zmaVar2.F == bnaVar2.r) {
                            if (bnaVar2.s == 0 && b5 == 0) {
                                zmaVar2.w.d.setText(ue6.M0(2131747888, "NoResult"));
                                zmaVarArr[i2].w.f.setVisibility(8);
                                zmaVarArr[i2].w.e(false, true);
                            } else if (b4 == 0) {
                                foaVar4.i(zmaVar2.h, 0, null);
                            }
                        }
                    }
                    bnaVar2.f();
                    break;
                }
                break;
            case 14:
                vta vtaVar = (vta) this.b;
                uta utaVar = (uta) this.c;
                View view = utaVar.h0;
                View view2 = vtaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    ny4 ny4Var = new ny4(vtaVar.getParentActivity(), view, vtaVar.getResourceProvider(), new ioa(vtaVar, b2));
                    ny4Var.M = gl.M(220.0f);
                    ny4Var.n = gl.M(292.0f);
                    ny4Var.L = 0;
                    ny4Var.b0 = true;
                    int v0 = etb.v0(etb.G6, vtaVar.getResourceProvider());
                    String j0 = DictationAsr.j0(utaVar.h, utaVar.a);
                    for (String str4 : utaVar.g0) {
                        ny4Var.a(new k7(vtaVar.getParentActivity(), ho3.R(str4), null, v0, str4.equals(j0)), 44, new vba((Object) utaVar, (Object) str4, (byte) 15));
                    }
                    ny4Var.setFocusableInTouchMode(true);
                    ny4Var.setOnKeyListener(new qy1(ny4Var, (byte) 4));
                    viewGroup.addView(ny4Var, new FrameLayout.LayoutParams(-1, -1));
                    ny4Var.requestFocus();
                    ny4Var.g();
                    break;
                }
                break;
            case 15:
                uta utaVar2 = (uta) this.b;
                DictationAsr.e0(utaVar2.a, (String) this.c);
                utaVar2.e();
                break;
            case 16:
                e eVar = (e) this.b;
                new rva(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 17:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                lv5 lv5Var = (lv5) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                lv5Var.a(0L);
                break;
            case 18:
                xza xzaVar = (xza) this.b;
                Long l = (Long) this.c;
                String str5 = (l.longValue() >= 0 || (M0 = fg7.s1(xzaVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                h31 Q = xzaVar.j().Q(R.raw.contact_check, 36, gl.T2(TextUtils.isEmpty(str5) ? ue6.M0(2131749397, null) : ue6.a0(null, null, 2131749398, str5)));
                Q.u = true;
                Q.j();
                break;
            case 19:
                xza xzaVar2 = (xza) this.b;
                if (((j2b) this.c).e) {
                    xzaVar2.b2.setLoading(false);
                    xzaVar2.g1();
                    break;
                } else {
                    h31 Q2 = xzaVar2.j().Q(R.raw.error, 36, ue6.a0(null, null, 2131743523, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 20:
                ((xza) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 21:
                fg7.s1(((xza) this.b).a).Y3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 22:
                xza xzaVar3 = (xza) this.b;
                p31.b0((ov1) this.c).L(R.raw.gift, ue6.M0(2131744743, null), gl.T2(ue6.a0(null, null, 2131744741, bh3.s(xzaVar3.O1))), ue6.M0(2131744742, null), new iwa(xzaVar3, (byte) 10)).k(true);
                break;
            case 23:
                xza xzaVar4 = (xza) this.b;
                ((boolean[]) this.c)[0] = true;
                xzaVar4.b2.setLoading(false);
                xzaVar4.g1();
                break;
            case 24:
                xza xzaVar5 = (xza) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                m00.v(ue6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), xzaVar5.j(), R.raw.ic_delete, 36);
                break;
            case 25:
                ((xza) this.b).o2((CharSequence) this.c);
                break;
            case 26:
                ((xza) this.b).E1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 27:
                hd hdVar = (hd) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                hdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        et2.u(null, 2131743526, p31.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        et2.u(null, 2131743525, p31.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 28:
                l0b l0bVar = (l0b) this.b;
                ov1 ov1Var2 = (ov1) this.c;
                tf0 tf0Var = l0bVar.b;
                if (tf0Var != null) {
                    try {
                        tf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    l0bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    tf0 tf0Var2 = l0bVar.b;
                    if (tf0Var2 instanceof yc2) {
                        messageObject = ((yc2) tf0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message2 = messageObject.k;
                            if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((tf0Var2 instanceof rl1) && (messageObject = ((rl1) tf0Var2).getMessageObject()) != null) {
                        TLRPC.Message message3 = messageObject.k;
                        if (message3 != null && (tL_messageReactions = message3.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList4 = arrayList;
                    h2b h2bVar = j2b.v(messageObject.K1, false).B;
                    if (h2bVar != null) {
                        h2bVar.b();
                    }
                    TLRPC.ChatFull chatFull = ov1Var2.s8;
                    z77 z77Var3 = messageObject;
                    d5b d5bVar = new d5b(l0bVar.getContext(), ov1Var2.getCurrentAccount(), ov1Var2.a(), ov1Var2, z77Var3, arrayList4, chatFull == null || chatFull.paid_reactions_available, false, 0L, ov1Var2.getResourceProvider());
                    z77Var3.e1();
                    tf0 tf0Var3 = l0bVar.b;
                    d5bVar.L1 = ov1Var2;
                    d5bVar.M1 = tf0Var3;
                    d5bVar.show();
                    break;
                }
                break;
            default:
                TLObject tLObject2 = (TLObject) this.b;
                lm9 lm9Var = (lm9) this.c;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    lm9Var.a((TL_stars.StarGifts) tLObject2);
                    break;
                } else {
                    lm9Var.a(null);
                    break;
                }
        }
    }

    public /* synthetic */ vba(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
