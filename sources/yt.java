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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        zv1 zv1Var;
        final tpa tpaVar = (tpa) this.b;
        xk3 xk3Var = tpaVar.k1;
        boolean z = tpaVar.Y1;
        Activity activity = tpaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(tpaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (tpaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tpaVar.H0);
            if (z) {
                r1c.h(p0c.Og, tpaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new cpa(tpaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ooa(tpaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, tpaVar.H0, tpaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(p0c.u0(p0c.Wg, tpaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, n6f.o(-1, 48));
            c8Var.k(wi6.M0(2131744915, null), 0, null);
            tpaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, tpaVar.H0, tpaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(p0c.u0(p0c.Wg, tpaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, n6f.o(-1, 48));
            c8Var2.k(wi6.M0(2131748980, null), 0, null);
            c8Var2.setChecked(!tpaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: roa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tpa tpaVar2 = tpaVar;
                    switch (b4) {
                        case 0:
                            tpaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tpaVar2.z2);
                            break;
                        default:
                            tpaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tpaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: roa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tpa tpaVar2 = tpaVar;
                    switch (b4) {
                        case 0:
                            tpaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tpaVar2.z2);
                            break;
                        default:
                            tpaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tpaVar2.z2);
                            break;
                    }
                }
            });
            tpa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, p0c.C5, tpaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n6f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tpaVar.H0);
        if (z) {
            r1c.h(p0c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new cpa(tpaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ooa(tpaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, tpaVar.H0, tpaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(p0c.u0(p0c.Wg, tpaVar.H0));
            c8Var3.setIconColor(p0c.u0(p0c.B6, tpaVar.H0));
        }
        c8Var3.k(wi6.M0(2131745167, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, n6f.o(-1, 48));
        c8Var3.setOnClickListener(new noa(tpaVar, b3));
        c8 c8Var4 = new c8(0, tpaVar.H0, tpaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(p0c.u0(p0c.Wg, tpaVar.H0));
            c8Var4.setIconColor(p0c.u0(p0c.B6, tpaVar.H0));
        }
        c8Var4.k(wi6.M0(2131745185, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, n6f.o(-1, 48));
        c8Var4.setOnClickListener(new noa(tpaVar, b4));
        tpa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, p0c.C5, tpaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, n6f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        tpaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        tpaVar.A2.setOutsideTouchable(true);
        tpaVar.A2.setClippingEnabled(true);
        tpaVar.A2.setInputMethodMode(2);
        tpaVar.A2.setSoftInputMode(0);
        tpaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = hqa.a;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        tpaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        xk3Var.getLocationInWindow(iArr);
        tpaVar.A2.showAtLocation(xk3Var, 51, bm.M(8.0f) + ((xk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!tpaVar.d || (zv1Var = tpaVar.W1) == null || zv1Var.n1.getMeasuredHeight() <= bm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f) : xk3Var.getMeasuredHeight() + iArr[1]);
        tpaVar.A2.b();
        try {
            xk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((pv6) r8).g == null) goto L192;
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
        TLRPC.User Z1;
        boolean b2;
        boolean z3;
        boolean z4;
        g16 I;
        qn8 qn8Var;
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
                    g16 I2 = g16.I(pxVar != null ? pxVar.c : oVar.g0, null, view);
                    int v0 = hqa.q0 ? p0c.v0(null, p0c.yl, false) : oVar.v0[0].getBackgroundColor();
                    int v02 = hqa.q0 ? p0c.v0(null, p0c.A6, false) : bm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = p0c.p1(0.65f, v02);
                    qw0 webView = oVar.v0[0].getWebView();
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
                                fd9 fd9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                fd9Var.getLayoutParams().width = bm.M(24.0f);
                                fd9Var.setScaleX(1.45f);
                                fd9Var.setScaleY(1.45f);
                                B3.d(v02, v02);
                            }
                        }
                    }
                    I2.Z(p0c.I(bm.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(v0);
                    if (I2.A() > 0) {
                        oVar.j(new cu(oVar, I2, f, (byte) 0));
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
                mt1 mt1Var = (mt1) obj;
                zv1 zv1Var = mt1Var.c;
                if (bm.S1() || (zv1Var.i8() && !moc.v(zv1Var.f))) {
                    return false;
                }
                mt1Var.b = mt1Var.a;
                zv1Var.wa(true);
                return true;
            case 3:
                ((j63) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float z5 = MediaController.y().z(fragmentContextView.W);
                fragmentContextView.I.e(false, z5);
                x7 x7Var = fragmentContextView.I;
                int i5 = p0c.A8;
                r1c.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof zv1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(p0c.v0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new cqc() { // from class: lt4
                    @Override // cqc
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
                pk7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                y56 y56Var = (y56) obj;
                int i6 = y56Var.r1;
                if (y56Var.u1 == null) {
                    return true;
                }
                hh8 e = hh8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = hh8.e(i6).k;
                for (int i7 = 0; i7 < y56Var.u1.getItemsCount(); i7++) {
                    View childAt = y56Var.u1.M.getChildAt(i7);
                    if (childAt instanceof w56) {
                        a21 a21Var = (a21) a21.c.get(i7);
                        ((w56) childAt).a(z6 ? a21Var.l() : a21Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                l78 l78Var = (l78) obj;
                int i8 = l78Var.i1;
                if (l78Var.l1 == null) {
                    return true;
                }
                hh8 e2 = hh8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = hh8.e(i8).k;
                for (int i9 = 0; i9 < l78Var.l1.getItemsCount(); i9++) {
                    View childAt2 = l78Var.l1.M.getChildAt(i9);
                    if (childAt2 instanceof j78) {
                        a21 a21Var2 = (a21) a21.c.get(i9);
                        ((j78) childAt2).a(z7 ? a21Var2.l() : a21Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                n98 n98Var = (n98) obj;
                n98Var.r.setText("");
                n98Var.s.b(true);
                Drawable drawable = n98Var.a;
                if (drawable instanceof cp7) {
                    ((cp7) drawable).z();
                }
                return true;
            case 8:
                ei8 ei8Var = (ei8) obj;
                zv1 zv1Var2 = ei8Var.I;
                if (zv1Var2 != null && ei8Var.J != 1) {
                    TLRPC.User i10 = zv1Var2.i();
                    if (ei8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ei8Var.getParentActivity(), null);
                        ei8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        ei8Var.M.setOnTouchListener(new ny1(ei8Var));
                        byte b9 = 2;
                        ei8Var.M.setDispatchKeyEventListener(new ai8(ei8Var, b9));
                        ei8Var.M.setShownFromBottom(false);
                        ei8Var.N = new c8[2];
                        int i11 = 0;
                        while (i11 < b9) {
                            if ((i11 != 0 || zv1Var2.L4()) && !(i11 == 1 && moc.D(i10))) {
                                ei8Var.N[i11] = new c8(ei8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr = ei8Var.N;
                                if (i11 != 0) {
                                    c8VarArr[i11].k(wi6.M0(2131745167, null), R.drawable.input_notify_off, null);
                                } else if (moc.D(i10)) {
                                    c8VarArr[i11].k(wi6.M0(2131745098, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i11].k(wi6.M0(2131745449, null), R.drawable.msg_calendar2, null);
                                }
                                ei8Var.N[i11].setMinimumWidth(bm.M(196.0f));
                                ei8Var.M.a(ei8Var.N[i11], n6f.o(-1, 48));
                                b = b5;
                                ei8Var.N[i11].setOnClickListener(new w0(ei8Var, i11, b));
                            } else {
                                b = b5;
                            }
                            i11++;
                            b5 = b;
                            b9 = 2;
                        }
                        ei8Var.M.setupRadialSelectors(p0c.v0(null, p0c.C5, false));
                        o8 o8Var = new o8(ei8Var.M, -2, -2);
                        ei8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        ei8Var.L.setOutsideTouchable(true);
                        ei8Var.L.setClippingEnabled(true);
                        ei8Var.L.setInputMethodMode(2);
                        ei8Var.L.setSoftInputMode(0);
                        ei8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    ei8Var.M.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    ei8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    ei8Var.L.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - ei8Var.M.getMeasuredWidth()), (iArr[1] - ei8Var.M.getMeasuredHeight()) - bm.M(2.0f));
                    ei8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                rj8 rj8Var = (rj8) obj;
                zv1 zv1Var3 = rj8Var.V;
                if (zv1Var3 != null && rj8Var.I != 1) {
                    TLRPC.User i12 = zv1Var3.i();
                    if (rj8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(rj8Var.getParentActivity(), null);
                        rj8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        rj8Var.o0.setOnTouchListener(new ny1(rj8Var));
                        rj8Var.o0.setDispatchKeyEventListener(new kj8(rj8Var, (byte) 4));
                        rj8Var.o0.setShownFromBottom(false);
                        rj8Var.p0 = new c8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || zv1Var3.L4()) && (i13 != 1 || !moc.D(i12))) {
                                rj8Var.p0[i13] = new c8(rj8Var.getParentActivity(), i13 == 0, i13 == 1);
                                c8[] c8VarArr2 = rj8Var.p0;
                                if (i13 != 0) {
                                    c8VarArr2[i13].k(wi6.M0(2131745167, null), R.drawable.input_notify_off, null);
                                } else if (moc.D(i12)) {
                                    c8VarArr2[i13].k(wi6.M0(2131745098, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i13].k(wi6.M0(2131745449, null), R.drawable.msg_calendar2, null);
                                }
                                rj8Var.p0[i13].setMinimumWidth(bm.M(196.0f));
                                rj8Var.o0.a(rj8Var.p0[i13], n6f.o(-1, 48));
                                rj8Var.p0[i13].setOnClickListener(new w0(rj8Var, i13, b4));
                            }
                            i13++;
                        }
                        rj8Var.o0.setupRadialSelectors(p0c.v0(null, rj8Var.x0, false));
                        o8 o8Var2 = new o8(rj8Var.o0, -2, -2);
                        rj8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        rj8Var.n0.setOutsideTouchable(true);
                        rj8Var.n0.setClippingEnabled(true);
                        rj8Var.n0.setInputMethodMode(2);
                        rj8Var.n0.setSoftInputMode(0);
                        rj8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    rj8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    rj8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    rj8Var.n0.showAtLocation(view, 51, bm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - rj8Var.o0.getMeasuredWidth()), (iArr2[1] - rj8Var.o0.getMeasuredHeight()) - bm.M(2.0f));
                    rj8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                qn8 qn8Var2 = photoViewer.d;
                if ((qn8Var2 == null || qn8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    zv1 zv1Var4 = photoViewer.k4;
                    if ((zv1Var4 == null || !zv1Var4.U7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        zv1 zv1Var5 = photoViewer.k4;
                        if (zv1Var5 != null) {
                            Z1 = zv1Var5.i();
                            b2 = photoViewer.k4.L4();
                        } else {
                            qn8 qn8Var3 = photoViewer.d;
                            if (qn8Var3 != null) {
                                long a = qn8Var3.a();
                                Z1 = a != 0 ? pk7.u1(photoViewer.U).Z1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        qn8 qn8Var4 = photoViewer.d;
                        boolean z9 = qn8Var4 != null && qn8Var4.o();
                        qn8 qn8Var5 = photoViewer.d;
                        boolean z10 = qn8Var5 != null && qn8Var5.q();
                        boolean D = moc.D(Z1);
                        qn8 qn8Var6 = photoViewer.d;
                        if (qn8Var6 != null && qn8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof xv6) {
                                    if (((xv6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof bw6) && ((bw6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    yl8 yl8Var = photoViewer.V1;
                                    if ((!yl8Var.U0 || yl8Var.b1 <= 0) && ((qn8Var = photoViewer.d) == null || qn8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            jn8 jn8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.v8 <= 0.0f) {
                                                    if (photoViewer.w8 >= 1.0f) {
                                                        if (obj3 instanceof pv6) {
                                                            break;
                                                        }
                                                        if (jn8Var != null) {
                                                            ov6 ov6Var = jn8Var.c;
                                                            if (ov6Var != null) {
                                                                break;
                                                            }
                                                            if (jn8Var.d == null) {
                                                                if (jn8Var.a == null) {
                                                                    ArrayList arrayList2 = jn8Var.e;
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
                                        qn8 qn8Var7 = photoViewer.d;
                                        HashMap u = qn8Var7 != null ? qn8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof pv6) || !((pv6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        qn8 qn8Var8 = photoViewer.d;
                                        boolean z13 = qn8Var8 == null && qn8Var8.G() > 1;
                                        I = g16.I(photoViewer.f0, new n83(), view);
                                        I.l(R.drawable.msg_sendfile, wi6.M0(z13 ? 2131745219 : 2131745220, null), new gk8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, wi6.M0(2131745218, null), new gk8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, wi6.M0(2131745859, null), new xk8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, wi6.M0(D ? 2131745098 : 2131745449, null), new xk8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, wi6.M0(2131745167, null), new xk8(photoViewer, (byte) 2), z12);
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
                                qn8 qn8Var82 = photoViewer.d;
                                if (qn8Var82 == null) {
                                }
                                I = g16.I(photoViewer.f0, new n83(), view);
                                I.l(R.drawable.msg_sendfile, wi6.M0(z13 ? 2131745219 : 2131745220, null), new gk8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, wi6.M0(2131745218, null), new gk8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, wi6.M0(2131745859, null), new xk8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, wi6.M0(D ? 2131745098 : 2131745449, null), new xk8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, wi6.M0(2131745167, null), new xk8(photoViewer, (byte) 2), z12);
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
                        qn8 qn8Var822 = photoViewer.d;
                        if (qn8Var822 == null) {
                        }
                        I = g16.I(photoViewer.f0, new n83(), view);
                        I.l(R.drawable.msg_sendfile, wi6.M0(z13 ? 2131745219 : 2131745220, null), new gk8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, wi6.M0(2131745218, null), new gk8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, wi6.M0(2131745859, null), new xk8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, wi6.M0(D ? 2131745098 : 2131745449, null), new xk8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, wi6.M0(2131745167, null), new xk8(photoViewer, (byte) 2), z12);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.g7;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.n3(false);
                }
                return false;
            case 12:
                return ((wq9) obj).length() != 0;
            case 13:
                return ((sr9) obj).q0(view);
            case 14:
                l92 l92Var = ((h92) obj).a;
                mt9 mt9Var = l92Var.L;
                k0c k0cVar = l92Var.c;
                u22 u22Var = l92Var.d;
                ht9 ht9Var = l92Var.K;
                int i16 = l92Var.J;
                if (!znc.h(i16).p()) {
                    new lv8(u22Var.k1, l92Var.getContext(), l92Var.J, 43, true).show();
                    return true;
                }
                if (ht9Var.o3() && !ht9Var.q3()) {
                    if (ht9Var.Q3()) {
                        ArrayList<TL_iv.PageBlock> d3 = ht9Var.d3();
                        if (!d3.isEmpty()) {
                            e eVar2 = u22Var.k1;
                            zv1 zv1Var6 = eVar2 instanceof zv1 ? (zv1) eVar2 : null;
                            fe7 fe7Var = l92Var.l0;
                            if (fe7Var != null) {
                                fe7Var.f(false);
                                l92Var.l0 = null;
                            }
                            fe7 fe7Var2 = new fe7(l92Var.getContext(), k0cVar);
                            l92Var.l0 = fe7Var2;
                            fe7Var2.setOnDismissListener(new o1(l92Var, b4));
                            long j0 = u22Var.j0();
                            fc7 fc7Var = zv1Var6 != null ? zv1Var6.G5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = pk7.u1(i16).A1(j0);
                            tL_message.from_id = pk7.u1(i16).A1(znc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = d3;
                            richMessage.photos = ht9Var.F2();
                            tL_message.rich_message.documents = ht9Var.C2();
                            if (fc7Var != null && !fc7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = fc7Var.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            fc7 fc7Var2 = new fc7(i16, tL_message, false, false);
                            if (fc7Var != null && !fc7Var.p) {
                                fc7Var2.C = fc7Var;
                            }
                            fc7Var2.B0 = true;
                            fc7Var2.d3 = Boolean.TRUE;
                            fc7Var2.o0(null);
                            fc7Var2.w1 = true;
                            l92Var.l0.r(ho4.t(fc7Var2));
                            b02 sendButton = mt9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            b02 s = l92Var.l0.s(sendButton, true, new u81(l92Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new rr9(p0c.Z(bm.M(22.0f), p0c.u0(p0c.xi, k0cVar))));
                                fe7 fe7Var3 = l92Var.l0;
                                int M = bm.M(44.0f);
                                fe7Var3.p0 = true;
                                fe7Var3.Y = M;
                            }
                            g16 I3 = g16.I(l92Var, k0cVar, sendButton);
                            boolean z14 = zv1Var6 != null && moc.D(zv1Var6.i());
                            if (zv1Var6 != null && zv1Var6.L4()) {
                                I3.b(R.drawable.msg_calendar2, wi6.M0(z14 ? 2131745098 : 2131745449, null), new hu((Object) l92Var, j0, (byte) 8), false);
                                if (!z14 && j0 > 0) {
                                    I3.b(R.drawable.msg_online, wi6.M0(2131745170, null), new b92(l92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, wi6.M0(2131745167, null), new b92(l92Var, (byte) 1), false);
                            }
                            I3.b0();
                            l92Var.l0.q(I3);
                            l92Var.l0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (mt9Var != null) {
                        mt9Var.setSendEnabled(ht9Var.Q3());
                    }
                }
                return false;
            case 15:
                jca jcaVar = (jca) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, jcaVar.getContext());
                String M0 = wi6.M0(2131752026, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131752027, null);
                alertDialog$Builder.j(wi6.M0(2131752057, null), new naa(jcaVar));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                deVar.N0 = false;
                alertDialog$Builder.i(new qk8(jcaVar, (byte) 7));
                alertDialog$Builder.o();
                jcaVar.v(1.0f);
                try {
                    jcaVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                oua ouaVar = (oua) obj;
                if (ouaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                mua muaVar = ouaVar.d;
                int i17 = ouaVar.c[intValue];
                fc7 fc7Var3 = ouaVar.b[intValue];
                d65 d65Var = (d65) muaVar;
                vk4 vk4Var = ((tk4) d65Var.a).d;
                if (!vk4Var.p0.m()) {
                    vk4Var.f(fc7Var3, ouaVar, intValue);
                    return true;
                }
                vk4 vk4Var2 = ((tk4) d65Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
                vk4Var2.e(i17, ouaVar, fc7Var3, intValue);
                return true;
            case 18:
                xnb xnbVar = (xnb) obj;
                Activity activity = xnbVar.b;
                cnb cnbVar = xnbVar.C0;
                if (cnbVar == null || !cnbVar.isFrontface()) {
                    return false;
                }
                xnbVar.n();
                xnbVar.F0.setSelected(true);
                xnbVar.s.e(0.85f, 240L, null);
                g16 I4 = g16.I(xnbVar.r, xnbVar.a, xnbVar.F0);
                wya wyaVar = new wya(activity, 1);
                wyaVar.c(xnbVar.s.o);
                wyaVar.h = new hmb(xnbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(wyaVar);
                I4.o(true);
                wya wyaVar2 = new wya(activity, 2);
                wyaVar2.b = 0.65f;
                wyaVar2.c = 1.0f;
                wyaVar2.c(xnbVar.s.p);
                wyaVar2.h = new hmb(xnbVar, b6);
                I4.q(wyaVar2);
                I4.p = new gmb(xnbVar, b6);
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
