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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        final una unaVar = (una) this.b;
        yk3 yk3Var = unaVar.k1;
        boolean z = unaVar.Y1;
        Activity activity = unaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(unaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (unaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, unaVar.H0);
            if (z) {
                gzb.h(eyb.Og, unaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new cna(unaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new oma(unaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, unaVar.H0, unaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(eyb.u0(eyb.Wg, unaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, j3f.o(-1, 48));
            c8Var.k(ii6.M0(2131744965, null), 0, null);
            unaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, unaVar.H0, unaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(eyb.u0(eyb.Wg, unaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, j3f.o(-1, 48));
            c8Var2.k(ii6.M0(2131749029, null), 0, null);
            c8Var2.setChecked(!unaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: rma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    una unaVar2 = unaVar;
                    switch (b4) {
                        case 0:
                            unaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!unaVar2.z2);
                            break;
                        default:
                            unaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!unaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: rma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    una unaVar2 = unaVar;
                    switch (b4) {
                        case 0:
                            unaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!unaVar2.z2);
                            break;
                        default:
                            unaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!unaVar2.z2);
                            break;
                    }
                }
            });
            una.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, eyb.C5, unaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, j3f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, unaVar.H0);
        if (z) {
            gzb.h(eyb.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new cna(unaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new oma(unaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, unaVar.H0, unaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(eyb.u0(eyb.Wg, unaVar.H0));
            c8Var3.setIconColor(eyb.u0(eyb.B6, unaVar.H0));
        }
        c8Var3.k(ii6.M0(2131745217, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, j3f.o(-1, 48));
        c8Var3.setOnClickListener(new nma(unaVar, b3));
        c8 c8Var4 = new c8(0, unaVar.H0, unaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(eyb.u0(eyb.Wg, unaVar.H0));
            c8Var4.setIconColor(eyb.u0(eyb.B6, unaVar.H0));
        }
        c8Var4.k(ii6.M0(2131745235, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, j3f.o(-1, 48));
        c8Var4.setOnClickListener(new nma(unaVar, b4));
        una.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, eyb.C5, unaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, j3f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        unaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        unaVar.A2.setOutsideTouchable(true);
        unaVar.A2.setClippingEnabled(true);
        unaVar.A2.setInputMethodMode(2);
        unaVar.A2.setSoftInputMode(0);
        unaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = hoa.a;
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        unaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        yk3Var.getLocationInWindow(iArr);
        unaVar.A2.showAtLocation(yk3Var, 51, bm.M(8.0f) + ((yk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!unaVar.d || (gw1Var = unaVar.W1) == null || gw1Var.m1.getMeasuredHeight() <= bm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f) : yk3Var.getMeasuredHeight() + iArr[1]);
        unaVar.A2.b();
        try {
            yk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((mu6) r8).g == null) goto L192;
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
        t06 I;
        yl8 yl8Var;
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
                    t06 I2 = t06.I(pxVar != null ? pxVar.c : oVar.g0, null, view);
                    int v0 = hoa.r0 ? eyb.v0(null, eyb.yl, false) : oVar.v0[0].getBackgroundColor();
                    int v02 = hoa.r0 ? eyb.v0(null, eyb.A6, false) : bm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = eyb.p1(0.65f, v02);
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
                                hb9 hb9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                hb9Var.getLayoutParams().width = bm.M(24.0f);
                                hb9Var.setScaleX(1.45f);
                                hb9Var.setScaleY(1.45f);
                                B3.d(v02, v02);
                            }
                        }
                    }
                    I2.Z(eyb.H(bm.M(40.0f), oVar.i0.getBackgroundColor()));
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
                if (bm.R1() || (gw1Var.g8() && !tlc.v(gw1Var.f))) {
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
                int i5 = eyb.A8;
                gzb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof gw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(eyb.v0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new zmc() { // from class: lt4
                    @Override // zmc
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
                mj7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                k56 k56Var = (k56) obj;
                int i6 = k56Var.q1;
                if (k56Var.t1 == null) {
                    return true;
                }
                rf8 e = rf8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = rf8.e(i6).k;
                for (int i7 = 0; i7 < k56Var.t1.getItemsCount(); i7++) {
                    View childAt = k56Var.t1.M.getChildAt(i7);
                    if (childAt instanceof i56) {
                        d21 d21Var = (d21) d21.c.get(i7);
                        ((i56) childAt).a(z6 ? d21Var.l() : d21Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                s58 s58Var = (s58) obj;
                int i8 = s58Var.g1;
                if (s58Var.j1 == null) {
                    return true;
                }
                rf8 e2 = rf8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = rf8.e(i8).k;
                for (int i9 = 0; i9 < s58Var.j1.getItemsCount(); i9++) {
                    View childAt2 = s58Var.j1.M.getChildAt(i9);
                    if (childAt2 instanceof q58) {
                        d21 d21Var2 = (d21) d21.c.get(i9);
                        ((q58) childAt2).a(z7 ? d21Var2.l() : d21Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                u78 u78Var = (u78) obj;
                u78Var.r.setText("");
                u78Var.s.b(true);
                Drawable drawable = u78Var.a;
                if (drawable instanceof yn7) {
                    ((yn7) drawable).z();
                }
                return true;
            case 8:
                ng8 ng8Var = (ng8) obj;
                gw1 gw1Var2 = ng8Var.I;
                if (gw1Var2 != null && ng8Var.J != 1) {
                    TLRPC.User h = gw1Var2.h();
                    if (ng8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ng8Var.getParentActivity(), null);
                        ng8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        ng8Var.M.setOnTouchListener(new uy1(ng8Var));
                        byte b9 = 2;
                        ng8Var.M.setDispatchKeyEventListener(new jg8(ng8Var, b9));
                        ng8Var.M.setShownFromBottom(false);
                        ng8Var.N = new c8[2];
                        int i10 = 0;
                        while (i10 < b9) {
                            if ((i10 != 0 || gw1Var2.L4()) && !(i10 == 1 && tlc.D(h))) {
                                ng8Var.N[i10] = new c8(ng8Var.getParentActivity(), i10 == 0, i10 == 1);
                                c8[] c8VarArr = ng8Var.N;
                                if (i10 != 0) {
                                    c8VarArr[i10].k(ii6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (tlc.D(h)) {
                                    c8VarArr[i10].k(ii6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i10].k(ii6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                ng8Var.N[i10].setMinimumWidth(bm.M(196.0f));
                                ng8Var.M.a(ng8Var.N[i10], j3f.o(-1, 48));
                                b = b5;
                                ng8Var.N[i10].setOnClickListener(new w0(ng8Var, i10, b));
                            } else {
                                b = b5;
                            }
                            i10++;
                            b5 = b;
                            b9 = 2;
                        }
                        ng8Var.M.setupRadialSelectors(eyb.v0(null, eyb.C5, false));
                        o8 o8Var = new o8(ng8Var.M, -2, -2);
                        ng8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        ng8Var.L.setOutsideTouchable(true);
                        ng8Var.L.setClippingEnabled(true);
                        ng8Var.L.setInputMethodMode(2);
                        ng8Var.L.setSoftInputMode(0);
                        ng8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    ng8Var.M.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    ng8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    ng8Var.L.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - ng8Var.M.getMeasuredWidth()), (iArr[1] - ng8Var.M.getMeasuredHeight()) - bm.M(2.0f));
                    ng8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                ai8 ai8Var = (ai8) obj;
                gw1 gw1Var3 = ai8Var.V;
                if (gw1Var3 != null && ai8Var.I != 1) {
                    TLRPC.User h2 = gw1Var3.h();
                    if (ai8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ai8Var.getParentActivity(), null);
                        ai8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        ai8Var.o0.setOnTouchListener(new uy1(ai8Var));
                        ai8Var.o0.setDispatchKeyEventListener(new th8(ai8Var, (byte) 4));
                        ai8Var.o0.setShownFromBottom(false);
                        ai8Var.p0 = new c8[2];
                        int i11 = 0;
                        for (int i12 = 2; i11 < i12; i12 = 2) {
                            if ((i11 != 0 || gw1Var3.L4()) && (i11 != 1 || !tlc.D(h2))) {
                                ai8Var.p0[i11] = new c8(ai8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr2 = ai8Var.p0;
                                if (i11 != 0) {
                                    c8VarArr2[i11].k(ii6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (tlc.D(h2)) {
                                    c8VarArr2[i11].k(ii6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i11].k(ii6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                ai8Var.p0[i11].setMinimumWidth(bm.M(196.0f));
                                ai8Var.o0.a(ai8Var.p0[i11], j3f.o(-1, 48));
                                ai8Var.p0[i11].setOnClickListener(new w0(ai8Var, i11, b4));
                            }
                            i11++;
                        }
                        ai8Var.o0.setupRadialSelectors(eyb.v0(null, ai8Var.x0, false));
                        o8 o8Var2 = new o8(ai8Var.o0, -2, -2);
                        ai8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        ai8Var.n0.setOutsideTouchable(true);
                        ai8Var.n0.setClippingEnabled(true);
                        ai8Var.n0.setInputMethodMode(2);
                        ai8Var.n0.setSoftInputMode(0);
                        ai8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    ai8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    ai8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    ai8Var.n0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - ai8Var.o0.getMeasuredWidth()), (iArr2[1] - ai8Var.o0.getMeasuredHeight()) - bm.M(2.0f));
                    ai8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                yl8 yl8Var2 = photoViewer.d;
                if ((yl8Var2 == null || yl8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    gw1 gw1Var4 = photoViewer.k4;
                    if ((gw1Var4 == null || !gw1Var4.T7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        gw1 gw1Var5 = photoViewer.k4;
                        if (gw1Var5 != null) {
                            X1 = gw1Var5.h();
                            b2 = photoViewer.k4.L4();
                        } else {
                            yl8 yl8Var3 = photoViewer.d;
                            if (yl8Var3 != null) {
                                long a = yl8Var3.a();
                                X1 = a != 0 ? mj7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        yl8 yl8Var4 = photoViewer.d;
                        boolean z9 = yl8Var4 != null && yl8Var4.o();
                        yl8 yl8Var5 = photoViewer.d;
                        boolean z10 = yl8Var5 != null && yl8Var5.q();
                        boolean D = tlc.D(X1);
                        yl8 yl8Var6 = photoViewer.d;
                        if (yl8Var6 != null && yl8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof uu6) {
                                    if (((uu6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof yu6) && ((yu6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    gk8 gk8Var = photoViewer.V1;
                                    if ((!gk8Var.U0 || gk8Var.b1 <= 0) && ((yl8Var = photoViewer.d) == null || yl8Var.H())) {
                                        int i13 = photoViewer.O4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            rl8 rl8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof mu6) {
                                                            break;
                                                        }
                                                        if (rl8Var != null) {
                                                            lu6 lu6Var = rl8Var.c;
                                                            if (lu6Var != null) {
                                                                break;
                                                            }
                                                            if (rl8Var.d == null) {
                                                                if (rl8Var.a == null) {
                                                                    ArrayList arrayList2 = rl8Var.e;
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
                                        yl8 yl8Var7 = photoViewer.d;
                                        HashMap u = yl8Var7 != null ? yl8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof mu6) || !((mu6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        yl8 yl8Var8 = photoViewer.d;
                                        boolean z13 = yl8Var8 == null && yl8Var8.G() > 1;
                                        I = t06.I(photoViewer.f0, new s83(), view);
                                        I.l(R.drawable.msg_sendfile, ii6.M0(z13 ? 2131745269 : 2131745270, null), new pi8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, ii6.M0(2131745268, null), new pi8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, ii6.M0(2131745909, null), new fj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, ii6.M0(D ? 2131745148 : 2131745499, null), new fj8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, ii6.M0(2131745217, null), new fj8(photoViewer, (byte) 2), z12);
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
                                yl8 yl8Var82 = photoViewer.d;
                                if (yl8Var82 == null) {
                                }
                                I = t06.I(photoViewer.f0, new s83(), view);
                                I.l(R.drawable.msg_sendfile, ii6.M0(z13 ? 2131745269 : 2131745270, null), new pi8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, ii6.M0(2131745268, null), new pi8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, ii6.M0(2131745909, null), new fj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, ii6.M0(D ? 2131745148 : 2131745499, null), new fj8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, ii6.M0(2131745217, null), new fj8(photoViewer, (byte) 2), z12);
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
                        yl8 yl8Var822 = photoViewer.d;
                        if (yl8Var822 == null) {
                        }
                        I = t06.I(photoViewer.f0, new s83(), view);
                        I.l(R.drawable.msg_sendfile, ii6.M0(z13 ? 2131745269 : 2131745270, null), new pi8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, ii6.M0(2131745268, null), new pi8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, ii6.M0(2131745909, null), new fj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, ii6.M0(D ? 2131745148 : 2131745499, null), new fj8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, ii6.M0(2131745217, null), new fj8(photoViewer, (byte) 2), z12);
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
                return ((zo9) obj).length() != 0;
            case 13:
                return ((up9) obj).q0(view);
            case 14:
                q92 q92Var = ((m92) obj).a;
                pr9 pr9Var = q92Var.L;
                ayb aybVar = q92Var.c;
                b32 b32Var = q92Var.d;
                kr9 kr9Var = q92Var.K;
                int i14 = q92Var.J;
                if (!glc.h(i14).p()) {
                    new st8(b32Var.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    return true;
                }
                if (kr9Var.n3() && !kr9Var.p3()) {
                    if (kr9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = kr9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = b32Var.k1;
                            gw1 gw1Var6 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
                            cd7 cd7Var = q92Var.l0;
                            if (cd7Var != null) {
                                cd7Var.f(false);
                                q92Var.l0 = null;
                            }
                            cd7 cd7Var2 = new cd7(q92Var.getContext(), aybVar);
                            q92Var.l0 = cd7Var2;
                            cd7Var2.setOnDismissListener(new o1(q92Var, b4));
                            long k0 = b32Var.k0();
                            bb7 bb7Var = gw1Var6 != null ? gw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = mj7.s1(i14).y1(k0);
                            tL_message.from_id = mj7.s1(i14).y1(glc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = kr9Var.E2();
                            tL_message.rich_message.documents = kr9Var.B2();
                            if (bb7Var != null && !bb7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = bb7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            bb7 bb7Var2 = new bb7(i14, tL_message, false, false);
                            if (bb7Var != null && !bb7Var.p) {
                                bb7Var2.C = bb7Var;
                            }
                            bb7Var2.B0 = true;
                            bb7Var2.X2 = Boolean.TRUE;
                            bb7Var2.n0(null);
                            bb7Var2.w1 = true;
                            q92Var.l0.r(jo4.t(bb7Var2));
                            i02 sendButton = pr9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            i02 s = q92Var.l0.s(sendButton, true, new x81(q92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new tp9(eyb.Y(bm.M(22.0f), eyb.u0(eyb.xi, aybVar))));
                                cd7 cd7Var3 = q92Var.l0;
                                int M = bm.M(44.0f);
                                cd7Var3.p0 = true;
                                cd7Var3.Y = M;
                            }
                            t06 I3 = t06.I(q92Var, aybVar, sendButton);
                            boolean z14 = gw1Var6 != null && tlc.D(gw1Var6.h());
                            if (gw1Var6 != null && gw1Var6.L4()) {
                                I3.b(R.drawable.msg_calendar2, ii6.M0(z14 ? 2131745148 : 2131745499, null), new hu((Object) q92Var, k0, (byte) 8), false);
                                if (!z14 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, ii6.M0(2131745220, null), new g92(q92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, ii6.M0(2131745217, null), new g92(q92Var, (byte) 1), false);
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
                    } else if (pr9Var != null) {
                        pr9Var.setSendEnabled(kr9Var.P3());
                    }
                }
                return false;
            case 15:
                naa naaVar = (naa) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, naaVar.getContext());
                String M0 = ii6.M0(2131752029, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131752030, null);
                alertDialog$Builder.j(ii6.M0(2131752060, null), new q8a(naaVar));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                deVar.N0 = false;
                alertDialog$Builder.i(new zi8(naaVar, (byte) 7));
                alertDialog$Builder.o();
                naaVar.w(1.0f);
                try {
                    naaVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                vsa vsaVar = (vsa) obj;
                if (vsaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                tsa tsaVar = vsaVar.d;
                int i15 = vsaVar.c[intValue];
                bb7 bb7Var3 = vsaVar.b[intValue];
                pd3 pd3Var = (pd3) tsaVar;
                zk4 zk4Var = ((xk4) pd3Var.b).d;
                if (!zk4Var.p0.u()) {
                    zk4Var.f(bb7Var3, vsaVar, intValue);
                    return true;
                }
                zk4 zk4Var2 = ((xk4) pd3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
                zk4Var2.e(i15, vsaVar, bb7Var3, intValue);
                return true;
            case 18:
                xlb xlbVar = (xlb) obj;
                Activity activity = xlbVar.b;
                clb clbVar = xlbVar.C0;
                if (clbVar == null || !clbVar.isFrontface()) {
                    return false;
                }
                xlbVar.n();
                xlbVar.F0.setSelected(true);
                xlbVar.s.e(0.85f, 240L, null);
                t06 I4 = t06.I(xlbVar.r, xlbVar.a, xlbVar.F0);
                vwa vwaVar = new vwa(activity, 1);
                vwaVar.c(xlbVar.s.o);
                vwaVar.h = new hkb(xlbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(vwaVar);
                I4.o(true);
                vwa vwaVar2 = new vwa(activity, 2);
                vwaVar2.b = 0.65f;
                vwaVar2.c = 1.0f;
                vwaVar2.c(xlbVar.s.p);
                vwaVar2.h = new hkb(xlbVar, b6);
                I4.q(vwaVar2);
                I4.p = new gkb(xlbVar, b6);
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
