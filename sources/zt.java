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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        zv1 zv1Var;
        final dha dhaVar = (dha) this.b;
        kj3 kj3Var = dhaVar.o1;
        boolean z = dhaVar.c2;
        Activity activity = dhaVar.b2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(dhaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (dhaVar.I1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, dhaVar.J0);
            if (z) {
                asb.h(brb.Wg, dhaVar.J0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new mga(dhaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yfa(dhaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, dhaVar.J0, dhaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, dve.o(-1, 48));
            a8Var.j(nd6.M0(2131745027, null), 0, null);
            dhaVar.D2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, dhaVar.J0, dhaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, dve.o(-1, 48));
            a8Var2.j(nd6.M0(2131749030, null), 0, null);
            a8Var2.setChecked(!dhaVar.D2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: bga
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dha dhaVar2 = dhaVar;
                    switch (b4) {
                        case 0:
                            dhaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!dhaVar2.D2);
                            break;
                        default:
                            dhaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!dhaVar2.D2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: bga
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dha dhaVar2 = dhaVar;
                    switch (b4) {
                        case 0:
                            dhaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!dhaVar2.D2);
                            break;
                        default:
                            dhaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!dhaVar2.D2);
                            break;
                    }
                }
            });
            dha.R0(actionBarPopupWindow$ActionBarPopupWindowLayout, brb.I5, dhaVar.J0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, dhaVar.J0);
        if (z) {
            asb.h(brb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new mga(dhaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new yfa(dhaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, dhaVar.J0, dhaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            a8Var3.setIconColor(brb.v0(brb.H6, dhaVar.J0));
        }
        a8Var3.j(nd6.M0(2131745279, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(hm.L(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, dve.o(-1, 48));
        a8Var3.setOnClickListener(new xfa(dhaVar, b3));
        a8 a8Var4 = new a8(0, dhaVar.J0, dhaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            a8Var4.setIconColor(brb.v0(brb.H6, dhaVar.J0));
        }
        a8Var4.j(nd6.M0(2131745297, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(hm.L(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, dve.o(-1, 48));
        a8Var4.setOnClickListener(new xfa(dhaVar, b4));
        dha.R0(actionBarPopupWindow$ActionBarPopupWindowLayout2, brb.I5, dhaVar.J0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, dve.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        dhaVar.E2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        dhaVar.E2.setOutsideTouchable(true);
        dhaVar.E2.setClippingEnabled(true);
        dhaVar.E2.setInputMethodMode(2);
        dhaVar.E2.setSoftInputMode(0);
        dhaVar.E2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = rha.a;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
        dhaVar.E2.setFocusable(true);
        int[] iArr = new int[2];
        kj3Var.getLocationInWindow(iArr);
        dhaVar.E2.showAtLocation(kj3Var, 51, hm.L(8.0f) + ((kj3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!dhaVar.d || (zv1Var = dhaVar.a2) == null || zv1Var.m1.getMeasuredHeight() <= hm.L(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - hm.L(2.0f) : kj3Var.getMeasuredHeight() + iArr[1]);
        dhaVar.E2.b();
        try {
            kj3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0439, code lost:
    
        if (((eq6) r8).g == null) goto L192;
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
        TLRPC.User Y1;
        boolean b;
        boolean z3;
        boolean z4;
        bw5 G;
        of8 of8Var;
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
                    sx sxVar = oVar.L;
                    bw5 G2 = bw5.G(sxVar != null ? sxVar.c : oVar.g0, null, view);
                    int w0 = rha.s0 ? brb.w0(null, brb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = rha.s0 ? brb.w0(null, brb.G6, false) : hm.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = brb.p1(0.65f, w02);
                    mw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                G2.b(r15, itemAtIndex.getTitle(), new bu(currentIndex, i, webView, (byte) r15), r15);
                                a8 z5 = G2.z();
                                if (z5 != null) {
                                    z5.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    z5.j(itemAtIndex.getTitle(), 0, new xu(bitmap, new Paint(3), (byte) 0));
                                    z5.setTextColor(w02);
                                    z5.setSubtextColor(p1);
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
                        if (obj2 instanceof zw) {
                            zw zwVar = (zw) obj2;
                            final byte b4 = 0;
                            G2.b(0, zwVar.b(), new Runnable() { // from class: cu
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
                            a8 z6 = G2.z();
                            if (z6 != null) {
                                z6.setSubtext(zwVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(zwVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = zwVar.F;
                                }
                                z6.j(zwVar.b(), 0, new xu(bitmap2, new Paint(3), (byte) 1));
                                z6.setTextColor(w02);
                                z6.setSubtextColor(p1);
                                z6.d(w02, w02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b5 = 1;
                            G2.b(0, webPage.title, new Runnable() { // from class: cu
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
                            a8 z7 = G2.z();
                            if (z7 != null) {
                                t49 t49Var = z7.c;
                                z7.j(webPage.title, R.drawable.msg_instant, null);
                                z7.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    z7.setSubtext(webPage.site_name);
                                }
                                z7.setSubtextColor(p1);
                                t49Var.getLayoutParams().width = hm.L(24.0f);
                                t49Var.setScaleX(1.45f);
                                t49Var.setScaleY(1.45f);
                                z7.d(w02, w02);
                            }
                        }
                    }
                    G2.X(brb.K(hm.L(40.0f), oVar.i0.getBackgroundColor()));
                    G2.Q(w0);
                    if (G2.y() > 0) {
                        oVar.j(new du(oVar, G2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                j91 j91Var = (j91) obj;
                m91 m91Var = j91Var.y;
                if (j91Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < j91Var.d; i4++) {
                        k91 k91Var = (k91) j91Var.n.get(i4, null);
                        if (k91Var != null) {
                            if (i3 == -1) {
                                i3 = k91Var.h;
                            }
                            i2 = k91Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        m91Var.H = true;
                        m91Var.Q = i3;
                        m91Var.R = i2;
                        m91Var.C0();
                        m91Var.t0();
                    }
                }
                return false;
            case 2:
                mt1 mt1Var = (mt1) obj;
                zv1 zv1Var = mt1Var.c;
                if (hm.O1() || (zv1Var.k8() && !nec.v(zv1Var.f))) {
                    return false;
                }
                mt1Var.b = mt1Var.a;
                zv1Var.ya(true);
                return true;
            case 3:
                ((a53) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                v7 v7Var = fragmentContextView.I;
                int i5 = brb.G8;
                asb.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof zv1;
                v7Var2.G.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.G.I(brb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new rfc() { // from class: qq4
                    @Override // rfc
                    public final void a(Object obj3) {
                        float[] fArr2 = FragmentContextView.W0;
                        if (((Boolean) obj3).booleanValue()) {
                            return;
                        }
                        MediaController z8 = MediaController.z();
                        FragmentContextView fragmentContextView2 = FragmentContextView.this;
                        fragmentContextView2.l(A, z8.A(fragmentContextView2.W), false);
                    }
                });
                ye7.g1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                t06 t06Var = (t06) obj;
                int i6 = t06Var.F1;
                if (t06Var.I1 == null) {
                    return true;
                }
                j98 e = j98.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z8 = j98.e(i6).k;
                for (int i7 = 0; i7 < t06Var.I1.getItemsCount(); i7++) {
                    View childAt = t06Var.I1.M.getChildAt(i7);
                    if (childAt instanceof r06) {
                        u11 u11Var = (u11) u11.c.get(i7);
                        ((r06) childAt).a(z8 ? u11Var.l() : u11Var.d(), z8, true);
                    }
                }
                return true;
            case 6:
                mz7 mz7Var = (mz7) obj;
                int i8 = mz7Var.v1;
                if (mz7Var.y1 == null) {
                    return true;
                }
                j98 e2 = j98.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z9 = j98.e(i8).k;
                for (int i9 = 0; i9 < mz7Var.y1.getItemsCount(); i9++) {
                    View childAt2 = mz7Var.y1.M.getChildAt(i9);
                    if (childAt2 instanceof kz7) {
                        u11 u11Var2 = (u11) u11.c.get(i9);
                        ((kz7) childAt2).a(z9 ? u11Var2.l() : u11Var2.d(), z9, true);
                    }
                }
                return true;
            case 7:
                o18 o18Var = (o18) obj;
                o18Var.r.setText("");
                o18Var.s.b(true);
                Drawable drawable = o18Var.a;
                if (drawable instanceof lj7) {
                    ((lj7) drawable).w();
                }
                return true;
            case 8:
                fa8 fa8Var = (fa8) obj;
                zv1 zv1Var2 = fa8Var.I;
                if (zv1Var2 != null && fa8Var.J != 1) {
                    TLRPC.User i10 = zv1Var2.i();
                    if (fa8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(fa8Var.getParentActivity(), null);
                        fa8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        fa8Var.M.setOnTouchListener(new ny1(fa8Var));
                        byte b6 = 2;
                        fa8Var.M.setDispatchKeyEventListener(new ba8(fa8Var, b6));
                        fa8Var.M.setShownFromBottom(false);
                        fa8Var.N = new a8[2];
                        int i11 = 0;
                        while (i11 < b6) {
                            if ((i11 != 0 || zv1Var2.M4()) && (i11 != 1 || !nec.D(i10))) {
                                fa8Var.N[i11] = new a8(fa8Var.getParentActivity(), i11 == 0, i11 == 1);
                                a8[] a8VarArr = fa8Var.N;
                                if (i11 != 0) {
                                    a8VarArr[i11].j(nd6.M0(2131745279, null), R.drawable.input_notify_off, null);
                                } else if (nec.D(i10)) {
                                    a8VarArr[i11].j(nd6.M0(2131745210, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr[i11].j(nd6.M0(2131745555, null), R.drawable.msg_calendar2, null);
                                }
                                fa8Var.N[i11].setMinimumWidth(hm.L(196.0f));
                                fa8Var.M.a(fa8Var.N[i11], dve.o(-1, 48));
                                fa8Var.N[i11].setOnClickListener(new w0(fa8Var, i11, (byte) 14));
                            }
                            i11++;
                            b6 = 2;
                        }
                        fa8Var.M.setupRadialSelectors(brb.w0(null, brb.I5, false));
                        m8 m8Var = new m8(fa8Var.M, -2, -2);
                        fa8Var.L = m8Var;
                        m8Var.b = false;
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        fa8Var.L.setOutsideTouchable(true);
                        fa8Var.L.setClippingEnabled(true);
                        fa8Var.L.setInputMethodMode(2);
                        fa8Var.L.setSoftInputMode(0);
                        fa8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    fa8Var.M.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                    fa8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    fa8Var.L.showAtLocation(view, 51, hm.L(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - fa8Var.M.getMeasuredWidth()), (iArr[1] - fa8Var.M.getMeasuredHeight()) - hm.L(2.0f));
                    fa8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                sb8 sb8Var = (sb8) obj;
                zv1 zv1Var3 = sb8Var.V;
                if (zv1Var3 != null && sb8Var.I != 1) {
                    TLRPC.User i12 = zv1Var3.i();
                    if (sb8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(sb8Var.getParentActivity(), null);
                        sb8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        sb8Var.o0.setOnTouchListener(new ny1(sb8Var));
                        sb8Var.o0.setDispatchKeyEventListener(new lb8(sb8Var, (byte) 4));
                        sb8Var.o0.setShownFromBottom(false);
                        sb8Var.p0 = new a8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || zv1Var3.M4()) && (i13 != 1 || !nec.D(i12))) {
                                sb8Var.p0[i13] = new a8(sb8Var.getParentActivity(), i13 == 0, i13 == 1);
                                a8[] a8VarArr2 = sb8Var.p0;
                                if (i13 != 0) {
                                    a8VarArr2[i13].j(nd6.M0(2131745279, null), R.drawable.input_notify_off, null);
                                } else if (nec.D(i12)) {
                                    a8VarArr2[i13].j(nd6.M0(2131745210, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr2[i13].j(nd6.M0(2131745555, null), R.drawable.msg_calendar2, null);
                                }
                                sb8Var.p0[i13].setMinimumWidth(hm.L(196.0f));
                                sb8Var.o0.a(sb8Var.p0[i13], dve.o(-1, 48));
                                sb8Var.p0[i13].setOnClickListener(new w0(sb8Var, i13, (byte) 15));
                            }
                            i13++;
                        }
                        sb8Var.o0.setupRadialSelectors(brb.w0(null, sb8Var.x0, false));
                        m8 m8Var2 = new m8(sb8Var.o0, -2, -2);
                        sb8Var.n0 = m8Var2;
                        m8Var2.b = false;
                        m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        sb8Var.n0.setOutsideTouchable(true);
                        sb8Var.n0.setClippingEnabled(true);
                        sb8Var.n0.setInputMethodMode(2);
                        sb8Var.n0.setSoftInputMode(0);
                        sb8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    sb8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                    sb8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    sb8Var.n0.showAtLocation(view, 51, hm.L(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - sb8Var.o0.getMeasuredWidth()), (iArr2[1] - sb8Var.o0.getMeasuredHeight()) - hm.L(2.0f));
                    sb8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                of8 of8Var2 = photoViewer.d;
                if ((of8Var2 == null || of8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z10 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    zv1 zv1Var4 = photoViewer.k4;
                    if ((zv1Var4 == null || !zv1Var4.X7()) && ((photoViewer.k4 != null || z10 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        zv1 zv1Var5 = photoViewer.k4;
                        if (zv1Var5 != null) {
                            Y1 = zv1Var5.i();
                            b = photoViewer.k4.M4();
                        } else {
                            of8 of8Var3 = photoViewer.d;
                            if (of8Var3 != null) {
                                long a = of8Var3.a();
                                Y1 = a != 0 ? ye7.t1(photoViewer.U).Y1(Long.valueOf(a)) : null;
                                b = photoViewer.d.b();
                            }
                        }
                        of8 of8Var4 = photoViewer.d;
                        boolean z11 = of8Var4 != null && of8Var4.o();
                        of8 of8Var5 = photoViewer.d;
                        boolean z12 = of8Var5 != null && of8Var5.q();
                        boolean D = nec.D(Y1);
                        of8 of8Var6 = photoViewer.d;
                        if (of8Var6 != null && of8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof lq6) {
                                    if (((lq6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof pq6) && ((pq6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z11) {
                                    yd8 yd8Var = photoViewer.V1;
                                    if ((!yd8Var.U0 || yd8Var.b1 <= 0) && ((of8Var = photoViewer.d) == null || of8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            hf8 hf8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof eq6) {
                                                            break;
                                                        }
                                                        if (hf8Var != null) {
                                                            dq6 dq6Var = hf8Var.c;
                                                            if (dq6Var != null) {
                                                                break;
                                                            }
                                                            if (hf8Var.d == null) {
                                                                if (hf8Var.a == null) {
                                                                    ArrayList arrayList2 = hf8Var.e;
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
                                        of8 of8Var7 = photoViewer.d;
                                        HashMap u = of8Var7 != null ? of8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof eq6) || !((eq6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z13 = z11 && b && !z3;
                                        boolean z14 = (z11 || !z12) && !D;
                                        of8 of8Var8 = photoViewer.d;
                                        boolean z15 = of8Var8 == null && of8Var8.G() > 1;
                                        G = bw5.G(photoViewer.f0, new f73(), view);
                                        G.k(R.drawable.msg_sendfile, nd6.M0(z15 ? 2131745331 : 2131745332, null), new hc8(photoViewer, (byte) 28), z4);
                                        G.k(R.drawable.msg_send, nd6.M0(2131745330, null), new hc8(photoViewer, (byte) 29), z12);
                                        G.k(R.drawable.msg_replace, nd6.M0(2131745964, null), new wc8(photoViewer, r15 == true ? (byte) 1 : (byte) 0), z12);
                                        G.k(R.drawable.msg_calendar2, nd6.M0(D ? 2131745210 : 2131745555, null), new wc8(photoViewer, (byte) 1), z13);
                                        G.k(R.drawable.input_notify_off, nd6.M0(2131745279, null), new wc8(photoViewer, (byte) 2), z14);
                                        if (G.y() != 0) {
                                            G.W(5);
                                            G.a0();
                                            return true;
                                        }
                                    }
                                }
                                z4 = false;
                                if (z11) {
                                }
                                if (z11) {
                                }
                                of8 of8Var82 = photoViewer.d;
                                if (of8Var82 == null) {
                                }
                                G = bw5.G(photoViewer.f0, new f73(), view);
                                G.k(R.drawable.msg_sendfile, nd6.M0(z15 ? 2131745331 : 2131745332, null), new hc8(photoViewer, (byte) 28), z4);
                                G.k(R.drawable.msg_send, nd6.M0(2131745330, null), new hc8(photoViewer, (byte) 29), z12);
                                G.k(R.drawable.msg_replace, nd6.M0(2131745964, null), new wc8(photoViewer, r15 == true ? (byte) 1 : (byte) 0), z12);
                                G.k(R.drawable.msg_calendar2, nd6.M0(D ? 2131745210 : 2131745555, null), new wc8(photoViewer, (byte) 1), z13);
                                G.k(R.drawable.input_notify_off, nd6.M0(2131745279, null), new wc8(photoViewer, (byte) 2), z14);
                                if (G.y() != 0) {
                                }
                            }
                        }
                        z3 = false;
                        if (!z11) {
                        }
                        z4 = false;
                        if (z11) {
                        }
                        if (z11) {
                        }
                        of8 of8Var822 = photoViewer.d;
                        if (of8Var822 == null) {
                        }
                        G = bw5.G(photoViewer.f0, new f73(), view);
                        G.k(R.drawable.msg_sendfile, nd6.M0(z15 ? 2131745331 : 2131745332, null), new hc8(photoViewer, (byte) 28), z4);
                        G.k(R.drawable.msg_send, nd6.M0(2131745330, null), new hc8(photoViewer, (byte) 29), z12);
                        G.k(R.drawable.msg_replace, nd6.M0(2131745964, null), new wc8(photoViewer, r15 == true ? (byte) 1 : (byte) 0), z12);
                        G.k(R.drawable.msg_calendar2, nd6.M0(D ? 2131745210 : 2131745555, null), new wc8(photoViewer, (byte) 1), z13);
                        G.k(R.drawable.input_notify_off, nd6.M0(2131745279, null), new wc8(photoViewer, (byte) 2), z14);
                        if (G.y() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.e7;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.d3(false);
                }
                return false;
            case 12:
                return ((vi9) obj).length() != 0;
            case 13:
                return ((qj9) obj).p0(view);
            case 14:
                y82 y82Var = ((u82) obj).a;
                ml9 ml9Var = y82Var.s;
                wqb wqbVar = y82Var.a;
                o22 o22Var = y82Var.b;
                hl9 hl9Var = y82Var.r;
                int i16 = y82Var.n;
                if (!aec.h(i16).p()) {
                    new jn8(o22Var.Z1, y82Var.getContext(), y82Var.n, 43, true).show();
                    return true;
                }
                if (hl9Var.i3() && !hl9Var.k3()) {
                    if (hl9Var.K3()) {
                        ArrayList<TL_iv.PageBlock> X2 = hl9Var.X2();
                        if (!X2.isEmpty()) {
                            e eVar2 = o22Var.Z1;
                            zv1 zv1Var6 = eVar2 instanceof zv1 ? (zv1) eVar2 : null;
                            r87 r87Var = y82Var.P;
                            if (r87Var != null) {
                                r87Var.f(false);
                                y82Var.P = null;
                            }
                            r87 r87Var2 = new r87(y82Var.getContext(), wqbVar);
                            y82Var.P = r87Var2;
                            r87Var2.setOnDismissListener(new o1(y82Var, (byte) 16));
                            long W0 = o22Var.W0();
                            s67 s67Var = zv1Var6 != null ? zv1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = ye7.t1(i16).z1(W0);
                            zv1 zv1Var7 = zv1Var6;
                            tL_message.from_id = ye7.t1(i16).z1(aec.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = X2;
                            richMessage.photos = hl9Var.z2();
                            tL_message.rich_message.documents = hl9Var.w2();
                            if (s67Var != null && !s67Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = s67Var.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            s67 s67Var2 = new s67(i16, tL_message, false, false);
                            if (s67Var != null && !s67Var.p) {
                                s67Var2.C = s67Var;
                            }
                            s67Var2.B0 = true;
                            s67Var2.W2 = Boolean.TRUE;
                            s67Var2.n0(null);
                            s67Var2.w1 = true;
                            y82Var.P.r(te4.t(s67Var2));
                            a02 sendButton = ml9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            a02 s = y82Var.P.s(sendButton, true, new l81(y82Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new pj9(brb.b0(hm.L(22.0f), brb.v0(brb.Fi, wqbVar))));
                                r87 r87Var3 = y82Var.P;
                                int L = hm.L(44.0f);
                                r87Var3.p0 = true;
                                r87Var3.Y = L;
                            }
                            bw5 G3 = bw5.G(y82Var, wqbVar, sendButton);
                            boolean z16 = zv1Var7 != null && nec.D(zv1Var7.i());
                            if (zv1Var7 != null && zv1Var7.M4()) {
                                G3.b(R.drawable.msg_calendar2, nd6.M0(z16 ? 2131745210 : 2131745555, null), new ju((Object) y82Var, W0, (byte) 8), false);
                                if (!z16 && W0 > 0) {
                                    G3.b(R.drawable.msg_online, nd6.M0(2131745282, null), new n82(y82Var, r15 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z16) {
                                G3.b(R.drawable.input_notify_off, nd6.M0(2131745279, null), new n82(y82Var, (byte) 1), false);
                            }
                            G3.Z();
                            y82Var.P.q(G3);
                            y82Var.P.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (ml9Var != null) {
                        ml9Var.setSendEnabled(hl9Var.K3());
                    }
                }
                return false;
            case 15:
                g4a g4aVar = (g4a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, g4aVar.getContext());
                String M0 = nd6.M0(2131752003, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131752004, null);
                alertDialog$Builder.j(nd6.M0(2131752034, null), new k2a(g4aVar));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ieVar.Q0 = false;
                alertDialog$Builder.i(new pn8(g4aVar, (byte) 6));
                alertDialog$Builder.o();
                g4aVar.w(1.0f);
                try {
                    g4aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                ema emaVar = (ema) obj;
                if (emaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                cma cmaVar = emaVar.d;
                int i17 = emaVar.c[intValue];
                s67 s67Var3 = emaVar.b[intValue];
                ci4 ci4Var = (ci4) cmaVar;
                fi4 fi4Var = ((di4) ci4Var.b).d;
                if (!fi4Var.p0.u()) {
                    fi4Var.f(s67Var3, emaVar, intValue);
                    return true;
                }
                fi4 fi4Var2 = ((di4) ci4Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
                fi4Var2.e(i17, emaVar, s67Var3, intValue);
                return true;
            case 18:
                seb sebVar = (seb) obj;
                Activity activity = sebVar.b;
                xdb xdbVar = sebVar.C0;
                if (xdbVar == null || !xdbVar.isFrontface()) {
                    return false;
                }
                sebVar.n();
                sebVar.F0.setSelected(true);
                sebVar.s.e(0.85f, 240L, null);
                bw5 G4 = bw5.G(sebVar.r, sebVar.a, sebVar.F0);
                aqa aqaVar = new aqa(activity, 1);
                aqaVar.c(sebVar.s.o);
                aqaVar.h = new ddb(sebVar, r15 == true ? (byte) 1 : (byte) 0);
                G4.p(aqaVar);
                G4.n(true);
                aqa aqaVar2 = new aqa(activity, 2);
                aqaVar2.b = 0.65f;
                aqaVar2.c = 1.0f;
                aqaVar2.c(sebVar.s.p);
                aqaVar2.h = new ddb(sebVar, b3);
                G4.p(aqaVar2);
                G4.p = new bdb(sebVar, b3);
                G4.s = (short) 0;
                G4.W(5);
                G4.b0(hm.L(46.0f), -hm.L(4.0f));
                G4.Q(-1155851493);
                G4.a0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
