// default package

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zw4 extends x51 {
    public static final HashMap k0;
    public dsb g0;
    public hbd h0;
    public boolean i0;
    public final ju3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        b50.s(1, hashMap, "1⃣", 3, "2⃣");
        b50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public zw4(n92 n92Var, int i, ave aveVar) {
        super(n92Var, i, aveVar);
        this.j0 = new ju3(this, n92Var, (byte) 6);
    }

    @Override // x51
    public final boolean C() {
        return this.j;
    }

    @Override // x51
    public final void I(n57 n57Var, ml1 ml1Var) {
        if (ml1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(n57Var, ml1Var);
    }

    @Override // x51
    public final void K(n57 n57Var, ml1 ml1Var) {
        a9c a9cVar;
        int i = n57Var.D;
        b82 b82Var = this.a;
        if (i == 25) {
            ml1 delegate = b82Var.getDelegate();
            if (delegate != null) {
                pm.h3(new pf4(this, delegate, (hac) this.i.k.action, (byte) 10));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            b9c b9cVar = this.i.k.action;
            tL_premiumGiftOption.amount = b9cVar.amount;
            tL_premiumGiftOption.months = n57.g1(b9cVar);
            tL_premiumGiftOption.currency = b9cVar.currency;
            n57 n57Var2 = this.i;
            if (n57Var2 != null && (n57Var2.k.action instanceof hac) && !V()) {
                str = ((hac) this.i.k.action).slug;
            }
            String str2 = str;
            ml1 delegate2 = b82Var.getDelegate();
            if (delegate2 != null) {
                pm.h3(new po1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        n57 n57Var3 = this.i;
        if (n57Var3 == null || (a9cVar = n57Var3.k) == null) {
            return;
        }
        ave aveVar = b82Var.L0.J;
        b9c b9cVar2 = a9cVar.action;
        if (b9cVar2 instanceof lac) {
            Context context = b82Var.getContext();
            a9c a9cVar2 = n57Var3.k;
            int i2 = a9cVar2.date;
            ylc ylcVar = a9cVar2.from_id;
            ylc ylcVar2 = a9cVar2.peer_id;
            lac lacVar = (lac) a9cVar2.action;
            xyc xycVar = new xyc();
            xycVar.title = null;
            xycVar.description = null;
            xycVar.photo = null;
            pyc pycVar = new pyc();
            xycVar.peer = pycVar;
            pycVar.peer = ylcVar;
            xycVar.date = i2;
            xycVar.amount = xci.b(lacVar.stars);
            xycVar.id = lacVar.transaction_id;
            xycVar.gift = true;
            xycVar.sent_by = ylcVar;
            xycVar.received_by = ylcVar2;
            oxa.t1(context, false, 0L, this.c, xycVar, aveVar);
            return;
        }
        if (b9cVar2 instanceof pbc) {
            Context context2 = b82Var.getContext();
            a9c a9cVar3 = n57Var3.k;
            int i3 = a9cVar3.date;
            ylc ylcVar3 = a9cVar3.from_id;
            ylc ylcVar4 = a9cVar3.peer_id;
            pbc pbcVar = (pbc) a9cVar3.action;
            xyc xycVar2 = new xyc();
            xycVar2.title = null;
            xycVar2.description = null;
            xycVar2.photo = null;
            pyc pycVar2 = new pyc();
            xycVar2.peer = pycVar2;
            pycVar2.peer = pbcVar.boost_peer;
            xycVar2.date = i3;
            xycVar2.amount = xci.b(pbcVar.stars);
            xycVar2.id = pbcVar.transaction_id;
            xycVar2.gift = true;
            xycVar2.flags |= TLObject.FLAG_13;
            xycVar2.giveaway_post_id = pbcVar.giveaway_msg_id;
            xycVar2.sent_by = ylcVar3;
            xycVar2.received_by = ylcVar4;
            oxa.t1(context2, false, 0L, this.c, xycVar2, aveVar);
            return;
        }
        if (b9cVar2 instanceof mac) {
            Context context3 = b82Var.getContext();
            a9c a9cVar4 = n57Var3.k;
            int i4 = a9cVar4.date;
            ylc ylcVar5 = a9cVar4.from_id;
            ylc ylcVar6 = a9cVar4.peer_id;
            mac macVar = (mac) a9cVar4.action;
            xyc xycVar3 = new xyc();
            xycVar3.title = null;
            xycVar3.description = null;
            xycVar3.photo = null;
            pyc pycVar3 = new pyc();
            xycVar3.peer = pycVar3;
            pycVar3.peer = ylcVar5;
            xycVar3.date = i4;
            cyc cycVar = new cyc();
            xycVar3.amount = cycVar;
            cycVar.amount = macVar.cryptoAmount;
            xycVar3.id = macVar.transaction_id;
            xycVar3.gift = true;
            xycVar3.sent_by = ylcVar5;
            xycVar3.received_by = ylcVar6;
            oxa.t1(context3, false, 0L, this.c, xycVar3, aveVar);
            return;
        }
        if (b9cVar2 instanceof ccc) {
            if (((ccc) b9cVar2).forceIn) {
                return;
            }
            bta btaVar = new bta(b82Var.getContext(), this.c, n57.E0(n57Var3.k), this.d, null);
            btaVar.m2(n57Var3, null);
            btaVar.show();
            return;
        }
        if (b9cVar2 instanceof gcc) {
            if (!((gcc) b9cVar2).gift.burned) {
                bta btaVar2 = new bta(b82Var.getContext(), this.c, n57.E0(n57Var3.k), this.d, null);
                btaVar2.m2(n57Var3, null);
                btaVar2.show();
                return;
            } else {
                e T = LaunchActivity.T();
                if (T != null) {
                    sr2.u(null, 2131743231, d41.b0(T), R.raw.fire_on, 36);
                    return;
                }
                return;
            }
        }
        if (b9cVar2 instanceof vbc) {
            job jobVar = ((vbc) b9cVar2).theme;
            if (jobVar instanceof lob) {
                cwc cwcVar = ((lob) jobVar).gift;
                if (cwcVar instanceof kxc) {
                    bta btaVar3 = new bta(b82Var.getContext(), this.c, 0L, this.d, null);
                    btaVar3.p2(cwcVar.slug, (kxc) cwcVar, null);
                    btaVar3.show();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011f A[EDGE_INSN: B:105:0x011f->B:101:0x011f BREAK  A[LOOP:1: B:75:0x00d4->B:103:0x011c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v5, types: [jpd] */
    @Override // x51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(n57 n57Var, boolean z) {
        String str;
        int i;
        n57 n57Var2;
        n57 n57Var3;
        dsb dsbVar;
        dsb dsbVar2;
        String str2;
        int i2;
        dsb b;
        ImageReceiver imageReceiver = this.e;
        int i3 = 0;
        imageReceiver.o0(0);
        b9c b9cVar = n57Var.k.action;
        boolean z2 = b9cVar instanceof vbc;
        int i4 = this.c;
        if (z2) {
            cwc cwcVar = ((lob) ((vbc) b9cVar).theme).gift;
            if (cwcVar != null) {
                dsbVar = dj0.n(cwcVar);
                N(cwcVar);
            } else {
                dsbVar = null;
            }
            i = i4;
            n57Var3 = null;
        } else {
            if (!(b9cVar instanceof ccc)) {
                if (b9cVar instanceof gcc) {
                    gcc gccVar = (gcc) b9cVar;
                    if (gccVar.refunded) {
                        cwc cwcVar2 = gccVar.gift;
                        if (cwcVar2 != null) {
                            b = vci.b(cwcVar2);
                            dsbVar = b;
                        }
                        dsbVar = null;
                    }
                }
                if (b9cVar instanceof mac) {
                    str = yhf.h(i4).g0;
                    if (str == null) {
                        ut6.e0(i4).F();
                        return;
                    }
                } else {
                    str = yhf.h(i4).f0;
                    if (str == null) {
                        ut6.e0(i4).C();
                        return;
                    }
                }
                jpd r0 = ut6.e0(i4).r0(str);
                ?? r5 = r0;
                if (r0 == null) {
                    r5 = ut6.e0(i4).p0(str);
                }
                if (r5 != 0) {
                    if (n57Var.D != 30) {
                        String str3 = (String) k0.get(Integer.valueOf(n57.g1(n57Var.k.action)));
                        ArrayList<tzc> arrayList = r5.packs;
                        int size = arrayList.size();
                        int i5 = 0;
                        dsbVar2 = null;
                        while (i5 < size) {
                            tzc tzcVar = arrayList.get(i5);
                            i5++;
                            tzc tzcVar2 = tzcVar;
                            if (Objects.equals(tzcVar2.emoticon, str3)) {
                                ArrayList<Long> arrayList2 = tzcVar2.documents;
                                int size2 = arrayList2.size();
                                int i6 = i3;
                                while (i6 < size2) {
                                    Long l = arrayList2.get(i6);
                                    i6++;
                                    long longValue = l.longValue();
                                    ArrayList<dsb> arrayList3 = r5.documents;
                                    int size3 = arrayList3.size();
                                    str2 = str;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= size3) {
                                            i = i4;
                                            break;
                                        }
                                        dsb dsbVar3 = arrayList3.get(i7);
                                        i7++;
                                        int i8 = size3;
                                        dsb dsbVar4 = dsbVar3;
                                        i = i4;
                                        ArrayList<dsb> arrayList4 = arrayList3;
                                        if (dsbVar4.id == longValue) {
                                            dsbVar2 = dsbVar4;
                                            break;
                                        } else {
                                            i4 = i;
                                            size3 = i8;
                                            arrayList3 = arrayList4;
                                        }
                                    }
                                    if (dsbVar2 != null) {
                                        break;
                                    }
                                    str = str2;
                                    i4 = i;
                                }
                            }
                            str2 = str;
                            i = i4;
                            if (dsbVar2 != null) {
                                break;
                            }
                            str = str2;
                            i4 = i;
                            i3 = 0;
                        }
                    } else {
                        b9c b9cVar2 = n57Var.k.action;
                        String str4 = "3⃣";
                        if (b9cVar2 instanceof mac) {
                            long j = b9cVar2.cryptoAmount;
                            if (j > 10000000000L) {
                                if (j <= 50000000000L) {
                                    str4 = "1⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                        break;
                                    }
                                    tzc tzcVar3 = r5.packs.get(i2);
                                    if (TextUtils.equals(tzcVar3.emoticon, str4) && !tzcVar3.documents.isEmpty()) {
                                        long longValue2 = tzcVar3.documents.get(0).longValue();
                                        for (int i9 = 0; i9 < r5.documents.size(); i9++) {
                                            dsbVar2 = r5.documents.get(i9);
                                            if (dsbVar2 != null && dsbVar2.id == longValue2) {
                                                break;
                                            }
                                        }
                                    } else {
                                        i2++;
                                    }
                                }
                                dsbVar2 = null;
                            }
                            str4 = "2⃣";
                            i2 = 0;
                            while (true) {
                                if (i2 < r5.packs.size()) {
                                }
                                i2++;
                            }
                            dsbVar2 = null;
                        } else {
                            long j2 = b9cVar2 instanceof lac ? ((lac) b9cVar2).stars : ((pbc) b9cVar2).stars;
                            if (j2 > 1000) {
                                if (j2 >= 2500) {
                                    str4 = "4⃣";
                                }
                                i2 = 0;
                                while (true) {
                                    if (i2 < r5.packs.size()) {
                                    }
                                    i2++;
                                }
                                dsbVar2 = null;
                            }
                            str4 = "2⃣";
                            i2 = 0;
                            while (true) {
                                if (i2 < r5.packs.size()) {
                                }
                                i2++;
                            }
                            dsbVar2 = null;
                        }
                        n57Var2 = r5;
                        str = str2;
                        dsbVar = (dsbVar2 == null || r5.documents.isEmpty()) ? dsbVar2 : r5.documents.get(0);
                        n57Var3 = n57Var2;
                    }
                    str2 = str;
                    i = i4;
                    n57Var2 = r5;
                    str = str2;
                    dsbVar = (dsbVar2 == null || r5.documents.isEmpty()) ? dsbVar2 : r5.documents.get(0);
                    n57Var3 = n57Var2;
                } else {
                    i = i4;
                    n57Var2 = r5;
                    n57Var3 = null;
                    dsbVar = null;
                }
                this.i0 = n57Var.n1;
                this.g0 = dsbVar;
                if (dsbVar != null) {
                    if (str != null) {
                        ut6.e0(i).f1(str, false, n57Var2 == null);
                        return;
                    }
                    return;
                }
                imageReceiver.k1 = this.j ? null : this.j0;
                this.h0 = null;
                int i10 = 0;
                while (true) {
                    if (i10 >= dsbVar.video_thumbs.size()) {
                        break;
                    }
                    if ("f".equals(dsbVar.video_thumbs.get(i10).type)) {
                        this.h0 = dsbVar.video_thumbs.get(i10);
                        break;
                    }
                    i10++;
                }
                if (z || n57Var.D != 18) {
                    O(n57Var, dsbVar, n57Var3);
                    return;
                } else {
                    imageReceiver.y0 = true;
                    return;
                }
            }
            cwc cwcVar3 = ((ccc) b9cVar).gift;
            if (cwcVar3 != null) {
                b = cwcVar3.sticker;
                dsbVar = b;
            }
            dsbVar = null;
            n57Var3 = n57Var;
            i = i4;
        }
        str = null;
        n57Var2 = null;
        this.i0 = n57Var.n1;
        this.g0 = dsbVar;
        if (dsbVar != null) {
        }
    }

    public final boolean V() {
        n57 n57Var = this.i;
        if (n57Var == null) {
            return false;
        }
        a9c a9cVar = n57Var.k;
        b9c b9cVar = a9cVar.action;
        if (((b9cVar instanceof hac) || (b9cVar instanceof lac)) && (a9cVar.from_id instanceof umc)) {
            return hif.D(rd7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
        }
        return false;
    }

    @Override // x51, q8
    public final boolean i() {
        int i;
        n57 n57Var = this.i;
        if (n57Var == null || (i = n57Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        b9c b9cVar = n57Var.k.action;
        return ((b9cVar instanceof lac) || (b9cVar instanceof ccc) || (b9cVar instanceof gcc)) ? false : true;
    }

    @Override // x51
    public final void l(CharSequence charSequence) {
        String str;
        CharSequence charSequence2;
        String str2;
        String a0;
        cwc cwcVar;
        String str3;
        CharSequence X2;
        String str4;
        String str5;
        SpannableStringBuilder spannableStringBuilder;
        String q;
        int i;
        int i2;
        char c;
        Object valueOf;
        ylc ylcVar;
        SpannableStringBuilder spannableStringBuilder2;
        n57 n57Var = this.i;
        int i3 = n57Var.D;
        b82 b82Var = this.a;
        int i4 = this.c;
        TextPaint textPaint = this.g;
        if (i3 == 25) {
            int M = this.n - pm.M(16.0f);
            float M2 = pm.M(14.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(M2);
            textPaint.setTextSize(pm.M(13.0f));
            hac hacVar = (hac) this.i.k.action;
            int g1 = n57.g1(hacVar);
            jlb O0 = rd7.w1(i4).O0(Long.valueOf(-pth.n(hacVar.boost_peer)));
            String str6 = O0 == null ? null : O0.title;
            boolean z = hacVar.via_giveaway;
            String M0 = hacVar.unclaimed ? md6.M0(2131753131, null) : md6.M0(2131753497, null);
            String G = g1 == 12 ? md6.G(1, "BoldYears", new Object[0]) : md6.G(g1, "BoldMonths", new Object[0]);
            if (!z) {
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(str6 == null ? md6.M0(2131753265, null) : md6.a0(null, null, 2131753266, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                tm6.w(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            } else if (hacVar.unclaimed) {
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(md6.a0(null, null, 2131753121, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                tm6.w(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
            } else {
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(md6.a0(null, null, 2131753262, str6)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                tm6.w(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
            }
            String M02 = md6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M0);
            valueOf2.setSpan(new wef(pm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            w51 w51Var = this.H;
            if (w51Var != null) {
                pn.release(w51Var.i.a, w51Var.h);
            }
            w51 w51Var2 = new w51(this);
            this.H = w51Var2;
            w51Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M02);
            valueOf3.setSpan(new wef(pm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) b82Var.P("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = x51.H(staticLayout);
            return;
        }
        if (i3 != 30) {
            if (i3 == 31) {
                cwc cwcVar2 = ((lob) ((vbc) n57Var.k.action).theme).gift;
                StringBuilder sb = new StringBuilder();
                sb.append(cwcVar2.title);
                sb.append(" #");
                String n = tm6.n(cwcVar2.num, ',', sb);
                long d1 = n57Var.d1();
                if (yhf.h(i4).e() == d1) {
                    str2 = null;
                    a0 = md6.a0(null, null, 2131749268, n);
                } else {
                    str2 = null;
                    a0 = md6.a0(null, null, 2131749269, pth.r(i4, d1), n);
                }
                n(null, null, pm.X2(a0), false, md6.M0(2131749270, str2), 11, null, this.n, true);
                return;
            }
            if (i3 == 18) {
                b9c b9cVar = n57Var.k.action;
                h1d h1dVar = b9cVar instanceof jac ? ((jac) b9cVar).message : b9cVar instanceof hac ? ((hac) b9cVar).message : null;
                if (h1dVar == null || TextUtils.isEmpty(h1dVar.text)) {
                    str = null;
                    charSequence2 = null;
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(h1dVar.text);
                    textPaint.setTextSize(pm.M(13.0f));
                    n57.b(spannableStringBuilder3, h1dVar.entities, false, false, true, true, 0);
                    str = null;
                    charSequence2 = n57.Q5(lw3.m(spannableStringBuilder3, textPaint.getFontMetricsInt(), false, null, 0), h1dVar.entities, textPaint.getFontMetricsInt(), false);
                }
                if (charSequence2 == null) {
                    charSequence2 = md6.M0(2131754634, str);
                }
                CharSequence charSequence3 = charSequence2;
                n57 n57Var2 = this.i;
                CharSequence M03 = md6.M0((n57Var2 == null || !(n57Var2.k.action instanceof hac) || V()) ? 2131754627 : 2131749349, null);
                int g12 = n57.g1(n57Var.k.action);
                if (g12 >= 1) {
                    n(md6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                } else {
                    n(md6.H(',', "ActionGiftPremiumTitle2Days", n57Var.k.action.days), null, charSequence3, true, M03, 11, null, this.n, false);
                    return;
                }
            }
            return;
        }
        w8d b2 = rd7.w1(i4).b2(Long.valueOf(n57.E0(n57Var.k)));
        b9c b9cVar2 = n57Var.k.action;
        if (b9cVar2 instanceof lac) {
            n(md6.H(',', "ActionGiftStarsTitle", (int) ((lac) b9cVar2).stars), null, pm.X2(n57Var.c4() ? md6.a0(null, null, 2131754624, hif.l(b2)) : md6.M0(2131754623, null)), false, md6.M0(2131754619, null), 11, null, this.n, true);
            return;
        }
        if ((b9cVar2 instanceof gcc) && ((gcc) b9cVar2).refunded) {
            long e = yhf.h(i4).e();
            gcc gccVar = (gcc) n57Var.k.action;
            if (n57Var.c4() != (!gccVar.upgrade)) {
                e = n57.E0(n57Var.k);
            }
            w8d b22 = rd7.w1(i4).b2(Long.valueOf(e));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) md6.M0(gccVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (b22 != null && b22.photo != null) {
                spannableStringBuilder4.append((CharSequence) "a ");
                zd0 zd0Var = new zd0(18.0f, i4, b82Var);
                zd0Var.e(b22);
                spannableStringBuilder4.setSpan(zd0Var, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
            }
            spannableStringBuilder4.append((CharSequence) hif.l(b22));
            n(spannableStringBuilder4, null, md6.M0(2131750309, null), false, md6.M0(2131754619, null), 12, md6.M0(2131749760, null), this.n, true);
            return;
        }
        if (!(b9cVar2 instanceof ccc)) {
            if (b9cVar2 instanceof mac) {
                n(md6.M0(2131754617, null), null, n57Var.v, false, md6.M0(2131754619, null), 11, null, this.n, true);
                return;
            } else {
                n(md6.M0(2131754546, null), null, n57Var.v, false, md6.M0(2131754619, null), 11, null, this.n, true);
                return;
            }
        }
        ccc cccVar = (ccc) b9cVar2;
        long j = cccVar.convert_stars;
        long e2 = yhf.h(i4).e();
        ylc ylcVar2 = cccVar.peer;
        boolean z2 = ylcVar2 != null && (!cccVar.prepaid_upgrade || (ylcVar2 instanceof qmc));
        boolean z3 = n57.E0(n57Var.k) == e2 && !z2;
        long d12 = n57Var.d1();
        if (!cccVar.prepaid_upgrade && (ylcVar = cccVar.from_id) != null) {
            d12 = pth.n(ylcVar);
        }
        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
        boolean z4 = z2;
        TLObject f2 = rd7.w1(i4).f2(d12);
        long n2 = pth.n(cccVar.to_id);
        boolean z5 = z3;
        TLObject f22 = rd7.w1(i4).f2(n2);
        boolean z6 = cccVar.can_upgrade && !cccVar.converted && cccVar.upgrade_stars > 0 && !cccVar.upgraded;
        if (n2 != 0 && cccVar.auction_acquired && f22 != null) {
            spannableStringBuilder5.append((CharSequence) md6.M0(2131750314, null)).append((CharSequence) " ");
            if (!(f22 instanceof w8d) ? !(!(f22 instanceof jlb) || ((jlb) f22).photo == null) : ((w8d) f22).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                zd0 zd0Var2 = new zd0(18.0f, i4, b82Var);
                md0 md0Var = zd0Var2.c;
                md0Var.q(f22);
                zd0Var2.b.S(f22, md0Var, null);
                spannableStringBuilder5.setSpan(zd0Var2, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) pth.t(f22));
        } else if (!z5) {
            spannableStringBuilder5.append((CharSequence) md6.M0(cccVar.prepaid_upgrade ? 2131750308 : 2131750317, null)).append((CharSequence) " ");
            if (!(f2 instanceof w8d) ? !(!(f2 instanceof jlb) || ((jlb) f2).photo == null) : ((w8d) f2).photo != null) {
                spannableStringBuilder5.append((CharSequence) "a ");
                zd0 zd0Var3 = new zd0(18.0f, i4, b82Var);
                md0 md0Var2 = zd0Var3.c;
                md0Var2.q(f2);
                zd0Var3.b.S(f2, md0Var2, null);
                spannableStringBuilder5.setSpan(zd0Var3, spannableStringBuilder5.length() - 2, spannableStringBuilder5.length() - 1, 33);
            }
            spannableStringBuilder5.append((CharSequence) pth.t(f2));
        } else if (cccVar.gift_num <= 0 || (cwcVar = cccVar.gift) == null || (str3 = cwcVar.title) == null) {
            spannableStringBuilder5.append((CharSequence) md6.M0(2131750319, null));
        } else {
            spannableStringBuilder5.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) md6.E(cccVar.gift_num, ','));
        }
        boolean z7 = ((n57Var.c4() && !z5) || !cccVar.converted) && cccVar.convert_stars > 0 && ((int) rd7.w1(i4).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i4).getCurrentTime() - n57Var.k.date) > 0 && !cccVar.refunded;
        if (cccVar.refunded) {
            X2 = md6.M0(2131750345, null);
        } else {
            h1d h1dVar2 = cccVar.message;
            if (h1dVar2 != null && !TextUtils.isEmpty(h1dVar2.text)) {
                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(cccVar.message.text);
                textPaint.setTextSize(pm.M(13.0f));
                n57.b(spannableStringBuilder6, cccVar.message.entities, false, false, true, true, 0);
                X2 = n57.Q5(lw3.m(spannableStringBuilder6, textPaint.getFontMetricsInt(), false, null, 0), cccVar.message.entities, textPaint.getFontMetricsInt(), false);
            } else if (cccVar.auction_acquired) {
                X2 = md6.a0(null, null, 2131750300, md6.E(cccVar.gift.stars + cccVar.upgrade_stars, ','));
            } else if (z4) {
                X2 = cccVar.converted ? md6.H(',', "Gift2ActionConvertedInfo", (int) j) : (!z7 || j <= 0) ? pm.X2(md6.M0(2131750338, null)) : pm.X2(md6.H(',', "Gift2ActionInfoChannel", (int) j));
            } else if (z5) {
                X2 = (!cccVar.converted || j <= 0) ? cccVar.can_upgrade ? pm.X2(md6.M0(2131750322, null)) : pm.X2(md6.M0(2131750323, null)) : md6.H(',', "Gift2ActionConvertedInfo", (int) j);
            } else if (z6) {
                X2 = pm.X2(n57Var.c4() ? md6.a0(null, null, 2131750310, hif.l(b2)) : md6.M0(2131750311, null));
            } else {
                X2 = n57Var.c4() ? (!z7 || j <= 0) ? cccVar.can_upgrade ? pm.X2(md6.a0(null, null, 2131750331, hif.l(b2))) : pm.X2(md6.a0(null, null, 2131750332, hif.l(b2))) : pm.X2(md6.K("Gift2ActionOutInfo", (int) j, ',', hif.l(b2))) : cccVar.converted ? md6.H(',', "Gift2ActionConvertedInfo", (int) j) : cccVar.saved ? !z7 ? md6.M0(2131750346, null) : md6.M0(2131750325, null) : !z7 ? md6.M0(2131750347, null) : pm.X2(md6.H(',', "Gift2ActionInfo", (int) j));
            }
        }
        cwc cwcVar3 = cccVar.gift;
        if (cwcVar3 == null || !cwcVar3.limited) {
            str4 = null;
            str5 = null;
        } else {
            int i5 = cwcVar3.availability_total;
            if (i5 > 1500) {
                c = 0;
                valueOf = pm.p0(i5, 0);
            } else {
                c = 0;
                valueOf = Integer.valueOf(i5);
            }
            Object[] objArr = new Object[1];
            objArr[c] = valueOf;
            str4 = null;
            str5 = md6.a0(null, null, 2131750013, objArr);
        }
        CharSequence M04 = md6.M0(2131754619, str4);
        CharSequence charSequence4 = M04;
        charSequence4 = M04;
        if (!n57Var.c4() && z6) {
            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
            spannableStringBuilder7.append("^  ");
            jm2 jm2Var = new jm2(R.drawable.gift_unpack, 0);
            jm2Var.L = 0.8f;
            jm2Var.M = 0.8f;
            spannableStringBuilder7.setSpan(jm2Var, 0, 1, 33);
            spannableStringBuilder7.append(md6.M0(2131749751, null));
            charSequence4 = spannableStringBuilder7;
        }
        cwc cwcVar4 = cccVar.gift;
        if (cwcVar4 == null || cwcVar4.released_by == null || (q = pth.q(rd7.w1(i4).f2(pth.n(cccVar.gift.released_by)))) == null) {
            spannableStringBuilder = null;
        } else {
            String a02 = md6.a0(null, null, 2131750327, "@".concat(q));
            int[] iArr = bta.E3;
            int indexOf = a02.indexOf("**");
            int indexOf2 = a02.indexOf("**", indexOf + 1);
            String replace = a02.replace("**", "");
            if (indexOf < 0 || indexOf2 < 0 || (i2 = indexOf2 - indexOf) <= 2) {
                indexOf = -1;
                i = 0;
            } else {
                i = i2 - 2;
            }
            spannableStringBuilder = new SpannableStringBuilder(replace);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new a92((byte) 1), indexOf, i + indexOf, 0);
            }
        }
        n(spannableStringBuilder5, spannableStringBuilder, X2, false, charSequence4, 11, str5, this.n, true);
    }

    @Override // x51
    public final int x() {
        n57 n57Var = this.i;
        if (n57Var == null || n57Var.D != 30) {
            return 0;
        }
        return pm.M(16.0f);
    }

    @Override // x51
    public final int z() {
        n57 n57Var = this.i;
        return (n57Var == null || n57Var.D != 30) ? 16 : 14;
    }
}
