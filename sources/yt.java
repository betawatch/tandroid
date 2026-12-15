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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        final qna qnaVar = (qna) this.b;
        xk3 xk3Var = qnaVar.k1;
        boolean z = qnaVar.Y1;
        Activity activity = qnaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(qnaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (qnaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qnaVar.H0);
            if (z) {
                xyb.h(vxb.Og, qnaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new yma(qnaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new kma(qnaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, qnaVar.H0, qnaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, x2f.o(-1, 48));
            c8Var.k(fi6.M0(2131744965, null), 0, null);
            qnaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, qnaVar.H0, qnaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, x2f.o(-1, 48));
            c8Var2.k(fi6.M0(2131749029, null), 0, null);
            c8Var2.setChecked(!qnaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: nma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qna qnaVar2 = qnaVar;
                    switch (b4) {
                        case 0:
                            qnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qnaVar2.z2);
                            break;
                        default:
                            qnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qnaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: nma
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qna qnaVar2 = qnaVar;
                    switch (b4) {
                        case 0:
                            qnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qnaVar2.z2);
                            break;
                        default:
                            qnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qnaVar2.z2);
                            break;
                    }
                }
            });
            qna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, vxb.C5, qnaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, x2f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qnaVar.H0);
        if (z) {
            xyb.h(vxb.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new yma(qnaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new kma(qnaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, qnaVar.H0, qnaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            c8Var3.setIconColor(vxb.u0(vxb.B6, qnaVar.H0));
        }
        c8Var3.k(fi6.M0(2131745217, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, x2f.o(-1, 48));
        c8Var3.setOnClickListener(new jma(qnaVar, b3));
        c8 c8Var4 = new c8(0, qnaVar.H0, qnaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            c8Var4.setIconColor(vxb.u0(vxb.B6, qnaVar.H0));
        }
        c8Var4.k(fi6.M0(2131745235, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, x2f.o(-1, 48));
        c8Var4.setOnClickListener(new jma(qnaVar, b4));
        qna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, vxb.C5, qnaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, x2f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        qnaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        qnaVar.A2.setOutsideTouchable(true);
        qnaVar.A2.setClippingEnabled(true);
        qnaVar.A2.setInputMethodMode(2);
        qnaVar.A2.setSoftInputMode(0);
        qnaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = doa.a;
        SharedPreferences.Editor edit = ij7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        qnaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        xk3Var.getLocationInWindow(iArr);
        qnaVar.A2.showAtLocation(xk3Var, 51, bm.M(8.0f) + ((xk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!qnaVar.d || (gw1Var = qnaVar.W1) == null || gw1Var.m1.getMeasuredHeight() <= bm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f) : xk3Var.getMeasuredHeight() + iArr[1]);
        qnaVar.A2.b();
        try {
            xk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((ju6) r8).g == null) goto L192;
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
        q06 I;
        ul8 ul8Var;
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
                    q06 I2 = q06.I(pxVar != null ? pxVar.c : oVar.g0, null, view);
                    int v0 = doa.r0 ? vxb.v0(null, vxb.yl, false) : oVar.v0[0].getBackgroundColor();
                    int v02 = doa.r0 ? vxb.v0(null, vxb.A6, false) : bm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = vxb.p1(0.65f, v02);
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
                                db9 db9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                db9Var.getLayoutParams().width = bm.M(24.0f);
                                db9Var.setScaleX(1.45f);
                                db9Var.setScaleY(1.45f);
                                B3.d(v02, v02);
                            }
                        }
                    }
                    I2.Z(vxb.H(bm.M(40.0f), oVar.i0.getBackgroundColor()));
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
                if (bm.R1() || (gw1Var.g8() && !klc.v(gw1Var.f))) {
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
                int i5 = vxb.A8;
                xyb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof gw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(vxb.v0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new qmc() { // from class: it4
                    @Override // qmc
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
                ij7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                h56 h56Var = (h56) obj;
                int i6 = h56Var.q1;
                if (h56Var.t1 == null) {
                    return true;
                }
                nf8 e = nf8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = nf8.e(i6).k;
                for (int i7 = 0; i7 < h56Var.t1.getItemsCount(); i7++) {
                    View childAt = h56Var.t1.M.getChildAt(i7);
                    if (childAt instanceof f56) {
                        d21 d21Var = (d21) d21.c.get(i7);
                        ((f56) childAt).a(z6 ? d21Var.l() : d21Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                o58 o58Var = (o58) obj;
                int i8 = o58Var.g1;
                if (o58Var.j1 == null) {
                    return true;
                }
                nf8 e2 = nf8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = nf8.e(i8).k;
                for (int i9 = 0; i9 < o58Var.j1.getItemsCount(); i9++) {
                    View childAt2 = o58Var.j1.M.getChildAt(i9);
                    if (childAt2 instanceof m58) {
                        d21 d21Var2 = (d21) d21.c.get(i9);
                        ((m58) childAt2).a(z7 ? d21Var2.l() : d21Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                q78 q78Var = (q78) obj;
                q78Var.r.setText("");
                q78Var.s.b(true);
                Drawable drawable = q78Var.a;
                if (drawable instanceof un7) {
                    ((un7) drawable).z();
                }
                return true;
            case 8:
                jg8 jg8Var = (jg8) obj;
                gw1 gw1Var2 = jg8Var.I;
                if (gw1Var2 != null && jg8Var.J != 1) {
                    TLRPC.User h = gw1Var2.h();
                    if (jg8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(jg8Var.getParentActivity(), null);
                        jg8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        jg8Var.M.setOnTouchListener(new uy1(jg8Var));
                        byte b9 = 2;
                        jg8Var.M.setDispatchKeyEventListener(new fg8(jg8Var, b9));
                        jg8Var.M.setShownFromBottom(false);
                        jg8Var.N = new c8[2];
                        int i10 = 0;
                        while (i10 < b9) {
                            if ((i10 != 0 || gw1Var2.L4()) && !(i10 == 1 && klc.D(h))) {
                                jg8Var.N[i10] = new c8(jg8Var.getParentActivity(), i10 == 0, i10 == 1);
                                c8[] c8VarArr = jg8Var.N;
                                if (i10 != 0) {
                                    c8VarArr[i10].k(fi6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (klc.D(h)) {
                                    c8VarArr[i10].k(fi6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i10].k(fi6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                jg8Var.N[i10].setMinimumWidth(bm.M(196.0f));
                                jg8Var.M.a(jg8Var.N[i10], x2f.o(-1, 48));
                                b = b5;
                                jg8Var.N[i10].setOnClickListener(new w0(jg8Var, i10, b));
                            } else {
                                b = b5;
                            }
                            i10++;
                            b5 = b;
                            b9 = 2;
                        }
                        jg8Var.M.setupRadialSelectors(vxb.v0(null, vxb.C5, false));
                        o8 o8Var = new o8(jg8Var.M, -2, -2);
                        jg8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        jg8Var.L.setOutsideTouchable(true);
                        jg8Var.L.setClippingEnabled(true);
                        jg8Var.L.setInputMethodMode(2);
                        jg8Var.L.setSoftInputMode(0);
                        jg8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    jg8Var.M.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    jg8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    jg8Var.L.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - jg8Var.M.getMeasuredWidth()), (iArr[1] - jg8Var.M.getMeasuredHeight()) - bm.M(2.0f));
                    jg8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                wh8 wh8Var = (wh8) obj;
                gw1 gw1Var3 = wh8Var.V;
                if (gw1Var3 != null && wh8Var.I != 1) {
                    TLRPC.User h2 = gw1Var3.h();
                    if (wh8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wh8Var.getParentActivity(), null);
                        wh8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        wh8Var.o0.setOnTouchListener(new uy1(wh8Var));
                        wh8Var.o0.setDispatchKeyEventListener(new ph8(wh8Var, (byte) 4));
                        wh8Var.o0.setShownFromBottom(false);
                        wh8Var.p0 = new c8[2];
                        int i11 = 0;
                        for (int i12 = 2; i11 < i12; i12 = 2) {
                            if ((i11 != 0 || gw1Var3.L4()) && (i11 != 1 || !klc.D(h2))) {
                                wh8Var.p0[i11] = new c8(wh8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr2 = wh8Var.p0;
                                if (i11 != 0) {
                                    c8VarArr2[i11].k(fi6.M0(2131745217, null), R.drawable.input_notify_off, null);
                                } else if (klc.D(h2)) {
                                    c8VarArr2[i11].k(fi6.M0(2131745148, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i11].k(fi6.M0(2131745499, null), R.drawable.msg_calendar2, null);
                                }
                                wh8Var.p0[i11].setMinimumWidth(bm.M(196.0f));
                                wh8Var.o0.a(wh8Var.p0[i11], x2f.o(-1, 48));
                                wh8Var.p0[i11].setOnClickListener(new w0(wh8Var, i11, b4));
                            }
                            i11++;
                        }
                        wh8Var.o0.setupRadialSelectors(vxb.v0(null, wh8Var.x0, false));
                        o8 o8Var2 = new o8(wh8Var.o0, -2, -2);
                        wh8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        wh8Var.n0.setOutsideTouchable(true);
                        wh8Var.n0.setClippingEnabled(true);
                        wh8Var.n0.setInputMethodMode(2);
                        wh8Var.n0.setSoftInputMode(0);
                        wh8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    wh8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    wh8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    wh8Var.n0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - wh8Var.o0.getMeasuredWidth()), (iArr2[1] - wh8Var.o0.getMeasuredHeight()) - bm.M(2.0f));
                    wh8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                ul8 ul8Var2 = photoViewer.d;
                if ((ul8Var2 == null || ul8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    gw1 gw1Var4 = photoViewer.k4;
                    if ((gw1Var4 == null || !gw1Var4.T7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        gw1 gw1Var5 = photoViewer.k4;
                        if (gw1Var5 != null) {
                            X1 = gw1Var5.h();
                            b2 = photoViewer.k4.L4();
                        } else {
                            ul8 ul8Var3 = photoViewer.d;
                            if (ul8Var3 != null) {
                                long a = ul8Var3.a();
                                X1 = a != 0 ? ij7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        ul8 ul8Var4 = photoViewer.d;
                        boolean z9 = ul8Var4 != null && ul8Var4.o();
                        ul8 ul8Var5 = photoViewer.d;
                        boolean z10 = ul8Var5 != null && ul8Var5.q();
                        boolean D = klc.D(X1);
                        ul8 ul8Var6 = photoViewer.d;
                        if (ul8Var6 != null && ul8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof qu6) {
                                    if (((qu6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof uu6) && ((uu6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    ck8 ck8Var = photoViewer.V1;
                                    if ((!ck8Var.U0 || ck8Var.b1 <= 0) && ((ul8Var = photoViewer.d) == null || ul8Var.H())) {
                                        int i13 = photoViewer.O4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            nl8 nl8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof ju6) {
                                                            break;
                                                        }
                                                        if (nl8Var != null) {
                                                            iu6 iu6Var = nl8Var.c;
                                                            if (iu6Var != null) {
                                                                break;
                                                            }
                                                            if (nl8Var.d == null) {
                                                                if (nl8Var.a == null) {
                                                                    ArrayList arrayList2 = nl8Var.e;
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
                                        ul8 ul8Var7 = photoViewer.d;
                                        HashMap u = ul8Var7 != null ? ul8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof ju6) || !((ju6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        ul8 ul8Var8 = photoViewer.d;
                                        boolean z13 = ul8Var8 == null && ul8Var8.G() > 1;
                                        I = q06.I(photoViewer.f0, new s83(), view);
                                        I.l(R.drawable.msg_sendfile, fi6.M0(z13 ? 2131745269 : 2131745270, null), new li8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, fi6.M0(2131745268, null), new li8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, fi6.M0(2131745909, null), new bj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, fi6.M0(D ? 2131745148 : 2131745499, null), new bj8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, fi6.M0(2131745217, null), new bj8(photoViewer, (byte) 2), z12);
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
                                ul8 ul8Var82 = photoViewer.d;
                                if (ul8Var82 == null) {
                                }
                                I = q06.I(photoViewer.f0, new s83(), view);
                                I.l(R.drawable.msg_sendfile, fi6.M0(z13 ? 2131745269 : 2131745270, null), new li8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, fi6.M0(2131745268, null), new li8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, fi6.M0(2131745909, null), new bj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, fi6.M0(D ? 2131745148 : 2131745499, null), new bj8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, fi6.M0(2131745217, null), new bj8(photoViewer, (byte) 2), z12);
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
                        ul8 ul8Var822 = photoViewer.d;
                        if (ul8Var822 == null) {
                        }
                        I = q06.I(photoViewer.f0, new s83(), view);
                        I.l(R.drawable.msg_sendfile, fi6.M0(z13 ? 2131745269 : 2131745270, null), new li8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, fi6.M0(2131745268, null), new li8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, fi6.M0(2131745909, null), new bj8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, fi6.M0(D ? 2131745148 : 2131745499, null), new bj8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, fi6.M0(2131745217, null), new bj8(photoViewer, (byte) 2), z12);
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
                return ((vo9) obj).length() != 0;
            case 13:
                return ((pp9) obj).q0(view);
            case 14:
                q92 q92Var = ((m92) obj).a;
                lr9 lr9Var = q92Var.L;
                rxb rxbVar = q92Var.c;
                b32 b32Var = q92Var.d;
                gr9 gr9Var = q92Var.K;
                int i14 = q92Var.J;
                if (!wkc.h(i14).p()) {
                    new ot8(b32Var.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    return true;
                }
                if (gr9Var.n3() && !gr9Var.p3()) {
                    if (gr9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = gr9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = b32Var.k1;
                            gw1 gw1Var6 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
                            yc7 yc7Var = q92Var.l0;
                            if (yc7Var != null) {
                                yc7Var.f(false);
                                q92Var.l0 = null;
                            }
                            yc7 yc7Var2 = new yc7(q92Var.getContext(), rxbVar);
                            q92Var.l0 = yc7Var2;
                            yc7Var2.setOnDismissListener(new o1(q92Var, b4));
                            long k0 = b32Var.k0();
                            xa7 xa7Var = gw1Var6 != null ? gw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = ij7.s1(i14).y1(k0);
                            tL_message.from_id = ij7.s1(i14).y1(wkc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = gr9Var.E2();
                            tL_message.rich_message.documents = gr9Var.B2();
                            if (xa7Var != null && !xa7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = xa7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            xa7 xa7Var2 = new xa7(i14, tL_message, false, false);
                            if (xa7Var != null && !xa7Var.p) {
                                xa7Var2.C = xa7Var;
                            }
                            xa7Var2.B0 = true;
                            xa7Var2.X2 = Boolean.TRUE;
                            xa7Var2.n0(null);
                            xa7Var2.w1 = true;
                            q92Var.l0.r(go4.t(xa7Var2));
                            i02 sendButton = lr9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            i02 s = q92Var.l0.s(sendButton, true, new x81(q92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new op9(vxb.Y(bm.M(22.0f), vxb.u0(vxb.xi, rxbVar))));
                                yc7 yc7Var3 = q92Var.l0;
                                int M = bm.M(44.0f);
                                yc7Var3.p0 = true;
                                yc7Var3.Y = M;
                            }
                            q06 I3 = q06.I(q92Var, rxbVar, sendButton);
                            boolean z14 = gw1Var6 != null && klc.D(gw1Var6.h());
                            if (gw1Var6 != null && gw1Var6.L4()) {
                                I3.b(R.drawable.msg_calendar2, fi6.M0(z14 ? 2131745148 : 2131745499, null), new hu((Object) q92Var, k0, (byte) 8), false);
                                if (!z14 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, fi6.M0(2131745220, null), new g92(q92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, fi6.M0(2131745217, null), new g92(q92Var, (byte) 1), false);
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
                    } else if (lr9Var != null) {
                        lr9Var.setSendEnabled(gr9Var.P3());
                    }
                }
                return false;
            case 15:
                jaa jaaVar = (jaa) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, jaaVar.getContext());
                String M0 = fi6.M0(2131752029, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131752030, null);
                alertDialog$Builder.j(fi6.M0(2131752060, null), new m8a(jaaVar));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                deVar.N0 = false;
                alertDialog$Builder.i(new vi8(jaaVar, (byte) 7));
                alertDialog$Builder.o();
                jaaVar.w(1.0f);
                try {
                    jaaVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                rsa rsaVar = (rsa) obj;
                if (rsaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                psa psaVar = rsaVar.d;
                int i15 = rsaVar.c[intValue];
                xa7 xa7Var3 = rsaVar.b[intValue];
                pd3 pd3Var = (pd3) psaVar;
                wk4 wk4Var = ((uk4) pd3Var.b).d;
                if (!wk4Var.p0.u()) {
                    wk4Var.f(xa7Var3, rsaVar, intValue);
                    return true;
                }
                wk4 wk4Var2 = ((uk4) pd3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = wk4.t0;
                wk4Var2.e(i15, rsaVar, xa7Var3, intValue);
                return true;
            case 18:
                nlb nlbVar = (nlb) obj;
                Activity activity = nlbVar.b;
                skb skbVar = nlbVar.C0;
                if (skbVar == null || !skbVar.isFrontface()) {
                    return false;
                }
                nlbVar.n();
                nlbVar.F0.setSelected(true);
                nlbVar.s.e(0.85f, 240L, null);
                q06 I4 = q06.I(nlbVar.r, nlbVar.a, nlbVar.F0);
                rwa rwaVar = new rwa(activity, 1);
                rwaVar.c(nlbVar.s.o);
                rwaVar.h = new xjb(nlbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(rwaVar);
                I4.o(true);
                rwa rwaVar2 = new rwa(activity, 2);
                rwaVar2.b = 0.65f;
                rwaVar2.c = 1.0f;
                rwaVar2.c(nlbVar.s.p);
                rwaVar2.h = new xjb(nlbVar, b6);
                I4.q(rwaVar2);
                I4.p = new wjb(nlbVar, b6);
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
