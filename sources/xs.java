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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xs(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        ov1 ov1Var;
        final jja jjaVar = (jja) this.b;
        ij3 ij3Var = jjaVar.k1;
        boolean z = jjaVar.Y1;
        Activity activity = jjaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(jjaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (jjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jjaVar.H0);
            if (z) {
                cub.h(etb.Wg, jjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new sia(jjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new dia(jjaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, jjaVar.H0, jjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, vxe.o(-1, 48));
            a8Var.j(ue6.M0(2131745049, null), 0, null);
            jjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, jjaVar.H0, jjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, vxe.o(-1, 48));
            a8Var2.j(ue6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!jjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: gia
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    jja jjaVar2 = jjaVar;
                    switch (b4) {
                        case 0:
                            jjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!jjaVar2.z2);
                            break;
                        default:
                            jjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!jjaVar2.z2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: gia
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    jja jjaVar2 = jjaVar;
                    switch (b4) {
                        case 0:
                            jjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!jjaVar2.z2);
                            break;
                        default:
                            jjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!jjaVar2.z2);
                            break;
                    }
                }
            });
            jja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, etb.I5, jjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, vxe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jjaVar.H0);
        if (z) {
            cub.h(etb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new sia(jjaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new dia(jjaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, jjaVar.H0, jjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            a8Var3.setIconColor(etb.v0(etb.H6, jjaVar.H0));
        }
        a8Var3.j(ue6.M0(2131745301, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, vxe.o(-1, 48));
        a8Var3.setOnClickListener(new cia(jjaVar, b3));
        a8 a8Var4 = new a8(0, jjaVar.H0, jjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            a8Var4.setIconColor(etb.v0(etb.H6, jjaVar.H0));
        }
        a8Var4.j(ue6.M0(2131745319, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, vxe.o(-1, 48));
        a8Var4.setOnClickListener(new cia(jjaVar, b4));
        jja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, etb.I5, jjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, vxe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        jjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        jjaVar.A2.setOutsideTouchable(true);
        jjaVar.A2.setClippingEnabled(true);
        jjaVar.A2.setInputMethodMode(2);
        jjaVar.A2.setSoftInputMode(0);
        jjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = wja.a;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
        jjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        ij3Var.getLocationInWindow(iArr);
        jjaVar.A2.showAtLocation(ij3Var, 51, gl.M(8.0f) + ((ij3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!jjaVar.d || (ov1Var = jjaVar.W1) == null || ov1Var.m1.getMeasuredHeight() <= gl.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f) : ij3Var.getMeasuredHeight() + iArr[1]);
        jjaVar.A2.b();
        try {
            ij3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0438, code lost:
    
        if (((kr6) r8).g == null) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0444, code lost:
    
        if (r12.b() != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0456, code lost:
    
        if (r11.isEmpty() != false) goto L204;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x048d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04bc  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        WebBackForwardList webBackForwardList;
        boolean z;
        boolean z2;
        byte b;
        TLRPC.User X1;
        boolean b2;
        boolean z3;
        boolean z4;
        hx5 I;
        rh8 rh8Var;
        boolean lambda$show$8;
        byte b3 = this.a;
        byte b4 = 16;
        Object obj = this.b;
        byte b5 = 1;
        ?? r3 = 0;
        switch (b3) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    rw rwVar = oVar.L;
                    hx5 I2 = hx5.I(rwVar != null ? rwVar.c : oVar.g0, null, view);
                    int w0 = wja.s0 ? etb.w0(null, etb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = wja.s0 ? etb.w0(null, etb.G6, false) : gl.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = etb.p1(0.65f, w02);
                    yv0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r3, itemAtIndex.getTitle(), new zs(currentIndex, i, webView, (byte) r3), r3);
                                a8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.j(itemAtIndex.getTitle(), 0, new wt(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(w02);
                                    B.setSubtextColor(p1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                                r3 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof yv) {
                            yv yvVar = (yv) obj2;
                            final byte b6 = 0;
                            I2.b(0, yvVar.b(), new Runnable() { // from class: at
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b7) {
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
                                B2.setSubtext(yvVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(yvVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = yvVar.F;
                                }
                                B2.j(yvVar.b(), 0, new wt(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(w02);
                                B2.setSubtextColor(p1);
                                B2.d(w02, w02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b7 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: at
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b7;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b72) {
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
                                w69 w69Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                w69Var.getLayoutParams().width = gl.M(24.0f);
                                w69Var.setScaleX(1.45f);
                                w69Var.setScaleY(1.45f);
                                B3.d(w02, w02);
                            }
                        }
                    }
                    I2.Z(etb.K(gl.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(w0);
                    if (I2.A() > 0) {
                        oVar.j(new bt(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                u81 u81Var = (u81) obj;
                x81 x81Var = u81Var.y;
                if (u81Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < u81Var.d; i4++) {
                        v81 v81Var = (v81) u81Var.n.get(i4, null);
                        if (v81Var != null) {
                            if (i3 == -1) {
                                i3 = v81Var.h;
                            }
                            i2 = v81Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        x81Var.H = true;
                        x81Var.Q = i3;
                        x81Var.R = i2;
                        x81Var.C0();
                        x81Var.t0();
                    }
                }
                return false;
            case 2:
                at1 at1Var = (at1) obj;
                ov1 ov1Var = at1Var.c;
                if (gl.P1() || (ov1Var.j8() && !rgc.v(ov1Var.f))) {
                    return false;
                }
                at1Var.b = at1Var.a;
                ov1Var.xa(true);
                return true;
            case 3:
                ((z43) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                v7 v7Var = fragmentContextView.I;
                int i5 = etb.G8;
                cub.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof ov1;
                v7Var2.G.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.G.I(etb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new vhc() { // from class: mr4
                    @Override // vhc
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
                fg7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                y16 y16Var = (y16) obj;
                int i6 = y16Var.F1;
                if (y16Var.I1 == null) {
                    return true;
                }
                kb8 e = kb8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = kb8.e(i6).k;
                for (int i7 = 0; i7 < y16Var.I1.getItemsCount(); i7++) {
                    View childAt = y16Var.I1.M.getChildAt(i7);
                    if (childAt instanceof w16) {
                        g11 g11Var = (g11) g11.c.get(i7);
                        ((w16) childAt).a(z5 ? g11Var.l() : g11Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                m18 m18Var = (m18) obj;
                int i8 = m18Var.v1;
                if (m18Var.y1 == null) {
                    return true;
                }
                kb8 e2 = kb8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = kb8.e(i8).k;
                for (int i9 = 0; i9 < m18Var.y1.getItemsCount(); i9++) {
                    View childAt2 = m18Var.y1.M.getChildAt(i9);
                    if (childAt2 instanceof k18) {
                        g11 g11Var2 = (g11) g11.c.get(i9);
                        ((k18) childAt2).a(z6 ? g11Var2.l() : g11Var2.d(), z6, true);
                    }
                }
                return true;
            case 7:
                o38 o38Var = (o38) obj;
                o38Var.r.setText("");
                o38Var.s.b(true);
                Drawable drawable = o38Var.a;
                if (drawable instanceof tk7) {
                    ((tk7) drawable).w();
                }
                return true;
            case 8:
                gc8 gc8Var = (gc8) obj;
                ov1 ov1Var2 = gc8Var.I;
                if (ov1Var2 != null && gc8Var.J != 1) {
                    TLRPC.User i10 = ov1Var2.i();
                    if (gc8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(gc8Var.getParentActivity(), null);
                        gc8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        gc8Var.M.setOnTouchListener(new by1(gc8Var));
                        byte b8 = 2;
                        gc8Var.M.setDispatchKeyEventListener(new cc8(gc8Var, b8));
                        gc8Var.M.setShownFromBottom(false);
                        gc8Var.N = new a8[2];
                        int i11 = 0;
                        while (i11 < b8) {
                            if ((i11 != 0 || ov1Var2.M4()) && (i11 != 1 || !rgc.D(i10))) {
                                gc8Var.N[i11] = new a8(gc8Var.getParentActivity(), i11 == 0, i11 == 1);
                                a8[] a8VarArr = gc8Var.N;
                                if (i11 != 0) {
                                    a8VarArr[i11].j(ue6.M0(2131745301, null), R.drawable.input_notify_off, null);
                                } else if (rgc.D(i10)) {
                                    a8VarArr[i11].j(ue6.M0(2131745232, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr[i11].j(ue6.M0(2131745577, null), R.drawable.msg_calendar2, null);
                                }
                                gc8Var.N[i11].setMinimumWidth(gl.M(196.0f));
                                gc8Var.M.a(gc8Var.N[i11], vxe.o(-1, 48));
                                gc8Var.N[i11].setOnClickListener(new w0(gc8Var, i11, (byte) 15));
                            }
                            i11++;
                            b8 = 2;
                        }
                        gc8Var.M.setupRadialSelectors(etb.w0(null, etb.I5, false));
                        m8 m8Var = new m8(gc8Var.M, -2, -2);
                        gc8Var.L = m8Var;
                        m8Var.b = false;
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        gc8Var.L.setOutsideTouchable(true);
                        gc8Var.L.setClippingEnabled(true);
                        gc8Var.L.setInputMethodMode(2);
                        gc8Var.L.setSoftInputMode(0);
                        gc8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    gc8Var.M.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    gc8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    gc8Var.L.showAtLocation(view, 51, gl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - gc8Var.M.getMeasuredWidth()), (iArr[1] - gc8Var.M.getMeasuredHeight()) - gl.M(2.0f));
                    gc8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                ud8 ud8Var = (ud8) obj;
                ov1 ov1Var3 = ud8Var.V;
                if (ov1Var3 != null && ud8Var.I != 1) {
                    TLRPC.User i12 = ov1Var3.i();
                    if (ud8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ud8Var.getParentActivity(), null);
                        ud8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        ud8Var.o0.setOnTouchListener(new by1(ud8Var));
                        ud8Var.o0.setDispatchKeyEventListener(new nd8(ud8Var, (byte) 4));
                        ud8Var.o0.setShownFromBottom(false);
                        ud8Var.p0 = new a8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || ov1Var3.M4()) && !(i13 == 1 && rgc.D(i12))) {
                                ud8Var.p0[i13] = new a8(ud8Var.getParentActivity(), i13 == 0, i13 == 1);
                                a8[] a8VarArr2 = ud8Var.p0;
                                if (i13 != 0) {
                                    a8VarArr2[i13].j(ue6.M0(2131745301, null), R.drawable.input_notify_off, null);
                                } else if (rgc.D(i12)) {
                                    a8VarArr2[i13].j(ue6.M0(2131745232, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr2[i13].j(ue6.M0(2131745577, null), R.drawable.msg_calendar2, null);
                                }
                                ud8Var.p0[i13].setMinimumWidth(gl.M(196.0f));
                                ud8Var.o0.a(ud8Var.p0[i13], vxe.o(-1, 48));
                                b = b4;
                                ud8Var.p0[i13].setOnClickListener(new w0(ud8Var, i13, b));
                            } else {
                                b = b4;
                            }
                            i13++;
                            b4 = b;
                        }
                        ud8Var.o0.setupRadialSelectors(etb.w0(null, ud8Var.x0, false));
                        m8 m8Var2 = new m8(ud8Var.o0, -2, -2);
                        ud8Var.n0 = m8Var2;
                        m8Var2.b = false;
                        m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        ud8Var.n0.setOutsideTouchable(true);
                        ud8Var.n0.setClippingEnabled(true);
                        ud8Var.n0.setInputMethodMode(2);
                        ud8Var.n0.setSoftInputMode(0);
                        ud8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    ud8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    ud8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    ud8Var.n0.showAtLocation(view, 51, gl.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - ud8Var.o0.getMeasuredWidth()), (iArr2[1] - ud8Var.o0.getMeasuredHeight()) - gl.M(2.0f));
                    ud8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                rh8 rh8Var2 = photoViewer.d;
                if ((rh8Var2 == null || rh8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    ov1 ov1Var4 = photoViewer.k4;
                    if ((ov1Var4 == null || !ov1Var4.W7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        ov1 ov1Var5 = photoViewer.k4;
                        if (ov1Var5 != null) {
                            X1 = ov1Var5.i();
                            b2 = photoViewer.k4.M4();
                        } else {
                            rh8 rh8Var3 = photoViewer.d;
                            if (rh8Var3 != null) {
                                long a = rh8Var3.a();
                                X1 = a != 0 ? fg7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        rh8 rh8Var4 = photoViewer.d;
                        boolean z8 = rh8Var4 != null && rh8Var4.o();
                        rh8 rh8Var5 = photoViewer.d;
                        boolean z9 = rh8Var5 != null && rh8Var5.q();
                        boolean D = rgc.D(X1);
                        rh8 rh8Var6 = photoViewer.d;
                        if (rh8Var6 != null && rh8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof rr6) {
                                    if (((rr6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof vr6) && ((vr6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    bg8 bg8Var = photoViewer.V1;
                                    if ((!bg8Var.U0 || bg8Var.b1 <= 0) && ((rh8Var = photoViewer.d) == null || rh8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            kh8 kh8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof kr6) {
                                                            break;
                                                        }
                                                        if (kh8Var != null) {
                                                            jr6 jr6Var = kh8Var.c;
                                                            if (jr6Var != null) {
                                                                break;
                                                            }
                                                            if (kh8Var.d == null) {
                                                                if (kh8Var.a == null) {
                                                                    ArrayList arrayList2 = kh8Var.e;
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
                                        rh8 rh8Var7 = photoViewer.d;
                                        HashMap u = rh8Var7 != null ? rh8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof kr6) || !((kr6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b2 && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        rh8 rh8Var8 = photoViewer.d;
                                        boolean z12 = rh8Var8 == null && rh8Var8.G() > 1;
                                        I = hx5.I(photoViewer.f0, new d73(), view);
                                        I.l(R.drawable.msg_sendfile, ue6.M0(z12 ? 2131745353 : 2131745354, null), new je8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, ue6.M0(2131745352, null), new je8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, ue6.M0(2131745986, null), new ze8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, ue6.M0(D ? 2131745232 : 2131745577, null), new ze8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, ue6.M0(2131745301, null), new ze8(photoViewer, (byte) 2), z11);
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
                                rh8 rh8Var82 = photoViewer.d;
                                if (rh8Var82 == null) {
                                }
                                I = hx5.I(photoViewer.f0, new d73(), view);
                                I.l(R.drawable.msg_sendfile, ue6.M0(z12 ? 2131745353 : 2131745354, null), new je8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, ue6.M0(2131745352, null), new je8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, ue6.M0(2131745986, null), new ze8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, ue6.M0(D ? 2131745232 : 2131745577, null), new ze8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, ue6.M0(2131745301, null), new ze8(photoViewer, (byte) 2), z11);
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
                        rh8 rh8Var822 = photoViewer.d;
                        if (rh8Var822 == null) {
                        }
                        I = hx5.I(photoViewer.f0, new d73(), view);
                        I.l(R.drawable.msg_sendfile, ue6.M0(z12 ? 2131745353 : 2131745354, null), new je8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, ue6.M0(2131745352, null), new je8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, ue6.M0(2131745986, null), new ze8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, ue6.M0(D ? 2131745232 : 2131745577, null), new ze8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, ue6.M0(2131745301, null), new ze8(photoViewer, (byte) 2), z11);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.a3(false);
                }
                return false;
            case 12:
                return ((xk9) obj).length() != 0;
            case 13:
                return ((rl9) obj).p0(view);
            case 14:
                w82 w82Var = ((s82) obj).a;
                nn9 nn9Var = w82Var.L;
                atb atbVar = w82Var.c;
                j22 j22Var = w82Var.d;
                in9 in9Var = w82Var.K;
                int i16 = w82Var.J;
                if (!dgc.h(i16).p()) {
                    new op8(j22Var.k1, w82Var.getContext(), w82Var.J, 43, true).show();
                    return true;
                }
                if (in9Var.m3() && !in9Var.o3()) {
                    if (in9Var.O3()) {
                        ArrayList<TL_iv.PageBlock> b32 = in9Var.b3();
                        if (!b32.isEmpty()) {
                            e eVar2 = j22Var.k1;
                            ov1 ov1Var6 = eVar2 instanceof ov1 ? (ov1) eVar2 : null;
                            z97 z97Var = w82Var.l0;
                            if (z97Var != null) {
                                z97Var.f(false);
                                w82Var.l0 = null;
                            }
                            z97 z97Var2 = new z97(w82Var.getContext(), atbVar);
                            w82Var.l0 = z97Var2;
                            z97Var2.setOnDismissListener(new o1(w82Var, (byte) 17));
                            long k0 = j22Var.k0();
                            z77 z77Var = ov1Var6 != null ? ov1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = fg7.s1(i16).y1(k0);
                            ov1 ov1Var7 = ov1Var6;
                            tL_message.from_id = fg7.s1(i16).y1(dgc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = b32;
                            richMessage.photos = in9Var.D2();
                            tL_message.rich_message.documents = in9Var.A2();
                            if (z77Var != null && !z77Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = z77Var.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            z77 z77Var2 = new z77(i16, tL_message, false, false);
                            if (z77Var != null && !z77Var.p) {
                                z77Var2.C = z77Var;
                            }
                            z77Var2.B0 = true;
                            z77Var2.W2 = Boolean.TRUE;
                            z77Var2.n0(null);
                            z77Var2.w1 = true;
                            w82Var.l0.r(nf4.u(z77Var2));
                            pz1 sendButton = nn9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            pz1 s = w82Var.l0.s(sendButton, true, new f91(w82Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new ql9(etb.b0(gl.M(22.0f), etb.v0(etb.Fi, atbVar))));
                                z97 z97Var3 = w82Var.l0;
                                int M = gl.M(44.0f);
                                z97Var3.p0 = true;
                                z97Var3.Y = M;
                            }
                            hx5 I3 = hx5.I(w82Var, atbVar, sendButton);
                            boolean z13 = ov1Var7 != null && rgc.D(ov1Var7.i());
                            if (ov1Var7 != null && ov1Var7.M4()) {
                                I3.b(R.drawable.msg_calendar2, ue6.M0(z13 ? 2131745232 : 2131745577, null), new ht((Object) w82Var, k0, (byte) 8), false);
                                if (!z13 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, ue6.M0(2131745304, null), new m82(w82Var, r3 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, ue6.M0(2131745301, null), new m82(w82Var, (byte) 1), false);
                            }
                            I3.b0();
                            w82Var.l0.q(I3);
                            w82Var.l0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (nn9Var != null) {
                        nn9Var.setSendEnabled(in9Var.O3());
                    }
                }
                return false;
            case 15:
                i6a i6aVar = (i6a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, i6aVar.getContext());
                String M0 = ue6.M0(2131752027, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131752028, null);
                alertDialog$Builder.j(ue6.M0(2131752058, null), new m4a(i6aVar));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                hdVar.Q0 = false;
                alertDialog$Builder.i(new te8(i6aVar, (byte) 7));
                alertDialog$Builder.o();
                i6aVar.w(1.0f);
                try {
                    i6aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                koa koaVar = (koa) obj;
                if (koaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                hoa hoaVar = koaVar.d;
                int i17 = koaVar.c[intValue];
                z77 z77Var3 = koaVar.b[intValue];
                eo3 eo3Var = (eo3) hoaVar;
                zi4 zi4Var = ((xi4) eo3Var.b).d;
                if (!zi4Var.p0.j0()) {
                    zi4Var.f(z77Var3, koaVar, intValue);
                    return true;
                }
                zi4 zi4Var2 = ((xi4) eo3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
                zi4Var2.e(i17, koaVar, z77Var3, intValue);
                return true;
            case 18:
                vgb vgbVar = (vgb) obj;
                Activity activity = vgbVar.b;
                agb agbVar = vgbVar.C0;
                if (agbVar == null || !agbVar.isFrontface()) {
                    return false;
                }
                vgbVar.n();
                vgbVar.F0.setSelected(true);
                vgbVar.s.e(0.85f, 240L, null);
                hx5 I4 = hx5.I(vgbVar.r, vgbVar.a, vgbVar.F0);
                esa esaVar = new esa(activity, 1);
                esaVar.c(vgbVar.s.o);
                esaVar.h = new gfb(vgbVar, r3 == true ? (byte) 1 : (byte) 0);
                I4.q(esaVar);
                I4.o(true);
                esa esaVar2 = new esa(activity, 2);
                esaVar2.b = 0.65f;
                esaVar2.c = 1.0f;
                esaVar2.c(vgbVar.s.p);
                esaVar2.h = new gfb(vgbVar, b5);
                I4.q(esaVar2);
                I4.p = new efb(vgbVar, b5);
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
