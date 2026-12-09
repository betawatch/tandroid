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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        kw1 kw1Var;
        final nma nmaVar = (nma) this.b;
        lk3 lk3Var = nmaVar.k1;
        boolean z = nmaVar.Y1;
        Activity activity = nmaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(nmaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (nmaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, nmaVar.H0);
            if (z) {
                lxb.h(nwb.Ug, nmaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new vla(nmaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new hla(nmaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, nmaVar.H0, nmaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, k1f.o(-1, 48));
            c8Var.k(kh6.M0(2131744995, null), 0, null);
            nmaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, nmaVar.H0, nmaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, k1f.o(-1, 48));
            c8Var2.k(kh6.M0(2131749046, null), 0, null);
            c8Var2.setChecked(!nmaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: kla
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    nma nmaVar2 = nmaVar;
                    switch (b4) {
                        case 0:
                            nmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!nmaVar2.z2);
                            break;
                        default:
                            nmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!nmaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: kla
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    nma nmaVar2 = nmaVar;
                    switch (b4) {
                        case 0:
                            nmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!nmaVar2.z2);
                            break;
                        default:
                            nmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!nmaVar2.z2);
                            break;
                    }
                }
            });
            nma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, nwb.I5, nmaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, k1f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, nmaVar.H0);
        if (z) {
            lxb.h(nwb.Ug, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new vla(nmaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new hla(nmaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, nmaVar.H0, nmaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            c8Var3.setIconColor(nwb.w0(nwb.H6, nmaVar.H0));
        }
        c8Var3.k(kh6.M0(2131745247, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, k1f.o(-1, 48));
        c8Var3.setOnClickListener(new gla(nmaVar, b3));
        c8 c8Var4 = new c8(0, nmaVar.H0, nmaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            c8Var4.setIconColor(nwb.w0(nwb.H6, nmaVar.H0));
        }
        c8Var4.k(kh6.M0(2131745265, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, k1f.o(-1, 48));
        c8Var4.setOnClickListener(new gla(nmaVar, b4));
        nma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, nwb.I5, nmaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, k1f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        nmaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        nmaVar.A2.setOutsideTouchable(true);
        nmaVar.A2.setClippingEnabled(true);
        nmaVar.A2.setInputMethodMode(2);
        nmaVar.A2.setSoftInputMode(0);
        nmaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = bna.a;
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        nmaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        lk3Var.getLocationInWindow(iArr);
        nmaVar.A2.showAtLocation(lk3Var, 51, bm.M(8.0f) + ((lk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!nmaVar.d || (kw1Var = nmaVar.W1) == null || kw1Var.m1.getMeasuredHeight() <= bm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f) : lk3Var.getMeasuredHeight() + iArr[1]);
        nmaVar.A2.b();
        try {
            lk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((au6) r8).g == null) goto L192;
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
        wz5 I;
        dl8 dl8Var;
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
                    wz5 I2 = wz5.I(pxVar != null ? pxVar.c : oVar.g0, null, view);
                    int x0 = bna.r0 ? nwb.x0(null, nwb.El, false) : oVar.v0[0].getBackgroundColor();
                    int x02 = bna.r0 ? nwb.x0(null, nwb.G6, false) : bm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int r1 = nwb.r1(0.65f, x02);
                    vw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r6, itemAtIndex.getTitle(), new zt(currentIndex, i, webView, (byte) r6), r6);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new uu(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(x02);
                                    B.setSubtextColor(r1);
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
                            I2.b(0, wwVar.b(), new Runnable() { // from class: au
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
                                B2.setTextColor(x02);
                                B2.setSubtextColor(r1);
                                B2.d(x02, x02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b8 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: au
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
                                la9 la9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(x02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(r1);
                                la9Var.getLayoutParams().width = bm.M(24.0f);
                                la9Var.setScaleX(1.45f);
                                la9Var.setScaleY(1.45f);
                                B3.d(x02, x02);
                            }
                        }
                    }
                    I2.Z(nwb.K(bm.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(x0);
                    if (I2.A() > 0) {
                        oVar.j(new bu(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                s91 s91Var = (s91) obj;
                v91 v91Var = s91Var.y;
                if (s91Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < s91Var.d; i4++) {
                        t91 t91Var = (t91) s91Var.n.get(i4, null);
                        if (t91Var != null) {
                            if (i3 == -1) {
                                i3 = t91Var.h;
                            }
                            i2 = t91Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        v91Var.H = true;
                        v91Var.Q = i3;
                        v91Var.R = i2;
                        v91Var.C0();
                        v91Var.t0();
                    }
                }
                return false;
            case 2:
                wt1 wt1Var = (wt1) obj;
                kw1 kw1Var = wt1Var.c;
                if (bm.R1() || (kw1Var.j8() && !bkc.v(kw1Var.f))) {
                    return false;
                }
                wt1Var.b = wt1Var.a;
                kw1Var.xa(true);
                return true;
            case 3:
                ((c63) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                x7 x7Var = fragmentContextView.I;
                int i5 = nwb.G8;
                lxb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof kw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(nwb.x0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new glc() { // from class: xs4
                    @Override // glc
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
                xi7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                o46 o46Var = (o46) obj;
                int i6 = o46Var.p1;
                if (o46Var.s1 == null) {
                    return true;
                }
                ue8 e = ue8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = ue8.e(i6).k;
                for (int i7 = 0; i7 < o46Var.s1.getItemsCount(); i7++) {
                    View childAt = o46Var.s1.M.getChildAt(i7);
                    if (childAt instanceof m46) {
                        d21 d21Var = (d21) d21.c.get(i7);
                        ((m46) childAt).a(z5 ? d21Var.l() : d21Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                y48 y48Var = (y48) obj;
                int i8 = y48Var.f1;
                if (y48Var.i1 == null) {
                    return true;
                }
                ue8 e2 = ue8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = ue8.e(i8).k;
                for (int i9 = 0; i9 < y48Var.i1.getItemsCount(); i9++) {
                    View childAt2 = y48Var.i1.M.getChildAt(i9);
                    if (childAt2 instanceof w48) {
                        d21 d21Var2 = (d21) d21.c.get(i9);
                        ((w48) childAt2).a(z6 ? d21Var2.l() : d21Var2.d(), z6, true);
                    }
                }
                return true;
            case 7:
                b78 b78Var = (b78) obj;
                b78Var.r.setText("");
                b78Var.s.b(true);
                Drawable drawable = b78Var.a;
                if (drawable instanceof kn7) {
                    ((kn7) drawable).y();
                }
                return true;
            case 8:
                qf8 qf8Var = (qf8) obj;
                kw1 kw1Var2 = qf8Var.I;
                if (kw1Var2 != null && qf8Var.J != 1) {
                    TLRPC.User i10 = kw1Var2.i();
                    if (qf8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(qf8Var.getParentActivity(), null);
                        qf8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        qf8Var.M.setOnTouchListener(new yy1(qf8Var));
                        byte b9 = 2;
                        qf8Var.M.setDispatchKeyEventListener(new mf8(qf8Var, b9));
                        qf8Var.M.setShownFromBottom(false);
                        qf8Var.N = new c8[2];
                        int i11 = 0;
                        while (i11 < b9) {
                            if ((i11 != 0 || kw1Var2.M4()) && !(i11 == 1 && bkc.D(i10))) {
                                qf8Var.N[i11] = new c8(qf8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr = qf8Var.N;
                                if (i11 != 0) {
                                    c8VarArr[i11].k(kh6.M0(2131745247, null), R.drawable.input_notify_off, null);
                                } else if (bkc.D(i10)) {
                                    c8VarArr[i11].k(kh6.M0(2131745178, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i11].k(kh6.M0(2131745523, null), R.drawable.msg_calendar2, null);
                                }
                                qf8Var.N[i11].setMinimumWidth(bm.M(196.0f));
                                qf8Var.M.a(qf8Var.N[i11], k1f.o(-1, 48));
                                b = b5;
                                qf8Var.N[i11].setOnClickListener(new w0(qf8Var, i11, b));
                            } else {
                                b = b5;
                            }
                            i11++;
                            b5 = b;
                            b9 = 2;
                        }
                        qf8Var.M.setupRadialSelectors(nwb.x0(null, nwb.I5, false));
                        o8 o8Var = new o8(qf8Var.M, -2, -2);
                        qf8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        qf8Var.L.setOutsideTouchable(true);
                        qf8Var.L.setClippingEnabled(true);
                        qf8Var.L.setInputMethodMode(2);
                        qf8Var.L.setSoftInputMode(0);
                        qf8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    qf8Var.M.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    qf8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    qf8Var.L.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - qf8Var.M.getMeasuredWidth()), (iArr[1] - qf8Var.M.getMeasuredHeight()) - bm.M(2.0f));
                    qf8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                eh8 eh8Var = (eh8) obj;
                kw1 kw1Var3 = eh8Var.V;
                if (kw1Var3 != null && eh8Var.I != 1) {
                    TLRPC.User i12 = kw1Var3.i();
                    if (eh8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(eh8Var.getParentActivity(), null);
                        eh8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        eh8Var.o0.setOnTouchListener(new yy1(eh8Var));
                        eh8Var.o0.setDispatchKeyEventListener(new xg8(eh8Var, (byte) 4));
                        eh8Var.o0.setShownFromBottom(false);
                        eh8Var.p0 = new c8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || kw1Var3.M4()) && (i13 != 1 || !bkc.D(i12))) {
                                eh8Var.p0[i13] = new c8(eh8Var.getParentActivity(), i13 == 0, i13 == 1);
                                c8[] c8VarArr2 = eh8Var.p0;
                                if (i13 != 0) {
                                    c8VarArr2[i13].k(kh6.M0(2131745247, null), R.drawable.input_notify_off, null);
                                } else if (bkc.D(i12)) {
                                    c8VarArr2[i13].k(kh6.M0(2131745178, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i13].k(kh6.M0(2131745523, null), R.drawable.msg_calendar2, null);
                                }
                                eh8Var.p0[i13].setMinimumWidth(bm.M(196.0f));
                                eh8Var.o0.a(eh8Var.p0[i13], k1f.o(-1, 48));
                                eh8Var.p0[i13].setOnClickListener(new w0(eh8Var, i13, b4));
                            }
                            i13++;
                        }
                        eh8Var.o0.setupRadialSelectors(nwb.x0(null, eh8Var.x0, false));
                        o8 o8Var2 = new o8(eh8Var.o0, -2, -2);
                        eh8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        eh8Var.n0.setOutsideTouchable(true);
                        eh8Var.n0.setClippingEnabled(true);
                        eh8Var.n0.setInputMethodMode(2);
                        eh8Var.n0.setSoftInputMode(0);
                        eh8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    eh8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    eh8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    eh8Var.n0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - eh8Var.o0.getMeasuredWidth()), (iArr2[1] - eh8Var.o0.getMeasuredHeight()) - bm.M(2.0f));
                    eh8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                dl8 dl8Var2 = photoViewer.d;
                if ((dl8Var2 == null || dl8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    kw1 kw1Var4 = photoViewer.k4;
                    if ((kw1Var4 == null || !kw1Var4.W7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        kw1 kw1Var5 = photoViewer.k4;
                        if (kw1Var5 != null) {
                            X1 = kw1Var5.i();
                            b2 = photoViewer.k4.M4();
                        } else {
                            dl8 dl8Var3 = photoViewer.d;
                            if (dl8Var3 != null) {
                                long a = dl8Var3.a();
                                X1 = a != 0 ? xi7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        dl8 dl8Var4 = photoViewer.d;
                        boolean z8 = dl8Var4 != null && dl8Var4.o();
                        dl8 dl8Var5 = photoViewer.d;
                        boolean z9 = dl8Var5 != null && dl8Var5.q();
                        boolean D = bkc.D(X1);
                        dl8 dl8Var6 = photoViewer.d;
                        if (dl8Var6 != null && dl8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof hu6) {
                                    if (((hu6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof lu6) && ((lu6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    kj8 kj8Var = photoViewer.V1;
                                    if ((!kj8Var.U0 || kj8Var.b1 <= 0) && ((dl8Var = photoViewer.d) == null || dl8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            wk8 wk8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof au6) {
                                                            break;
                                                        }
                                                        if (wk8Var != null) {
                                                            zt6 zt6Var = wk8Var.c;
                                                            if (zt6Var != null) {
                                                                break;
                                                            }
                                                            if (wk8Var.d == null) {
                                                                if (wk8Var.a == null) {
                                                                    ArrayList arrayList2 = wk8Var.e;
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
                                        dl8 dl8Var7 = photoViewer.d;
                                        HashMap u = dl8Var7 != null ? dl8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof au6) || !((au6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b2 && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        dl8 dl8Var8 = photoViewer.d;
                                        boolean z12 = dl8Var8 == null && dl8Var8.G() > 1;
                                        I = wz5.I(photoViewer.f0, new g83(), view);
                                        I.l(R.drawable.msg_sendfile, kh6.M0(z12 ? 2131745299 : 2131745300, null), new th8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, kh6.M0(2131745298, null), new th8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, kh6.M0(2131745933, null), new ji8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, kh6.M0(D ? 2131745178 : 2131745523, null), new ji8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, kh6.M0(2131745247, null), new ji8(photoViewer, (byte) 2), z11);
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
                                dl8 dl8Var82 = photoViewer.d;
                                if (dl8Var82 == null) {
                                }
                                I = wz5.I(photoViewer.f0, new g83(), view);
                                I.l(R.drawable.msg_sendfile, kh6.M0(z12 ? 2131745299 : 2131745300, null), new th8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, kh6.M0(2131745298, null), new th8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, kh6.M0(2131745933, null), new ji8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, kh6.M0(D ? 2131745178 : 2131745523, null), new ji8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, kh6.M0(2131745247, null), new ji8(photoViewer, (byte) 2), z11);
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
                        dl8 dl8Var822 = photoViewer.d;
                        if (dl8Var822 == null) {
                        }
                        I = wz5.I(photoViewer.f0, new g83(), view);
                        I.l(R.drawable.msg_sendfile, kh6.M0(z12 ? 2131745299 : 2131745300, null), new th8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, kh6.M0(2131745298, null), new th8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, kh6.M0(2131745933, null), new ji8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, kh6.M0(D ? 2131745178 : 2131745523, null), new ji8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, kh6.M0(2131745247, null), new ji8(photoViewer, (byte) 2), z11);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.k3(false);
                }
                return false;
            case 12:
                return ((yn9) obj).length() != 0;
            case 13:
                return ((so9) obj).p0(view);
            case 14:
                s92 s92Var = ((o92) obj).a;
                oq9 oq9Var = s92Var.L;
                iwb iwbVar = s92Var.c;
                f32 f32Var = s92Var.d;
                jq9 jq9Var = s92Var.K;
                int i16 = s92Var.J;
                if (!njc.h(i16).p()) {
                    new ys8(f32Var.k1, s92Var.getContext(), s92Var.J, 43, true).show();
                    return true;
                }
                if (jq9Var.n3() && !jq9Var.p3()) {
                    if (jq9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = jq9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = f32Var.k1;
                            kw1 kw1Var6 = eVar2 instanceof kw1 ? (kw1) eVar2 : null;
                            pc7 pc7Var = s92Var.l0;
                            if (pc7Var != null) {
                                pc7Var.f(false);
                                s92Var.l0 = null;
                            }
                            pc7 pc7Var2 = new pc7(s92Var.getContext(), iwbVar);
                            s92Var.l0 = pc7Var2;
                            pc7Var2.setOnDismissListener(new o1(s92Var, b4));
                            long k0 = f32Var.k0();
                            pa7 pa7Var = kw1Var6 != null ? kw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = xi7.s1(i16).y1(k0);
                            tL_message.from_id = xi7.s1(i16).y1(njc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = jq9Var.E2();
                            tL_message.rich_message.documents = jq9Var.B2();
                            if (pa7Var != null && !pa7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = pa7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            pa7 pa7Var2 = new pa7(i16, tL_message, false, false);
                            if (pa7Var != null && !pa7Var.p) {
                                pa7Var2.C = pa7Var;
                            }
                            pa7Var2.B0 = true;
                            pa7Var2.W2 = Boolean.TRUE;
                            pa7Var2.n0(null);
                            pa7Var2.w1 = true;
                            s92Var.l0.r(bh4.t(pa7Var2));
                            l02 sendButton = oq9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            l02 s = s92Var.l0.s(sendButton, true, new u81(s92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new ro9(nwb.b0(bm.M(22.0f), nwb.w0(nwb.Di, iwbVar))));
                                pc7 pc7Var3 = s92Var.l0;
                                int M = bm.M(44.0f);
                                pc7Var3.p0 = true;
                                pc7Var3.Y = M;
                            }
                            wz5 I3 = wz5.I(s92Var, iwbVar, sendButton);
                            boolean z13 = kw1Var6 != null && bkc.D(kw1Var6.i());
                            if (kw1Var6 != null && kw1Var6.M4()) {
                                I3.b(R.drawable.msg_calendar2, kh6.M0(z13 ? 2131745178 : 2131745523, null), new gu((Object) s92Var, k0, (byte) 8), false);
                                if (!z13 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, kh6.M0(2131745250, null), new i92(s92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, kh6.M0(2131745247, null), new i92(s92Var, (byte) 1), false);
                            }
                            I3.b0();
                            s92Var.l0.q(I3);
                            s92Var.l0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (oq9Var != null) {
                        oq9Var.setSendEnabled(jq9Var.P3());
                    }
                }
                return false;
            case 15:
                m9a m9aVar = (m9a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, m9aVar.getContext());
                String M0 = kh6.M0(2131752028, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131752029, null);
                alertDialog$Builder.j(kh6.M0(2131752059, null), new o7a(m9aVar));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                deVar.N0 = false;
                alertDialog$Builder.i(new di8(m9aVar, (byte) 7));
                alertDialog$Builder.o();
                m9aVar.w(1.0f);
                try {
                    m9aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                pra praVar = (pra) obj;
                if (praVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                nra nraVar = praVar.d;
                int i17 = praVar.c[intValue];
                pa7 pa7Var3 = praVar.b[intValue];
                oo6 oo6Var = (oo6) nraVar;
                kk4 kk4Var = ((ik4) oo6Var.a).d;
                if (!kk4Var.p0.x()) {
                    kk4Var.f(pa7Var3, praVar, intValue);
                    return true;
                }
                kk4 kk4Var2 = ((ik4) oo6Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
                kk4Var2.e(i17, praVar, pa7Var3, intValue);
                return true;
            case 18:
                gkb gkbVar = (gkb) obj;
                Activity activity = gkbVar.b;
                ljb ljbVar = gkbVar.C0;
                if (ljbVar == null || !ljbVar.isFrontface()) {
                    return false;
                }
                gkbVar.n();
                gkbVar.F0.setSelected(true);
                gkbVar.s.e(0.85f, 240L, null);
                wz5 I4 = wz5.I(gkbVar.r, gkbVar.a, gkbVar.F0);
                pva pvaVar = new pva(activity, 1);
                pvaVar.c(gkbVar.s.o);
                pvaVar.h = new rib(gkbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(pvaVar);
                I4.o(true);
                pva pvaVar2 = new pva(activity, 2);
                pvaVar2.b = 0.65f;
                pvaVar2.c = 1.0f;
                pvaVar2.c(gkbVar.s.p);
                pvaVar2.h = new rib(gkbVar, b6);
                I4.q(pvaVar2);
                I4.p = new pib(gkbVar, b6);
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
