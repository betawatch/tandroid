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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        final xga xgaVar = (xga) this.b;
        mi3 mi3Var = xgaVar.o1;
        boolean z = xgaVar.c2;
        Activity activity = xgaVar.b2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(xgaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (xgaVar.I1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, xgaVar.J0);
            if (z) {
                nrb.h(pqb.Wg, xgaVar.J0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new gga(xgaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new sfa(xgaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, xgaVar.J0, xgaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, que.o(-1, 48));
            a8Var.j(sc6.M0(2131745051, null), 0, null);
            xgaVar.D2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, xgaVar.J0, xgaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, que.o(-1, 48));
            a8Var2.j(sc6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!xgaVar.D2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: vfa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    xga xgaVar2 = xgaVar;
                    switch (b4) {
                        case 0:
                            xgaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!xgaVar2.D2);
                            break;
                        default:
                            xgaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!xgaVar2.D2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: vfa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    xga xgaVar2 = xgaVar;
                    switch (b4) {
                        case 0:
                            xgaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!xgaVar2.D2);
                            break;
                        default:
                            xgaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!xgaVar2.D2);
                            break;
                    }
                }
            });
            xga.R0(actionBarPopupWindow$ActionBarPopupWindowLayout, pqb.I5, xgaVar.J0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, que.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, xgaVar.J0);
        if (z) {
            nrb.h(pqb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new gga(xgaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new sfa(xgaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, xgaVar.J0, xgaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            a8Var3.setIconColor(pqb.v0(pqb.H6, xgaVar.J0));
        }
        a8Var3.j(sc6.M0(2131745303, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, que.o(-1, 48));
        a8Var3.setOnClickListener(new rfa(xgaVar, b3));
        a8 a8Var4 = new a8(0, xgaVar.J0, xgaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            a8Var4.setIconColor(pqb.v0(pqb.H6, xgaVar.J0));
        }
        a8Var4.j(sc6.M0(2131745321, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, que.o(-1, 48));
        a8Var4.setOnClickListener(new rfa(xgaVar, b4));
        xga.R0(actionBarPopupWindow$ActionBarPopupWindowLayout2, pqb.I5, xgaVar.J0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, que.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        xgaVar.E2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        xgaVar.E2.setOutsideTouchable(true);
        xgaVar.E2.setClippingEnabled(true);
        xgaVar.E2.setInputMethodMode(2);
        xgaVar.E2.setSoftInputMode(0);
        xgaVar.E2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = kha.a;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
        xgaVar.E2.setFocusable(true);
        int[] iArr = new int[2];
        mi3Var.getLocationInWindow(iArr);
        xgaVar.E2.showAtLocation(mi3Var, 51, gl.M(8.0f) + ((mi3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!xgaVar.d || (cv1Var = xgaVar.a2) == null || cv1Var.m1.getMeasuredHeight() <= gl.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f) : mi3Var.getMeasuredHeight() + iArr[1]);
        xgaVar.E2.b();
        try {
            mi3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x043e, code lost:
    
        if (((kp6) r7).g == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x044a, code lost:
    
        if (r12.b() != false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x045c, code lost:
    
        if (r10.isEmpty() != false) goto L206;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0490 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0499 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04bf  */
    /* JADX WARN: Type inference failed for: r1v66, types: [gv5] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.Collection] */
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
        TLRPC.User X1;
        boolean b;
        boolean z;
        boolean z2;
        gv5 I;
        ef8 ef8Var;
        boolean z3;
        boolean lambda$show$8;
        byte b2 = this.a;
        byte b3 = 29;
        Object obj = this.b;
        byte b4 = 1;
        switch (b2) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    sw swVar = oVar.L;
                    gv5 I2 = gv5.I(swVar != null ? swVar.c : oVar.g0, null, view);
                    if (kha.s0) {
                        r8 = 0;
                        backgroundColor = pqb.w0(null, pqb.Gl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = oVar.v0[0].getBackgroundColor();
                    }
                    int w0 = kha.s0 ? pqb.w0(null, pqb.G6, r8) : gl.B(oVar.v0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = pqb.p1(0.65f, w0);
                    nv0 webView = oVar.v0[r8].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(0, itemAtIndex.getTitle(), new at(currentIndex, i, (Object) webView, (byte) 0), false);
                                a8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.j(itemAtIndex.getTitle(), 0, new xt(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(w0);
                                    B.setSubtextColor(p1);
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
                        if (obj2 instanceof zv) {
                            zv zvVar = (zv) obj2;
                            final byte b5 = 0;
                            I2.b(0, zvVar.b(), new Runnable() { // from class: bt
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b6) {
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
                                B2.setTextColor(w0);
                                B2.setSubtextColor(p1);
                                B2.d(w0, w0);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b6 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: bt
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b6;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b62) {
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
                                m49 m49Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w0);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                m49Var.getLayoutParams().width = gl.M(24.0f);
                                m49Var.setScaleX(1.45f);
                                m49Var.setScaleY(1.45f);
                                B3.d(w0, w0);
                            }
                        }
                    }
                    I2.Z(pqb.K(gl.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        oVar.j(new ct(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                i81 i81Var = (i81) obj;
                l81 l81Var = i81Var.y;
                if (i81Var.n == null) {
                    return false;
                }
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
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                l81Var.H = true;
                l81Var.Q = i3;
                l81Var.R = i2;
                l81Var.B0();
                l81Var.r0();
                return false;
            case 2:
                os1 os1Var = (os1) obj;
                cv1 cv1Var = os1Var.c;
                if (gl.P1() || (cv1Var.j8() && !cec.v(cv1Var.f))) {
                    return false;
                }
                os1Var.b = os1Var.a;
                cv1Var.xa(true);
                return true;
            case 3:
                ((c43) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                v7 v7Var = fragmentContextView.I;
                int i5 = pqb.G8;
                nrb.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof cv1;
                v7Var2.G.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.G.I(pqb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new gfc() { // from class: lq4
                    @Override // gfc
                    public final void a(Object obj3) {
                        float[] fArr2 = FragmentContextView.W0;
                        if (((Boolean) obj3).booleanValue()) {
                            return;
                        }
                        MediaController z4 = MediaController.z();
                        FragmentContextView fragmentContextView2 = FragmentContextView.this;
                        fragmentContextView2.l(A, z4.A(fragmentContextView2.W), false);
                    }
                });
                ce7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                yz5 yz5Var = (yz5) obj;
                int i6 = yz5Var.z1;
                if (yz5Var.C1 != null) {
                    y88 e = y88.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = y88.e(i6).k;
                    for (int i7 = 0; i7 < yz5Var.C1.getItemsCount(); i7++) {
                        View childAt = yz5Var.C1.M.getChildAt(i7);
                        if (childAt instanceof wz5) {
                            v01 v01Var = (v01) v01.c.get(i7);
                            ((wz5) childAt).a(z4 ? v01Var.l() : v01Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 6:
                az7 az7Var = (az7) obj;
                int i8 = az7Var.p1;
                if (az7Var.s1 != null) {
                    y88 e2 = y88.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = y88.e(i8).k;
                    for (int i9 = 0; i9 < az7Var.s1.getItemsCount(); i9++) {
                        View childAt2 = az7Var.s1.M.getChildAt(i9);
                        if (childAt2 instanceof yy7) {
                            v01 v01Var2 = (v01) v01.c.get(i9);
                            ((yy7) childAt2).a(z5 ? v01Var2.l() : v01Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 7:
                e18 e18Var = (e18) obj;
                e18Var.r.setText("");
                e18Var.s.b(true);
                Drawable drawable = e18Var.a;
                if (drawable instanceof pi7) {
                    ((pi7) drawable).w();
                }
                return true;
            case 8:
                u98 u98Var = (u98) obj;
                cv1 cv1Var2 = u98Var.G;
                if (cv1Var2 == null || u98Var.H == 1) {
                    return false;
                }
                TLRPC.User h = cv1Var2.h();
                if (u98Var.K == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(u98Var.getParentActivity(), null);
                    u98Var.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    u98Var.K.setOnTouchListener(new px1(u98Var));
                    u98Var.K.setDispatchKeyEventListener(new q98(u98Var, b4));
                    u98Var.K.setShownFromBottom(false);
                    u98Var.L = new a8[2];
                    int i10 = 0;
                    for (int i11 = 2; i10 < i11; i11 = 2) {
                        if ((i10 != 0 || cv1Var2.L4()) && (i10 != 1 || !cec.D(h))) {
                            u98Var.L[i10] = new a8(u98Var.getParentActivity(), i10 == 0, i10 == 1);
                            a8[] a8VarArr = u98Var.L;
                            if (i10 != 0) {
                                a8VarArr[i10].j(sc6.M0(2131745303, null), R.drawable.input_notify_off, null);
                            } else if (cec.D(h)) {
                                a8VarArr[i10].j(sc6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8VarArr[i10].j(sc6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                            }
                            u98Var.L[i10].setMinimumWidth(gl.M(196.0f));
                            u98Var.K.a(u98Var.L[i10], que.o(-1, 48));
                            u98Var.L[i10].setOnClickListener(new w0(u98Var, i10, (byte) 14));
                        }
                        i10++;
                    }
                    u98Var.K.setupRadialSelectors(pqb.w0(null, pqb.I5, false));
                    m8 m8Var = new m8(u98Var.K, -2, -2);
                    u98Var.J = m8Var;
                    m8Var.b = false;
                    m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    u98Var.J.setOutsideTouchable(true);
                    u98Var.J.setClippingEnabled(true);
                    u98Var.J.setInputMethodMode(2);
                    u98Var.J.setSoftInputMode(0);
                    u98Var.J.getContentView().setFocusableInTouchMode(true);
                }
                u98Var.K.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                u98Var.J.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                u98Var.J.showAtLocation(view, 51, gl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - u98Var.K.getMeasuredWidth()), (iArr[1] - u98Var.K.getMeasuredHeight()) - gl.M(2.0f));
                u98Var.J.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused) {
                    return false;
                }
            case 9:
                jb8 jb8Var = (jb8) obj;
                cv1 cv1Var3 = jb8Var.V;
                if (cv1Var3 == null || jb8Var.I == 1) {
                    return false;
                }
                TLRPC.User h2 = cv1Var3.h();
                if (jb8Var.o0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(jb8Var.getParentActivity(), null);
                    jb8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    jb8Var.o0.setOnTouchListener(new px1(jb8Var));
                    jb8Var.o0.setDispatchKeyEventListener(new bb8(jb8Var, (byte) 4));
                    jb8Var.o0.setShownFromBottom(false);
                    jb8Var.p0 = new a8[2];
                    int i12 = 0;
                    for (int i13 = 2; i12 < i13; i13 = 2) {
                        if ((i12 != 0 || cv1Var3.L4()) && (i12 != 1 || !cec.D(h2))) {
                            jb8Var.p0[i12] = new a8(jb8Var.getParentActivity(), i12 == 0, i12 == 1);
                            a8[] a8VarArr2 = jb8Var.p0;
                            if (i12 != 0) {
                                a8VarArr2[i12].j(sc6.M0(2131745303, null), R.drawable.input_notify_off, null);
                            } else if (cec.D(h2)) {
                                a8VarArr2[i12].j(sc6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8VarArr2[i12].j(sc6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                            }
                            jb8Var.p0[i12].setMinimumWidth(gl.M(196.0f));
                            jb8Var.o0.a(jb8Var.p0[i12], que.o(-1, 48));
                            jb8Var.p0[i12].setOnClickListener(new w0(jb8Var, i12, (byte) 15));
                        }
                        i12++;
                    }
                    jb8Var.o0.setupRadialSelectors(pqb.w0(null, jb8Var.x0, false));
                    m8 m8Var2 = new m8(jb8Var.o0, -2, -2);
                    jb8Var.n0 = m8Var2;
                    m8Var2.b = false;
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    jb8Var.n0.setOutsideTouchable(true);
                    jb8Var.n0.setClippingEnabled(true);
                    jb8Var.n0.setInputMethodMode(2);
                    jb8Var.n0.setSoftInputMode(0);
                    jb8Var.n0.getContentView().setFocusableInTouchMode(true);
                }
                jb8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                jb8Var.n0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                jb8Var.n0.showAtLocation(view, 51, gl.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - jb8Var.o0.getMeasuredWidth()), (iArr2[1] - jb8Var.o0.getMeasuredHeight()) - gl.M(2.0f));
                jb8Var.n0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                ef8 ef8Var2 = photoViewer.d;
                if ((ef8Var2 == null || ef8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    cv1 cv1Var4 = photoViewer.k4;
                    if ((cv1Var4 == null || !cv1Var4.W7()) && ((photoViewer.k4 != null || z6 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        cv1 cv1Var5 = photoViewer.k4;
                        if (cv1Var5 != null) {
                            X1 = cv1Var5.h();
                            b = photoViewer.k4.L4();
                        } else {
                            ef8 ef8Var3 = photoViewer.d;
                            if (ef8Var3 != null) {
                                long a = ef8Var3.a();
                                X1 = a != 0 ? ce7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b = photoViewer.d.b();
                            }
                        }
                        ef8 ef8Var4 = photoViewer.d;
                        boolean z7 = ef8Var4 != null && ef8Var4.o();
                        ef8 ef8Var5 = photoViewer.d;
                        boolean z8 = ef8Var5 != null && ef8Var5.q();
                        boolean D = cec.D(X1);
                        ef8 ef8Var6 = photoViewer.d;
                        if (ef8Var6 != null && ef8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof rp6)) {
                                    z = (value instanceof vp6) && ((vp6) value).x != 0;
                                } else if (((rp6) value).x != 0) {
                                }
                                if (!z7) {
                                    od8 od8Var = photoViewer.V1;
                                    if ((!od8Var.U0 || od8Var.b1 <= 0) && ((ef8Var = photoViewer.d) == null || ef8Var.H())) {
                                        ?? r6 = photoViewer.f7;
                                        int i14 = photoViewer.O4;
                                        Object obj3 = (i14 < 0 || i14 >= r6.size()) ? null : r6.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            xe8 xe8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.t8 <= 0.0f) {
                                                    if (photoViewer.u8 >= 1.0f) {
                                                        if (obj3 instanceof kp6) {
                                                            break;
                                                        }
                                                        if (xe8Var != null) {
                                                            jp6 jp6Var = xe8Var.c;
                                                            if (jp6Var != null) {
                                                                break;
                                                            }
                                                            if (xe8Var.d == null) {
                                                                if (xe8Var.a == null) {
                                                                    ArrayList arrayList2 = xe8Var.e;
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
                                        ef8 ef8Var7 = photoViewer.d;
                                        HashMap u = ef8Var7 != null ? ef8Var7.u() : null;
                                        if (u != null) {
                                            r6 = u.values();
                                        }
                                        for (Object obj4 : r6) {
                                            if (obj4 == obj3 || !(obj4 instanceof kp6) || !((kp6) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        ef8 ef8Var8 = photoViewer.d;
                                        boolean z11 = ef8Var8 == null && ef8Var8.G() > 1;
                                        I = gv5.I(photoViewer.f0, new g63(), view);
                                        I.l(R.drawable.msg_sendfile, sc6.M0(z11 ? 2131745355 : 2131745356, null), new yb8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, sc6.M0(2131745354, null), new yb8(photoViewer, b3), z8);
                                        I.l(R.drawable.msg_replace, sc6.M0(2131745988, null), new nc8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, sc6.M0(D ? 2131745234 : 2131745579, null), new nc8(photoViewer, b4), z9);
                                        I.l(R.drawable.input_notify_off, sc6.M0(2131745303, null), new nc8(photoViewer, (byte) 2), z10);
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
                                ef8 ef8Var82 = photoViewer.d;
                                if (ef8Var82 == null) {
                                }
                                I = gv5.I(photoViewer.f0, new g63(), view);
                                I.l(R.drawable.msg_sendfile, sc6.M0(z11 ? 2131745355 : 2131745356, null), new yb8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, sc6.M0(2131745354, null), new yb8(photoViewer, b3), z8);
                                I.l(R.drawable.msg_replace, sc6.M0(2131745988, null), new nc8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, sc6.M0(D ? 2131745234 : 2131745579, null), new nc8(photoViewer, b4), z9);
                                I.l(R.drawable.input_notify_off, sc6.M0(2131745303, null), new nc8(photoViewer, (byte) 2), z10);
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
                        ef8 ef8Var822 = photoViewer.d;
                        if (ef8Var822 == null) {
                        }
                        I = gv5.I(photoViewer.f0, new g63(), view);
                        I.l(R.drawable.msg_sendfile, sc6.M0(z11 ? 2131745355 : 2131745356, null), new yb8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, sc6.M0(2131745354, null), new yb8(photoViewer, b3), z8);
                        I.l(R.drawable.msg_replace, sc6.M0(2131745988, null), new nc8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, sc6.M0(D ? 2131745234 : 2131745579, null), new nc8(photoViewer, b4), z9);
                        I.l(R.drawable.input_notify_off, sc6.M0(2131745303, null), new nc8(photoViewer, (byte) 2), z10);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (profileActivity.K2 != null || profileActivity.q1) {
                    return false;
                }
                profileActivity.Z2(false);
                return false;
            case 12:
                return ((mi9) obj).length() != 0;
            case 13:
                return ((gj9) obj).n0(view);
            case 14:
                b82 b82Var = ((x72) obj).a;
                cl9 cl9Var = b82Var.s;
                kqb kqbVar = b82Var.a;
                s12 s12Var = b82Var.b;
                xk9 xk9Var = b82Var.r;
                int i15 = b82Var.n;
                if (!pdc.h(i15).p()) {
                    new an8(s12Var.Z1, b82Var.getContext(), b82Var.n, 43, true).show();
                    return true;
                }
                if (xk9Var.j3() && !xk9Var.l3()) {
                    if (xk9Var.L3()) {
                        ArrayList<TL_iv.PageBlock> Y2 = xk9Var.Y2();
                        if (!Y2.isEmpty()) {
                            e eVar2 = s12Var.Z1;
                            cv1 cv1Var6 = eVar2 instanceof cv1 ? (cv1) eVar2 : null;
                            x77 x77Var = b82Var.P;
                            if (x77Var != null) {
                                x77Var.f(false);
                                b82Var.P = null;
                            }
                            x77 x77Var2 = new x77(b82Var.getContext(), kqbVar);
                            b82Var.P = x77Var2;
                            x77Var2.setOnDismissListener(new o1(b82Var, (byte) 16));
                            long W0 = s12Var.W0();
                            y57 y57Var = cv1Var6 != null ? cv1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = ce7.s1(i15).y1(W0);
                            tL_message.from_id = ce7.s1(i15).y1(pdc.h(i15).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = Y2;
                            richMessage.photos = xk9Var.A2();
                            tL_message.rich_message.documents = xk9Var.x2();
                            if (y57Var != null && !y57Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = y57Var.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            y57 y57Var2 = new y57(i15, tL_message, false, false);
                            if (y57Var != null && !y57Var.p) {
                                y57Var2.C = y57Var;
                            }
                            y57Var2.B0 = true;
                            y57Var2.W2 = Boolean.TRUE;
                            y57Var2.n0(null);
                            y57Var2.w1 = true;
                            b82Var.P.r(me4.t(y57Var2));
                            ez1 sendButton = cl9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            ez1 s = b82Var.P.s(sendButton, true, new t81(b82Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new fj9(pqb.b0(gl.M(22.0f), pqb.v0(pqb.Fi, kqbVar))));
                                x77 x77Var3 = b82Var.P;
                                int M = gl.M(44.0f);
                                x77Var3.p0 = true;
                                x77Var3.Y = M;
                            }
                            gv5 I3 = gv5.I(b82Var, kqbVar, sendButton);
                            boolean z12 = cv1Var6 != null && cec.D(cv1Var6.h());
                            if (cv1Var6 == null || !cv1Var6.L4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, sc6.M0(z12 ? 2131745234 : 2131745579, null), new jt((Object) b82Var, W0, (byte) 8), false);
                                if (!z12 && W0 > 0) {
                                    I3.b(R.drawable.msg_online, sc6.M0(2131745306, null), new q72(b82Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, sc6.M0(2131745303, null), new q72(b82Var, b4), z3);
                            }
                            I3.b0();
                            b82Var.P.q(I3);
                            b82Var.P.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused3) {
                                return true;
                            }
                        }
                    } else if (cl9Var != null) {
                        cl9Var.setSendEnabled(xk9Var.L3());
                    }
                }
                return false;
            case 15:
                y3a y3aVar = (y3a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, y3aVar.getContext());
                String M0 = sc6.M0(2131752027, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131752028, null);
                alertDialog$Builder.j(sc6.M0(2131752058, null), new c2a(y3aVar));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                hdVar.Q0 = false;
                alertDialog$Builder.i(new gn8(y3aVar, (byte) 6));
                alertDialog$Builder.o();
                y3aVar.w(1.0f);
                try {
                    y3aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                wla wlaVar = (wla) obj;
                if (wlaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                ula ulaVar = wlaVar.d;
                int i16 = wlaVar.c[intValue];
                y57 y57Var3 = wlaVar.b[intValue];
                t05 t05Var = (t05) ulaVar;
                vh4 vh4Var = ((th4) t05Var.a).d;
                if (!vh4Var.p0.u()) {
                    vh4Var.f(y57Var3, wlaVar, intValue);
                    return true;
                }
                vh4 vh4Var2 = ((th4) t05Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
                vh4Var2.e(i16, wlaVar, y57Var3, intValue);
                return true;
            case 18:
                jeb jebVar = (jeb) obj;
                Activity activity = jebVar.b;
                odb odbVar = jebVar.C0;
                if (odbVar == null || !odbVar.isFrontface()) {
                    return false;
                }
                jebVar.n();
                jebVar.F0.setSelected(true);
                jebVar.s.e(0.85f, 240L, null);
                ?? I4 = gv5.I(jebVar.r, jebVar.a, jebVar.F0);
                rpa rpaVar = new rpa(activity, 1);
                rpaVar.c(jebVar.s.o);
                rpaVar.h = new vcb(jebVar, (byte) 20);
                I4.q(rpaVar);
                I4.o(true);
                rpa rpaVar2 = new rpa(activity, 2);
                rpaVar2.b = 0.65f;
                rpaVar2.c = 1.0f;
                rpaVar2.c(jebVar.s.p);
                rpaVar2.h = new vcb(jebVar, (byte) 21);
                I4.q(rpaVar2);
                I4.p = new tcb(jebVar, b3);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(gl.M(46.0f), -gl.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
