// default package

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ int n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ zy1(ko6 ko6Var, TLObject tLObject, TLRPC.TL_error tL_error, gz8 gz8Var, int i, jz8 jz8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = ko6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = gz8Var;
        this.n = i;
        this.s = jz8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tLMethod_payments_canPurchaseStore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        k1d k1dVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        m1d m1dVar;
        c cVar;
        y15 y15Var;
        qm0 qm0Var;
        im0 im0Var;
        byte b = this.a;
        int i = this.n;
        Object obj = this.r;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.s;
        Object obj5 = this.c;
        Object obj6 = this.d;
        Object obj7 = this.e;
        Object obj8 = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                c cVar2 = (c) obj8;
                ez1 ez1Var = (ez1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                h1d h1dVar = (h1d) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                k1d k1dVar2 = (k1d) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                zv1 zv1Var = chatActivityEnterView2.E3;
                y15 y15Var2 = new y15(context, ez1Var, chatActivityEnterView2.K4, new az1(cVar2, frameLayout, b2));
                y15Var2.c0 = true;
                y15Var2.a0 = true;
                y15Var2.M = bm.M(220.0f);
                y15Var2.L = 0;
                int i2 = ChatActivityEnterView.V7;
                zb2 G0 = chatActivityEnterView2.G0();
                sm0 sm0Var = chatActivityEnterView2.K1;
                y15Var2.S = (sm0Var == null || G0 == null || (qm0Var = G0.r) == null || (im0Var = qm0Var.w) == null) ? null : sm0Var.c(y15Var2, im0Var, false);
                y15Var2.W = new n11(y15Var2, h1dVar, (byte) 22);
                y15Var2.V = new op1(h1dVar, frameLayout, ez1Var, (byte) 8);
                h1dVar.setLanguageMenuUp(true);
                int J0 = chatActivityEnterView2.J0(p0c.A6);
                int M = layoutParams.topMargin - bm.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList2.size()) {
                    i4 += bm.M((i3 >= arrayList3.size() || arrayList3.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = bm.M(8.0f);
                if (zv1Var == null || zv1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    zv1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = bm.M(8.0f) + zv1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - bm.M(8.0f);
                int M4 = (M3 - i5) - bm.M(12.0f);
                boolean z = M < bm.M(198.0f) && M4 > M;
                if (z) {
                    y15Var2.T = i5;
                    y15Var2.U = M3;
                }
                int min = Math.min(i4, bm.M(286.0f));
                int M5 = bm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    m1d m1dVar2 = i6 < arrayList3.size() ? (m1d) arrayList3.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    String str = m1dVar2 != null ? m1dVar2.a : null;
                    boolean z2 = i6 == i;
                    a73 a73Var = cq3.J0;
                    m7 m7Var = new m7(context2, charSequence, str, J0, z2);
                    int i7 = J0;
                    FrameLayout frameLayout2 = frameLayout;
                    h1d h1dVar2 = h1dVar;
                    m7Var.setBackground(p0c.d0(p0c.p1(0.08f, i7), 2, -1));
                    if (m1dVar2 == null) {
                        m7Var.setOnClickListener(new ue((Object) y15Var2, (Object) k1dVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        k1dVar = k1dVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        m1dVar = m1dVar2;
                        y15Var = y15Var2;
                        J0 = i7;
                    } else {
                        J0 = i7;
                        c cVar4 = cVar2;
                        k1dVar = k1dVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        m1dVar = m1dVar2;
                        cVar = cVar4;
                        y15Var = y15Var2;
                        m7Var.setOnClickListener(new dg((Object) cVar4, (Object) m1dVar, J0, (Object) y15Var2, (byte) 3));
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(-1, bm.M(m1dVar != null ? 54.0f : 44.0f)));
                    i6++;
                    k1d k1dVar3 = k1dVar;
                    cVar2 = cVar;
                    k1dVar2 = k1dVar3;
                    y15Var2 = y15Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    h1dVar = h1dVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                ViewGroup viewGroup = frameLayout;
                h1d h1dVar3 = h1dVar;
                y15 y15Var3 = y15Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout3 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout3.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                y15Var3.a(frameLayout3, Math.round(min2 / bm.p) + 12, null);
                frameLayout3.setBackground(null);
                if (frameLayout3.getParent() instanceof View) {
                    ((View) frameLayout3.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new au(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.w6 = y15Var3;
                y15Var3.R = new hp1(cVar5, y15Var3, h1dVar3, viewGroup, (byte) 5);
                viewGroup.addView(y15Var3, new FrameLayout.LayoutParams(-1, -1));
                y15Var3.setFocusableInTouchMode(true);
                y15Var3.setOnKeyListener(new bz1(y15Var3, (byte) 0));
                y15Var3.requestFocus();
                y15Var3.g();
                break;
            case 1:
                c cVar6 = (c) obj8;
                h1d h1dVar4 = (h1d) obj5;
                FrameLayout frameLayout4 = (FrameLayout) obj6;
                ez1 ez1Var2 = (ez1) obj7;
                RectF rectF = (RectF) obj4;
                k1d k1dVar4 = (k1d) obj;
                cVar6.getClass();
                h1dVar4.getLocationInWindow(new int[2]);
                frameLayout4.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ez1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + r1[0]) - r2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + r1[1]) - r2[1]);
                ez1Var2.setLayoutParams(layoutParams2);
                ez1Var2.post(new zy1(cVar6, ez1Var2, frameLayout4, h1dVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, k1dVar4));
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                n86 n86Var = (n86) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.G1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        pk7.u1(launchActivity.P).f4(tL_messages_chats.chats, false);
                        iArr4[0] = launchActivity.A0(this.n, n86Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    n86Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                launchActivity.G0(dk.E(launchActivity, wi6.M0(2131751410, null), wi6.M0(2131748564, null)));
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                n86 n86Var2 = (n86) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.G1;
                try {
                    n86Var2.run();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                if (tLObject2 != null) {
                    pk7.u1(i).m4(authorizationform.users, false);
                    launchActivity2.u0(new jb8(5, tLMethod_account_getAuthorizationForm.bot_id, tLMethod_account_getAuthorizationForm.scope, tLMethod_account_getAuthorizationForm.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    break;
                }
                break;
            case 4:
                ko6 ko6Var = (ko6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                gz8 gz8Var = (gz8) obj5;
                jz8 jz8Var = (jz8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj;
                cp6 cp6Var = ko6Var.w;
                l61 l61Var = ko6Var.b;
                zf4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    if (!(tLObject3 instanceof TLRPC.TL_boolFalse)) {
                        if (tL_error != null) {
                            ko6Var.e = tL_error.text;
                            new j41(cp6Var.a0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        ko6Var.e = "RESPONSE_FALSE";
                        new j41(cp6Var.a0, null).H(R.raw.error, wi6.a0(null, null, 2131743355, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    l61Var.i(wi6.a0(null, null, 2131745557, gz8Var.a), false, true);
                    l61Var.g(i == 7 ? wi6.M0(2131745561, null) : wi6.H(',', "SMSFeePurchaseTextDays", i), false);
                    l61Var.setLoading(false);
                    l61Var.setOnClickListener(new hi(ko6Var, jz8Var, tL_inputStorePaymentAuthCode, str7, tLMethod_payments_canPurchaseStore, (byte) 9));
                    break;
                }
                break;
            default:
                a9b a9bVar = (a9b) obj8;
                ((boolean[]) obj7)[0] = true;
                a9bVar.Y((fc7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new k7b(a9bVar, (boolean[]) obj3, this.n, (cqc) obj2, (cqc) obj));
                break;
        }
    }

    public /* synthetic */ zy1(a9b a9bVar, boolean[] zArr, fc7 fc7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, cqc cqcVar, cqc cqcVar2) {
        this.a = (byte) 5;
        this.b = a9bVar;
        this.e = zArr;
        this.d = fc7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = cqcVar;
        this.r = cqcVar2;
    }

    public /* synthetic */ zy1(c cVar, ez1 ez1Var, FrameLayout frameLayout, h1d h1dVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, k1d k1dVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = ez1Var;
        this.d = frameLayout;
        this.c = h1dVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = k1dVar;
    }

    public /* synthetic */ zy1(c cVar, h1d h1dVar, FrameLayout frameLayout, ez1 ez1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, k1d k1dVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = h1dVar;
        this.d = frameLayout;
        this.e = ez1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = k1dVar;
    }

    public /* synthetic */ zy1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.e = obj;
        this.d = obj2;
        this.n = i;
        this.c = obj3;
        this.s = obj4;
        this.f = obj5;
        this.h = obj6;
        this.r = obj7;
    }
}
