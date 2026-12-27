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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y02 implements Runnable {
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

    public /* synthetic */ y02(fu6 fu6Var, TLObject tLObject, TLRPC.TL_error tL_error, u49 u49Var, int i, x49 x49Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, jbd jbdVar) {
        this.a = (byte) 4;
        this.b = fu6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = u49Var;
        this.n = i;
        this.s = x49Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = jbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        qse qseVar;
        s65 s65Var;
        mse mseVar;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        tse tseVar;
        eo0 eo0Var;
        wn0 wn0Var;
        byte b = this.a;
        int i2 = this.n;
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
                mse mseVar2 = (mse) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                z02 z02Var = (z02) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                mseVar2.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) z02Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r2[0]) - r1[0]);
                layoutParams.topMargin = Math.round((rectF.top + r2[1]) - r1[1]);
                z02Var.setLayoutParams(layoutParams);
                z02Var.post(new y02(cVar2, z02Var, frameLayout, mseVar2, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (qse) obj));
                break;
            case 1:
                c cVar3 = (c) obj8;
                z02 z02Var2 = (z02) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                mse mseVar3 = (mse) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                qse qseVar2 = (qse) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                qx1 qx1Var = chatActivityEnterView2.H3;
                s65 s65Var2 = new s65(context, z02Var2, chatActivityEnterView2.N4, new v02(cVar3, frameLayout2, b2));
                s65Var2.f0 = true;
                s65Var2.d0 = true;
                s65Var2.P = an.M(220.0f);
                s65Var2.O = 0;
                float f = ChatActivityEnterView.s9;
                vd2 I0 = chatActivityEnterView2.I0();
                go0 go0Var = chatActivityEnterView2.N1;
                s65Var2.V = (go0Var == null || I0 == null || (eo0Var = I0.r) == null || (wn0Var = eo0Var.w) == null) ? null : go0Var.c(s65Var2, wn0Var, false);
                s65Var2.c0 = new z21(s65Var2, mseVar3, (byte) 22);
                s65Var2.b0 = new cr1(mseVar3, frameLayout2, z02Var2, (byte) 8);
                mseVar3.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(fqd.A6);
                int M = layoutParams2.topMargin - an.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList.size()) {
                    i4 += an.M((i3 >= arrayList2.size() || arrayList2.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout2.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = an.M(8.0f);
                if (qx1Var == null || qx1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    qx1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = an.M(8.0f) + qx1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - an.M(8.0f);
                int M4 = (M3 - i5) - an.M(12.0f);
                boolean z = M < an.M(198.0f) && M4 > M;
                if (z) {
                    s65Var2.W = i5;
                    s65Var2.a0 = M3;
                }
                int min = Math.min(i4, an.M(286.0f));
                int M5 = an.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    tse tseVar2 = i6 < arrayList2.size() ? (tse) arrayList2.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    String str = tseVar2 != null ? tseVar2.a : null;
                    boolean z2 = i6 == i2;
                    c93 c93Var = mt3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    c cVar4 = cVar3;
                    m7Var.setBackground(fqd.d0(fqd.q1(0.08f, i7), 2, -1));
                    if (tseVar2 == null) {
                        m7Var.setOnClickListener(new vf((Object) s65Var2, (Object) qseVar2, i6, (byte) 4));
                        qseVar = qseVar2;
                        s65Var = s65Var2;
                        M0 = i7;
                        mseVar = mseVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        tseVar = tseVar2;
                    } else {
                        qseVar = qseVar2;
                        M0 = i7;
                        s65Var = s65Var2;
                        mseVar = mseVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        tseVar = tseVar2;
                        m7Var.setOnClickListener(new dh((Object) cVar, (Object) tseVar, M0, (Object) s65Var, (byte) 3));
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, an.M(tseVar != null ? 54.0f : 44.0f)));
                    i6++;
                    qseVar2 = qseVar;
                    cVar3 = cVar;
                    s65Var2 = s65Var;
                    frameLayout2 = frameLayout3;
                    chatActivityEnterView2 = chatActivityEnterView;
                    mseVar3 = mseVar;
                }
                ViewGroup viewGroup = frameLayout2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                mse mseVar4 = mseVar3;
                s65 s65Var3 = s65Var2;
                c cVar5 = cVar3;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                s65Var3.a(frameLayout4, Math.round(min2 / an.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new av(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = s65Var3;
                s65Var3.U = new wq1(cVar5, s65Var3, mseVar4, viewGroup, (byte) 5);
                viewGroup.addView(s65Var3, new FrameLayout.LayoutParams(-1, -1));
                s65Var3.setFocusableInTouchMode(true);
                s65Var3.setOnKeyListener(new w02(s65Var3, (byte) 0));
                s65Var3.requestFocus();
                s65Var3.g();
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                fc6 fc6Var = (fc6) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                uqc uqcVar = (uqc) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                if (tLObject != null) {
                    wp7.w1(i2).q4(authorizationform.users, false);
                    launchActivity.u0(new rg8(5, uqcVar.bot_id, uqcVar.scope, uqcVar.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                fc6 fc6Var2 = (fc6) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.I1;
                if (tLObject2 instanceof zjc) {
                    zjc zjcVar = (zjc) tLObject2;
                    if (!zjcVar.chats.isEmpty()) {
                        wp7.w1(launchActivity2.S).j4(zjcVar.chats, false);
                        iArr4[0] = launchActivity2.A0(this.n, fc6Var2, num, num2, l, num3, null, zjcVar.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    fc6Var2.run();
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
                launchActivity2.G0(dl.E(launchActivity2, oo6.M0(2131751377, null), oo6.M0(2131748534, null)));
                break;
            case 4:
                fu6 fu6Var = (fu6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                u49 u49Var = (u49) obj5;
                x49 x49Var = (x49) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                jbd jbdVar = (jbd) obj;
                vu6 vu6Var = fu6Var.w;
                y71 y71Var = fu6Var.b;
                lk4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    if (!(tLObject3 instanceof TLRPC.TL_boolFalse)) {
                        if (tL_error != null) {
                            fu6Var.e = tL_error.text;
                            new w51(vu6Var.d0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        fu6Var.e = "RESPONSE_FALSE";
                        new w51(vu6Var.d0, null).H(R.raw.error, oo6.a0(null, null, 2131743327, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    y71Var.i(oo6.a0(null, null, 2131745529, u49Var.a), false, true);
                    y71Var.g(i2 == 7 ? oo6.M0(2131745533, null) : oo6.H(',', "SMSFeePurchaseTextDays", i2), false);
                    y71Var.setLoading(false);
                    y71Var.setOnClickListener(new hj(fu6Var, x49Var, tL_inputStorePaymentAuthCode, str7, jbdVar, (byte) 9));
                    break;
                }
                break;
            default:
                tfb tfbVar = (tfb) obj8;
                ((boolean[]) obj7)[0] = true;
                tfbVar.Y((hh7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new ceb(tfbVar, (boolean[]) obj3, this.n, (ege) obj2, (ege) obj));
                break;
        }
    }

    public /* synthetic */ y02(tfb tfbVar, boolean[] zArr, hh7 hh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, ege egeVar, ege egeVar2) {
        this.a = (byte) 5;
        this.b = tfbVar;
        this.e = zArr;
        this.d = hh7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = egeVar;
        this.r = egeVar2;
    }

    public /* synthetic */ y02(c cVar, z02 z02Var, FrameLayout frameLayout, mse mseVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, qse qseVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = z02Var;
        this.d = frameLayout;
        this.e = mseVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = qseVar;
    }

    public /* synthetic */ y02(c cVar, mse mseVar, FrameLayout frameLayout, z02 z02Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, qse qseVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = mseVar;
        this.d = frameLayout;
        this.c = z02Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = qseVar;
    }

    public /* synthetic */ y02(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
