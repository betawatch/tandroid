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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        gw1 gw1Var;
        final tna tnaVar = (tna) this.b;
        yk3 yk3Var = tnaVar.k1;
        boolean z = tnaVar.Y1;
        Activity activity = tnaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(tnaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (tnaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tnaVar.H0);
            if (z) {
                ezb.h(cyb.Og, tnaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new bna(tnaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new nma(tnaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, tnaVar.H0, tnaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(cyb.u0(cyb.Wg, tnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, h3f.o(-1, 48));
            c8Var.k(hi6.M0(2131744965, null), 0, null);
            tnaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, tnaVar.H0, tnaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(cyb.u0(cyb.Wg, tnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, h3f.o(-1, 48));
            c8Var2.k(hi6.M0(2131749029, null), 0, null);
            c8Var2.setChecked(!tnaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: qma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tna tnaVar2 = tnaVar;
                    switch (b4) {
                        case 0:
                            tnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tnaVar2.z2);
                            break;
                        default:
                            tnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tnaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: qma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tna tnaVar2 = tnaVar;
                    switch (b4) {
                        case 0:
                            tnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tnaVar2.z2);
                            break;
                        default:
                            tnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tnaVar2.z2);
                            break;
                    }
                }
            });
            tna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, cyb.C5, tnaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, h3f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tnaVar.H0);
        if (z) {
            ezb.h(cyb.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new bna(tnaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new nma(tnaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, tnaVar.H0, tnaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(cyb.u0(cyb.Wg, tnaVar.H0));
            c8Var3.setIconColor(cyb.u0(cyb.B6, tnaVar.H0));
        }
        c8Var3.k(hi6.M0(2131745217, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, h3f.o(-1, 48));
        c8Var3.setOnClickListener(new mma(tnaVar, b3));
        c8 c8Var4 = new c8(0, tnaVar.H0, tnaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(cyb.u0(cyb.Wg, tnaVar.H0));
            c8Var4.setIconColor(cyb.u0(cyb.B6, tnaVar.H0));
        }
        c8Var4.k(hi6.M0(2131745235, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, h3f.o(-1, 48));
        c8Var4.setOnClickListener(new mma(tnaVar, b4));
        tna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, cyb.C5, tnaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, h3f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        tnaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        tnaVar.A2.setOutsideTouchable(true);
        tnaVar.A2.setClippingEnabled(true);
        tnaVar.A2.setInputMethodMode(2);
        tnaVar.A2.setSoftInputMode(0);
        tnaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = goa.a;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        tnaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        yk3Var.getLocationInWindow(iArr);
        tnaVar.A2.showAtLocation(yk3Var, 51, bm.M(8.0f) + ((yk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!tnaVar.d || (gw1Var = tnaVar.W1) == null || gw1Var.m1.getMeasuredHeight() <= bm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f) : yk3Var.getMeasuredHeight() + iArr[1]);
        tnaVar.A2.b();
        try {
            yk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((lu6) r8).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0444, code lost:
    
        if (r7.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0456, code lost:
    
        if (r7.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x048d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04bd  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        WebBackForwardList webBackForwardList;
        boolean z;
        byte b;
        boolean z2;
        TLRPC.User X1;
        boolean b2;
        boolean z3;
        boolean z4;
        s06 I;
        xl8 xl8Var;
        boolean lambda$show$8;
        byte b3 = this.a;
        byte b4 = 17;
        byte b5 = 16;
        Object obj = this.b;
        byte b6 = 1;
        ?? r6 = 0;
        switch (b3) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    px pxVar = oVar.L;
                    s06 I2 = s06.I(pxVar != null ? pxVar.c : oVar.g0, null, view);
                    int v0 = goa.r0 ? cyb.v0(null, cyb.yl, false) : oVar.v0[0].getBackgroundColor();
                    int v02 = goa.r0 ? cyb.v0(null, cyb.A6, false) : bm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = cyb.p1(0.65f, v02);
                    uw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r6, itemAtIndex.getTitle(), new au(currentIndex, i, webView, (byte) r6), r6);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new uu(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(v02);
                                    B.setSubtextColor(p1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                                r6 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof ww) {
                            ww wwVar = (ww) obj2;
                            final byte b7 = 0;
                            I2.b(0, wwVar.b(), new Runnable() { // from class: bu
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b8 = b7;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b8) {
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
                                B2.setSubtext(wwVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(wwVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = wwVar.F;
                                }
                                B2.k(wwVar.b(), 0, new uu(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(v02);
                                B2.setSubtextColor(p1);
                                B2.d(v02, v02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b8 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: bu
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b82) {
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
                                gb9 gb9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                gb9Var.getLayoutParams().width = bm.M(24.0f);
                                gb9Var.setScaleX(1.45f);
                                gb9Var.setScaleY(1.45f);
                                B3.d(v02, v02);
                            }
                        }
                    }
                    I2.Z(cyb.H(bm.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(v0);
                    if (I2.A() > 0) {
                        oVar.j(new cu(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                v91 v91Var = (v91) obj;
                y91 y91Var = v91Var.y;
                if (v91Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < v91Var.d; i4++) {
                        w91 w91Var = (w91) v91Var.n.get(i4, null);
                        if (w91Var != null) {
                            if (i3 == -1) {
                                i3 = w91Var.h;
                            }
                            i2 = w91Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        y91Var.H = true;
                        y91Var.Q = i3;
                        y91Var.R = i2;
                        y91Var.D0();
                        y91Var.u0();
                    }
                }
                return false;
            case 2:
                tt1 tt1Var = (tt1) obj;
                gw1 gw1Var = tt1Var.c;
                if (bm.R1() || (gw1Var.g8() && !rlc.v(gw1Var.f))) {
                    return false;
                }
                tt1Var.b = tt1Var.a;
                gw1Var.ua(true);
                return true;
            case 3:
                ((o63) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float z5 = MediaController.y().z(fragmentContextView.W);
                fragmentContextView.I.e(false, z5);
                x7 x7Var = fragmentContextView.I;
                int i5 = cyb.A8;
                ezb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof gw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(cyb.v0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new xmc() { // from class: kt4
                    @Override // xmc
                    public final void a(Object obj3) {
                        float[] fArr2 = FragmentContextView.W0;
                        if (((Boolean) obj3).booleanValue()) {
                            return;
                        }
                        MediaController y = MediaController.y();
                        FragmentContextView fragmentContextView2 = FragmentContextView.this;
                        fragmentContextView2.l(z5, y.z(fragmentContextView2.W), false);
                    }
                });
                lj7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                j56 j56Var = (j56) obj;
                int i6 = j56Var.q1;
                if (j56Var.t1 == null) {
                    return true;
                }
                qf8 e = qf8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = qf8.e(i6).k;
                for (int i7 = 0; i7 < j56Var.t1.getItemsCount(); i7++) {
                    View childAt = j56Var.t1.M.getChildAt(i7);
                    if (childAt instanceof h56) {
                        d21 d21Var = (d21) d21.c.get(i7);
                        ((h56) childAt).a(z6 ? d21Var.l() : d21Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                r58 r58Var = (r58) obj;
                int i8 = r58Var.g1;
                if (r58Var.j1 == null) {
                    return true;
                }
                qf8 e2 = qf8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = qf8.e(i8).k;
                for (int i9 = 0; i9 < r58Var.j1.getItemsCount(); i9++) {
                    View childAt2 = r58Var.j1.M.getChildAt(i9);
                    if (childAt2 instanceof p58) {
                        d21 d21Var2 = (d21) d21.c.get(i9);
                        ((p58) childAt2).a(z7 ? d21Var2.l() : d21Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                t78 t78Var = (t78) obj;
                t78Var.r.setText("");
                t78Var.s.b(true);
                Drawable drawable = t78Var.a;
                if (drawable instanceof xn7) {
                    ((xn7) drawable).z();
                }
                return true;
            case 8:
                mg8 mg8Var = (mg8) obj;
                gw1 gw1Var2 = mg8Var.I;
                if (gw1Var2 != null && mg8Var.J != 1) {
                    TLRPC.User h = gw1Var2.h();
                    if (mg8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(mg8Var.getParentActivity(), null);
                        mg8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        mg8Var.M.setOnTouchListener(new uy1(mg8Var));
                        byte b9 = 2;
                        mg8Var.M.setDispatchKeyEventListener(new ig8(mg8Var, b9));
                        mg8Var.M.setShownFromBottom(false);
                        mg8Var.N = new c8[2];
                        int i10 = 0;
                        while (i10 < b9) {
                            if ((i10 != 0 || gw1Var2.L4()) && !(i10 == 1 && rlc.D(h))) {
                                mg8Var.N[i10] = new c8(mg8Var.getParentActivity(), i10 == 0, i10 == 1);
                                c8[] c8VarArr = mg8Var.N;
                                if (i10 != 0) {
                                    c8VarArr[i10].k(hi6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (rlc.D(h)) {
                                    c8VarArr[i10].k(hi6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i10].k(hi6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                mg8Var.N[i10].setMinimumWidth(bm.M(196.0f));
                                mg8Var.M.a(mg8Var.N[i10], h3f.o(-1, 48));
                                b = b5;
                                mg8Var.N[i10].setOnClickListener(new w0(mg8Var, i10, b));
                            } else {
                                b = b5;
                            }
                            i10++;
                            b5 = b;
                            b9 = 2;
                        }
                        mg8Var.M.setupRadialSelectors(cyb.v0(null, cyb.C5, false));
                        o8 o8Var = new o8(mg8Var.M, -2, -2);
                        mg8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        mg8Var.L.setOutsideTouchable(true);
                        mg8Var.L.setClippingEnabled(true);
                        mg8Var.L.setInputMethodMode(2);
                        mg8Var.L.setSoftInputMode(0);
                        mg8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    mg8Var.M.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    mg8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    mg8Var.L.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - mg8Var.M.getMeasuredWidth()), (iArr[1] - mg8Var.M.getMeasuredHeight()) - bm.M(2.0f));
                    mg8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                zh8 zh8Var = (zh8) obj;
                gw1 gw1Var3 = zh8Var.V;
                if (gw1Var3 != null && zh8Var.I != 1) {
                    TLRPC.User h2 = gw1Var3.h();
                    if (zh8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(zh8Var.getParentActivity(), null);
                        zh8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        zh8Var.o0.setOnTouchListener(new uy1(zh8Var));
                        zh8Var.o0.setDispatchKeyEventListener(new sh8(zh8Var, (byte) 4));
                        zh8Var.o0.setShownFromBottom(false);
                        zh8Var.p0 = new c8[2];
                        int i11 = 0;
                        for (int i12 = 2; i11 < i12; i12 = 2) {
                            if ((i11 != 0 || gw1Var3.L4()) && (i11 != 1 || !rlc.D(h2))) {
                                zh8Var.p0[i11] = new c8(zh8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr2 = zh8Var.p0;
                                if (i11 != 0) {
                                    c8VarArr2[i11].k(hi6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (rlc.D(h2)) {
                                    c8VarArr2[i11].k(hi6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i11].k(hi6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                zh8Var.p0[i11].setMinimumWidth(bm.M(196.0f));
                                zh8Var.o0.a(zh8Var.p0[i11], h3f.o(-1, 48));
                                zh8Var.p0[i11].setOnClickListener(new w0(zh8Var, i11, b4));
                            }
                            i11++;
                        }
                        zh8Var.o0.setupRadialSelectors(cyb.v0(null, zh8Var.x0, false));
                        o8 o8Var2 = new o8(zh8Var.o0, -2, -2);
                        zh8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        zh8Var.n0.setOutsideTouchable(true);
                        zh8Var.n0.setClippingEnabled(true);
                        zh8Var.n0.setInputMethodMode(2);
                        zh8Var.n0.setSoftInputMode(0);
                        zh8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    zh8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    zh8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    zh8Var.n0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - zh8Var.o0.getMeasuredWidth()), (iArr2[1] - zh8Var.o0.getMeasuredHeight()) - bm.M(2.0f));
                    zh8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                xl8 xl8Var2 = photoViewer.d;
                if ((xl8Var2 == null || xl8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    gw1 gw1Var4 = photoViewer.k4;
                    if ((gw1Var4 == null || !gw1Var4.T7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        gw1 gw1Var5 = photoViewer.k4;
                        if (gw1Var5 != null) {
                            X1 = gw1Var5.h();
                            b2 = photoViewer.k4.L4();
                        } else {
                            xl8 xl8Var3 = photoViewer.d;
                            if (xl8Var3 != null) {
                                long a = xl8Var3.a();
                                X1 = a != 0 ? lj7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        xl8 xl8Var4 = photoViewer.d;
                        boolean z9 = xl8Var4 != null && xl8Var4.o();
                        xl8 xl8Var5 = photoViewer.d;
                        boolean z10 = xl8Var5 != null && xl8Var5.q();
                        boolean D = rlc.D(X1);
                        xl8 xl8Var6 = photoViewer.d;
                        if (xl8Var6 != null && xl8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof tu6) {
                                    if (((tu6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof xu6) && ((xu6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    fk8 fk8Var = photoViewer.V1;
                                    if ((!fk8Var.U0 || fk8Var.b1 <= 0) && ((xl8Var = photoViewer.d) == null || xl8Var.H())) {
                                        int i13 = photoViewer.O4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            ql8 ql8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof lu6) {
                                                            break;
                                                        }
                                                        if (ql8Var != null) {
                                                            ku6 ku6Var = ql8Var.c;
                                                            if (ku6Var != null) {
                                                                break;
                                                            }
                                                            if (ql8Var.d == null) {
                                                                if (ql8Var.a == null) {
                                                                    ArrayList arrayList2 = ql8Var.e;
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
                                        xl8 xl8Var7 = photoViewer.d;
                                        HashMap u = xl8Var7 != null ? xl8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof lu6) || !((lu6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        xl8 xl8Var8 = photoViewer.d;
                                        boolean z13 = xl8Var8 == null && xl8Var8.G() > 1;
                                        I = s06.I(photoViewer.f0, new s83(), view);
                                        I.l(R.drawable.msg_sendfile, hi6.M0(z13 ? 2131745269 : 2131745270, null), new oi8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, hi6.M0(2131745268, null), new oi8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, hi6.M0(2131745909, null), new ej8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, hi6.M0(D ? 2131745148 : 2131745499, null), new ej8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, hi6.M0(2131745217, null), new ej8(photoViewer, (byte) 2), z12);
                                        if (I.A() != 0) {
                                            I.Y(5);
                                            I.c0();
                                            return true;
                                        }
                                    }
                                }
                                z4 = false;
                                if (z9) {
                                }
                                if (z9) {
                                }
                                xl8 xl8Var82 = photoViewer.d;
                                if (xl8Var82 == null) {
                                }
                                I = s06.I(photoViewer.f0, new s83(), view);
                                I.l(R.drawable.msg_sendfile, hi6.M0(z13 ? 2131745269 : 2131745270, null), new oi8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, hi6.M0(2131745268, null), new oi8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, hi6.M0(2131745909, null), new ej8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, hi6.M0(D ? 2131745148 : 2131745499, null), new ej8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, hi6.M0(2131745217, null), new ej8(photoViewer, (byte) 2), z12);
                                if (I.A() != 0) {
                                }
                            }
                        }
                        z3 = false;
                        if (!z9) {
                        }
                        z4 = false;
                        if (z9) {
                        }
                        if (z9) {
                        }
                        xl8 xl8Var822 = photoViewer.d;
                        if (xl8Var822 == null) {
                        }
                        I = s06.I(photoViewer.f0, new s83(), view);
                        I.l(R.drawable.msg_sendfile, hi6.M0(z13 ? 2131745269 : 2131745270, null), new oi8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, hi6.M0(2131745268, null), new oi8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, hi6.M0(2131745909, null), new ej8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, hi6.M0(D ? 2131745148 : 2131745499, null), new ej8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, hi6.M0(2131745217, null), new ej8(photoViewer, (byte) 2), z12);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.l3(false);
                }
                return false;
            case 12:
                return ((yo9) obj).length() != 0;
            case 13:
                return ((tp9) obj).q0(view);
            case 14:
                q92 q92Var = ((m92) obj).a;
                or9 or9Var = q92Var.L;
                yxb yxbVar = q92Var.c;
                b32 b32Var = q92Var.d;
                jr9 jr9Var = q92Var.K;
                int i14 = q92Var.J;
                if (!dlc.h(i14).p()) {
                    new rt8(b32Var.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    return true;
                }
                if (jr9Var.n3() && !jr9Var.p3()) {
                    if (jr9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = jr9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = b32Var.k1;
                            gw1 gw1Var6 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
                            bd7 bd7Var = q92Var.l0;
                            if (bd7Var != null) {
                                bd7Var.f(false);
                                q92Var.l0 = null;
                            }
                            bd7 bd7Var2 = new bd7(q92Var.getContext(), yxbVar);
                            q92Var.l0 = bd7Var2;
                            bd7Var2.setOnDismissListener(new o1(q92Var, b4));
                            long k0 = b32Var.k0();
                            ab7 ab7Var = gw1Var6 != null ? gw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = lj7.s1(i14).y1(k0);
                            tL_message.from_id = lj7.s1(i14).y1(dlc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = jr9Var.E2();
                            tL_message.rich_message.documents = jr9Var.B2();
                            if (ab7Var != null && !ab7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = ab7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            ab7 ab7Var2 = new ab7(i14, tL_message, false, false);
                            if (ab7Var != null && !ab7Var.p) {
                                ab7Var2.C = ab7Var;
                            }
                            ab7Var2.B0 = true;
                            ab7Var2.X2 = Boolean.TRUE;
                            ab7Var2.n0(null);
                            ab7Var2.w1 = true;
                            q92Var.l0.r(io4.t(ab7Var2));
                            i02 sendButton = or9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            i02 s = q92Var.l0.s(sendButton, true, new x81(q92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new sp9(cyb.Y(bm.M(22.0f), cyb.u0(cyb.xi, yxbVar))));
                                bd7 bd7Var3 = q92Var.l0;
                                int M = bm.M(44.0f);
                                bd7Var3.p0 = true;
                                bd7Var3.Y = M;
                            }
                            s06 I3 = s06.I(q92Var, yxbVar, sendButton);
                            boolean z14 = gw1Var6 != null && rlc.D(gw1Var6.h());
                            if (gw1Var6 != null && gw1Var6.L4()) {
                                I3.b(R.drawable.msg_calendar2, hi6.M0(z14 ? 2131745148 : 2131745499, null), new hu((Object) q92Var, k0, (byte) 8), false);
                                if (!z14 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, hi6.M0(2131745220, null), new g92(q92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, hi6.M0(2131745217, null), new g92(q92Var, (byte) 1), false);
                            }
                            I3.b0();
                            q92Var.l0.q(I3);
                            q92Var.l0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (or9Var != null) {
                        or9Var.setSendEnabled(jr9Var.P3());
                    }
                }
                return false;
            case 15:
                maa maaVar = (maa) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, maaVar.getContext());
                String M0 = hi6.M0(2131752029, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131752030, null);
                alertDialog$Builder.j(hi6.M0(2131752060, null), new p8a(maaVar));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                deVar.N0 = false;
                alertDialog$Builder.i(new yi8(maaVar, (byte) 7));
                alertDialog$Builder.o();
                maaVar.w(1.0f);
                try {
                    maaVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                usa usaVar = (usa) obj;
                if (usaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                ssa ssaVar = usaVar.d;
                int i15 = usaVar.c[intValue];
                ab7 ab7Var3 = usaVar.b[intValue];
                pd3 pd3Var = (pd3) ssaVar;
                yk4 yk4Var = ((wk4) pd3Var.b).d;
                if (!yk4Var.p0.u()) {
                    yk4Var.f(ab7Var3, usaVar, intValue);
                    return true;
                }
                yk4 yk4Var2 = ((wk4) pd3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
                yk4Var2.e(i15, usaVar, ab7Var3, intValue);
                return true;
            case 18:
                ulb ulbVar = (ulb) obj;
                Activity activity = ulbVar.b;
                zkb zkbVar = ulbVar.C0;
                if (zkbVar == null || !zkbVar.isFrontface()) {
                    return false;
                }
                ulbVar.n();
                ulbVar.F0.setSelected(true);
                ulbVar.s.e(0.85f, 240L, null);
                s06 I4 = s06.I(ulbVar.r, ulbVar.a, ulbVar.F0);
                uwa uwaVar = new uwa(activity, 1);
                uwaVar.c(ulbVar.s.o);
                uwaVar.h = new ekb(ulbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(uwaVar);
                I4.o(true);
                uwa uwaVar2 = new uwa(activity, 2);
                uwaVar2.b = 0.65f;
                uwaVar2.c = 1.0f;
                uwaVar2.c(ulbVar.s.p);
                uwaVar2.h = new ekb(ulbVar, b6);
                I4.q(uwaVar2);
                I4.p = new dkb(ulbVar, b6);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(bm.M(46.0f), -bm.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
