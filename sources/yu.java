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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        qx1 qx1Var;
        final bwa bwaVar = (bwa) this.b;
        io3 io3Var = bwaVar.n1;
        boolean z = bwaVar.b2;
        Activity activity = bwaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(bwaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (bwaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bwaVar.K0);
            if (z) {
                hrd.h(fqd.Og, bwaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new kva(bwaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new wua(bwaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, bwaVar.K0, bwaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(fqd.u0(fqd.Wg, bwaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, hyg.o(-1, 48));
            c8Var.k(oo6.M0(2131744887, null), 0, null);
            bwaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, bwaVar.K0, bwaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(fqd.u0(fqd.Wg, bwaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, hyg.o(-1, 48));
            c8Var2.k(oo6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!bwaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: zua
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bwa bwaVar2 = bwaVar;
                    switch (b4) {
                        case 0:
                            bwaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!bwaVar2.C2);
                            break;
                        default:
                            bwaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!bwaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: zua
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bwa bwaVar2 = bwaVar;
                    switch (b4) {
                        case 0:
                            bwaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!bwaVar2.C2);
                            break;
                        default:
                            bwaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!bwaVar2.C2);
                            break;
                    }
                }
            });
            bwa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, fqd.C5, bwaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, hyg.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bwaVar.K0);
        if (z) {
            hrd.h(fqd.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new kva(bwaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new wua(bwaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, bwaVar.K0, bwaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(fqd.u0(fqd.Wg, bwaVar.K0));
            c8Var3.setIconColor(fqd.u0(fqd.B6, bwaVar.K0));
        }
        c8Var3.k(oo6.M0(2131745139, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(an.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, hyg.o(-1, 48));
        c8Var3.setOnClickListener(new vua(bwaVar, b3));
        c8 c8Var4 = new c8(0, bwaVar.K0, bwaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(fqd.u0(fqd.Wg, bwaVar.K0));
            c8Var4.setIconColor(fqd.u0(fqd.B6, bwaVar.K0));
        }
        c8Var4.k(oo6.M0(2131745157, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(an.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, hyg.o(-1, 48));
        c8Var4.setOnClickListener(new vua(bwaVar, b4));
        bwa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, fqd.C5, bwaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, hyg.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        bwaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        bwaVar.D2.setOutsideTouchable(true);
        bwaVar.D2.setClippingEnabled(true);
        bwaVar.D2.setInputMethodMode(2);
        bwaVar.D2.setSoftInputMode(0);
        bwaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = pwa.a;
        SharedPreferences.Editor edit = wp7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
        bwaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        io3Var.getLocationInWindow(iArr);
        bwaVar.D2.showAtLocation(io3Var, 51, an.M(8.0f) + ((io3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!bwaVar.d || (qx1Var = bwaVar.Z1) == null || qx1Var.q1.getMeasuredHeight() <= an.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - an.M(2.0f) : io3Var.getMeasuredHeight() + iArr[1]);
        bwaVar.D2.b();
        try {
            io3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x043b, code lost:
    
        if (((y07) r6).g == null) goto L192;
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
        x5a x5aVar;
        q5a q5aVar;
        byte b;
        TLRPC.User b2;
        boolean b3;
        boolean z;
        boolean z2;
        w66 I;
        ys8 ys8Var;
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
                    w66 I2 = w66.I(qyVar != null ? qyVar.c : oVar.j0, null, view);
                    if (pwa.q0) {
                        r8 = 0;
                        backgroundColor = fqd.v0(null, fqd.yl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = oVar.y0[0].getBackgroundColor();
                    }
                    int v0 = pwa.q0 ? fqd.v0(null, fqd.A6, r8) : an.B(oVar.y0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = fqd.q1(0.65f, v0);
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
                                ti9 ti9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(q1);
                                ti9Var.getLayoutParams().width = an.M(24.0f);
                                ti9Var.setScaleX(1.45f);
                                ti9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(fqd.I(an.M(40.0f), oVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        oVar.j(new cv(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                eb1 eb1Var = (eb1) obj;
                hb1 hb1Var = eb1Var.y;
                if (eb1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < eb1Var.d; i4++) {
                    fb1 fb1Var = (fb1) eb1Var.n.get(i4, null);
                    if (fb1Var != null) {
                        if (i3 == -1) {
                            i3 = fb1Var.h;
                        }
                        i2 = fb1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                hb1Var.K = true;
                hb1Var.T = i3;
                hb1Var.U = i2;
                hb1Var.K0();
                hb1Var.B0();
                return false;
            case 2:
                bv1 bv1Var = (bv1) obj;
                qx1 qx1Var = bv1Var.c;
                if (an.S1() || (qx1Var.u8() && !nee.v(qx1Var.f))) {
                    return false;
                }
                bv1Var.b = bv1Var.a;
                qx1Var.Ia(true);
                return true;
            case 3:
                ((l83) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = fqd.A8;
                hrd.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof qx1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.I(fqd.v0(null, i5, false));
                fragmentContextView.J.V();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.U(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new ey4(fragmentContextView, y, (byte) 0));
                wp7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.V == null || (x5aVar = sVar.a0) == null || !x5aVar.a() || (q5aVar = sVar.b0) == null || q5aVar.c == 1) {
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
                    d36 d36Var = new d36(sVar, sVar.getContext());
                    sVar.F2 = d36Var;
                    sVar.addView(d36Var, hyg.e(-1, -1, q28.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                pb6 pb6Var = (pb6) obj;
                int i6 = pb6Var.u1;
                if (pb6Var.x1 != null) {
                    rm8 e = rm8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = rm8.e(i6).k;
                    for (int i7 = 0; i7 < pb6Var.x1.getItemsCount(); i7++) {
                        View childAt = pb6Var.x1.P.getChildAt(i7);
                        if (childAt instanceof nb6) {
                            n31 n31Var = (n31) n31.c.get(i7);
                            ((nb6) childAt).a(z4 ? n31Var.l() : n31Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                sc8 sc8Var = (sc8) obj;
                int i8 = sc8Var.l1;
                if (sc8Var.o1 != null) {
                    rm8 e2 = rm8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = rm8.e(i8).k;
                    for (int i9 = 0; i9 < sc8Var.o1.getItemsCount(); i9++) {
                        View childAt2 = sc8Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof qc8) {
                            n31 n31Var2 = (n31) n31.c.get(i9);
                            ((qc8) childAt2).a(z5 ? n31Var2.l() : n31Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                ve8 ve8Var = (ve8) obj;
                ve8Var.r.setText("");
                ve8Var.s.b(true);
                Drawable drawable = ve8Var.a;
                if (drawable instanceof lu7) {
                    ((lu7) drawable).z();
                }
                return true;
            case 9:
                nn8 nn8Var = (nn8) obj;
                qx1 qx1Var2 = nn8Var.L;
                if (qx1Var2 == null || nn8Var.M == 1) {
                    return false;
                }
                TLRPC.User j = qx1Var2.j();
                if (nn8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(nn8Var.getParentActivity(), null);
                    nn8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    nn8Var.P.setOnTouchListener(new i02(nn8Var));
                    byte b11 = 2;
                    nn8Var.P.setDispatchKeyEventListener(new jn8(nn8Var, b11));
                    nn8Var.P.setShownFromBottom(false);
                    nn8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b11) {
                        if ((i10 != 0 || qx1Var2.T4()) && !(i10 == 1 && nee.D(j))) {
                            nn8Var.Q[i10] = new c8(nn8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = nn8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(oo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (nee.D(j)) {
                                c8VarArr[i10].k(oo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(oo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            nn8Var.Q[i10].setMinimumWidth(an.M(196.0f));
                            nn8Var.P.a(nn8Var.Q[i10], hyg.o(-1, 48));
                            b = b6;
                            nn8Var.Q[i10].setOnClickListener(new v0(nn8Var, i10, b));
                        } else {
                            b = b6;
                        }
                        i10++;
                        b6 = b;
                        b11 = 2;
                    }
                    nn8Var.P.setupRadialSelectors(fqd.v0(null, fqd.C5, false));
                    o8 o8Var = new o8(nn8Var.P, -2, -2);
                    nn8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    nn8Var.O.setOutsideTouchable(true);
                    nn8Var.O.setClippingEnabled(true);
                    nn8Var.O.setInputMethodMode(2);
                    nn8Var.O.setSoftInputMode(0);
                    nn8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                nn8Var.P.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                nn8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                nn8Var.O.showAtLocation(view, 51, an.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - nn8Var.P.getMeasuredWidth()), (iArr[1] - nn8Var.P.getMeasuredHeight()) - an.M(2.0f));
                nn8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                bp8 bp8Var = (bp8) obj;
                qx1 qx1Var3 = bp8Var.Y;
                if (qx1Var3 == null || bp8Var.L == 1) {
                    return false;
                }
                TLRPC.User j2 = qx1Var3.j();
                if (bp8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bp8Var.getParentActivity(), null);
                    bp8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    bp8Var.r0.setOnTouchListener(new i02(bp8Var));
                    bp8Var.r0.setDispatchKeyEventListener(new to8(bp8Var, (byte) 4));
                    bp8Var.r0.setShownFromBottom(false);
                    bp8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || qx1Var3.T4()) && (i11 != 1 || !nee.D(j2))) {
                            bp8Var.s0[i11] = new c8(bp8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = bp8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(oo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (nee.D(j2)) {
                                c8VarArr2[i11].k(oo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(oo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            bp8Var.s0[i11].setMinimumWidth(an.M(196.0f));
                            bp8Var.r0.a(bp8Var.s0[i11], hyg.o(-1, 48));
                            bp8Var.s0[i11].setOnClickListener(new v0(bp8Var, i11, b5));
                        }
                        i11++;
                    }
                    bp8Var.r0.setupRadialSelectors(fqd.v0(null, bp8Var.A0, false));
                    o8 o8Var2 = new o8(bp8Var.r0, -2, -2);
                    bp8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    bp8Var.q0.setOutsideTouchable(true);
                    bp8Var.q0.setClippingEnabled(true);
                    bp8Var.q0.setInputMethodMode(2);
                    bp8Var.q0.setSoftInputMode(0);
                    bp8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                bp8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                bp8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                bp8Var.q0.showAtLocation(view, 51, an.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - bp8Var.r0.getMeasuredWidth()), (iArr2[1] - bp8Var.r0.getMeasuredHeight()) - an.M(2.0f));
                bp8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                ys8 ys8Var2 = photoViewer.d;
                if ((ys8Var2 == null || ys8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    qx1 qx1Var4 = photoViewer.n4;
                    if ((qx1Var4 == null || !qx1Var4.f8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        qx1 qx1Var5 = photoViewer.n4;
                        if (qx1Var5 != null) {
                            b2 = qx1Var5.j();
                            b3 = photoViewer.n4.T4();
                        } else {
                            ys8 ys8Var3 = photoViewer.d;
                            if (ys8Var3 != null) {
                                long a = ys8Var3.a();
                                b2 = a != 0 ? wp7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        ys8 ys8Var4 = photoViewer.d;
                        boolean z7 = ys8Var4 != null && ys8Var4.o();
                        ys8 ys8Var5 = photoViewer.d;
                        boolean z8 = ys8Var5 != null && ys8Var5.q();
                        boolean D = nee.D(b2);
                        ys8 ys8Var6 = photoViewer.d;
                        if (ys8Var6 != null && ys8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof f17)) {
                                    z = (value instanceof j17) && ((j17) value).x != 0;
                                } else if (((f17) value).x != 0) {
                                }
                                if (!z7) {
                                    hr8 hr8Var = photoViewer.Y1;
                                    if ((!hr8Var.X0 || hr8Var.e1 <= 0) && ((ys8Var = photoViewer.d) == null || ys8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            rs8 rs8Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.y8 <= 0.0f) {
                                                    if (photoViewer.z8 >= 1.0f) {
                                                        if (obj3 instanceof y07) {
                                                            break;
                                                        }
                                                        if (rs8Var != null) {
                                                            x07 x07Var = rs8Var.c;
                                                            if (x07Var != null) {
                                                                break;
                                                            }
                                                            if (rs8Var.d == null) {
                                                                if (rs8Var.a == null) {
                                                                    ArrayList arrayList2 = rs8Var.e;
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
                                        ys8 ys8Var7 = photoViewer.d;
                                        HashMap u = ys8Var7 != null ? ys8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof y07) || !((y07) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        ys8 ys8Var8 = photoViewer.d;
                                        boolean z11 = ys8Var8 == null && ys8Var8.G() > 1;
                                        I = w66.I(photoViewer.i0, new ta3(), view);
                                        I.l(R.drawable.msg_sendfile, oo6.M0(z11 ? 2131745191 : 2131745192, null), new qp8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, oo6.M0(2131745190, null), new qp8(photoViewer, (byte) 29), z8);
                                        I.l(R.drawable.msg_replace, oo6.M0(2131745831, null), new gq8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, oo6.M0(D ? 2131745070 : 2131745421, null), new gq8(photoViewer, b7), z9);
                                        I.l(R.drawable.input_notify_off, oo6.M0(2131745139, null), new gq8(photoViewer, (byte) 2), z10);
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
                                ys8 ys8Var82 = photoViewer.d;
                                if (ys8Var82 == null) {
                                }
                                I = w66.I(photoViewer.i0, new ta3(), view);
                                I.l(R.drawable.msg_sendfile, oo6.M0(z11 ? 2131745191 : 2131745192, null), new qp8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, oo6.M0(2131745190, null), new qp8(photoViewer, (byte) 29), z8);
                                I.l(R.drawable.msg_replace, oo6.M0(2131745831, null), new gq8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, oo6.M0(D ? 2131745070 : 2131745421, null), new gq8(photoViewer, b7), z9);
                                I.l(R.drawable.input_notify_off, oo6.M0(2131745139, null), new gq8(photoViewer, (byte) 2), z10);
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
                        ys8 ys8Var822 = photoViewer.d;
                        if (ys8Var822 == null) {
                        }
                        I = w66.I(photoViewer.i0, new ta3(), view);
                        I.l(R.drawable.msg_sendfile, oo6.M0(z11 ? 2131745191 : 2131745192, null), new qp8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, oo6.M0(2131745190, null), new qp8(photoViewer, (byte) 29), z8);
                        I.l(R.drawable.msg_replace, oo6.M0(2131745831, null), new gq8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, oo6.M0(D ? 2131745070 : 2131745421, null), new gq8(photoViewer, b7), z9);
                        I.l(R.drawable.input_notify_off, oo6.M0(2131745139, null), new gq8(photoViewer, (byte) 2), z10);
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
                return ((jw9) obj).length() != 0;
            case 14:
                return ((fx9) obj).x0(view);
            case 15:
                hb2 hb2Var = (hb2) ((vv6) obj).a;
                zy9 zy9Var = hb2Var.O;
                bqd bqdVar = hb2Var.c;
                s42 s42Var = hb2Var.d;
                uy9 uy9Var = hb2Var.N;
                int i14 = hb2Var.M;
                if (!aee.h(i14).p()) {
                    new w09(s42Var.n1, hb2Var.getContext(), hb2Var.M, 43, true).show();
                    return true;
                }
                if (uy9Var.p3() && !uy9Var.r3()) {
                    if (uy9Var.R3()) {
                        ArrayList<TL_iv.PageBlock> e3 = uy9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = s42Var.n1;
                            qx1 qx1Var6 = eVar2 instanceof qx1 ? (qx1) eVar2 : null;
                            hj7 hj7Var = hb2Var.o0;
                            if (hj7Var != null) {
                                hj7Var.f(false);
                                hb2Var.o0 = null;
                            }
                            hj7 hj7Var2 = new hj7(hb2Var.getContext(), bqdVar);
                            hb2Var.o0 = hj7Var2;
                            hj7Var2.setOnDismissListener(new n1(hb2Var, b5));
                            long k0 = s42Var.k0();
                            hh7 hh7Var = qx1Var6 != null ? qx1Var6.K5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = wp7.w1(i14).C1(k0);
                            tL_message.from_id = wp7.w1(i14).C1(aee.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            j6c j6cVar = new j6c();
                            tL_message.rich_message = j6cVar;
                            j6cVar.blocks = e3;
                            j6cVar.photos = uy9Var.G2();
                            tL_message.rich_message.documents = uy9Var.D2();
                            if (hh7Var != null && !hh7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = hh7Var.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            hh7 hh7Var2 = new hh7(i14, tL_message, false, false);
                            if (hh7Var != null && !hh7Var.p) {
                                hh7Var2.C = hh7Var;
                            }
                            hh7Var2.B0 = true;
                            hh7Var2.c3 = Boolean.TRUE;
                            hh7Var2.o0(null);
                            hh7Var2.w1 = true;
                            hb2Var.o0.r(cz6.s(hh7Var2));
                            y12 sendButton = zy9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            y12 s = hb2Var.o0.s(sendButton, true, new s91(hb2Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new ex9(fqd.Z(an.M(22.0f), fqd.u0(fqd.xi, bqdVar))));
                                hj7 hj7Var3 = hb2Var.o0;
                                int M = an.M(44.0f);
                                hj7Var3.s0 = true;
                                hj7Var3.b0 = M;
                            }
                            w66 I3 = w66.I(hb2Var, bqdVar, sendButton);
                            boolean z12 = qx1Var6 != null && nee.D(qx1Var6.j());
                            if (qx1Var6 == null || !qx1Var6.T4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, oo6.M0(z12 ? 2131745070 : 2131745421, null), new hv((Object) hb2Var, k0, (byte) 8), false);
                                if (!z12 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, oo6.M0(2131745142, null), new ya2(hb2Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, oo6.M0(2131745139, null), new ya2(hb2Var, b7), z3);
                            }
                            I3.b0();
                            hb2Var.o0.q(I3);
                            hb2Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (zy9Var != null) {
                        zy9Var.setSendEnabled(uy9Var.R3());
                    }
                }
                return false;
            case 16:
                pia piaVar = (pia) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, piaVar.getContext());
                String M0 = oo6.M0(2131751993, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131751994, null);
                alertDialog$Builder.j(oo6.M0(2131752024, null), new uga(piaVar));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                dfVar.Q0 = false;
                alertDialog$Builder.i(new aq8(piaVar, (byte) 7));
                alertDialog$Builder.o();
                piaVar.v(1.0f);
                try {
                    piaVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                x0b x0bVar = (x0b) obj;
                if (x0bVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                v0b v0bVar = x0bVar.d;
                int i15 = x0bVar.c[intValue];
                hh7 hh7Var3 = x0bVar.b[intValue];
                vv6 vv6Var = (vv6) v0bVar;
                np4 np4Var = ((lp4) vv6Var.a).d;
                if (!np4Var.s0.z()) {
                    np4Var.f(hh7Var3, x0bVar, intValue);
                    return true;
                }
                np4 np4Var2 = ((lp4) vv6Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = np4.w0;
                np4Var2.e(i15, x0bVar, hh7Var3, intValue);
                return true;
            case 19:
                nub nubVar = (nub) obj;
                Activity activity = nubVar.b;
                stb stbVar = nubVar.F0;
                if (stbVar == null || !stbVar.isFrontface()) {
                    return false;
                }
                nubVar.n();
                nubVar.I0.setSelected(true);
                nubVar.s.e(0.85f, 240L, null);
                w66 I4 = w66.I(nubVar.r, nubVar.a, nubVar.I0);
                k5b k5bVar = new k5b(activity, 1);
                k5bVar.c(nubVar.s.o);
                k5bVar.h = new wsb(nubVar, b8);
                I4.q(k5bVar);
                I4.o(true);
                k5b k5bVar2 = new k5b(activity, 2);
                k5bVar2.b = 0.65f;
                k5bVar2.c = 1.0f;
                k5bVar2.c(nubVar.s.p);
                k5bVar2.h = new wsb(nubVar, b7);
                I4.q(k5bVar2);
                I4.p = new vsb(nubVar, b7);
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
