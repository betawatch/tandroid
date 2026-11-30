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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ vta(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x01ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d9, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ee, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0221  */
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
        rwa rwaVar;
        String str;
        int i;
        boolean z;
        TLRPC.Document document2;
        boolean z2;
        mza C;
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
        ixa ixaVar;
        JSONObject u;
        TLRPC.Message message2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                gxa gxaVar = kxaVar.a2;
                d51 d51Var = kxaVar.f2;
                swa swaVar = kxaVar.K2.h;
                ImageReceiver imageReceiver = (swaVar == null || (rwaVar = swaVar.c) == null) ? null : ((uwa) rwaVar).d;
                de0 de0Var = gxaVar.d[0];
                if (imageReceiver != null && de0Var != null && de0Var.getImageReceiver() != null) {
                    j49 y = imageReceiver.y();
                    j49 y2 = de0Var.getImageReceiver().y();
                    if (y2 != null) {
                        if (y != null) {
                            y2.O(false, y.o());
                        }
                    } else if (y != null) {
                        imageReceiver.f();
                        de0Var.setImageDrawable(y);
                    }
                }
                gxaVar.b.setAlpha(1.0f);
                gxaVar.c.setAlpha(0.0f);
                if (!kxaVar.m2 || kxaVar.U1 == null || kxaVar.B2 == null || kxaVar.x1() < 0 || kxaVar.B2.b(kxaVar.x1()) < 0) {
                    d51Var.setFilled(true);
                    d51Var.i(sc6.M0(2131747550, null), true, true);
                    d51Var.g(null, true);
                    d51Var.setOnClickListener(new tta(kxaVar, (byte) 10));
                    break;
                } else {
                    d51Var.setFilled(false);
                    int b4 = kxaVar.B2.b(kxaVar.x1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) sc6.M0(2131749793, null));
                    Object obj = kxaVar.B2.get(b4);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift.getDocument()) == null) {
                        r5 = 1;
                    } else {
                        spannableStringBuilder.append((CharSequence) " e");
                        r5 = 1;
                        spannableStringBuilder.setSpan(new gm(document, d51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    d51Var.i(spannableStringBuilder, r5, r5);
                    d51Var.g(null, r5);
                    d51Var.setOnClickListener(new uta(kxaVar, b4, r5));
                    break;
                }
                break;
            case 1:
                if (kxaVar.s1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(kxaVar.s1().title);
                    sb.append(" #");
                    str = uv6.m(kxaVar.s1().num, ',', sb);
                } else {
                    str = "";
                }
                w21 I = kxaVar.j().I(R.raw.gift_upgrade, sc6.M0(2131749787, null), gl.T2(sc6.a0(null, null, 2131749788, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                pk4 pk4Var = kxaVar.V1;
                if (pk4Var != null) {
                    pk4Var.c(true);
                    break;
                }
                break;
            case 2:
                kxaVar.n1.y0(((kxa) kxaVar.O2.d).N2.length - 1);
                break;
            case 3:
                kxaVar.dismiss();
                break;
            case 4:
                if (kxaVar.q3 != null) {
                    long j4 = 0;
                    for (int i4 = 0; i4 < kxaVar.q3.invoice.prices.size(); i4++) {
                        j4 += kxaVar.q3.invoice.prices.get(i4).amount;
                    }
                    Context context = kxaVar.getContext();
                    ArrayList arrayList = kxaVar.n3;
                    kqb kqbVar = kxaVar.J0;
                    ixa ixaVar2 = new ixa(context, kqbVar);
                    ixaVar2.V1 = arrayList;
                    float f = ixaVar2.u0 / gl.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(ixaVar2.getContext(), R.drawable.star, 0, 0, kqbVar);
                    ixaVar2.W1 = limitPreviewView;
                    limitPreviewView.setTranslationY(-gl.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = que.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = ixaVar2.S1;
                    linearLayout.addView(limitPreviewView, s);
                    ixaVar2.Z0(j4);
                    int i5 = pqb.G6;
                    TextView b5 = y2f.b(context, 20.0f, i5, true, null);
                    ck9.q(b5, 17, null, 2131749806);
                    ixaVar2.setTitle(sc6.M0(2131749806, null));
                    linearLayout.addView(b5, que.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = y2f.b(context, 14.0f, i5, false, null);
                    ck9.q(b6, 17, null, 2131749807);
                    linearLayout.addView(b6, que.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(ixaVar2.a).getCurrentTime();
                    xlb xlbVar = new xlb(context, kqbVar);
                    boolean z4 = false;
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((TL_stars.StarGiftUpgradePrice) arrayList.get(i)).date)) {
                            Date date = new Date(r9.date * 1000);
                            xlbVar.g(sc6.D0().o0().format(date) + ", " + sc6.D0().p0().format(date), b2b.a1(false, "⭐️ ".concat(sc6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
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
                            xlbVar.g(sc6.D0().o0().format(date2) + ", " + sc6.D0().p0().format(date2), b2b.a1(false, "⭐️ ".concat(sc6.E((int) starGiftUpgradePrice2.upgrade_stars, ',')), 0.8f, null), null, null);
                        }
                    }
                    float f2 = f + 14.0f;
                    linearLayout.addView(xlbVar, que.s(-1, -2, 7, f2, 16.0f, f2, 15.0f));
                    TextView b7 = y2f.b(context, 12.0f, pqb.y6, false, null);
                    ck9.q(b7, 17, null, 2131749809);
                    linearLayout.addView(b7, que.t(-1, -2, 17, 32, 0, 32, 15));
                    float f3 = ixaVar2.u0 / gl.p;
                    FrameLayout frameLayout = new FrameLayout(ixaVar2.getContext());
                    ixaVar2.T1 = frameLayout;
                    nrb.h(pqb.h5, ixaVar2.J0, frameLayout);
                    View view = new View(ixaVar2.getContext());
                    nrb.h(pqb.d7, ixaVar2.J0, view);
                    ixaVar2.T1.addView(view, que.a(-1.0f, 1.0f / gl.p, 55));
                    d51 d51Var2 = new d51(ixaVar2.J0, ixaVar2.getContext(), true);
                    ixaVar2.U1 = d51Var2;
                    float f4 = f3 + 16.0f;
                    ixaVar2.T1.addView(d51Var2, que.d(-1, 48.0f, ep7.D1, f4, 16.0f, f4, 16.0f));
                    ixaVar2.b.addView(ixaVar2.T1, que.e(-1, -2, 87));
                    l99 l99Var = ixaVar2.n1;
                    l99Var.setPadding(l99Var.getPaddingLeft(), l99Var.getPaddingTop(), l99Var.getPaddingRight(), gl.M(80.0f) + l99Var.getPaddingBottom());
                    ixaVar2.U1.i(kxa.l2(sc6.M0(2131743535, null)), false, true);
                    ixaVar2.U1.setOnClickListener(new ava(ixaVar2, (byte) 3));
                    kxaVar.l2 = ixaVar2;
                    ixaVar2.show();
                    break;
                }
                break;
            case 5:
                kxaVar.dismiss();
                break;
            case 6:
                new an8((e) new qu0(kxaVar, (byte) 13), 12, false).show();
                break;
            case 7:
                wv8 wv8Var = kxaVar.i3;
                if (wv8Var != null) {
                    wv8Var.run();
                }
                kxaVar.dismiss();
                break;
            case 8:
                new ve5(kxaVar.getContext()).show();
                break;
            case 9:
                wv8 wv8Var2 = kxaVar.i3;
                if (wv8Var2 != null) {
                    wv8Var2.run();
                }
                kxaVar.dismiss();
                break;
            case 10:
                Bundle bundle = new Bundle();
                long j5 = kxaVar.S1;
                if (j5 >= 0) {
                    bundle.putLong("user_id", j5);
                } else {
                    bundle.putLong("chat_id", -j5);
                }
                if (j5 == pdc.h(kxaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                kxa.h2(new ProfileActivity(bundle, null));
                break;
            case 11:
                wv8 wv8Var3 = kxaVar.i3;
                if (wv8Var3 != null) {
                    wv8Var3.run();
                }
                kxaVar.dismiss();
                break;
            case 12:
                kxa kxaVar2 = this.b;
                d51 d51Var3 = kxaVar2.f2;
                if (!d51Var3.R) {
                    TL_stars.InputSavedStarGift v1 = kxaVar2.v1();
                    y57 y57Var = kxaVar2.C2;
                    if (y57Var == null || (message = y57Var.k) == null) {
                        TL_stars.SavedStarGift savedStarGift = kxaVar2.A2;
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
                    d51Var3.setLoading(true);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.unsave = z5;
                    savestargift.stargift = v1;
                    if (kxaVar2.A2 == null || (C = wza.v(kxaVar2.a, false).C(kxaVar2.S1, false)) == null) {
                        z2 = false;
                    } else {
                        C.m(kxaVar2.A2, savestargift.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(kxaVar2.a).sendRequest(savestargift, new a27(kxaVar2, z2, document3, z5, savestargift));
                    break;
                }
                break;
            case 13:
                kxaVar.f2.setLoading(false);
                kxaVar.A2(0, true, null);
                break;
            case 14:
                final kxa kxaVar3 = this.b;
                final long e = pdc.h(kxaVar3.a).e();
                final TL_stars.InputSavedStarGift v12 = kxaVar3.v1();
                if (v12 != null) {
                    y57 y57Var2 = kxaVar3.C2;
                    if (y57Var2 != null) {
                        i2 = y57Var2.k.date;
                        boolean O3 = y57Var2.O3();
                        TLRPC.Message message3 = kxaVar3.C2.k;
                        if (message3 != null) {
                            TLRPC.MessageAction messageAction2 = message3.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                                j3 = peer != null ? fg3.n(peer) : O3 ? y57.B0(message3) : e;
                                TLRPC.Peer peer2 = tL_messageActionStarGift2.from_id;
                                n = peer2 != null ? fg3.n(peer2) : O3 ? e : y57.B0(kxaVar3.C2.k);
                                j = 2666000;
                                j2 = tL_messageActionStarGift2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        TL_stars.SavedStarGift savedStarGift2 = kxaVar3.A2;
                        if (savedStarGift2 != null) {
                            i2 = savedStarGift2.date;
                            n = ((savedStarGift2.flags & 2) == 0 || savedStarGift2.name_hidden) ? 2666000L : fg3.n(savedStarGift2.from_id);
                            j2 = kxaVar3.A2.convert_stars;
                            j3 = kxaVar3.S1;
                        }
                    }
                    long j6 = n;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) ce7.s1(kxaVar3.a).l4.D3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(kxaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar3.J0, kxaVar3.getContext());
                    String M0 = sc6.M0(2131750177, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(sc6.G(max, "Gift2ConvertText2", (cec.C(j6) || j6 == j) ? sc6.M0(2131744598, null) : fg3.s(j6), sc6.H(',', "Gift2ConvertStars", (int) j2)));
                    final long j8 = j2;
                    alertDialog$Builder.j(sc6.M0(2131750184, null), new ed() { // from class: jva
                        @Override // ed
                        public final void w(hd hdVar2, int i8) {
                            kxa kxaVar4 = kxa.this;
                            TL_stars.InputSavedStarGift inputSavedStarGift = v12;
                            long j9 = j7;
                            long j10 = e;
                            long j11 = j8;
                            kxaVar4.getClass();
                            hd hdVar3 = new hd(3, null, a.b);
                            hdVar3.q(500L);
                            TL_stars.convertStarGift convertstargift = new TL_stars.convertStarGift();
                            convertstargift.stargift = inputSavedStarGift;
                            ConnectionsManager.getInstance(kxaVar4.a).sendRequest(convertstargift, new lua(kxaVar4, hdVar3, j9, j10, j11));
                        }
                    });
                    km8.y(null, 2131752562, alertDialog$Builder, null);
                    break;
                }
                break;
            case 15:
                fn2[] fn2VarArr = kxaVar.r3;
                d51 d51Var4 = kxaVar.f2;
                if (kxaVar.W2.b == 1 && !kxaVar.J) {
                    TL_stars.InputSavedStarGift v13 = kxaVar.v1();
                    y57 y57Var3 = kxaVar.C2;
                    if (y57Var3 != null) {
                        TLRPC.MessageAction messageAction3 = y57Var3.k.action;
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
                        TL_stars.SavedStarGift savedStarGift3 = kxaVar.A2;
                        if (savedStarGift3 != null) {
                            long j10 = savedStarGift3.upgrade_stars;
                            str2 = savedStarGift3.prepaid_upgrade_hash;
                            if (j10 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(kxaVar.a).getCurrentTime();
                    long j11 = 0;
                    if (kxaVar.o3 != null) {
                        for (int i8 = 0; i8 < kxaVar.o3.size(); i8++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) kxaVar.o3.get(i8);
                            if (starGiftUpgradePrice.date >= currentTime2) {
                                i3 = i8;
                                if (kxaVar.q3 != null) {
                                    for (int i9 = 0; i9 < kxaVar.q3.invoice.prices.size(); i9++) {
                                        j11 += kxaVar.q3.invoice.prices.get(i9).amount;
                                    }
                                }
                                long j12 = j11;
                                if (i3 > 0 && !kxaVar.p3) {
                                    kxaVar.p3 = true;
                                    if (kxaVar.o3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            kxaVar.o3.remove(0);
                                        }
                                    }
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    if (TextUtils.isEmpty(str2)) {
                                        TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str2;
                                        tL_inputInvoiceStarGiftPrepaidUpgrade.peer = ce7.s1(kxaVar.a).j1(kxaVar.S1);
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
                                    } else {
                                        TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                                        tL_inputInvoiceStarGiftUpgrade.keep_original_details = kxaVar.r2.a.q;
                                        tL_inputInvoiceStarGiftUpgrade.stargift = v13;
                                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
                                    }
                                    u = xw0.u(kxaVar.J0, false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    ConnectionsManager.getInstance(kxaVar.a).sendRequest(tL_payments_getPaymentForm, new lva(kxaVar, b3));
                                }
                                if (z3) {
                                    d51Var4.i(b2b.T0(sc6.a0(null, null, 2131749815, Long.valueOf(j12)), 1.13f, fn2VarArr), true, true);
                                } else {
                                    d51Var4.i(b2b.T0(sc6.a0(null, null, 2131750017, Long.valueOf(j12)), 1.13f, fn2VarArr), true, true);
                                }
                                ixaVar = kxaVar.l2;
                                if (ixaVar != null) {
                                    ixaVar.Z0(j12);
                                }
                                if (starGiftUpgradePrice == null) {
                                    int i11 = starGiftUpgradePrice.date - currentTime2;
                                    String h0 = i11 < 86400 ? gl.h0(i11, false, true) : sc6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    gn gnVar = d51Var4.e;
                                    gnVar.E = false;
                                    gnVar.F = true;
                                    gnVar.G = true;
                                    gnVar.H = false;
                                    gnVar.I = false;
                                    d51Var4.g(sc6.a0(null, null, 2131749814, h0), true);
                                    gl.e3(kxaVar.s3, 1000L);
                                    break;
                                } else {
                                    d51Var4.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    i3 = -1;
                    if (kxaVar.q3 != null) {
                    }
                    long j122 = j11;
                    if (i3 > 0) {
                        kxaVar.p3 = true;
                        if (kxaVar.o3 != null) {
                        }
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                        if (TextUtils.isEmpty(str2)) {
                        }
                        u = xw0.u(kxaVar.J0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(kxaVar.a).sendRequest(tL_payments_getPaymentForm2, new lva(kxaVar, b3));
                    }
                    if (z3) {
                    }
                    ixaVar = kxaVar.l2;
                    if (ixaVar != null) {
                    }
                    if (starGiftUpgradePrice == null) {
                    }
                }
                break;
            case 16:
                kxaVar.onBackPressed();
                break;
            case 17:
                TL_stars.SavedStarGift savedStarGift4 = kxaVar.A2;
                if (savedStarGift4.unsaved) {
                    savedStarGift4.unsaved = false;
                    mza C2 = wza.v(kxaVar.a, false).C(kxaVar.S1, false);
                    if (C2 != null) {
                        TL_stars.SavedStarGift savedStarGift5 = kxaVar.A2;
                        C2.m(savedStarGift5, savedStarGift5.unsaved);
                    }
                    TL_stars.saveStarGift savestargift2 = new TL_stars.saveStarGift();
                    savestargift2.stargift = kxaVar.v1();
                    savestargift2.unsave = kxaVar.A2.unsaved;
                    ConnectionsManager.getInstance(kxaVar.a).sendRequest(savestargift2, null, 64);
                }
                TL_stars.SavedStarGift savedStarGift6 = kxaVar.A2;
                boolean z6 = savedStarGift6.pinned_to_top;
                if (((nza) kxaVar.B2).q(savedStarGift6, !z6, false)) {
                    new jw8(kxaVar.getContext(), kxaVar.S1, kxaVar.A2, kxaVar.J0, new yf0(kxaVar, (byte) 6)).show();
                    break;
                } else if (z6) {
                    ks2.v(null, 2131749818, kxaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    kxaVar.j().I(R.raw.ic_pin, sc6.M0(2131750026, null), sc6.M0(2131750027, null)).j();
                    break;
                }
            case 18:
                kxaVar.g2();
                break;
            case 19:
                kxaVar.X1();
                break;
            case 20:
                kxaVar.W1();
                break;
            case 21:
                kxaVar.Y1();
                break;
            case 22:
                long r1 = kxaVar.r1();
                if (r1 != 0) {
                    kxaVar.Z1(r1);
                    break;
                }
                break;
            case 23:
                kxa kxaVar4 = this.b;
                TL_stars.InputSavedStarGift v14 = kxaVar4.v1();
                if (v14 != null) {
                    long e2 = pdc.h(kxaVar4.a).e();
                    y57 y57Var4 = kxaVar4.C2;
                    if (y57Var4 != null && (message2 = y57Var4.k) != null) {
                        TLRPC.MessageAction messageAction4 = message2.action;
                        if (messageAction4 instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.Peer peer3 = ((TLRPC.TL_messageActionStarGift) messageAction4).peer;
                            if (peer3 != null) {
                                e2 = fg3.n(peer3);
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kxaVar4.J0, kxaVar4.getContext());
                            String M02 = sc6.M0(2131750169, null);
                            hd hdVar2 = alertDialog$Builder2.a;
                            hdVar2.S = M02;
                            hdVar2.U = sc6.M0(2131750168, null);
                            alertDialog$Builder2.j(sc6.M0(2131751555, null), new ps0((Object) kxaVar4, (Object) v14, e2, (byte) 9));
                            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (kxaVar4.A2 != null) {
                        e2 = kxaVar4.S1;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, kxaVar4.J0, kxaVar4.getContext());
                        String M022 = sc6.M0(2131750169, null);
                        hd hdVar22 = alertDialog$Builder22.a;
                        hdVar22.S = M022;
                        hdVar22.U = sc6.M0(2131750168, null);
                        alertDialog$Builder22.j(sc6.M0(2131751555, null), new ps0((Object) kxaVar4, (Object) v14, e2, (byte) 9));
                        alertDialog$Builder22.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 24:
                kxaVar.U1(true);
                break;
            case 25:
                kxaVar.R1();
                break;
            case 26:
                kxaVar.O1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique B1 = kxaVar.B1();
                new kv7(kxaVar.a, fg3.n(B1.owner_id), new vta(kxaVar, b2), kxaVar.J0, kxaVar.getContext(), B1).show();
                break;
            case 28:
                TL_stars.TL_starGiftUnique B12 = kxaVar.B1();
                new lx4(kxaVar.a, fg3.n(B12.owner_id), new vta(kxaVar, (byte) 5), kxaVar.J0, kxaVar.getContext(), B12).show();
                break;
            default:
                kxaVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique B13 = kxaVar.B1();
                if (S != null && B13 != null) {
                    dk3 dk3Var = new dk3(me4.j(4, "onlySelect", "dialogsType", true));
                    dk3Var.E2 = new n68((Object) kxaVar, (Object) B13, (Object) dk3Var, (byte) 14);
                    S.presentFragment(dk3Var);
                    break;
                }
                break;
        }
    }
}
