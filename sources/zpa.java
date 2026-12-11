// default package

import android.net.Uri;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zpa(o5b o5bVar, boolean[] zArr, qkc qkcVar) {
        this.a = (byte) 21;
        this.b = zArr;
        this.c = qkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x061c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        boolean isEmpty;
        boolean z2;
        String a0;
        TLRPC.Chat M0;
        ca7 messageObject;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.TL_messageReactions tL_messageReactions2;
        Uri build;
        byte b2 = 5;
        byte b3 = 3;
        int i = 4;
        byte b4 = 2;
        ArrayList<TLRPC.MessageReactor> arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                aqa aqaVar = (aqa) this.b;
                String str = (String) this.c;
                if (!aqaVar.w.w1[aqaVar.r].a.isEmpty() && ((b = aqaVar.r) == 1 || b == 4)) {
                    ca7 ca7Var = (ca7) j10.g(1, aqaVar.w.w1[b].a);
                    int f1 = ca7Var.f1();
                    long B0 = ca7.B0(ca7Var.k);
                    era eraVar = aqaVar.w;
                    aqaVar.F(f1, B0, eraVar.m1 == eraVar.y1.getUserConfig().e() ? ca7Var.Q1() : 0L, str);
                } else if (aqaVar.r == 3) {
                    era eraVar2 = aqaVar.w;
                    aqaVar.F(0, eraVar2.m1, eraVar2.G, str);
                }
                byte b5 = aqaVar.r;
                if (b5 == 1 || b5 == 4) {
                    ArrayList arrayList2 = new ArrayList(aqaVar.w.w1[aqaVar.r].a);
                    aqaVar.s++;
                    Utilities.g.b(new ep9((Object) aqaVar, str, (Object) arrayList2, (byte) 26));
                    break;
                }
                break;
            case 1:
                aqa aqaVar2 = (aqa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                era eraVar3 = aqaVar2.w;
                boolean z3 = eraVar3.Y0;
                ypa[] ypaVarArr = eraVar3.n0;
                if (z3) {
                    aqaVar2.s--;
                    int b6 = aqaVar2.b();
                    aqaVar2.d = arrayList3;
                    int b7 = aqaVar2.b();
                    if (aqaVar2.s == 0 || b7 != 0) {
                        eraVar3.E1(false);
                    }
                    for (int i3 = 0; i3 < ypaVarArr.length; i3++) {
                        ypa ypaVar = ypaVarArr[i3];
                        if (ypaVar.F == aqaVar2.r) {
                            if (aqaVar2.s == 0 && b7 == 0) {
                                ypaVar.w.d.setText(jh6.M0(2131747829, "NoResult"));
                                ypaVarArr[i3].w.f.setVisibility(8);
                                ypaVarArr[i3].w.e(false, true);
                            } else if (b6 == 0) {
                                eraVar3.j(ypaVar.h, 0, null);
                            }
                        }
                    }
                    aqaVar2.f();
                    break;
                }
                break;
            case 2:
                hta htaVar = (hta) this.b;
                htaVar.b = ((TL_account.updateSimBindState) this.c).state;
                htaVar.c = (int) (System.currentTimeMillis() / 1000);
                break;
            case 3:
                ywa ywaVar = (ywa) this.b;
                DictationAsr.p0(ywaVar.a, (String) this.c);
                ywaVar.e();
                break;
            case 4:
                zwa zwaVar = (zwa) this.b;
                ywa ywaVar2 = (ywa) this.c;
                View view = ywaVar2.k0;
                View view2 = zwaVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    w05 w05Var = new w05(zwaVar.getParentActivity(), view, zwaVar.getResourceProvider(), new una(zwaVar, b2));
                    w05Var.M = am.M(220.0f);
                    w05Var.n = am.M(292.0f);
                    w05Var.L = 0;
                    w05Var.b0 = true;
                    int w0 = jwb.w0(jwb.G6, zwaVar.getResourceProvider());
                    String v0 = DictationAsr.v0(ywaVar2.h, ywaVar2.a);
                    for (String str2 : ywaVar2.j0) {
                        w05Var.a(new m7(zwaVar.getParentActivity(), kp3.R(str2), null, w0, str2.equals(v0)), 44, new zpa(ywaVar2, str2, b3));
                    }
                    w05Var.setFocusableInTouchMode(true);
                    w05Var.setOnKeyListener(new jz1(w05Var, (byte) 4));
                    viewGroup.addView(w05Var, new FrameLayout.LayoutParams(-1, -1));
                    w05Var.requestFocus();
                    w05Var.g();
                    break;
                }
                break;
            case 5:
                e eVar = (e) this.b;
                new wya(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (y0) this.c).show();
                break;
            case 6:
                d3b d3bVar = (d3b) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                zj9 zj9Var = d3bVar.M2;
                if (zj9Var != null) {
                    d3bVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) d3bVar.n1();
                    bl9 bl9Var = zj9Var.a;
                    sk9 sk9Var = bl9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        q05 q05Var = bl9Var.w;
                        if (q05Var != null) {
                            q05Var.x.a(tL_starGiftUnique.gift_id);
                            bl9Var.w.j();
                        }
                        sk9Var.k.clear();
                        sk9Var.l.clear();
                        sk9Var.m.clear();
                        sk9Var.u(null);
                        bl9Var.K = null;
                        bl9Var.M = null;
                        if (sk9Var.m() || !sk9Var.k(tL_starGiftUnique.gift_id)) {
                            bl9Var.K = starGiftAttribute;
                            bl9Var.L = tL_starGiftUnique.gift_id;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            sk9Var.s(arrayList4);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = sk9Var.g.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = sk9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                isEmpty = sk9Var.i.isEmpty();
                            } else {
                                z = false;
                                if (z) {
                                    bl9Var.K = starGiftAttribute;
                                    bl9Var.L = tL_starGiftUnique.gift_id;
                                    sk9Var.q();
                                } else if (!bl9Var.b0(starGiftAttribute)) {
                                    sk9Var.q();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        bl9Var.C0();
                        break;
                    }
                }
                break;
            case 7:
                Runnable[] runnableArr = (Runnable[]) this.b;
                xx5 xx5Var = (xx5) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                xx5Var.a(0L);
                break;
            case 8:
                d3b d3bVar2 = (d3b) this.b;
                Long l = (Long) this.c;
                String str3 = (l.longValue() >= 0 || (M0 = li7.s1(d3bVar2.a).M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                m41 j = d3bVar2.j();
                if (TextUtils.isEmpty(str3)) {
                    a0 = jh6.M0(2131749381, null);
                    z2 = true;
                } else {
                    z2 = true;
                    a0 = jh6.a0(null, null, 2131749382, str3);
                }
                e41 Q = j.Q(R.raw.contact_check, 36, am.V2(a0));
                Q.u = z2;
                Q.j();
                break;
            case 9:
                d3b d3bVar3 = (d3b) this.b;
                if (((o5b) this.c).e) {
                    d3bVar3.b2.setLoading(false);
                    d3bVar3.h1();
                    break;
                } else {
                    e41 Q2 = d3bVar3.j().Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, "NO_BALANCE"));
                    Q2.u = true;
                    Q2.j();
                    break;
                }
            case 10:
                TextView textView = (TextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                if (width > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    i61[] i61VarArr = (i61[]) spanned.getSpans(0, spanned.length(), i61.class);
                    float f = width;
                    if (Layout.getDesiredWidth(charSequence, textView.getPaint()) > f) {
                        if (i61VarArr.length == 0) {
                            charSequence = TextUtils.ellipsize(charSequence, textView.getPaint(), f, TextUtils.TruncateAt.END);
                        } else {
                            int max = Math.max(0, spanned.getSpanStart(i61VarArr[0]) - 1);
                            CharSequence subSequence = charSequence.subSequence(0, max);
                            CharSequence subSequence2 = charSequence.subSequence(max, charSequence.length());
                            charSequence = TextUtils.concat(TextUtils.ellipsize(subSequence, textView.getPaint(), Math.max(0.0f, (f - Layout.getDesiredWidth(subSequence2, textView.getPaint())) - am.M(1.0f)), TextUtils.TruncateAt.END), subSequence2);
                        }
                    }
                    if (!TextUtils.equals(charSequence, textView.getText())) {
                        textView.setText(charSequence);
                        break;
                    }
                }
                break;
            case 11:
                ((d3b) this.b).j().g0((TLRPC.TL_error) this.c, false);
                break;
            case 12:
                li7.s1(((d3b) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                break;
            case 13:
                d3b d3bVar4 = (d3b) this.b;
                m41.b0((hw1) this.c).L(R.raw.gift, jh6.M0(2131744672, null), am.V2(jh6.a0(null, null, 2131744670, fi3.s(d3bVar4.O1))), jh6.M0(2131744671, null), new nza(d3bVar4, (byte) 16)).k(true);
                break;
            case 14:
                d3b d3bVar5 = (d3b) this.b;
                ((boolean[]) this.c)[0] = true;
                d3bVar5.b2.setLoading(false);
                d3bVar5.h1();
                break;
            case 15:
                ((d3b) this.b).G1((TL_stars.TL_payments_uniqueStarGift) this.c);
                break;
            case 16:
                ce ceVar = (ce) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                ceVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        ku2.u(null, 2131743455, m41.b0(S), R.raw.error, 36);
                        break;
                    } else {
                        ku2.u(null, 2131743454, m41.b0(S), R.raw.fire_on, 36);
                        break;
                    }
                }
                break;
            case 17:
                d3b d3bVar6 = (d3b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                j10.v(jh6.a0(null, null, 2131749383, tL_starGiftUnique2.title + " #" + tL_starGiftUnique2.num), d3bVar6.j(), R.raw.ic_delete, 36);
                break;
            case 18:
                ((d3b) this.b).r2((CharSequence) this.c);
                break;
            case 19:
                r3b r3bVar = (r3b) this.b;
                hw1 hw1Var = (hw1) this.c;
                rg0 rg0Var = r3bVar.b;
                if (rg0Var != null) {
                    try {
                        rg0Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    r3bVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                    rg0 rg0Var2 = r3bVar.b;
                    if (rg0Var2 instanceof td2) {
                        messageObject = ((td2) rg0Var2).getPrimaryMessageObject();
                        if (messageObject != null) {
                            TLRPC.Message message = messageObject.k;
                            if (message != null && (tL_messageReactions2 = message.reactions) != null) {
                                arrayList = tL_messageReactions2.top_reactors;
                            }
                        }
                    } else if ((rg0Var2 instanceof mm1) && (messageObject = ((mm1) rg0Var2).getMessageObject()) != null) {
                        TLRPC.Message message2 = messageObject.k;
                        if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                            arrayList = tL_messageReactions.top_reactors;
                        }
                    }
                    ArrayList<TLRPC.MessageReactor> arrayList5 = arrayList;
                    m5b m5bVar = o5b.v(messageObject.K1, false).B;
                    if (m5bVar != null) {
                        m5bVar.b();
                    }
                    TLRPC.ChatFull chatFull = hw1Var.s8;
                    ca7 ca7Var2 = messageObject;
                    k8b k8bVar = new k8b(r3bVar.getContext(), hw1Var.getCurrentAccount(), hw1Var.a(), hw1Var, ca7Var2, arrayList5, chatFull == null || chatFull.paid_reactions_available, false, 0L, hw1Var.getResourceProvider());
                    ca7Var2.f1();
                    rg0 rg0Var3 = r3bVar.b;
                    k8bVar.L1 = hw1Var;
                    k8bVar.M1 = rg0Var3;
                    k8bVar.show();
                    break;
                }
                break;
            case 20:
                TLObject tLObject = (TLObject) this.b;
                ox9 ox9Var = (ox9) this.c;
                if (tLObject instanceof TL_stars.StarGifts) {
                    ox9Var.a((TL_stars.StarGifts) tLObject);
                    break;
                } else {
                    ox9Var.a(null);
                    break;
                }
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                qkc qkcVar = (qkc) this.c;
                if (!zArr[0]) {
                    qkcVar.a("cancelled", 0L);
                    zArr[0] = true;
                    break;
                }
                break;
            case 22:
                f5b f5bVar = (f5b) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList6 = f5bVar.l;
                int i4 = f5bVar.a;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    li7.s1(i4).k4(tL_payments_savedStarGifts.users, false);
                    li7.s1(i4).d4(tL_payments_savedStarGifts.chats, false);
                    if (tL_payments_savedStarGifts.gifts.size() > 0) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(0);
                        int i5 = 0;
                        while (i5 < arrayList6.size() && ((TL_stars.SavedStarGift) arrayList6.get(i5)).pinned_to_top) {
                            i5++;
                        }
                        arrayList6.add(i5, savedStarGift);
                        ru7.f(i4).k(ru7.J3, Long.valueOf(f5bVar.b), f5bVar);
                        break;
                    }
                }
                break;
            case 23:
                new m41(((vy0[]) this.b)[0].E, (ewb) this.c).Q(R.raw.copy, 36, jh6.M0(2131744523, null)).k(false);
                break;
            case 24:
                k8b k8bVar2 = (k8b) this.b;
                m5b m5bVar2 = (m5b) this.c;
                k8bVar2.J1 = true;
                k8bVar2.z0(new k5b(m5bVar2, b4));
                am.g3(new u7b(k8bVar2, (byte) 1), 240L);
                break;
            case 25:
                fu8 fu8Var = (fu8) this.b;
                pab pabVar = (pab) this.c;
                w64 w64Var = ((rab) fu8Var.b).e;
                w64Var.getClass();
                gm5 gm5Var = (gm5) w64Var.b;
                g5f.p(gm5Var.k);
                bu5 bu5Var = pabVar.e;
                HashSet hashSet = gm5Var.h;
                zt5 listIterator = bu5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    nab nabVar = (nab) listIterator.next();
                    String str4 = nabVar.a;
                    oab oabVar = nabVar.c;
                    String str5 = nabVar.b;
                    if (hashSet.contains(str4) && !hashSet.contains(str5)) {
                        yt5 yt5Var = new yt5(i);
                        yt5 yt5Var2 = new yt5(i);
                        bu5 bu5Var2 = gm5Var.d;
                        fu5 fu5Var = oabVar.c;
                        int size = bu5Var2.size();
                        int i6 = i2;
                        while (i6 < size) {
                            Object obj = bu5Var2.get(i6);
                            i6++;
                            int i7 = i2;
                            cn5 cn5Var = (cn5) obj;
                            Uri uri = (Uri) cn5Var.b.get(str4);
                            String str6 = cn5Var.a.b;
                            uri.getClass();
                            if (fu5Var.containsKey(str6)) {
                                build = (Uri) fu5Var.get(str6);
                                build.getClass();
                            } else {
                                build = gm5.b(uri, oabVar).build();
                            }
                            if (build != null) {
                                yt5Var.c(build);
                                yt5Var2.c(uri);
                            }
                            i2 = i7;
                        }
                        int i8 = i2;
                        gm5.d(nabVar, gm5Var.e, yt5Var, yt5Var2);
                        gm5.d(nabVar, gm5Var.f, yt5Var, yt5Var2);
                        gm5.d(nabVar, gm5Var.g, yt5Var, yt5Var2);
                        hashSet.add(str5);
                        no6 no6Var = gm5Var.b;
                        dh9 f2 = yt5Var.f();
                        dh9 f3 = yt5Var2.f();
                        HashMap hashMap = ((ud3) no6Var.a).d;
                        g5f.p(f2.d == f3.d ? 1 : i8);
                        for (int i9 = i8; i9 < f2.d; i9++) {
                            td3 td3Var = (td3) hashMap.get(f3.get(i9));
                            td3Var.getClass();
                            Uri uri2 = (Uri) f2.get(i9);
                            td3Var.a.b.put(str5, uri2);
                            HashMap hashMap2 = td3Var.b;
                            sd3 sd3Var = (sd3) hashMap2.get(uri2);
                            if (sd3Var == null) {
                                hashMap2.put(uri2, new sd3(td3Var.d, uri2, str5));
                            } else {
                                sd3Var.b.add(str5);
                            }
                            hashMap.put(uri2, td3Var);
                        }
                        i2 = i8;
                        i = 4;
                    }
                }
                gm5Var.m = pabVar.d;
                gm5Var.e(-9223372036854775807L);
                break;
            case 26:
                sbb sbbVar = (sbb) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                sbbVar.H = false;
                pbb[] pbbVarArr = (pbb[]) arrayList7.toArray(new pbb[0]);
                sbbVar.I = pbbVarArr;
                if (pbbVarArr.length > 0) {
                    sbbVar.c0.setScaleX(0.3f);
                    sbbVar.c0.setScaleY(0.3f);
                    sbbVar.c0.setAlpha(0.0f);
                    sbbVar.c0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(r63.f).start();
                    break;
                }
                break;
            case 27:
                xbb xbbVar = (xbb) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                if (xbbVar.r.documents.isEmpty()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = xbbVar.r;
                    if (tL_messages_stickerSet.set.thumb_document_id == document.id) {
                        tL_messages_stickerSet.documents.add(document);
                        xbbVar.d(xbbVar.r, xbbVar.f, xbbVar.s);
                        break;
                    }
                }
                break;
            case 28:
                ((StickersActivity) this.b).s0((xbb) this.c);
                break;
            default:
                TLObject tLObject3 = (TLObject) this.b;
                TLRPC.Document document2 = (TLRPC.Document) this.c;
                ru7 f4 = ru7.f(djc.t0);
                Boolean bool = Boolean.FALSE;
                f4.m(ru7.v3, bool, tLObject3, document2, null, bool);
                break;
        }
    }

    public /* synthetic */ zpa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
