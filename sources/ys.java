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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ys(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        cv1 cv1Var;
        final dia diaVar = (dia) this.b;
        pi3 pi3Var = diaVar.o1;
        boolean z = diaVar.c2;
        Activity activity = diaVar.b2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(diaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (diaVar.I1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, diaVar.J0);
            if (z) {
                vsb.h(xrb.Wg, diaVar.J0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new mha(diaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yga(diaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, diaVar.J0, diaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, rwe.o(-1, 48));
            a8Var.j(xd6.M0(2131745051, null), 0, null);
            diaVar.D2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, diaVar.J0, diaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, rwe.o(-1, 48));
            a8Var2.j(xd6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!diaVar.D2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: bha
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dia diaVar2 = diaVar;
                    switch (b4) {
                        case 0:
                            diaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!diaVar2.D2);
                            break;
                        default:
                            diaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!diaVar2.D2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: bha
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dia diaVar2 = diaVar;
                    switch (b4) {
                        case 0:
                            diaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!diaVar2.D2);
                            break;
                        default:
                            diaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!diaVar2.D2);
                            break;
                    }
                }
            });
            dia.R0(actionBarPopupWindow$ActionBarPopupWindowLayout, xrb.I5, diaVar.J0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, diaVar.J0);
        if (z) {
            vsb.h(xrb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new mha(diaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new yga(diaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, diaVar.J0, diaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            a8Var3.setIconColor(xrb.v0(xrb.H6, diaVar.J0));
        }
        a8Var3.j(xd6.M0(2131745303, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(hl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, rwe.o(-1, 48));
        a8Var3.setOnClickListener(new xga(diaVar, b3));
        a8 a8Var4 = new a8(0, diaVar.J0, diaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            a8Var4.setIconColor(xrb.v0(xrb.H6, diaVar.J0));
        }
        a8Var4.j(xd6.M0(2131745321, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(hl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, rwe.o(-1, 48));
        a8Var4.setOnClickListener(new xga(diaVar, b4));
        dia.R0(actionBarPopupWindow$ActionBarPopupWindowLayout2, xrb.I5, diaVar.J0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, rwe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        diaVar.E2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        diaVar.E2.setOutsideTouchable(true);
        diaVar.E2.setClippingEnabled(true);
        diaVar.E2.setInputMethodMode(2);
        diaVar.E2.setSoftInputMode(0);
        diaVar.E2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = qia.a;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
        diaVar.E2.setFocusable(true);
        int[] iArr = new int[2];
        pi3Var.getLocationInWindow(iArr);
        diaVar.E2.showAtLocation(pi3Var, 51, hl.M(8.0f) + ((pi3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!diaVar.d || (cv1Var = diaVar.a2) == null || cv1Var.m1.getMeasuredHeight() <= hl.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - hl.M(2.0f) : pi3Var.getMeasuredHeight() + iArr[1]);
        diaVar.E2.b();
        try {
            pi3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0439, code lost:
    
        if (((nq6) r8).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0445, code lost:
    
        if (r11.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0457, code lost:
    
        if (r10.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x048e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0497 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04bd  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        WebBackForwardList webBackForwardList;
        boolean z;
        boolean z2;
        TLRPC.User X1;
        boolean b;
        boolean z3;
        boolean z4;
        jw5 I;
        mg8 mg8Var;
        boolean lambda$show$8;
        byte b2 = this.a;
        Object obj = this.b;
        byte b3 = 1;
        ?? r15 = 0;
        switch (b2) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    sw swVar = oVar.L;
                    jw5 I2 = jw5.I(swVar != null ? swVar.c : oVar.g0, null, view);
                    int w0 = qia.s0 ? xrb.w0(null, xrb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = qia.s0 ? xrb.w0(null, xrb.G6, false) : hl.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = xrb.p1(0.65f, w02);
                    nv0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r15, itemAtIndex.getTitle(), new at(currentIndex, i, webView, (byte) r15), r15);
                                a8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.j(itemAtIndex.getTitle(), 0, new xt(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(w02);
                                    B.setSubtextColor(p1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                                r15 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof zv) {
                            zv zvVar = (zv) obj2;
                            final byte b4 = 0;
                            I2.b(0, zvVar.b(), new Runnable() { // from class: bt
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b5) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            a8 B2 = I2.B();
                            if (B2 != null) {
                                B2.setSubtext(zvVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(zvVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = zvVar.F;
                                }
                                B2.j(zvVar.b(), 0, new xt(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(w02);
                                B2.setSubtextColor(p1);
                                B2.d(w02, w02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b5 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: bt
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b52) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            a8 B3 = I2.B();
                            if (B3 != null) {
                                s59 s59Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                s59Var.getLayoutParams().width = hl.M(24.0f);
                                s59Var.setScaleX(1.45f);
                                s59Var.setScaleY(1.45f);
                                B3.d(w02, w02);
                            }
                        }
                    }
                    I2.Z(xrb.K(hl.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(w0);
                    if (I2.A() > 0) {
                        oVar.j(new ct(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                i81 i81Var = (i81) obj;
                l81 l81Var = i81Var.y;
                if (i81Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < i81Var.d; i4++) {
                        j81 j81Var = (j81) i81Var.n.get(i4, null);
                        if (j81Var != null) {
                            if (i3 == -1) {
                                i3 = j81Var.h;
                            }
                            i2 = j81Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        l81Var.H = true;
                        l81Var.Q = i3;
                        l81Var.R = i2;
                        l81Var.B0();
                        l81Var.s0();
                    }
                }
                return false;
            case 2:
                os1 os1Var = (os1) obj;
                cv1 cv1Var = os1Var.c;
                if (hl.P1() || (cv1Var.i8() && !jfc.v(cv1Var.f))) {
                    return false;
                }
                os1Var.b = os1Var.a;
                cv1Var.wa(true);
                return true;
            case 3:
                ((e43) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                v7 v7Var = fragmentContextView.I;
                int i5 = xrb.G8;
                vsb.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof cv1;
                v7Var2.G.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.G.I(xrb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new ngc() { // from class: qq4
                    @Override // ngc
                    public final void a(Object obj3) {
                        float[] fArr2 = FragmentContextView.W0;
                        if (((Boolean) obj3).booleanValue()) {
                            return;
                        }
                        MediaController z5 = MediaController.z();
                        FragmentContextView fragmentContextView2 = FragmentContextView.this;
                        fragmentContextView2.l(A, z5.A(fragmentContextView2.W), false);
                    }
                });
                ef7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                b16 b16Var = (b16) obj;
                int i6 = b16Var.F1;
                if (b16Var.I1 == null) {
                    return true;
                }
                fa8 e = fa8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = fa8.e(i6).k;
                for (int i7 = 0; i7 < b16Var.I1.getItemsCount(); i7++) {
                    View childAt = b16Var.I1.M.getChildAt(i7);
                    if (childAt instanceof z06) {
                        v01 v01Var = (v01) v01.c.get(i7);
                        ((z06) childAt).a(z5 ? v01Var.l() : v01Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                h08 h08Var = (h08) obj;
                int i8 = h08Var.v1;
                if (h08Var.y1 == null) {
                    return true;
                }
                fa8 e2 = fa8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = fa8.e(i8).k;
                for (int i9 = 0; i9 < h08Var.y1.getItemsCount(); i9++) {
                    View childAt2 = h08Var.y1.M.getChildAt(i9);
                    if (childAt2 instanceof f08) {
                        v01 v01Var2 = (v01) v01.c.get(i9);
                        ((f08) childAt2).a(z6 ? v01Var2.l() : v01Var2.d(), z6, true);
                    }
                }
                return true;
            case 7:
                k28 k28Var = (k28) obj;
                k28Var.r.setText("");
                k28Var.s.b(true);
                Drawable drawable = k28Var.a;
                if (drawable instanceof sj7) {
                    ((sj7) drawable).w();
                }
                return true;
            case 8:
                bb8 bb8Var = (bb8) obj;
                cv1 cv1Var2 = bb8Var.I;
                if (cv1Var2 != null && bb8Var.J != 1) {
                    TLRPC.User i10 = cv1Var2.i();
                    if (bb8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bb8Var.getParentActivity(), null);
                        bb8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        bb8Var.M.setOnTouchListener(new px1(bb8Var));
                        byte b6 = 2;
                        bb8Var.M.setDispatchKeyEventListener(new xa8(bb8Var, b6));
                        bb8Var.M.setShownFromBottom(false);
                        bb8Var.N = new a8[2];
                        int i11 = 0;
                        while (i11 < b6) {
                            if ((i11 != 0 || cv1Var2.L4()) && (i11 != 1 || !jfc.D(i10))) {
                                bb8Var.N[i11] = new a8(bb8Var.getParentActivity(), i11 == 0, i11 == 1);
                                a8[] a8VarArr = bb8Var.N;
                                if (i11 != 0) {
                                    a8VarArr[i11].j(xd6.M0(2131745303, null), R.drawable.input_notify_off, null);
                                } else if (jfc.D(i10)) {
                                    a8VarArr[i11].j(xd6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr[i11].j(xd6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                                }
                                bb8Var.N[i11].setMinimumWidth(hl.M(196.0f));
                                bb8Var.M.a(bb8Var.N[i11], rwe.o(-1, 48));
                                bb8Var.N[i11].setOnClickListener(new w0(bb8Var, i11, (byte) 14));
                            }
                            i11++;
                            b6 = 2;
                        }
                        bb8Var.M.setupRadialSelectors(xrb.w0(null, xrb.I5, false));
                        m8 m8Var = new m8(bb8Var.M, -2, -2);
                        bb8Var.L = m8Var;
                        m8Var.b = false;
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        bb8Var.L.setOutsideTouchable(true);
                        bb8Var.L.setClippingEnabled(true);
                        bb8Var.L.setInputMethodMode(2);
                        bb8Var.L.setSoftInputMode(0);
                        bb8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    bb8Var.M.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                    bb8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    bb8Var.L.showAtLocation(view, 51, hl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - bb8Var.M.getMeasuredWidth()), (iArr[1] - bb8Var.M.getMeasuredHeight()) - hl.M(2.0f));
                    bb8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                qc8 qc8Var = (qc8) obj;
                cv1 cv1Var3 = qc8Var.V;
                if (cv1Var3 != null && qc8Var.I != 1) {
                    TLRPC.User i12 = cv1Var3.i();
                    if (qc8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(qc8Var.getParentActivity(), null);
                        qc8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        qc8Var.o0.setOnTouchListener(new px1(qc8Var));
                        qc8Var.o0.setDispatchKeyEventListener(new ic8(qc8Var, (byte) 4));
                        qc8Var.o0.setShownFromBottom(false);
                        qc8Var.p0 = new a8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || cv1Var3.L4()) && (i13 != 1 || !jfc.D(i12))) {
                                qc8Var.p0[i13] = new a8(qc8Var.getParentActivity(), i13 == 0, i13 == 1);
                                a8[] a8VarArr2 = qc8Var.p0;
                                if (i13 != 0) {
                                    a8VarArr2[i13].j(xd6.M0(2131745303, null), R.drawable.input_notify_off, null);
                                } else if (jfc.D(i12)) {
                                    a8VarArr2[i13].j(xd6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr2[i13].j(xd6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                                }
                                qc8Var.p0[i13].setMinimumWidth(hl.M(196.0f));
                                qc8Var.o0.a(qc8Var.p0[i13], rwe.o(-1, 48));
                                qc8Var.p0[i13].setOnClickListener(new w0(qc8Var, i13, (byte) 15));
                            }
                            i13++;
                        }
                        qc8Var.o0.setupRadialSelectors(xrb.w0(null, qc8Var.x0, false));
                        m8 m8Var2 = new m8(qc8Var.o0, -2, -2);
                        qc8Var.n0 = m8Var2;
                        m8Var2.b = false;
                        m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        qc8Var.n0.setOutsideTouchable(true);
                        qc8Var.n0.setClippingEnabled(true);
                        qc8Var.n0.setInputMethodMode(2);
                        qc8Var.n0.setSoftInputMode(0);
                        qc8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    qc8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                    qc8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    qc8Var.n0.showAtLocation(view, 51, hl.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - qc8Var.o0.getMeasuredWidth()), (iArr2[1] - qc8Var.o0.getMeasuredHeight()) - hl.M(2.0f));
                    qc8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                mg8 mg8Var2 = photoViewer.d;
                if ((mg8Var2 == null || mg8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    cv1 cv1Var4 = photoViewer.k4;
                    if ((cv1Var4 == null || !cv1Var4.V7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        cv1 cv1Var5 = photoViewer.k4;
                        if (cv1Var5 != null) {
                            X1 = cv1Var5.i();
                            b = photoViewer.k4.L4();
                        } else {
                            mg8 mg8Var3 = photoViewer.d;
                            if (mg8Var3 != null) {
                                long a = mg8Var3.a();
                                X1 = a != 0 ? ef7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b = photoViewer.d.b();
                            }
                        }
                        mg8 mg8Var4 = photoViewer.d;
                        boolean z8 = mg8Var4 != null && mg8Var4.o();
                        mg8 mg8Var5 = photoViewer.d;
                        boolean z9 = mg8Var5 != null && mg8Var5.q();
                        boolean D = jfc.D(X1);
                        mg8 mg8Var6 = photoViewer.d;
                        if (mg8Var6 != null && mg8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof uq6) {
                                    if (((uq6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof yq6) && ((yq6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    we8 we8Var = photoViewer.V1;
                                    if ((!we8Var.U0 || we8Var.b1 <= 0) && ((mg8Var = photoViewer.d) == null || mg8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            fg8 fg8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof nq6) {
                                                            break;
                                                        }
                                                        if (fg8Var != null) {
                                                            mq6 mq6Var = fg8Var.c;
                                                            if (mq6Var != null) {
                                                                break;
                                                            }
                                                            if (fg8Var.d == null) {
                                                                if (fg8Var.a == null) {
                                                                    ArrayList arrayList2 = fg8Var.e;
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
                                        mg8 mg8Var7 = photoViewer.d;
                                        HashMap u = mg8Var7 != null ? mg8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof nq6) || !((nq6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        mg8 mg8Var8 = photoViewer.d;
                                        boolean z12 = mg8Var8 == null && mg8Var8.G() > 1;
                                        I = jw5.I(photoViewer.f0, new j63(), view);
                                        I.l(R.drawable.msg_sendfile, xd6.M0(z12 ? 2131745355 : 2131745356, null), new fd8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, xd6.M0(2131745354, null), new fd8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, xd6.M0(2131745988, null), new ud8(photoViewer, r15 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, xd6.M0(D ? 2131745234 : 2131745579, null), new ud8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, xd6.M0(2131745303, null), new ud8(photoViewer, (byte) 2), z11);
                                        if (I.A() != 0) {
                                            I.Y(5);
                                            I.c0();
                                            return true;
                                        }
                                    }
                                }
                                z4 = false;
                                if (z8) {
                                }
                                if (z8) {
                                }
                                mg8 mg8Var82 = photoViewer.d;
                                if (mg8Var82 == null) {
                                }
                                I = jw5.I(photoViewer.f0, new j63(), view);
                                I.l(R.drawable.msg_sendfile, xd6.M0(z12 ? 2131745355 : 2131745356, null), new fd8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, xd6.M0(2131745354, null), new fd8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, xd6.M0(2131745988, null), new ud8(photoViewer, r15 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, xd6.M0(D ? 2131745234 : 2131745579, null), new ud8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, xd6.M0(2131745303, null), new ud8(photoViewer, (byte) 2), z11);
                                if (I.A() != 0) {
                                }
                            }
                        }
                        z3 = false;
                        if (!z8) {
                        }
                        z4 = false;
                        if (z8) {
                        }
                        if (z8) {
                        }
                        mg8 mg8Var822 = photoViewer.d;
                        if (mg8Var822 == null) {
                        }
                        I = jw5.I(photoViewer.f0, new j63(), view);
                        I.l(R.drawable.msg_sendfile, xd6.M0(z12 ? 2131745355 : 2131745356, null), new fd8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, xd6.M0(2131745354, null), new fd8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, xd6.M0(2131745988, null), new ud8(photoViewer, r15 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, xd6.M0(D ? 2131745234 : 2131745579, null), new ud8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, xd6.M0(2131745303, null), new ud8(photoViewer, (byte) 2), z11);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.Z2(false);
                }
                return false;
            case 12:
                return ((tj9) obj).length() != 0;
            case 13:
                return ((nk9) obj).o0(view);
            case 14:
                c82 c82Var = ((y72) obj).a;
                jm9 jm9Var = c82Var.s;
                trb trbVar = c82Var.a;
                s12 s12Var = c82Var.b;
                em9 em9Var = c82Var.r;
                int i16 = c82Var.n;
                if (!wec.h(i16).p()) {
                    new io8(s12Var.Z1, c82Var.getContext(), c82Var.n, 43, true).show();
                    return true;
                }
                if (em9Var.j3() && !em9Var.l3()) {
                    if (em9Var.L3()) {
                        ArrayList<TL_iv.PageBlock> Y2 = em9Var.Y2();
                        if (!Y2.isEmpty()) {
                            e eVar2 = s12Var.Z1;
                            cv1 cv1Var6 = eVar2 instanceof cv1 ? (cv1) eVar2 : null;
                            z87 z87Var = c82Var.P;
                            if (z87Var != null) {
                                z87Var.f(false);
                                c82Var.P = null;
                            }
                            z87 z87Var2 = new z87(c82Var.getContext(), trbVar);
                            c82Var.P = z87Var2;
                            z87Var2.setOnDismissListener(new o1(c82Var, (byte) 16));
                            long W0 = s12Var.W0();
                            a77 a77Var = cv1Var6 != null ? cv1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = ef7.s1(i16).y1(W0);
                            cv1 cv1Var7 = cv1Var6;
                            tL_message.from_id = ef7.s1(i16).y1(wec.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = Y2;
                            richMessage.photos = em9Var.A2();
                            tL_message.rich_message.documents = em9Var.x2();
                            if (a77Var != null && !a77Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = a77Var.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            a77 a77Var2 = new a77(i16, tL_message, false, false);
                            if (a77Var != null && !a77Var.p) {
                                a77Var2.C = a77Var;
                            }
                            a77Var2.B0 = true;
                            a77Var2.W2 = Boolean.TRUE;
                            a77Var2.n0(null);
                            a77Var2.w1 = true;
                            c82Var.P.r(se4.u(a77Var2));
                            ez1 sendButton = jm9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            ez1 s = c82Var.P.s(sendButton, true, new t81(c82Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new mk9(xrb.b0(hl.M(22.0f), xrb.v0(xrb.Fi, trbVar))));
                                z87 z87Var3 = c82Var.P;
                                int M = hl.M(44.0f);
                                z87Var3.p0 = true;
                                z87Var3.Y = M;
                            }
                            jw5 I3 = jw5.I(c82Var, trbVar, sendButton);
                            boolean z13 = cv1Var7 != null && jfc.D(cv1Var7.i());
                            if (cv1Var7 != null && cv1Var7.L4()) {
                                I3.b(R.drawable.msg_calendar2, xd6.M0(z13 ? 2131745234 : 2131745579, null), new jt((Object) c82Var, W0, (byte) 8), false);
                                if (!z13 && W0 > 0) {
                                    I3.b(R.drawable.msg_online, xd6.M0(2131745306, null), new r72(c82Var, r15 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, xd6.M0(2131745303, null), new r72(c82Var, (byte) 1), false);
                            }
                            I3.b0();
                            c82Var.P.q(I3);
                            c82Var.P.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (jm9Var != null) {
                        jm9Var.setSendEnabled(em9Var.L3());
                    }
                }
                return false;
            case 15:
                f5a f5aVar = (f5a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, f5aVar.getContext());
                String M0 = xd6.M0(2131752027, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131752028, null);
                alertDialog$Builder.j(xd6.M0(2131752058, null), new j3a(f5aVar));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                idVar.Q0 = false;
                alertDialog$Builder.i(new oo8(f5aVar, (byte) 6));
                alertDialog$Builder.o();
                f5aVar.w(1.0f);
                try {
                    f5aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                dna dnaVar = (dna) obj;
                if (dnaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                ana anaVar = dnaVar.d;
                int i17 = dnaVar.c[intValue];
                a77 a77Var3 = dnaVar.b[intValue];
                zh4 zh4Var = (zh4) anaVar;
                ci4 ci4Var = ((ai4) zh4Var.b).d;
                if (!ci4Var.p0.u()) {
                    ci4Var.f(a77Var3, dnaVar, intValue);
                    return true;
                }
                ci4 ci4Var2 = ((ai4) zh4Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
                ci4Var2.e(i17, dnaVar, a77Var3, intValue);
                return true;
            case 18:
                qfb qfbVar = (qfb) obj;
                Activity activity = qfbVar.b;
                veb vebVar = qfbVar.C0;
                if (vebVar == null || !vebVar.isFrontface()) {
                    return false;
                }
                qfbVar.n();
                qfbVar.F0.setSelected(true);
                qfbVar.s.e(0.85f, 240L, null);
                jw5 I4 = jw5.I(qfbVar.r, qfbVar.a, qfbVar.F0);
                zqa zqaVar = new zqa(activity, 1);
                zqaVar.c(qfbVar.s.o);
                zqaVar.h = new aeb(qfbVar, r15 == true ? (byte) 1 : (byte) 0);
                I4.q(zqaVar);
                I4.o(true);
                zqa zqaVar2 = new zqa(activity, 2);
                zqaVar2.b = 0.65f;
                zqaVar2.c = 1.0f;
                zqaVar2.c(qfbVar.s.p);
                zqaVar2.h = new aeb(qfbVar, b3);
                I4.q(zqaVar2);
                I4.p = new zdb(qfbVar, b3);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(hl.M(46.0f), -hl.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
