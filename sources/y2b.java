// default package

import android.content.Context;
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
import org.telegram.tlgen.TLMethod_payments_convertStarGift;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ y2b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x01b5, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a2, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b7, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e8  */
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
        v5b v5bVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        q8b C;
        TLRPC.Message message;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        long j4;
        String str2;
        boolean z3;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        int i3;
        m6b m6bVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 0;
        byte b4 = 1;
        long j5 = 0;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                k6b k6bVar = o6bVar.W1;
                l61 l61Var = o6bVar.b2;
                w5b w5bVar = o6bVar.J2.h;
                ImageReceiver imageReceiver = (w5bVar == null || (v5bVar = w5bVar.c) == null) ? null : ((y5b) v5bVar).d;
                mf0 mf0Var = k6bVar.d[0];
                if (imageReceiver != null && mf0Var != null && mf0Var.getImageReceiver() != null) {
                    cd9 x = imageReceiver.x();
                    cd9 x2 = mf0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        mf0Var.setImageDrawable(x);
                    }
                }
                k6bVar.b.setAlpha(1.0f);
                k6bVar.c.setAlpha(0.0f);
                if (!o6bVar.l2 || o6bVar.Q1 == null || o6bVar.A2 == null || o6bVar.v1() < 0 || o6bVar.A2.b(o6bVar.v1()) < 0) {
                    l61Var.setFilled(true);
                    l61Var.i(wi6.M0(2131747424, null), true, true);
                    l61Var.g(null, true);
                    l61Var.setOnClickListener(new v2b(o6bVar, (byte) 17));
                    break;
                } else {
                    l61Var.setFilled(false);
                    int b5 = o6bVar.A2.b(o6bVar.v1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) wi6.M0(2131749755, null));
                    Object obj = o6bVar.A2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new bn(document, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    l61Var.i(spannableStringBuilder, r5, r5);
                    l61Var.g(null, r5);
                    l61Var.setOnClickListener(new x2b(o6bVar, b5, r5));
                    break;
                }
                break;
            case 1:
                if (o6bVar.q1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(o6bVar.q1().title);
                    sb.append(" #");
                    str = j47.m(o6bVar.q1().num, ',', sb);
                } else {
                    str = "";
                }
                b41 I = o6bVar.j().I(R.raw.gift_upgrade, wi6.M0(2131749749, null), bm.W2(wi6.a0(null, null, 2131749750, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                on4 on4Var = o6bVar.R1;
                if (on4Var != null) {
                    on4Var.c(true);
                    break;
                }
                break;
            case 2:
                o6bVar.j1.B0(((o6b) o6bVar.P2.d).O2.length - 1);
                break;
            case 3:
                o6bVar.dismiss();
                break;
            case 4:
                if (o6bVar.t3 != null) {
                    long j6 = 0;
                    for (int i4 = 0; i4 < o6bVar.t3.invoice.prices.size(); i4++) {
                        j6 += o6bVar.t3.invoice.prices.get(i4).amount;
                    }
                    Context context = o6bVar.getContext();
                    ArrayList arrayList = o6bVar.q3;
                    k0c k0cVar = o6bVar.H0;
                    m6b m6bVar2 = new m6b(context, k0cVar);
                    m6bVar2.R1 = arrayList;
                    float f = m6bVar2.s0 / bm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(m6bVar2.getContext(), R.drawable.star, 0, 0, k0cVar);
                    m6bVar2.S1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-bm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = n6f.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = m6bVar2.O1;
                    linearLayout.addView(limitPreviewView, s);
                    m6bVar2.U0(j6);
                    int i5 = p0c.A6;
                    TextView b6 = sef.b(context, 20.0f, i5, true, null);
                    nu9.q(b6, 17, null, 2131749768);
                    m6bVar2.setTitle(wi6.M0(2131749768, null));
                    linearLayout.addView(b6, n6f.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b7 = sef.b(context, 14.0f, i5, false, null);
                    nu9.q(b7, 17, null, 2131749769);
                    linearLayout.addView(b7, n6f.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(m6bVar2.a).getCurrentTime();
                    vvb vvbVar = new vvb(context, k0cVar);
                    int i6 = 0;
                    boolean z4 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            if (!z4) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj2 = arrayList.get(i7);
                                    i7++;
                                    TL_stars.StarGiftUpgradePrice starGiftUpgradePrice2 = (TL_stars.StarGiftUpgradePrice) obj2;
                                    Date date = new Date(starGiftUpgradePrice2.date * 1000);
                                    vvbVar.g(wi6.D0().o0().format(date) + ", " + wi6.D0().p0().format(date), fbb.c1(false, "⭐️ ".concat(wi6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(vvbVar, n6f.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b8 = sef.b(context, 12.0f, p0c.s6, false, null);
                            nu9.q(b8, 17, null, 2131749771);
                            linearLayout.addView(b8, n6f.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = m6bVar2.s0 / bm.p;
                            FrameLayout frameLayout = new FrameLayout(m6bVar2.getContext());
                            m6bVar2.P1 = frameLayout;
                            r1c.h(p0c.b5, m6bVar2.H0, frameLayout);
                            View view = new View(m6bVar2.getContext());
                            r1c.h(p0c.X6, m6bVar2.H0, view);
                            m6bVar2.P1.addView(view, n6f.a(-1.0f, 1.0f / bm.p, 55));
                            l61 l61Var2 = new l61(m6bVar2.H0, m6bVar2.getContext(), true);
                            m6bVar2.Q1 = l61Var2;
                            float f6 = f5 + 16.0f;
                            m6bVar2.P1.addView(l61Var2, n6f.d(-1, 48.0f, xw7.D1, f6, 16.0f, f6, 16.0f));
                            m6bVar2.b.addView(m6bVar2.P1, n6f.e(-1, -2, 87));
                            bi9 bi9Var = m6bVar2.j1;
                            bi9Var.setPadding(bi9Var.getPaddingLeft(), bi9Var.getPaddingTop(), bi9Var.getPaddingRight(), bm.M(80.0f) + bi9Var.getPaddingBottom());
                            m6bVar2.Q1.i(o6b.k2(wi6.M0(2131743365, null)), false, true);
                            m6bVar2.Q1.setOnClickListener(new wsa(m6bVar2, (byte) 10));
                            o6bVar.k2 = m6bVar2;
                            m6bVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                                Date date2 = new Date(r11.date * 1000);
                                vvbVar.g(wi6.D0().o0().format(date2) + ", " + wi6.D0().p0().format(date2), fbb.c1(false, "⭐️ ".concat(wi6.E((int) r11.upgrade_stars, ',')), 0.8f, null), null, null);
                                z4 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 5:
                e T = LaunchActivity.T();
                o6bVar.dismiss();
                if (T != null) {
                    T.presentFragment(new hub());
                    break;
                }
                break;
            case 6:
                o6bVar.dismiss();
                break;
            case 7:
                new lv8((e) new vv0(o6bVar, b2), 12, false).show();
                break;
            case 8:
                n49 n49Var = o6bVar.l3;
                if (n49Var != null) {
                    n49Var.run();
                }
                o6bVar.dismiss();
                break;
            case 9:
                n49 n49Var2 = o6bVar.l3;
                if (n49Var2 != null) {
                    n49Var2.run();
                }
                o6bVar.dismiss();
                break;
            case 10:
                new uk5(o6bVar.getContext()).show();
                break;
            case 11:
                n49 n49Var3 = o6bVar.l3;
                if (n49Var3 != null) {
                    n49Var3.run();
                }
                o6bVar.dismiss();
                break;
            case 12:
                o6bVar.b2.setLoading(false);
                o6bVar.D2(0, true, null);
                break;
            case 13:
                o6b o6bVar2 = this.b;
                l61 l61Var3 = o6bVar2.b2;
                if (!l61Var3.R) {
                    TL_stars.InputSavedStarGift t1 = o6bVar2.t1();
                    fc7 fc7Var = o6bVar2.B2;
                    if (fc7Var == null || (message = fc7Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = o6bVar2.z2;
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
                    TLRPC.Document document3 = document2;
                    boolean z5 = z;
                    l61Var3.setLoading(true);
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.unsave = z5;
                    tLMethod_payments_saveStarGift.stargift = t1;
                    if (o6bVar2.z2 == null || (C = a9b.v(o6bVar2.a, false).C(o6bVar2.O1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(o6bVar2.z2, tLMethod_payments_saveStarGift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(o6bVar2.a).sendRequest(tLMethod_payments_saveStarGift, new h87(o6bVar2, z2, document3, z5, tLMethod_payments_saveStarGift));
                    break;
                }
                break;
            case 14:
                final o6b o6bVar3 = this.b;
                long e = znc.h(o6bVar3.a).e();
                final TL_stars.InputSavedStarGift t12 = o6bVar3.t1();
                if (t12 != null) {
                    fc7 fc7Var2 = o6bVar3.B2;
                    if (fc7Var2 != null) {
                        i2 = fc7Var2.k.date;
                        boolean Y3 = fc7Var2.Y3();
                        TLRPC.Message message3 = o6bVar3.B2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                long n2 = peer != null ? qi3.n(peer) : Y3 ? fc7.E0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? qi3.n(peer2) : Y3 ? e : fc7.E0(o6bVar3.B2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                                long j7 = n2;
                                j3 = e;
                                j4 = j7;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = o6bVar3.z2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : qi3.n(savedStarGift2.from_id);
                            j2 = o6bVar3.z2.convert_stars;
                            j3 = e;
                            j4 = o6bVar3.O1;
                        }
                    }
                    int max = Math.max(1, (((int) pk7.u1(o6bVar3.a).n4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(o6bVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar3.H0, o6bVar3.getContext());
                    String M0 = wi6.M0(2131750138, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.W2(wi6.G(max, "Gift2ConvertText2", (moc.C(n) || n == j) ? wi6.M0(2131744430, null) : qi3.s(n), wi6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j4;
                    final long j9 = j3;
                    final long j10 = j2;
                    alertDialog$Builder.j(wi6.M0(2131750145, null), new vd() { // from class: n4b
                        @Override // vd
                        public final void u(de deVar2, int i8) {
                            o6b o6bVar4 = o6b.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = t12;
                            long j11 = j8;
                            long j12 = j9;
                            long j13 = j10;
                            o6bVar4.getClass();
                            de deVar3 = new de(3, null, a.b);
                            deVar3.r(500L);
                            TLMethod_payments_convertStarGift tLMethod_payments_convertStarGift = new TLMethod_payments_convertStarGift();
                            tLMethod_payments_convertStarGift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(o6bVar4.a).sendRequest(tLMethod_payments_convertStarGift, new k3b(o6bVar4, deVar3, j11, j12, j13));
                        }
                    });
                    vu8.z(null, 2131752564, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                gp2[] gp2VarArr = o6bVar.u3;
                l61 l61Var4 = o6bVar.b2;
                if (o6bVar.Z2.b == 1 && !o6bVar.I) {
                    TL_stars.InputSavedStarGift t13 = o6bVar.t1();
                    fc7 fc7Var3 = o6bVar.B2;
                    if (fc7Var3 != null) {
                        TLRPC.MessageAction messageAction3 = fc7Var3.k.action;
                        if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction3;
                            long j11 = tL_messageActionStarGift3.upgrade_stars;
                            str2 = tL_messageActionStarGift3.prepaid_upgrade_hash;
                            if (j11 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        TL_stars.SavedStarGift savedStarGift3 = o6bVar.z2;
                        if (savedStarGift3 != null) {
                            long j12 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j12 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(o6bVar.a).getCurrentTime();
                    if (o6bVar.r3 != null) {
                        for (int i8 = 0; i8 < o6bVar.r3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) o6bVar.r3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (o6bVar.t3 != null) {
                                    for (int i9 = 0; i9 < o6bVar.t3.invoice.prices.size(); i9++) {
                                        j5 += o6bVar.t3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j13 = j5;
                                if (i3 > 0 && !o6bVar.s3) {
                                    o6bVar.s3 = true;
                                    if (o6bVar.r3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            o6bVar.r3.remove(0);
                                        }
                                    }
                                    TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = pk7.u1(o6bVar.a).l1(o6bVar.O1);
                                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = o6bVar.q2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = t13;
                                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = by0.u(o6bVar.H0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_getPaymentForm, new o4b(o6bVar, b4));
                                }
                                if (z3) {
                                    l61Var4.i(fbb.V0(wi6.a0(null, null, 2131749777, Long.valueOf(j13)), 1.13f, gp2VarArr), true, true);
                                } else {
                                    l61Var4.i(fbb.V0(wi6.a0(null, null, 2131749978, Long.valueOf(j13)), 1.13f, gp2VarArr), true, true);
                                }
                                m6bVar = o6bVar.k2;
                                if (m6bVar != null) {
                                    m6bVar.U0(j13);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? bm.h0(i11, false, true) : wi6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    io ioVar = l61Var4.e;
                                    ioVar.E = false;
                                    ioVar.F = true;
                                    ioVar.G = true;
                                    ioVar.H = false;
                                    ioVar.I = false;
                                    l61Var4.g(wi6.a0(null, null, 2131749776, h0), true);
                                    bm.h3(o6bVar.v3, 1000L);
                                    break;
                                } else {
                                    l61Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (o6bVar.t3 != null) {
                    }
                    long j132 = j5;
                    if (i3 > 0) {
                        o6bVar.s3 = true;
                        if (o6bVar.r3 != null) {
                        }
                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm2 = new TLMethod_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = by0.u(o6bVar.H0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_getPaymentForm2, new o4b(o6bVar, b4));
                    }
                    if (z3) {
                    }
                    m6bVar = o6bVar.k2;
                    if (m6bVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                o6bVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = o6bVar.z2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    q8b C2 = a9b.v(o6bVar.a, false).C(o6bVar.O1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = o6bVar.z2;
                        C2.n(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift2 = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift2.stargift = o6bVar.t1();
                    tLMethod_payments_saveStarGift2.unsave = o6bVar.z2.unsaved;
                    ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_payments_saveStarGift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = o6bVar.z2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((r8b) o6bVar.A2).r(savedStarGift6, !z6, false)) {
                    new a59(o6bVar.getContext(), o6bVar.O1, o6bVar.z2, o6bVar.H0, new f3b(o6bVar, b3)).show();
                    break;
                } else if (z6) {
                    xu2.u(null, 2131749780, o6bVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    o6bVar.j().I(R.raw.ic_pin, wi6.M0(2131749987, null), wi6.M0(2131749988, null)).j();
                    break;
                }
            case 18:
                o6bVar.f2();
                break;
            case 19:
                o6bVar.W1();
                break;
            case 20:
                o6bVar.V1();
                break;
            case 21:
                o6bVar.X1();
                break;
            case 22:
                long p1 = o6bVar.p1();
                if (p1 != 0) {
                    o6bVar.Y1(p1);
                    break;
                }
                break;
            case 23:
                o6b o6bVar4 = this.b;
                TL_stars.InputSavedStarGift t14 = o6bVar4.t1();
                if (t14 != null) {
                    long e2 = znc.h(o6bVar4.a).e();
                    fc7 fc7Var4 = o6bVar4.B2;
                    if (fc7Var4 != null && (message2 = fc7Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = qi3.n(peer3);
                            }
                            long j14 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, o6bVar4.H0, o6bVar4.getContext());
                            String M02 = wi6.M0(2131750130, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = wi6.M0(2131750129, null);
                            alertDialog$Builder2.j(wi6.M0(2131751554, null), new ut0((Object) o6bVar4, (Object) t14, j14, (byte) 9));
                            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (o6bVar4.z2 != null) {
                        e2 = o6bVar4.O1;
                        long j142 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, o6bVar4.H0, o6bVar4.getContext());
                        String M022 = wi6.M0(2131750130, null);
                        de deVar22 = alertDialog$Builder22.a;
                        deVar22.S = M022;
                        deVar22.U = wi6.M0(2131750129, null);
                        alertDialog$Builder22.j(wi6.M0(2131751554, null), new ut0((Object) o6bVar4, (Object) t14, j142, (byte) 9));
                        alertDialog$Builder22.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                o6bVar.T1(true);
                break;
            case 25:
                o6bVar.Q1();
                break;
            case 26:
                o6bVar.N1();
                break;
            case 27:
                o6bVar.y2();
                break;
            case 28:
                o6bVar.w2();
                break;
            default:
                o6bVar.dismiss();
                e T2 = LaunchActivity.T();
                TL_stars.TL_starGiftUnique A1 = o6bVar.A1();
                if (T2 != null && A1 != null) {
                    om3 om3Var = new om3(ho4.j(4, "onlySelect", "dialogsType", true));
                    om3Var.E2 = new ve8(o6bVar, A1, om3Var, b2);
                    T2.presentFragment(om3Var);
                    break;
                }
                break;
        }
    }
}
