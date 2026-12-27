// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        rx1 rx1Var;
        final bxa bxaVar = (bxa) this.b;
        jo3 jo3Var = bxaVar.n1;
        boolean z = bxaVar.b2;
        Activity activity = bxaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(bxaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (bxaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bxaVar.K0);
            if (z) {
                qsd.h(ord.Og, bxaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new kwa(bxaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new wva(bxaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, bxaVar.K0, bxaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, tzg.o(-1, 48));
            c8Var.k(qo6.M0(2131744887, null), 0, null);
            bxaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, bxaVar.K0, bxaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, tzg.o(-1, 48));
            c8Var2.k(qo6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!bxaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: zva
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bxa bxaVar2 = bxaVar;
                    switch (b4) {
                        case 0:
                            bxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!bxaVar2.C2);
                            break;
                        default:
                            bxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!bxaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: zva
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bxa bxaVar2 = bxaVar;
                    switch (b4) {
                        case 0:
                            bxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!bxaVar2.C2);
                            break;
                        default:
                            bxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!bxaVar2.C2);
                            break;
                    }
                }
            });
            bxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, ord.C5, bxaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bxaVar.K0);
        if (z) {
            qsd.h(ord.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new kwa(bxaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new wva(bxaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, bxaVar.K0, bxaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            c8Var3.setIconColor(ord.u0(ord.B6, bxaVar.K0));
        }
        c8Var3.k(qo6.M0(2131745139, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(an.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, tzg.o(-1, 48));
        c8Var3.setOnClickListener(new vva(bxaVar, b3));
        c8 c8Var4 = new c8(0, bxaVar.K0, bxaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            c8Var4.setIconColor(ord.u0(ord.B6, bxaVar.K0));
        }
        c8Var4.k(qo6.M0(2131745157, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(an.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, tzg.o(-1, 48));
        c8Var4.setOnClickListener(new vva(bxaVar, b4));
        bxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, ord.C5, bxaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, tzg.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        bxaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        bxaVar.D2.setOutsideTouchable(true);
        bxaVar.D2.setClippingEnabled(true);
        bxaVar.D2.setInputMethodMode(2);
        bxaVar.D2.setSoftInputMode(0);
        bxaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = pxa.a;
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
        bxaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        jo3Var.getLocationInWindow(iArr);
        bxaVar.D2.showAtLocation(jo3Var, 51, an.M(8.0f) + ((jo3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!bxaVar.d || (rx1Var = bxaVar.Z1) == null || rx1Var.q1.getMeasuredHeight() <= an.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - an.M(2.0f) : jo3Var.getMeasuredHeight() + iArr[1]);
        bxaVar.D2.b();
        try {
            jo3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x043b, code lost:
    
        if (((m17) r6).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0447, code lost:
    
        if (r9.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0459, code lost:
    
        if (r8.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0490 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0499 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04bf  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        ?? r8;
        int backgroundColor;
        WebBackForwardList webBackForwardList;
        x6a x6aVar;
        q6a q6aVar;
        byte b;
        TLRPC.User b2;
        boolean b3;
        boolean z;
        boolean z2;
        y66 I;
        yt8 yt8Var;
        boolean z3;
        boolean lambda$show$8;
        byte b4 = this.a;
        byte b5 = 17;
        byte b6 = 16;
        Object obj = this.b;
        byte b7 = 1;
        byte b8 = 0;
        switch (b4) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.h0;
                if (oVar.y0[0] != null) {
                    float f = oVar.l0.Q.d;
                    qy qyVar = oVar.O;
                    y66 I2 = y66.I(qyVar != null ? qyVar.c : oVar.j0, null, view);
                    if (pxa.q0) {
                        r8 = 0;
                        backgroundColor = ord.v0(null, ord.yl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = oVar.y0[0].getBackgroundColor();
                    }
                    int v0 = pxa.q0 ? ord.v0(null, ord.A6, r8) : an.B(oVar.y0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = ord.q1(0.65f, v0);
                    cy0 webView = oVar.y0[r8].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(0, itemAtIndex.getTitle(), new av(currentIndex, i, (Object) webView, (byte) 0), false);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.T.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new uv(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(v0);
                                    B.setSubtextColor(q1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof wx) {
                            wx wxVar = (wx) obj2;
                            final byte b9 = 0;
                            I2.b(0, wxVar.b(), new Runnable() { // from class: bv
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b10) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            c8 B2 = I2.B();
                            if (B2 != null) {
                                B2.setSubtext(wxVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.T.get(wxVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = wxVar.F;
                                }
                                B2.k(wxVar.b(), 0, new uv(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(v0);
                                B2.setSubtextColor(q1);
                                B2.d(v0, v0);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b10 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: bv
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b102) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            c8 B3 = I2.B();
                            if (B3 != null) {
                                tj9 tj9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(q1);
                                tj9Var.getLayoutParams().width = an.M(24.0f);
                                tj9Var.setScaleX(1.45f);
                                tj9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(ord.I(an.M(40.0f), oVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        oVar.j(new cv(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                fb1 fb1Var = (fb1) obj;
                ib1 ib1Var = fb1Var.y;
                if (fb1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < fb1Var.d; i4++) {
                    gb1 gb1Var = (gb1) fb1Var.n.get(i4, null);
                    if (gb1Var != null) {
                        if (i3 == -1) {
                            i3 = gb1Var.h;
                        }
                        i2 = gb1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                ib1Var.K = true;
                ib1Var.T = i3;
                ib1Var.U = i2;
                ib1Var.K0();
                ib1Var.B0();
                return false;
            case 2:
                cv1 cv1Var = (cv1) obj;
                rx1 rx1Var = cv1Var.c;
                if (an.S1() || (rx1Var.u8() && !zfe.v(rx1Var.f))) {
                    return false;
                }
                cv1Var.b = cv1Var.a;
                rx1Var.Ia(true);
                return true;
            case 3:
                ((m83) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = ord.A8;
                qsd.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof rx1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.I(ord.v0(null, i5, false));
                fragmentContextView.J.V();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.U(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new fy4(fragmentContextView, y, (byte) 0));
                kq7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.V == null || (x6aVar = sVar.a0) == null || !x6aVar.a() || (q6aVar = sVar.b0) == null || q6aVar.c == 1) {
                    return false;
                }
                if (!sVar.a0.g) {
                    sVar.Y();
                }
                sVar.R1.setOpen(false);
                sVar.G2 = true;
                sVar.L2 = Math.round(sVar.H2 * 10.0f);
                try {
                    sVar.M.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (sVar.F2 == null) {
                    f36 f36Var = new f36(sVar, sVar.getContext());
                    sVar.F2 = f36Var;
                    sVar.addView(f36Var, tzg.e(-1, -1, e38.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                rb6 rb6Var = (rb6) obj;
                int i6 = rb6Var.u1;
                if (rb6Var.x1 != null) {
                    rn8 e = rn8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = rn8.e(i6).k;
                    for (int i7 = 0; i7 < rb6Var.x1.getItemsCount(); i7++) {
                        View childAt = rb6Var.x1.P.getChildAt(i7);
                        if (childAt instanceof pb6) {
                            o31 o31Var = (o31) o31.c.get(i7);
                            ((pb6) childAt).a(z4 ? o31Var.l() : o31Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                sd8 sd8Var = (sd8) obj;
                int i8 = sd8Var.l1;
                if (sd8Var.o1 != null) {
                    rn8 e2 = rn8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = rn8.e(i8).k;
                    for (int i9 = 0; i9 < sd8Var.o1.getItemsCount(); i9++) {
                        View childAt2 = sd8Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof qd8) {
                            o31 o31Var2 = (o31) o31.c.get(i9);
                            ((qd8) childAt2).a(z5 ? o31Var2.l() : o31Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                vf8 vf8Var = (vf8) obj;
                vf8Var.r.setText("");
                vf8Var.s.b(true);
                Drawable drawable = vf8Var.a;
                if (drawable instanceof zu7) {
                    ((zu7) drawable).z();
                }
                return true;
            case 9:
                no8 no8Var = (no8) obj;
                rx1 rx1Var2 = no8Var.L;
                if (rx1Var2 == null || no8Var.M == 1) {
                    return false;
                }
                TLRPC.User j = rx1Var2.j();
                if (no8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(no8Var.getParentActivity(), null);
                    no8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    no8Var.P.setOnTouchListener(new j02(no8Var));
                    byte b11 = 2;
                    no8Var.P.setDispatchKeyEventListener(new jo8(no8Var, b11));
                    no8Var.P.setShownFromBottom(false);
                    no8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b11) {
                        if ((i10 != 0 || rx1Var2.T4()) && !(i10 == 1 && zfe.D(j))) {
                            no8Var.Q[i10] = new c8(no8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = no8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(qo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (zfe.D(j)) {
                                c8VarArr[i10].k(qo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(qo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            no8Var.Q[i10].setMinimumWidth(an.M(196.0f));
                            no8Var.P.a(no8Var.Q[i10], tzg.o(-1, 48));
                            b = b6;
                            no8Var.Q[i10].setOnClickListener(new v0(no8Var, i10, b));
                        } else {
                            b = b6;
                        }
                        i10++;
                        b6 = b;
                        b11 = 2;
                    }
                    no8Var.P.setupRadialSelectors(ord.v0(null, ord.C5, false));
                    o8 o8Var = new o8(no8Var.P, -2, -2);
                    no8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    no8Var.O.setOutsideTouchable(true);
                    no8Var.O.setClippingEnabled(true);
                    no8Var.O.setInputMethodMode(2);
                    no8Var.O.setSoftInputMode(0);
                    no8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                no8Var.P.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                no8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                no8Var.O.showAtLocation(view, 51, an.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - no8Var.P.getMeasuredWidth()), (iArr[1] - no8Var.P.getMeasuredHeight()) - an.M(2.0f));
                no8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                bq8 bq8Var = (bq8) obj;
                rx1 rx1Var3 = bq8Var.Y;
                if (rx1Var3 == null || bq8Var.L == 1) {
                    return false;
                }
                TLRPC.User j2 = rx1Var3.j();
                if (bq8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bq8Var.getParentActivity(), null);
                    bq8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    bq8Var.r0.setOnTouchListener(new j02(bq8Var));
                    bq8Var.r0.setDispatchKeyEventListener(new tp8(bq8Var, (byte) 4));
                    bq8Var.r0.setShownFromBottom(false);
                    bq8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || rx1Var3.T4()) && (i11 != 1 || !zfe.D(j2))) {
                            bq8Var.s0[i11] = new c8(bq8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = bq8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(qo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (zfe.D(j2)) {
                                c8VarArr2[i11].k(qo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(qo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            bq8Var.s0[i11].setMinimumWidth(an.M(196.0f));
                            bq8Var.r0.a(bq8Var.s0[i11], tzg.o(-1, 48));
                            bq8Var.s0[i11].setOnClickListener(new v0(bq8Var, i11, b5));
                        }
                        i11++;
                    }
                    bq8Var.r0.setupRadialSelectors(ord.v0(null, bq8Var.A0, false));
                    o8 o8Var2 = new o8(bq8Var.r0, -2, -2);
                    bq8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    bq8Var.q0.setOutsideTouchable(true);
                    bq8Var.q0.setClippingEnabled(true);
                    bq8Var.q0.setInputMethodMode(2);
                    bq8Var.q0.setSoftInputMode(0);
                    bq8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                bq8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                bq8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                bq8Var.q0.showAtLocation(view, 51, an.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - bq8Var.r0.getMeasuredWidth()), (iArr2[1] - bq8Var.r0.getMeasuredHeight()) - an.M(2.0f));
                bq8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                yt8 yt8Var2 = photoViewer.d;
                if ((yt8Var2 == null || yt8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    rx1 rx1Var4 = photoViewer.n4;
                    if ((rx1Var4 == null || !rx1Var4.f8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        rx1 rx1Var5 = photoViewer.n4;
                        if (rx1Var5 != null) {
                            b2 = rx1Var5.j();
                            b3 = photoViewer.n4.T4();
                        } else {
                            yt8 yt8Var3 = photoViewer.d;
                            if (yt8Var3 != null) {
                                long a = yt8Var3.a();
                                b2 = a != 0 ? kq7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        yt8 yt8Var4 = photoViewer.d;
                        boolean z7 = yt8Var4 != null && yt8Var4.o();
                        yt8 yt8Var5 = photoViewer.d;
                        boolean z8 = yt8Var5 != null && yt8Var5.q();
                        boolean D = zfe.D(b2);
                        yt8 yt8Var6 = photoViewer.d;
                        if (yt8Var6 != null && yt8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof t17)) {
                                    z = (value instanceof x17) && ((x17) value).x != 0;
                                } else if (((t17) value).x != 0) {
                                }
                                if (!z7) {
                                    hs8 hs8Var = photoViewer.Y1;
                                    if ((!hs8Var.X0 || hs8Var.e1 <= 0) && ((yt8Var = photoViewer.d) == null || yt8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            rt8 rt8Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.y8 <= 0.0f) {
                                                    if (photoViewer.z8 >= 1.0f) {
                                                        if (obj3 instanceof m17) {
                                                            break;
                                                        }
                                                        if (rt8Var != null) {
                                                            l17 l17Var = rt8Var.c;
                                                            if (l17Var != null) {
                                                                break;
                                                            }
                                                            if (rt8Var.d == null) {
                                                                if (rt8Var.a == null) {
                                                                    ArrayList arrayList2 = rt8Var.e;
                                                                    if (arrayList2 != null) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        yt8 yt8Var7 = photoViewer.d;
                                        HashMap u = yt8Var7 != null ? yt8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof m17) || !((m17) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        yt8 yt8Var8 = photoViewer.d;
                                        boolean z11 = yt8Var8 == null && yt8Var8.G() > 1;
                                        I = y66.I(photoViewer.i0, new ua3(), view);
                                        I.l(R.drawable.msg_sendfile, qo6.M0(z11 ? 2131745191 : 2131745192, null), new qq8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, qo6.M0(2131745190, null), new qq8(photoViewer, (byte) 29), z8);
                                        I.l(R.drawable.msg_replace, qo6.M0(2131745831, null), new gr8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, qo6.M0(D ? 2131745070 : 2131745421, null), new gr8(photoViewer, b7), z9);
                                        I.l(R.drawable.input_notify_off, qo6.M0(2131745139, null), new gr8(photoViewer, (byte) 2), z10);
                                        if (I.A() != 0) {
                                            I.Y(5);
                                            I.c0();
                                            return true;
                                        }
                                    }
                                }
                                z2 = false;
                                if (z7) {
                                }
                                if (z7) {
                                }
                                yt8 yt8Var82 = photoViewer.d;
                                if (yt8Var82 == null) {
                                }
                                I = y66.I(photoViewer.i0, new ua3(), view);
                                I.l(R.drawable.msg_sendfile, qo6.M0(z11 ? 2131745191 : 2131745192, null), new qq8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, qo6.M0(2131745190, null), new qq8(photoViewer, (byte) 29), z8);
                                I.l(R.drawable.msg_replace, qo6.M0(2131745831, null), new gr8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, qo6.M0(D ? 2131745070 : 2131745421, null), new gr8(photoViewer, b7), z9);
                                I.l(R.drawable.input_notify_off, qo6.M0(2131745139, null), new gr8(photoViewer, (byte) 2), z10);
                                if (I.A() != 0) {
                                }
                            }
                        }
                        if (!z7) {
                        }
                        z2 = false;
                        if (z7) {
                        }
                        if (z7) {
                        }
                        yt8 yt8Var822 = photoViewer.d;
                        if (yt8Var822 == null) {
                        }
                        I = y66.I(photoViewer.i0, new ua3(), view);
                        I.l(R.drawable.msg_sendfile, qo6.M0(z11 ? 2131745191 : 2131745192, null), new qq8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, qo6.M0(2131745190, null), new qq8(photoViewer, (byte) 29), z8);
                        I.l(R.drawable.msg_replace, qo6.M0(2131745831, null), new gr8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, qo6.M0(D ? 2131745070 : 2131745421, null), new gr8(photoViewer, b7), z9);
                        I.l(R.drawable.input_notify_off, qo6.M0(2131745139, null), new gr8(photoViewer, (byte) 2), z10);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (profileActivity.N2 != null || profileActivity.t1) {
                    return false;
                }
                profileActivity.x3(false);
                return false;
            case 13:
                return ((ix9) obj).length() != 0;
            case 14:
                return ((ey9) obj).x0(view);
            case 15:
                ib2 ib2Var = (ib2) ((xv6) obj).a;
                zz9 zz9Var = ib2Var.O;
                krd krdVar = ib2Var.c;
                t42 t42Var = ib2Var.d;
                uz9 uz9Var = ib2Var.N;
                int i14 = ib2Var.M;
                if (!mfe.h(i14).p()) {
                    new w19(t42Var.n1, ib2Var.getContext(), ib2Var.M, 43, true).show();
                    return true;
                }
                if (uz9Var.p3() && !uz9Var.r3()) {
                    if (uz9Var.R3()) {
                        ArrayList<TL_iv.PageBlock> e3 = uz9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = t42Var.n1;
                            rx1 rx1Var6 = eVar2 instanceof rx1 ? (rx1) eVar2 : null;
                            vj7 vj7Var = ib2Var.o0;
                            if (vj7Var != null) {
                                vj7Var.f(false);
                                ib2Var.o0 = null;
                            }
                            vj7 vj7Var2 = new vj7(ib2Var.getContext(), krdVar);
                            ib2Var.o0 = vj7Var2;
                            vj7Var2.setOnDismissListener(new n1(ib2Var, b5));
                            long k0 = t42Var.k0();
                            vh7 vh7Var = rx1Var6 != null ? rx1Var6.K5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = kq7.w1(i14).C1(k0);
                            tL_message.from_id = kq7.w1(i14).C1(mfe.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            r7c r7cVar = new r7c();
                            tL_message.rich_message = r7cVar;
                            r7cVar.blocks = e3;
                            r7cVar.photos = uz9Var.G2();
                            tL_message.rich_message.documents = uz9Var.D2();
                            if (vh7Var != null && !vh7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = vh7Var.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            vh7 vh7Var2 = new vh7(i14, tL_message, false, false);
                            if (vh7Var != null && !vh7Var.p) {
                                vh7Var2.C = vh7Var;
                            }
                            vh7Var2.B0 = true;
                            vh7Var2.c3 = Boolean.TRUE;
                            vh7Var2.o0(null);
                            vh7Var2.w1 = true;
                            ib2Var.o0.r(qz6.s(vh7Var2));
                            z12 sendButton = zz9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            z12 s = ib2Var.o0.s(sendButton, true, new t91(ib2Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new dy9(ord.Z(an.M(22.0f), ord.u0(ord.xi, krdVar))));
                                vj7 vj7Var3 = ib2Var.o0;
                                int M = an.M(44.0f);
                                vj7Var3.s0 = true;
                                vj7Var3.b0 = M;
                            }
                            y66 I3 = y66.I(ib2Var, krdVar, sendButton);
                            boolean z12 = rx1Var6 != null && zfe.D(rx1Var6.j());
                            if (rx1Var6 == null || !rx1Var6.T4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, qo6.M0(z12 ? 2131745070 : 2131745421, null), new hv((Object) ib2Var, k0, (byte) 8), false);
                                if (!z12 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, qo6.M0(2131745142, null), new za2(ib2Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, qo6.M0(2131745139, null), new za2(ib2Var, b7), z3);
                            }
                            I3.b0();
                            ib2Var.o0.q(I3);
                            ib2Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (zz9Var != null) {
                        zz9Var.setSendEnabled(uz9Var.R3());
                    }
                }
                return false;
            case 16:
                pja pjaVar = (pja) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, pjaVar.getContext());
                String M0 = qo6.M0(2131751993, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131751994, null);
                alertDialog$Builder.j(qo6.M0(2131752024, null), new uha(pjaVar));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                dfVar.Q0 = false;
                alertDialog$Builder.i(new ar8(pjaVar, (byte) 7));
                alertDialog$Builder.o();
                pjaVar.v(1.0f);
                try {
                    pjaVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                w1b w1bVar = (w1b) obj;
                if (w1bVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                u1b u1bVar = w1bVar.d;
                int i15 = w1bVar.c[intValue];
                vh7 vh7Var3 = w1bVar.b[intValue];
                xv6 xv6Var = (xv6) u1bVar;
                op4 op4Var = ((mp4) xv6Var.a).d;
                if (!op4Var.s0.z()) {
                    op4Var.f(vh7Var3, w1bVar, intValue);
                    return true;
                }
                op4 op4Var2 = ((mp4) xv6Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
                op4Var2.e(i15, w1bVar, vh7Var3, intValue);
                return true;
            case 19:
                lvb lvbVar = (lvb) obj;
                Activity activity = lvbVar.b;
                rub rubVar = lvbVar.F0;
                if (rubVar == null || !rubVar.isFrontface()) {
                    return false;
                }
                lvbVar.n();
                lvbVar.I0.setSelected(true);
                lvbVar.s.e(0.85f, 240L, null);
                y66 I4 = y66.I(lvbVar.r, lvbVar.a, lvbVar.I0);
                j6b j6bVar = new j6b(activity, 1);
                j6bVar.c(lvbVar.s.o);
                j6bVar.h = new vtb(lvbVar, b8);
                I4.q(j6bVar);
                I4.o(true);
                j6b j6bVar2 = new j6b(activity, 2);
                j6bVar2.b = 0.65f;
                j6bVar2.c = 1.0f;
                j6bVar2.c(lvbVar.s.p);
                j6bVar2.h = new vtb(lvbVar, b7);
                I4.q(j6bVar2);
                I4.p = new utb(lvbVar, b7);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(an.M(46.0f), -an.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
