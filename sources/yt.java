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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        final wna wnaVar = (wna) this.b;
        yk3 yk3Var = wnaVar.k1;
        boolean z = wnaVar.Y1;
        Activity activity = wnaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(wnaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (wnaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, wnaVar.H0);
            if (z) {
                izb.h(gyb.Og, wnaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ena(wnaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new qma(wnaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, wnaVar.H0, wnaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, l3f.o(-1, 48));
            c8Var.k(ki6.M0(2131744965, null), 0, null);
            wnaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, wnaVar.H0, wnaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, l3f.o(-1, 48));
            c8Var2.k(ki6.M0(2131749029, null), 0, null);
            c8Var2.setChecked(!wnaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: tma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    wna wnaVar2 = wnaVar;
                    switch (b4) {
                        case 0:
                            wnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!wnaVar2.z2);
                            break;
                        default:
                            wnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!wnaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: tma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    wna wnaVar2 = wnaVar;
                    switch (b4) {
                        case 0:
                            wnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!wnaVar2.z2);
                            break;
                        default:
                            wnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!wnaVar2.z2);
                            break;
                    }
                }
            });
            wna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, gyb.C5, wnaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, l3f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, wnaVar.H0);
        if (z) {
            izb.h(gyb.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ena(wnaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new qma(wnaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, wnaVar.H0, wnaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            c8Var3.setIconColor(gyb.u0(gyb.B6, wnaVar.H0));
        }
        c8Var3.k(ki6.M0(2131745217, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, l3f.o(-1, 48));
        c8Var3.setOnClickListener(new pma(wnaVar, b3));
        c8 c8Var4 = new c8(0, wnaVar.H0, wnaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            c8Var4.setIconColor(gyb.u0(gyb.B6, wnaVar.H0));
        }
        c8Var4.k(ki6.M0(2131745235, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, l3f.o(-1, 48));
        c8Var4.setOnClickListener(new pma(wnaVar, b4));
        wna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, gyb.C5, wnaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, l3f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        wnaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        wnaVar.A2.setOutsideTouchable(true);
        wnaVar.A2.setClippingEnabled(true);
        wnaVar.A2.setInputMethodMode(2);
        wnaVar.A2.setSoftInputMode(0);
        wnaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = joa.a;
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        wnaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        yk3Var.getLocationInWindow(iArr);
        wnaVar.A2.showAtLocation(yk3Var, 51, bm.M(8.0f) + ((yk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!wnaVar.d || (gw1Var = wnaVar.W1) == null || gw1Var.m1.getMeasuredHeight() <= bm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f) : yk3Var.getMeasuredHeight() + iArr[1]);
        wnaVar.A2.b();
        try {
            yk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((ou6) r8).g == null) goto L192;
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
        v06 I;
        am8 am8Var;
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
                    v06 I2 = v06.I(pxVar != null ? pxVar.c : oVar.g0, null, view);
                    int v0 = joa.r0 ? gyb.v0(null, gyb.yl, false) : oVar.v0[0].getBackgroundColor();
                    int v02 = joa.r0 ? gyb.v0(null, gyb.A6, false) : bm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = gyb.p1(0.65f, v02);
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
                                jb9 jb9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                jb9Var.getLayoutParams().width = bm.M(24.0f);
                                jb9Var.setScaleX(1.45f);
                                jb9Var.setScaleY(1.45f);
                                B3.d(v02, v02);
                            }
                        }
                    }
                    I2.Z(gyb.H(bm.M(40.0f), oVar.i0.getBackgroundColor()));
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
                if (bm.R1() || (gw1Var.g8() && !wlc.v(gw1Var.f))) {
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
                int i5 = gyb.A8;
                izb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof gw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(gyb.v0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new cnc() { // from class: lt4
                    @Override // cnc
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
                oj7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                m56 m56Var = (m56) obj;
                int i6 = m56Var.q1;
                if (m56Var.t1 == null) {
                    return true;
                }
                tf8 e = tf8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = tf8.e(i6).k;
                for (int i7 = 0; i7 < m56Var.t1.getItemsCount(); i7++) {
                    View childAt = m56Var.t1.M.getChildAt(i7);
                    if (childAt instanceof k56) {
                        d21 d21Var = (d21) d21.c.get(i7);
                        ((k56) childAt).a(z6 ? d21Var.l() : d21Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                u58 u58Var = (u58) obj;
                int i8 = u58Var.g1;
                if (u58Var.j1 == null) {
                    return true;
                }
                tf8 e2 = tf8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = tf8.e(i8).k;
                for (int i9 = 0; i9 < u58Var.j1.getItemsCount(); i9++) {
                    View childAt2 = u58Var.j1.M.getChildAt(i9);
                    if (childAt2 instanceof s58) {
                        d21 d21Var2 = (d21) d21.c.get(i9);
                        ((s58) childAt2).a(z7 ? d21Var2.l() : d21Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                w78 w78Var = (w78) obj;
                w78Var.r.setText("");
                w78Var.s.b(true);
                Drawable drawable = w78Var.a;
                if (drawable instanceof ao7) {
                    ((ao7) drawable).z();
                }
                return true;
            case 8:
                pg8 pg8Var = (pg8) obj;
                gw1 gw1Var2 = pg8Var.I;
                if (gw1Var2 != null && pg8Var.J != 1) {
                    TLRPC.User h = gw1Var2.h();
                    if (pg8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(pg8Var.getParentActivity(), null);
                        pg8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        pg8Var.M.setOnTouchListener(new uy1(pg8Var));
                        byte b9 = 2;
                        pg8Var.M.setDispatchKeyEventListener(new lg8(pg8Var, b9));
                        pg8Var.M.setShownFromBottom(false);
                        pg8Var.N = new c8[2];
                        int i10 = 0;
                        while (i10 < b9) {
                            if ((i10 != 0 || gw1Var2.L4()) && !(i10 == 1 && wlc.D(h))) {
                                pg8Var.N[i10] = new c8(pg8Var.getParentActivity(), i10 == 0, i10 == 1);
                                c8[] c8VarArr = pg8Var.N;
                                if (i10 != 0) {
                                    c8VarArr[i10].k(ki6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (wlc.D(h)) {
                                    c8VarArr[i10].k(ki6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i10].k(ki6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                pg8Var.N[i10].setMinimumWidth(bm.M(196.0f));
                                pg8Var.M.a(pg8Var.N[i10], l3f.o(-1, 48));
                                b = b5;
                                pg8Var.N[i10].setOnClickListener(new w0(pg8Var, i10, b));
                            } else {
                                b = b5;
                            }
                            i10++;
                            b5 = b;
                            b9 = 2;
                        }
                        pg8Var.M.setupRadialSelectors(gyb.v0(null, gyb.C5, false));
                        o8 o8Var = new o8(pg8Var.M, -2, -2);
                        pg8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        pg8Var.L.setOutsideTouchable(true);
                        pg8Var.L.setClippingEnabled(true);
                        pg8Var.L.setInputMethodMode(2);
                        pg8Var.L.setSoftInputMode(0);
                        pg8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    pg8Var.M.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    pg8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    pg8Var.L.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - pg8Var.M.getMeasuredWidth()), (iArr[1] - pg8Var.M.getMeasuredHeight()) - bm.M(2.0f));
                    pg8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                ci8 ci8Var = (ci8) obj;
                gw1 gw1Var3 = ci8Var.V;
                if (gw1Var3 != null && ci8Var.I != 1) {
                    TLRPC.User h2 = gw1Var3.h();
                    if (ci8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ci8Var.getParentActivity(), null);
                        ci8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        ci8Var.o0.setOnTouchListener(new uy1(ci8Var));
                        ci8Var.o0.setDispatchKeyEventListener(new vh8(ci8Var, (byte) 4));
                        ci8Var.o0.setShownFromBottom(false);
                        ci8Var.p0 = new c8[2];
                        int i11 = 0;
                        for (int i12 = 2; i11 < i12; i12 = 2) {
                            if ((i11 != 0 || gw1Var3.L4()) && (i11 != 1 || !wlc.D(h2))) {
                                ci8Var.p0[i11] = new c8(ci8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr2 = ci8Var.p0;
                                if (i11 != 0) {
                                    c8VarArr2[i11].k(ki6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (wlc.D(h2)) {
                                    c8VarArr2[i11].k(ki6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i11].k(ki6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                ci8Var.p0[i11].setMinimumWidth(bm.M(196.0f));
                                ci8Var.o0.a(ci8Var.p0[i11], l3f.o(-1, 48));
                                ci8Var.p0[i11].setOnClickListener(new w0(ci8Var, i11, b4));
                            }
                            i11++;
                        }
                        ci8Var.o0.setupRadialSelectors(gyb.v0(null, ci8Var.x0, false));
                        o8 o8Var2 = new o8(ci8Var.o0, -2, -2);
                        ci8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        ci8Var.n0.setOutsideTouchable(true);
                        ci8Var.n0.setClippingEnabled(true);
                        ci8Var.n0.setInputMethodMode(2);
                        ci8Var.n0.setSoftInputMode(0);
                        ci8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    ci8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    ci8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    ci8Var.n0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - ci8Var.o0.getMeasuredWidth()), (iArr2[1] - ci8Var.o0.getMeasuredHeight()) - bm.M(2.0f));
                    ci8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                am8 am8Var2 = photoViewer.d;
                if ((am8Var2 == null || am8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    gw1 gw1Var4 = photoViewer.k4;
                    if ((gw1Var4 == null || !gw1Var4.T7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        gw1 gw1Var5 = photoViewer.k4;
                        if (gw1Var5 != null) {
                            X1 = gw1Var5.h();
                            b2 = photoViewer.k4.L4();
                        } else {
                            am8 am8Var3 = photoViewer.d;
                            if (am8Var3 != null) {
                                long a = am8Var3.a();
                                X1 = a != 0 ? oj7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        am8 am8Var4 = photoViewer.d;
                        boolean z9 = am8Var4 != null && am8Var4.o();
                        am8 am8Var5 = photoViewer.d;
                        boolean z10 = am8Var5 != null && am8Var5.q();
                        boolean D = wlc.D(X1);
                        am8 am8Var6 = photoViewer.d;
                        if (am8Var6 != null && am8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof wu6) {
                                    if (((wu6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof av6) && ((av6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    ik8 ik8Var = photoViewer.V1;
                                    if ((!ik8Var.U0 || ik8Var.b1 <= 0) && ((am8Var = photoViewer.d) == null || am8Var.H())) {
                                        int i13 = photoViewer.O4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            tl8 tl8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof ou6) {
                                                            break;
                                                        }
                                                        if (tl8Var != null) {
                                                            nu6 nu6Var = tl8Var.c;
                                                            if (nu6Var != null) {
                                                                break;
                                                            }
                                                            if (tl8Var.d == null) {
                                                                if (tl8Var.a == null) {
                                                                    ArrayList arrayList2 = tl8Var.e;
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
                                        am8 am8Var7 = photoViewer.d;
                                        HashMap u = am8Var7 != null ? am8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof ou6) || !((ou6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        am8 am8Var8 = photoViewer.d;
                                        boolean z13 = am8Var8 == null && am8Var8.G() > 1;
                                        I = v06.I(photoViewer.f0, new s83(), view);
                                        I.l(R.drawable.msg_sendfile, ki6.M0(z13 ? 2131745269 : 2131745270, null), new ri8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, ki6.M0(2131745268, null), new ri8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, ki6.M0(2131745909, null), new hj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, ki6.M0(D ? 2131745148 : 2131745499, null), new hj8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, ki6.M0(2131745217, null), new hj8(photoViewer, (byte) 2), z12);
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
                                am8 am8Var82 = photoViewer.d;
                                if (am8Var82 == null) {
                                }
                                I = v06.I(photoViewer.f0, new s83(), view);
                                I.l(R.drawable.msg_sendfile, ki6.M0(z13 ? 2131745269 : 2131745270, null), new ri8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, ki6.M0(2131745268, null), new ri8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, ki6.M0(2131745909, null), new hj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, ki6.M0(D ? 2131745148 : 2131745499, null), new hj8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, ki6.M0(2131745217, null), new hj8(photoViewer, (byte) 2), z12);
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
                        am8 am8Var822 = photoViewer.d;
                        if (am8Var822 == null) {
                        }
                        I = v06.I(photoViewer.f0, new s83(), view);
                        I.l(R.drawable.msg_sendfile, ki6.M0(z13 ? 2131745269 : 2131745270, null), new ri8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, ki6.M0(2131745268, null), new ri8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, ki6.M0(2131745909, null), new hj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, ki6.M0(D ? 2131745148 : 2131745499, null), new hj8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, ki6.M0(2131745217, null), new hj8(photoViewer, (byte) 2), z12);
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
                return ((bp9) obj).length() != 0;
            case 13:
                return ((wp9) obj).q0(view);
            case 14:
                q92 q92Var = ((m92) obj).a;
                rr9 rr9Var = q92Var.L;
                cyb cybVar = q92Var.c;
                b32 b32Var = q92Var.d;
                mr9 mr9Var = q92Var.K;
                int i14 = q92Var.J;
                if (!ilc.h(i14).p()) {
                    new ut8(b32Var.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    return true;
                }
                if (mr9Var.n3() && !mr9Var.p3()) {
                    if (mr9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = mr9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = b32Var.k1;
                            gw1 gw1Var6 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
                            ed7 ed7Var = q92Var.l0;
                            if (ed7Var != null) {
                                ed7Var.f(false);
                                q92Var.l0 = null;
                            }
                            ed7 ed7Var2 = new ed7(q92Var.getContext(), cybVar);
                            q92Var.l0 = ed7Var2;
                            ed7Var2.setOnDismissListener(new o1(q92Var, b4));
                            long k0 = b32Var.k0();
                            db7 db7Var = gw1Var6 != null ? gw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = oj7.s1(i14).y1(k0);
                            tL_message.from_id = oj7.s1(i14).y1(ilc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = mr9Var.E2();
                            tL_message.rich_message.documents = mr9Var.B2();
                            if (db7Var != null && !db7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = db7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            db7 db7Var2 = new db7(i14, tL_message, false, false);
                            if (db7Var != null && !db7Var.p) {
                                db7Var2.C = db7Var;
                            }
                            db7Var2.B0 = true;
                            db7Var2.X2 = Boolean.TRUE;
                            db7Var2.n0(null);
                            db7Var2.w1 = true;
                            q92Var.l0.r(jo4.t(db7Var2));
                            i02 sendButton = rr9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            i02 s = q92Var.l0.s(sendButton, true, new x81(q92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new vp9(gyb.Y(bm.M(22.0f), gyb.u0(gyb.xi, cybVar))));
                                ed7 ed7Var3 = q92Var.l0;
                                int M = bm.M(44.0f);
                                ed7Var3.p0 = true;
                                ed7Var3.Y = M;
                            }
                            v06 I3 = v06.I(q92Var, cybVar, sendButton);
                            boolean z14 = gw1Var6 != null && wlc.D(gw1Var6.h());
                            if (gw1Var6 != null && gw1Var6.L4()) {
                                I3.b(R.drawable.msg_calendar2, ki6.M0(z14 ? 2131745148 : 2131745499, null), new hu((Object) q92Var, k0, (byte) 8), false);
                                if (!z14 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, ki6.M0(2131745220, null), new g92(q92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, ki6.M0(2131745217, null), new g92(q92Var, (byte) 1), false);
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
                    } else if (rr9Var != null) {
                        rr9Var.setSendEnabled(mr9Var.P3());
                    }
                }
                return false;
            case 15:
                paa paaVar = (paa) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, paaVar.getContext());
                String M0 = ki6.M0(2131752029, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131752030, null);
                alertDialog$Builder.j(ki6.M0(2131752060, null), new s8a(paaVar));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                deVar.N0 = false;
                alertDialog$Builder.i(new bj8(paaVar, (byte) 7));
                alertDialog$Builder.o();
                paaVar.w(1.0f);
                try {
                    paaVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                xsa xsaVar = (xsa) obj;
                if (xsaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                vsa vsaVar = xsaVar.d;
                int i15 = xsaVar.c[intValue];
                db7 db7Var3 = xsaVar.b[intValue];
                pd3 pd3Var = (pd3) vsaVar;
                zk4 zk4Var = ((xk4) pd3Var.b).d;
                if (!zk4Var.p0.u()) {
                    zk4Var.f(db7Var3, xsaVar, intValue);
                    return true;
                }
                zk4 zk4Var2 = ((xk4) pd3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
                zk4Var2.e(i15, xsaVar, db7Var3, intValue);
                return true;
            case 18:
                zlb zlbVar = (zlb) obj;
                Activity activity = zlbVar.b;
                elb elbVar = zlbVar.C0;
                if (elbVar == null || !elbVar.isFrontface()) {
                    return false;
                }
                zlbVar.n();
                zlbVar.F0.setSelected(true);
                zlbVar.s.e(0.85f, 240L, null);
                v06 I4 = v06.I(zlbVar.r, zlbVar.a, zlbVar.F0);
                xwa xwaVar = new xwa(activity, 1);
                xwaVar.c(zlbVar.s.o);
                xwaVar.h = new jkb(zlbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(xwaVar);
                I4.o(true);
                xwa xwaVar2 = new xwa(activity, 2);
                xwaVar2.b = 0.65f;
                xwaVar2.c = 1.0f;
                xwaVar2.c(zlbVar.s.p);
                xwaVar2.h = new jkb(zlbVar, b6);
                I4.q(xwaVar2);
                I4.p = new ikb(zlbVar, b6);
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
