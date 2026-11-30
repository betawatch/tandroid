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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yaa(e1b e1bVar, boolean[] zArr, ggc ggcVar) {
        this.a = (byte) 29;
        this.c = zArr;
        this.b = ggcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        TLRPC.Chat M0;
        a77 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        byte b2 = 3;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        switch (this.a) {
            case 0:
                zaa zaaVar = (zaa) this.c;
                String str = (String) this.b;
                bba bbaVar = zaaVar.b;
                HashSet hashSet = bbaVar.c;
                hashSet.remove(str);
                kba kbaVar = bbaVar.q;
                kbaVar.getNotificationCenter().k(lq7.v1, Long.valueOf(bbaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = bbaVar.g;
                    tL_messages_startHistoryImport.import_id = bbaVar.k;
                    kbaVar.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new aba(bbaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 1:
                fba fbaVar = (fba) this.c;
                String str2 = (String) this.b;
                HashMap hashMap = fbaVar.a;
                hashMap.remove(str2);
                fbaVar.o.getNotificationCenter().k(lq7.w1, fbaVar.e);
                if (hashMap.isEmpty()) {
                    fbaVar.b();
                    break;
                }
                break;
            case 2:
                uba ubaVar = (uba) this.c;
                cv1 cv1Var = (cv1) this.b;
                if (cv1Var != null) {
                    cv1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    ubaVar.dismiss();
                    break;
                }
                break;
            case 3:
                ((WindowManager) this.b).removeView(((uba) this.c).B);
                break;
            case 4:
                mfa mfaVar = (mfa) this.c;
                hl.g((String) this.b);
                e31.b0(mfaVar).k(false).j();
                break;
            case 5:
                ((mfa) this.c).f0((TLRPC.TL_attachMenuBot) this.b);
                break;
            case 6:
                dia diaVar = (dia) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    diaVar.f2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    diaVar.W0();
                    if (diaVar.h2) {
                        diaVar.G0();
                    }
                }
                diaVar.g2 = false;
                break;
            case 7:
                tla tlaVar = (tla) this.c;
                xu8 xu8Var = (xu8) this.b;
                tlaVar.G = null;
                tlaVar.H = null;
                xu8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new gs9((Object) xu8Var, (byte) 12)).start();
                break;
            case 8:
                v0b v0bVar = (v0b) this.c;
                Runnable[] runnableArr = (Runnable[]) this.b;
                v0bVar.e = !v0bVar.e;
                runnableArr[0].run();
                v0bVar.k(true);
                break;
            case 9:
                yma ymaVar = (yma) this.c;
                t9b t9bVar = (t9b) this.b;
                zja zjaVar = ymaVar.c0;
                if (zjaVar != null) {
                    int i = t9bVar.a;
                    zjaVar.b.e(i, zjaVar.d.i(i));
                    break;
                }
                break;
            case 10:
                e31.b0(((kla) this.c).f.y1).Q(R.raw.contact_check, 36, xd6.a0(null, null, 2131742386, ((TLRPC.Chat) this.b).title)).k(true);
                break;
            case 11:
                vla vlaVar = (vla) this.c;
                String str3 = (String) this.b;
                if (!vlaVar.w.w1[vlaVar.r].a.isEmpty() && ((b = vlaVar.r) == 1 || b == 4)) {
                    a77 a77Var = (a77) b00.g(1, vlaVar.w.w1[b].a);
                    int e1 = a77Var.e1();
                    long B0 = a77.B0(a77Var.k);
                    yma ymaVar2 = vlaVar.w;
                    vlaVar.F(e1, B0, ymaVar2.m1 == ymaVar2.y1.getUserConfig().e() ? a77Var.P1() : 0L, str3);
                } else if (vlaVar.r == 3) {
                    yma ymaVar3 = vlaVar.w;
                    vlaVar.F(0, ymaVar3.m1, ymaVar3.G, str3);
                }
                byte b3 = vlaVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList2 = new ArrayList(vlaVar.w.w1[vlaVar.r].a);
                    vlaVar.s++;
                    Utilities.g.c(new oq9((Object) vlaVar, (Object) str3, (Object) arrayList2, (byte) 24));
                    break;
                }
                break;
            case 12:
                vla vlaVar2 = (vla) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                yma ymaVar4 = vlaVar2.w;
                boolean z = ymaVar4.Y0;
                tla[] tlaVarArr = ymaVar4.n0;
                if (z) {
                    vlaVar2.s--;
                    int b4 = vlaVar2.b();
                    vlaVar2.d = arrayList3;
                    int b5 = vlaVar2.b();
                    if (vlaVar2.s == 0 || b5 != 0) {
                        ymaVar4.z1(false);
                    }
                    for (int i2 = 0; i2 < tlaVarArr.length; i2++) {
                        tla tlaVar2 = tlaVarArr[i2];
                        if (tlaVar2.F == vlaVar2.r) {
                            if (vlaVar2.s == 0 && b5 == 0) {
                                tlaVar2.w.d.setText(xd6.M0(2131747890, "NoResult"));
                                tlaVarArr[i2].w.f.setVisibility(8);
                                tlaVarArr[i2].w.e(false, true);
                            } else if (b4 == 0) {
                                ymaVar4.i(tlaVar2.h, 0, null);
                            }
                        }
                    }
                    vlaVar2.f();
                    break;
                }
                break;
            case 13:
                qsa qsaVar = (qsa) this.c;
                psa psaVar = (psa) this.b;
                View view = psaVar.h0;
                View view2 = qsaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    rx4 rx4Var = new rx4(qsaVar.getParentActivity(), view, qsaVar.getResourceProvider(), new bna(qsaVar, b2));
                    rx4Var.M = hl.M(220.0f);
                    rx4Var.n = hl.M(292.0f);
                    rx4Var.L = 0;
                    rx4Var.b0 = true;
                    int v0 = xrb.v0(xrb.G6, qsaVar.getResourceProvider());
                    String j0 = DictationAsr.j0(psaVar.h, psaVar.a);
                    for (String str4 : psaVar.g0) {
                        rx4Var.a(new k7(qsaVar.getParentActivity(), on3.R(str4), null, v0, str4.equals(j0)), 44, new yaa((Object) psaVar, (Object) str4, (byte) 14));
                    }
                    rx4Var.setFocusableInTouchMode(true);
                    rx4Var.setOnKeyListener(new ey1(rx4Var, (byte) 4));
                    viewGroup.addView(rx4Var, new FrameLayout.LayoutParams(-1, -1));
                    rx4Var.requestFocus();
                    rx4Var.g();
                    break;
                }
                break;
            case 14:
                psa psaVar2 = (psa) this.c;
                DictationAsr.e0(psaVar2.a, (String) this.b);
                psaVar2.e();
                break;
            case 15:
                e eVar = (e) this.c;
                new mua(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.b).show();
                break;
            case 16:
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                nu5 nu5Var = (nu5) this.b;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                nu5Var.a(0L);
                break;
            case 17:
                sya syaVar = (sya) this.c;
                Long l = (Long) this.b;
                String str5 = (l.longValue() >= 0 || (M0 = ef7.s1(syaVar.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                w21 Q = syaVar.j().Q(R.raw.contact_check, 36, hl.T2(TextUtils.isEmpty(str5) ? xd6.M0(2131749397, null) : xd6.a0(null, null, 2131749398, str5)));
                Q.u = true;
                Q.j();
                break;
            case 18:
                sya syaVar2 = (sya) this.c;
                if (((e1b) this.b).e) {
                    syaVar2.f2.setLoading(false);
                    syaVar2.m1();
                    break;
                } else {
                    w21 Q2 = syaVar2.j().Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 19:
                ((sya) this.c).j().g0((TLRPC.TL_error) this.b, false);
                break;
            case 20:
                ef7.s1(((sya) this.c).a).Y3((TLRPC.Updates) ((TLObject) this.b), false);
                break;
            case 21:
                sya syaVar3 = (sya) this.c;
                e31.b0((cv1) this.b).L(R.raw.gift, xd6.M0(2131744745, null), hl.T2(xd6.a0(null, null, 2131744743, ig3.s(syaVar3.S1))), xd6.M0(2131744744, null), new dva(syaVar3, (byte) 10)).k(true);
                break;
            case 22:
                sya syaVar4 = (sya) this.c;
                ((boolean[]) this.b)[0] = true;
                syaVar4.f2.setLoading(false);
                syaVar4.m1();
                break;
            case 23:
                sya syaVar5 = (sya) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                b00.v(xd6.a0(null, null, 2131749399, tL_starGiftUnique.title + " #" + tL_starGiftUnique.num), syaVar5.j(), R.raw.ic_delete, 36);
                break;
            case 24:
                ((sya) this.c).u2((CharSequence) this.b);
                break;
            case 25:
                ((sya) this.c).K1((TL_stars.TL_payments_uniqueStarGift) this.b);
                break;
            case 26:
                id idVar = (id) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                idVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ls2.u(null, 2131743528, e31.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        ls2.u(null, 2131743527, e31.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 27:
                gza gzaVar = (gza) this.c;
                cv1 cv1Var2 = (cv1) this.b;
                jf0 jf0Var = gzaVar.b;
                if (jf0Var != null) {
                    try {
                        jf0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    gzaVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    jf0 jf0Var2 = gzaVar.b;
                    if (jf0Var2 instanceof fc2) {
                        messageObject = ((fc2) jf0Var2).getPrimaryMessageObject();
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
                    c1b c1bVar = e1b.v(messageObject.K1, false).B;
                    if (c1bVar != null) {
                        c1bVar.b();
                    }
                    TLRPC.ChatFull chatFull = cv1Var2.s8;
                    a77 a77Var2 = messageObject;
                    y3b y3bVar = new y3b(gzaVar.getContext(), cv1Var2.getCurrentAccount(), cv1Var2.a(), cv1Var2, a77Var2, arrayList4, chatFull == null || chatFull.paid_reactions_available, false, 0L, cv1Var2.getResourceProvider());
                    a77Var2.e1();
                    jf0 jf0Var3 = gzaVar.b;
                    y3bVar.P1 = cv1Var2;
                    y3bVar.Q1 = jf0Var3;
                    y3bVar.show();
                    break;
                }
                break;
            case 28:
                TLObject tLObject2 = (TLObject) this.c;
                hl9 hl9Var = (hl9) this.b;
                if (tLObject2 instanceof TL_stars.StarGifts) {
                    hl9Var.a((TL_stars.StarGifts) tLObject2);
                    break;
                } else {
                    hl9Var.a(null);
                    break;
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                ggc ggcVar = (ggc) this.b;
                if (!zArr[0]) {
                    ggcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yaa(dia diaVar, TLObject tLObject, Context context) {
        this.a = (byte) 6;
        this.c = diaVar;
        this.b = tLObject;
    }

    public /* synthetic */ yaa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
