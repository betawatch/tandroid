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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        hw1 hw1Var;
        final gma gmaVar = (gma) this.b;
        kk3 kk3Var = gmaVar.k1;
        boolean z = gmaVar.Y1;
        Activity activity = gmaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(gmaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (gmaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, gmaVar.H0);
            if (z) {
                hxb.h(jwb.Ug, gmaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ola(gmaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ala(gmaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, gmaVar.H0, gmaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, b1f.o(-1, 48));
            c8Var.k(jh6.M0(2131744981, null), 0, null);
            gmaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, gmaVar.H0, gmaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, b1f.o(-1, 48));
            c8Var2.k(jh6.M0(2131749038, null), 0, null);
            c8Var2.setChecked(!gmaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: dla
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    gma gmaVar2 = gmaVar;
                    switch (b4) {
                        case 0:
                            gmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!gmaVar2.z2);
                            break;
                        default:
                            gmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!gmaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: dla
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    gma gmaVar2 = gmaVar;
                    switch (b4) {
                        case 0:
                            gmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!gmaVar2.z2);
                            break;
                        default:
                            gmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!gmaVar2.z2);
                            break;
                    }
                }
            });
            gma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, jwb.I5, gmaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, gmaVar.H0);
        if (z) {
            hxb.h(jwb.Ug, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ola(gmaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ala(gmaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, gmaVar.H0, gmaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            c8Var3.setIconColor(jwb.w0(jwb.H6, gmaVar.H0));
        }
        c8Var3.k(jh6.M0(2131745233, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(am.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, b1f.o(-1, 48));
        c8Var3.setOnClickListener(new zka(gmaVar, b3));
        c8 c8Var4 = new c8(0, gmaVar.H0, gmaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            c8Var4.setIconColor(jwb.w0(jwb.H6, gmaVar.H0));
        }
        c8Var4.k(jh6.M0(2131745251, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(am.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, b1f.o(-1, 48));
        c8Var4.setOnClickListener(new zka(gmaVar, b4));
        gma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, jwb.I5, gmaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, b1f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        gmaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        gmaVar.A2.setOutsideTouchable(true);
        gmaVar.A2.setClippingEnabled(true);
        gmaVar.A2.setInputMethodMode(2);
        gmaVar.A2.setSoftInputMode(0);
        gmaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = uma.a;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
        gmaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        kk3Var.getLocationInWindow(iArr);
        gmaVar.A2.showAtLocation(kk3Var, 51, am.M(8.0f) + ((kk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!gmaVar.d || (hw1Var = gmaVar.W1) == null || hw1Var.m1.getMeasuredHeight() <= am.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - am.M(2.0f) : kk3Var.getMeasuredHeight() + iArr[1]);
        gmaVar.A2.b();
        try {
            kk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((ot6) r8).g == null) goto L192;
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
        uz5 I;
        uk8 uk8Var;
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
                    ox oxVar = oVar.L;
                    uz5 I2 = uz5.I(oxVar != null ? oxVar.c : oVar.g0, null, view);
                    int x0 = uma.r0 ? jwb.x0(null, jwb.El, false) : oVar.v0[0].getBackgroundColor();
                    int x02 = uma.r0 ? jwb.x0(null, jwb.G6, false) : am.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int r1 = jwb.r1(0.65f, x02);
                    uw0 webView = oVar.v0[0].getWebView();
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
                                    B.k(itemAtIndex.getTitle(), 0, new tu(bitmap, new Paint(3), (byte) 0));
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
                        if (obj2 instanceof vw) {
                            vw vwVar = (vw) obj2;
                            final byte b7 = 0;
                            I2.b(0, vwVar.b(), new Runnable() { // from class: au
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
                                B2.setSubtext(vwVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(vwVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = vwVar.F;
                                }
                                B2.k(vwVar.b(), 0, new tu(bitmap2, new Paint(3), (byte) 1));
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
                                ca9 ca9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(x02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(r1);
                                ca9Var.getLayoutParams().width = am.M(24.0f);
                                ca9Var.setScaleX(1.45f);
                                ca9Var.setScaleY(1.45f);
                                B3.d(x02, x02);
                            }
                        }
                    }
                    I2.Z(jwb.K(am.M(40.0f), oVar.i0.getBackgroundColor()));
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
                        v91Var.D0();
                        v91Var.u0();
                    }
                }
                return false;
            case 2:
                tt1 tt1Var = (tt1) obj;
                hw1 hw1Var = tt1Var.c;
                if (am.R1() || (hw1Var.k8() && !rjc.v(hw1Var.f))) {
                    return false;
                }
                tt1Var.b = tt1Var.a;
                hw1Var.ya(true);
                return true;
            case 3:
                ((a63) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float z5 = MediaController.y().z(fragmentContextView.W);
                fragmentContextView.I.e(false, z5);
                x7 x7Var = fragmentContextView.I;
                int i5 = jwb.G8;
                hxb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof hw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(jwb.x0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new xkc() { // from class: vs4
                    @Override // xkc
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
                li7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                l46 l46Var = (l46) obj;
                int i6 = l46Var.p1;
                if (l46Var.s1 == null) {
                    return true;
                }
                le8 e = le8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = le8.e(i6).k;
                for (int i7 = 0; i7 < l46Var.s1.getItemsCount(); i7++) {
                    View childAt = l46Var.s1.M.getChildAt(i7);
                    if (childAt instanceof j46) {
                        d21 d21Var = (d21) d21.c.get(i7);
                        ((j46) childAt).a(z6 ? d21Var.l() : d21Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                m48 m48Var = (m48) obj;
                int i8 = m48Var.f1;
                if (m48Var.i1 == null) {
                    return true;
                }
                le8 e2 = le8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = le8.e(i8).k;
                for (int i9 = 0; i9 < m48Var.i1.getItemsCount(); i9++) {
                    View childAt2 = m48Var.i1.M.getChildAt(i9);
                    if (childAt2 instanceof k48) {
                        d21 d21Var2 = (d21) d21.c.get(i9);
                        ((k48) childAt2).a(z7 ? d21Var2.l() : d21Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                q68 q68Var = (q68) obj;
                q68Var.r.setText("");
                q68Var.s.b(true);
                Drawable drawable = q68Var.a;
                if (drawable instanceof xm7) {
                    ((xm7) drawable).y();
                }
                return true;
            case 8:
                hf8 hf8Var = (hf8) obj;
                hw1 hw1Var2 = hf8Var.I;
                if (hw1Var2 != null && hf8Var.J != 1) {
                    TLRPC.User i10 = hw1Var2.i();
                    if (hf8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(hf8Var.getParentActivity(), null);
                        hf8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        hf8Var.M.setOnTouchListener(new uy1(hf8Var));
                        byte b9 = 2;
                        hf8Var.M.setDispatchKeyEventListener(new df8(hf8Var, b9));
                        hf8Var.M.setShownFromBottom(false);
                        hf8Var.N = new c8[2];
                        int i11 = 0;
                        while (i11 < b9) {
                            if ((i11 != 0 || hw1Var2.N4()) && !(i11 == 1 && rjc.D(i10))) {
                                hf8Var.N[i11] = new c8(hf8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr = hf8Var.N;
                                if (i11 != 0) {
                                    c8VarArr[i11].k(jh6.M0(2131745233, null), R.drawable.input_notify_off, null);
                                } else if (rjc.D(i10)) {
                                    c8VarArr[i11].k(jh6.M0(2131745164, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i11].k(jh6.M0(2131745515, null), R.drawable.msg_calendar2, null);
                                }
                                hf8Var.N[i11].setMinimumWidth(am.M(196.0f));
                                hf8Var.M.a(hf8Var.N[i11], b1f.o(-1, 48));
                                b = b5;
                                hf8Var.N[i11].setOnClickListener(new w0(hf8Var, i11, b));
                            } else {
                                b = b5;
                            }
                            i11++;
                            b5 = b;
                            b9 = 2;
                        }
                        hf8Var.M.setupRadialSelectors(jwb.x0(null, jwb.I5, false));
                        o8 o8Var = new o8(hf8Var.M, -2, -2);
                        hf8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        hf8Var.L.setOutsideTouchable(true);
                        hf8Var.L.setClippingEnabled(true);
                        hf8Var.L.setInputMethodMode(2);
                        hf8Var.L.setSoftInputMode(0);
                        hf8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    hf8Var.M.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                    hf8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    hf8Var.L.showAtLocation(view, 51, am.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - hf8Var.M.getMeasuredWidth()), (iArr[1] - hf8Var.M.getMeasuredHeight()) - am.M(2.0f));
                    hf8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                vg8 vg8Var = (vg8) obj;
                hw1 hw1Var3 = vg8Var.V;
                if (hw1Var3 != null && vg8Var.I != 1) {
                    TLRPC.User i12 = hw1Var3.i();
                    if (vg8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(vg8Var.getParentActivity(), null);
                        vg8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        vg8Var.o0.setOnTouchListener(new uy1(vg8Var));
                        vg8Var.o0.setDispatchKeyEventListener(new og8(vg8Var, (byte) 4));
                        vg8Var.o0.setShownFromBottom(false);
                        vg8Var.p0 = new c8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || hw1Var3.N4()) && (i13 != 1 || !rjc.D(i12))) {
                                vg8Var.p0[i13] = new c8(vg8Var.getParentActivity(), i13 == 0, i13 == 1);
                                c8[] c8VarArr2 = vg8Var.p0;
                                if (i13 != 0) {
                                    c8VarArr2[i13].k(jh6.M0(2131745233, null), R.drawable.input_notify_off, null);
                                } else if (rjc.D(i12)) {
                                    c8VarArr2[i13].k(jh6.M0(2131745164, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i13].k(jh6.M0(2131745515, null), R.drawable.msg_calendar2, null);
                                }
                                vg8Var.p0[i13].setMinimumWidth(am.M(196.0f));
                                vg8Var.o0.a(vg8Var.p0[i13], b1f.o(-1, 48));
                                vg8Var.p0[i13].setOnClickListener(new w0(vg8Var, i13, b4));
                            }
                            i13++;
                        }
                        vg8Var.o0.setupRadialSelectors(jwb.x0(null, vg8Var.x0, false));
                        o8 o8Var2 = new o8(vg8Var.o0, -2, -2);
                        vg8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        vg8Var.n0.setOutsideTouchable(true);
                        vg8Var.n0.setClippingEnabled(true);
                        vg8Var.n0.setInputMethodMode(2);
                        vg8Var.n0.setSoftInputMode(0);
                        vg8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    vg8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                    vg8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    vg8Var.n0.showAtLocation(view, 51, am.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - vg8Var.o0.getMeasuredWidth()), (iArr2[1] - vg8Var.o0.getMeasuredHeight()) - am.M(2.0f));
                    vg8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                uk8 uk8Var2 = photoViewer.d;
                if ((uk8Var2 == null || uk8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    hw1 hw1Var4 = photoViewer.k4;
                    if ((hw1Var4 == null || !hw1Var4.X7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        hw1 hw1Var5 = photoViewer.k4;
                        if (hw1Var5 != null) {
                            X1 = hw1Var5.i();
                            b2 = photoViewer.k4.N4();
                        } else {
                            uk8 uk8Var3 = photoViewer.d;
                            if (uk8Var3 != null) {
                                long a = uk8Var3.a();
                                X1 = a != 0 ? li7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        uk8 uk8Var4 = photoViewer.d;
                        boolean z9 = uk8Var4 != null && uk8Var4.o();
                        uk8 uk8Var5 = photoViewer.d;
                        boolean z10 = uk8Var5 != null && uk8Var5.q();
                        boolean D = rjc.D(X1);
                        uk8 uk8Var6 = photoViewer.d;
                        if (uk8Var6 != null && uk8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof vt6) {
                                    if (((vt6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof zt6) && ((zt6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    bj8 bj8Var = photoViewer.V1;
                                    if ((!bj8Var.U0 || bj8Var.b1 <= 0) && ((uk8Var = photoViewer.d) == null || uk8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            mk8 mk8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof ot6) {
                                                            break;
                                                        }
                                                        if (mk8Var != null) {
                                                            nt6 nt6Var = mk8Var.c;
                                                            if (nt6Var != null) {
                                                                break;
                                                            }
                                                            if (mk8Var.d == null) {
                                                                if (mk8Var.a == null) {
                                                                    ArrayList arrayList2 = mk8Var.e;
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
                                        uk8 uk8Var7 = photoViewer.d;
                                        HashMap u = uk8Var7 != null ? uk8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof ot6) || !((ot6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        uk8 uk8Var8 = photoViewer.d;
                                        boolean z13 = uk8Var8 == null && uk8Var8.G() > 1;
                                        I = uz5.I(photoViewer.f0, new e83(), view);
                                        I.l(R.drawable.msg_sendfile, jh6.M0(z13 ? 2131745285 : 2131745286, null), new kh8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, jh6.M0(2131745284, null), new kh8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, jh6.M0(2131745925, null), new ai8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, jh6.M0(D ? 2131745164 : 2131745515, null), new ai8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, jh6.M0(2131745233, null), new ai8(photoViewer, (byte) 2), z12);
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
                                uk8 uk8Var82 = photoViewer.d;
                                if (uk8Var82 == null) {
                                }
                                I = uz5.I(photoViewer.f0, new e83(), view);
                                I.l(R.drawable.msg_sendfile, jh6.M0(z13 ? 2131745285 : 2131745286, null), new kh8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, jh6.M0(2131745284, null), new kh8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, jh6.M0(2131745925, null), new ai8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, jh6.M0(D ? 2131745164 : 2131745515, null), new ai8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, jh6.M0(2131745233, null), new ai8(photoViewer, (byte) 2), z12);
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
                        uk8 uk8Var822 = photoViewer.d;
                        if (uk8Var822 == null) {
                        }
                        I = uz5.I(photoViewer.f0, new e83(), view);
                        I.l(R.drawable.msg_sendfile, jh6.M0(z13 ? 2131745285 : 2131745286, null), new kh8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, jh6.M0(2131745284, null), new kh8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, jh6.M0(2131745925, null), new ai8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, jh6.M0(D ? 2131745164 : 2131745515, null), new ai8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, jh6.M0(2131745233, null), new ai8(photoViewer, (byte) 2), z12);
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
                return ((pn9) obj).length() != 0;
            case 13:
                return ((ko9) obj).q0(view);
            case 14:
                q92 q92Var = ((m92) obj).a;
                hq9 hq9Var = q92Var.L;
                ewb ewbVar = q92Var.c;
                b32 b32Var = q92Var.d;
                cq9 cq9Var = q92Var.K;
                int i16 = q92Var.J;
                if (!djc.h(i16).p()) {
                    new os8(b32Var.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    return true;
                }
                if (cq9Var.n3() && !cq9Var.p3()) {
                    if (cq9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = cq9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = b32Var.k1;
                            hw1 hw1Var6 = eVar2 instanceof hw1 ? (hw1) eVar2 : null;
                            dc7 dc7Var = q92Var.l0;
                            if (dc7Var != null) {
                                dc7Var.f(false);
                                q92Var.l0 = null;
                            }
                            dc7 dc7Var2 = new dc7(q92Var.getContext(), ewbVar);
                            q92Var.l0 = dc7Var2;
                            dc7Var2.setOnDismissListener(new o1(q92Var, b4));
                            long k0 = b32Var.k0();
                            ca7 ca7Var = hw1Var6 != null ? hw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = li7.s1(i16).y1(k0);
                            tL_message.from_id = li7.s1(i16).y1(djc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = cq9Var.E2();
                            tL_message.rich_message.documents = cq9Var.B2();
                            if (ca7Var != null && !ca7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = ca7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            ca7 ca7Var2 = new ca7(i16, tL_message, false, false);
                            if (ca7Var != null && !ca7Var.p) {
                                ca7Var2.C = ca7Var;
                            }
                            ca7Var2.B0 = true;
                            ca7Var2.W2 = Boolean.TRUE;
                            ca7Var2.n0(null);
                            ca7Var2.w1 = true;
                            q92Var.l0.r(ah4.t(ca7Var2));
                            i02 sendButton = hq9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            i02 s = q92Var.l0.s(sendButton, true, new u81(q92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new jo9(jwb.b0(am.M(22.0f), jwb.w0(jwb.Di, ewbVar))));
                                dc7 dc7Var3 = q92Var.l0;
                                int M = am.M(44.0f);
                                dc7Var3.p0 = true;
                                dc7Var3.Y = M;
                            }
                            uz5 I3 = uz5.I(q92Var, ewbVar, sendButton);
                            boolean z14 = hw1Var6 != null && rjc.D(hw1Var6.i());
                            if (hw1Var6 != null && hw1Var6.N4()) {
                                I3.b(R.drawable.msg_calendar2, jh6.M0(z14 ? 2131745164 : 2131745515, null), new gu((Object) q92Var, k0, (byte) 8), false);
                                if (!z14 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, jh6.M0(2131745236, null), new g92(q92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, jh6.M0(2131745233, null), new g92(q92Var, (byte) 1), false);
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
                    } else if (hq9Var != null) {
                        hq9Var.setSendEnabled(cq9Var.P3());
                    }
                }
                return false;
            case 15:
                e9a e9aVar = (e9a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e9aVar.getContext());
                String M0 = jh6.M0(2131752029, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131752030, null);
                alertDialog$Builder.j(jh6.M0(2131752060, null), new i7a(e9aVar));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ceVar.N0 = false;
                alertDialog$Builder.i(new uh8(e9aVar, (byte) 7));
                alertDialog$Builder.o();
                e9aVar.w(1.0f);
                try {
                    e9aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                ira iraVar = (ira) obj;
                if (iraVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                gra graVar = iraVar.d;
                int i17 = iraVar.c[intValue];
                ca7 ca7Var3 = iraVar.b[intValue];
                w64 w64Var = (w64) graVar;
                kk4 kk4Var = ((ik4) w64Var.b).d;
                if (!kk4Var.p0.U()) {
                    kk4Var.f(ca7Var3, iraVar, intValue);
                    return true;
                }
                kk4 kk4Var2 = ((ik4) w64Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
                kk4Var2.e(i17, iraVar, ca7Var3, intValue);
                return true;
            case 18:
                bkb bkbVar = (bkb) obj;
                Activity activity = bkbVar.b;
                gjb gjbVar = bkbVar.C0;
                if (gjbVar == null || !gjbVar.isFrontface()) {
                    return false;
                }
                bkbVar.n();
                bkbVar.F0.setSelected(true);
                bkbVar.s.e(0.85f, 240L, null);
                uz5 I4 = uz5.I(bkbVar.r, bkbVar.a, bkbVar.F0);
                jva jvaVar = new jva(activity, 1);
                jvaVar.c(bkbVar.s.o);
                jvaVar.h = new kib(bkbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(jvaVar);
                I4.o(true);
                jva jvaVar2 = new jva(activity, 2);
                jvaVar2.b = 0.65f;
                jvaVar2.c = 1.0f;
                jvaVar2.c(bkbVar.s.p);
                jvaVar2.h = new kib(bkbVar, b6);
                I4.q(jvaVar2);
                I4.p = new jib(bkbVar, b6);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(am.M(46.0f), -am.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
