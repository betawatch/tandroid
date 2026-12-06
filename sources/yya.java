// default package

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ yya(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x01eb, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d8, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ed, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0220  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r5;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        t1b t1bVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        n4b C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        String str2;
        boolean z3;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        k2b k2bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 1;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                i2b i2bVar = m2bVar.W1;
                g61 g61Var = m2bVar.b2;
                u1b u1bVar = m2bVar.G2.h;
                ImageReceiver imageReceiver = (u1bVar == null || (t1bVar = u1bVar.c) == null) ? null : ((w1b) t1bVar).d;
                gf0 gf0Var = i2bVar.d[0];
                if (imageReceiver != null && gf0Var != null && gf0Var.getImageReceiver() != null) {
                    d99 y = imageReceiver.y();
                    d99 y2 = gf0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.P(false, y.p());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        gf0Var.setImageDrawable(y);
                    }
                }
                i2bVar.b.setAlpha(1.0f);
                i2bVar.c.setAlpha(0.0f);
                if (!m2bVar.i2 || m2bVar.Q1 == null || m2bVar.x2 == null || m2bVar.r1() < 0 || m2bVar.x2.b(m2bVar.r1()) < 0) {
                    g61Var.setFilled(true);
                    g61Var.i(fg6.M0(2131747506, null), true, true);
                    g61Var.g(null, true);
                    g61Var.setOnClickListener(new wya(m2bVar, (byte) 10));
                    break;
                } else {
                    g61Var.setFilled(false);
                    int b3 = m2bVar.x2.b(m2bVar.r1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fg6.M0(2131749794, null));
                    Object obj = m2bVar.x2.get(b3);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new um(document, g61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    g61Var.i(spannableStringBuilder, r5, r5);
                    g61Var.g(null, r5);
                    g61Var.setOnClickListener(new xya(m2bVar, b3, r5));
                    break;
                }
                break;
            case 1:
                if (m2bVar.m1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2bVar.m1().title);
                    sb.append(" #");
                    str = ez6.m(m2bVar.m1().num, ',', sb);
                } else {
                    str = "";
                }
                z31 I = m2bVar.j().I(R.raw.gift_upgrade, fg6.M0(2131749788, null), ul.U2(fg6.a0(null, null, 2131749789, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                xm4 xm4Var = m2bVar.R1;
                if (xm4Var != null) {
                    xm4Var.c(true);
                    break;
                }
                break;
            case 2:
                m2bVar.j1.z0(((m2b) m2bVar.K2.d).J2.length - 1);
                break;
            case 3:
                m2bVar.dismiss();
                break;
            case 4:
                if (m2bVar.m3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < m2bVar.m3.invoice.prices.size(); i4++) {
                        j4 += m2bVar.m3.invoice.prices.get(i4).amount;
                    }
                    Context context = m2bVar.getContext();
                    ArrayList arrayList = m2bVar.j3;
                    nvb nvbVar = m2bVar.H0;
                    k2b k2bVar2 = new k2b(context, nvbVar);
                    k2bVar2.R1 = arrayList;
                    float f = k2bVar2.s0 / ul.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(k2bVar2.getContext(), R.drawable.star, 0, 0, nvbVar);
                    k2bVar2.S1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-ul.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = n0f.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = k2bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    k2bVar2.T0(j4);
                    int i5 = svb.G6;
                    TextView b4 = s8f.b(context, 20.0f, i5, true, null);
                    to9.q(b4, 17, null, 2131749807);
                    k2bVar2.setTitle(fg6.M0(2131749807, null));
                    linearLayout.addView(b4, n0f.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b5 = s8f.b(context, 14.0f, i5, false, null);
                    to9.q(b5, 17, null, 2131749808);
                    linearLayout.addView(b5, n0f.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(k2bVar2.a).getCurrentTime();
                    zqb zqbVar = new zqb(context, nvbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            zqbVar.g(fg6.D0().o0().format(date) + ", " + fg6.D0().p0().format(date), c7b.b1(false, "⭐️ ".concat(fg6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
                            z4 = true;
                        }
                    }
                    if (!z4) {
                        int size = arrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj2 = arrayList.get(i7);
                            i7++;
                            TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                            Date date2 = new Date(starGiftUpgradePrice2.date * 1000);
                            zqbVar.g(fg6.D0().o0().format(date2) + ", " + fg6.D0().p0().format(date2), c7b.b1(false, "⭐️ ".concat(fg6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(zqbVar, n0f.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b6 = s8f.b(context, 12.0f, svb.y6, false, null);
                    to9.q(b6, 17, null, 2131749810);
                    linearLayout.addView(b6, n0f.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = k2bVar2.s0 / ul.p;
                    FrameLayout frameLayout = new FrameLayout(k2bVar2.getContext());
                    k2bVar2.P1 = frameLayout;
                    qwb.h(svb.h5, k2bVar2.H0, frameLayout);
                    View view = new View(k2bVar2.getContext());
                    qwb.h(svb.d7, k2bVar2.H0, view);
                    k2bVar2.P1.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 55));
                    g61 g61Var2 = new g61(k2bVar2.H0, k2bVar2.getContext(), true);
                    k2bVar2.Q1 = g61Var2;
                    float f4 = f3 + 16.0f;
                    k2bVar2.P1.addView(g61Var2, n0f.d(-1, 48.0f, yt7.D1, f4, 16.0f, f4, 16.0f));
                    k2bVar2.b.addView(k2bVar2.P1, n0f.e(-1, -2, 87));
                    ce9 ce9Var = k2bVar2.j1;
                    ce9Var.setPadding(ce9Var.getPaddingLeft(), ce9Var.getPaddingTop(), ce9Var.getPaddingRight(), ul.M(80.0f) + ce9Var.getPaddingBottom());
                    k2bVar2.Q1.i(m2b.f2(fg6.M0(2131743485, null)), false, true);
                    k2bVar2.Q1.setOnClickListener(new mya(k2bVar2, (byte) 4));
                    m2bVar.h2 = k2bVar2;
                    k2bVar2.show();
                    break;
                }
                break;
            case 5:
                m2bVar.dismiss();
                break;
            case 6:
                new tr8((e) new uv0(m2bVar, (byte) 13), 12, false).show();
                break;
            case 7:
                r09 r09Var = m2bVar.e3;
                if (r09Var != null) {
                    r09Var.run();
                }
                m2bVar.dismiss();
                break;
            case 8:
                new gi5(m2bVar.getContext()).show();
                break;
            case 9:
                r09 r09Var2 = m2bVar.e3;
                if (r09Var2 != null) {
                    r09Var2.run();
                }
                m2bVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = m2bVar.O1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == uic.h(m2bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                m2b.b2(new ProfileActivity(bundle, null));
                break;
            case 11:
                r09 r09Var3 = m2bVar.e3;
                if (r09Var3 != null) {
                    r09Var3.run();
                }
                m2bVar.dismiss();
                break;
            case 12:
                m2b m2bVar2 = this.b;
                g61 g61Var3 = m2bVar2.b2;
                if (!g61Var3.R) {
                    TL_stars.InputSavedStarGift p1 = m2bVar2.p1();
                    k97 k97Var = m2bVar2.y2;
                    if (k97Var == null || (message = k97Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = m2bVar2.w2;
                        if (savedStarGift != null) {
                            z = !savedStarGift.unsaved;
                            document2 = savedStarGift.gift.getDocument();
                        }
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            z = tL_messageActionStarGift.saved;
                            document2 = tL_messageActionStarGift.gift.getDocument();
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            z = tL_messageActionStarGiftUnique.saved;
                            document2 = tL_messageActionStarGiftUnique.gift.getDocument();
                        }
                    }
                    boolean z5 = z;
                    TLRPC.Document document3 = document2;
                    g61Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = p1;
                    if (m2bVar2.w2 == null || (C = x4b.v(m2bVar2.a, false).C(m2bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(m2bVar2.w2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(m2bVar2.a).sendRequest(savestargift, new l57(m2bVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                m2bVar.b2.setLoading(false);
                m2bVar.u2(0, true, null);
                break;
            case 14:
                final m2b m2bVar3 = this.b;
                final long e = uic.h(m2bVar3.a).e();
                final TL_stars.InputSavedStarGift p12 = m2bVar3.p1();
                if (p12 != null) {
                    k97 k97Var2 = m2bVar3.y2;
                    if (k97Var2 != null) {
                        i2 = k97Var2.k.date;
                        boolean P3 = k97Var2.P3();
                        TLRPC.Message message3 = m2bVar3.y2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? ai3.n(peer) : P3 ? k97.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? ai3.n(peer2) : P3 ? e : k97.B0(m2bVar3.y2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = m2bVar3.w2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : ai3.n(savedStarGift2.from_id);
                            j2 = m2bVar3.w2.convert_stars;
                            j3 = m2bVar3.O1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) qh7.s1(m2bVar3.a).n4.G3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(m2bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m2bVar3.H0, m2bVar3.getContext());
                    String M0 = fg6.M0(2131750178, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = ul.U2(fg6.G(max, "Gift2ConvertText2", (ijc.C(j6) || j6 == j) ? fg6.M0(2131744548, null) : ai3.s(j6), fg6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(fg6.M0(2131750185, null), new td() { // from class: l0b
                        @Override // td
                        public final void r(wd wdVar2, int i8) {
                            m2b m2bVar4 = m2b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = p12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            m2bVar4.getClass();
                            wd wdVar3 = new wd(3, null, a.b);
                            wdVar3.t(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(m2bVar4.a).sendRequest(convertstargift, new oza(m2bVar4, wdVar3, j9, j10, j11));
                        }
                    });
                    er8.y(null, 2131752563, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                ro2[] ro2VarArr = m2bVar.n3;
                g61 g61Var4 = m2bVar.b2;
                if (m2bVar.S2.b == 1 && !m2bVar.I) {
                    TL_stars.InputSavedStarGift p13 = m2bVar.p1();
                    k97 k97Var3 = m2bVar.y2;
                    if (k97Var3 != null) {
                        TLRPC.MessageAction messageAction3 = k97Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            long j9 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j9 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift3 = m2bVar.w2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(m2bVar.a).getCurrentTime();
                    long j11 = 0;
                    if (m2bVar.k3 != null) {
                        for (int i8 = 0; i8 < m2bVar.k3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) m2bVar.k3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (m2bVar.m3 != null) {
                                    for (int i9 = 0; i9 < m2bVar.m3.invoice.prices.size(); i9++) {
                                        j11 += m2bVar.m3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !m2bVar.l3) {
                                    m2bVar.l3 = true;
                                    if (m2bVar.k3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            m2bVar.k3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = qh7.s1(m2bVar.a).j1(m2bVar.O1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = m2bVar.n2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = p13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = ay0.u(m2bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(m2bVar.a).sendRequest(tL_payments_getPaymentForm, new n0b(m2bVar, b2));
                                }
                                if (z3) {
                                    g61Var4.i(c7b.U0(fg6.a0(null, null, 2131749816, Long.valueOf(j12)), 1.13f, ro2VarArr), true, true);
                                } else {
                                    g61Var4.i(c7b.U0(fg6.a0(null, null, 2131750018, Long.valueOf(j12)), 1.13f, ro2VarArr), true, true);
                                }
                                k2bVar = m2bVar.h2;
                                if (k2bVar != null) {
                                    k2bVar.T0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? ul.h0(i11, false, true) : fg6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    zn znVar = g61Var4.e;
                                    znVar.E = false;
                                    znVar.F = true;
                                    znVar.G = true;
                                    znVar.H = false;
                                    znVar.I = false;
                                    g61Var4.g(fg6.a0(null, null, 2131749815, h0), true);
                                    ul.f3(m2bVar.o3, 1000L);
                                    break;
                                } else {
                                    g61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (m2bVar.m3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        m2bVar.l3 = true;
                        if (m2bVar.k3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = ay0.u(m2bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(m2bVar.a).sendRequest(tL_payments_getPaymentForm2, new n0b(m2bVar, b2));
                    }
                    if (z3) {
                    }
                    k2bVar = m2bVar.h2;
                    if (k2bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                m2bVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = m2bVar.w2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    n4b C2 = x4b.v(m2bVar.a, false).C(m2bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = m2bVar.w2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = m2bVar.p1();
                    savestargift2.unsave = m2bVar.w2.unsaved;
                    ConnectionsManager.getInstance(m2bVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = m2bVar.w2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((o4b) m2bVar.x2).r(savedStarGift6, !z6, false)) {
                    new e19(m2bVar.getContext(), m2bVar.O1, m2bVar.w2, m2bVar.H0, new bh0(m2bVar, (byte) 7)).show();
                    break;
                } else if (z6) {
                    gu2.u(null, 2131749819, m2bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    m2bVar.j().I(R.raw.ic_pin, fg6.M0(2131750027, null), fg6.M0(2131750028, null)).j();
                    break;
                }
            case 18:
                m2bVar.a2();
                break;
            case 19:
                m2bVar.R1();
                break;
            case 20:
                m2bVar.Q1();
                break;
            case 21:
                m2bVar.S1();
                break;
            case 22:
                long l1 = m2bVar.l1();
                if (l1 != 0) {
                    m2bVar.T1(l1);
                    break;
                }
                break;
            case 23:
                m2b m2bVar4 = this.b;
                TL_stars.InputSavedStarGift p14 = m2bVar4.p1();
                if (p14 != null) {
                    long e2 = uic.h(m2bVar4.a).e();
                    k97 k97Var4 = m2bVar4.y2;
                    if (k97Var4 != null && (message2 = k97Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = ai3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, m2bVar4.H0, m2bVar4.getContext());
                            String M02 = fg6.M0(2131750170, null);
                            wd wdVar2 = alertDialog$Builder2.a;
                            wdVar2.S = M02;
                            wdVar2.U = fg6.M0(2131750169, null);
                            alertDialog$Builder2.j(fg6.M0(2131751556, null), new tt0((Object) m2bVar4, (Object) p14, e2, (byte) 9));
                            alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (m2bVar4.w2 != null) {
                        e2 = m2bVar4.O1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, m2bVar4.H0, m2bVar4.getContext());
                        String M022 = fg6.M0(2131750170, null);
                        wd wdVar22 = alertDialog$Builder22.a;
                        wdVar22.S = M022;
                        wdVar22.U = fg6.M0(2131750169, null);
                        alertDialog$Builder22.j(fg6.M0(2131751556, null), new tt0((Object) m2bVar4, (Object) p14, e2, (byte) 9));
                        alertDialog$Builder22.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                m2bVar.O1(true);
                break;
            case 25:
                m2bVar.L1();
                break;
            case 26:
                m2bVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v1 = m2bVar.v1();
                new b08(m2bVar.a, ai3.n(v1.owner_id), new yya(m2bVar, (byte) 3), m2bVar.H0, m2bVar.getContext(), v1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique v12 = m2bVar.v1();
                new m05(m2bVar.a, ai3.n(v12.owner_id), new yya(m2bVar, (byte) 5), m2bVar.H0, m2bVar.getContext(), v12).show();
                break;
            default:
                m2bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique v13 = m2bVar.v1();
                if (S != null && v13 != null) {
                    xl3 xl3Var = new xl3(xg4.j(4, "onlySelect", "dialogsType", true));
                    xl3Var.E2 = new db8((Object) m2bVar, (Object) v13, (Object) xl3Var, (byte) 14);
                    S.presentFragment(xl3Var);
                    break;
                }
                break;
        }
    }
}
