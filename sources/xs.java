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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        final ija ijaVar = (ija) this.b;
        ij3 ij3Var = ijaVar.k1;
        boolean z = ijaVar.Y1;
        Activity activity = ijaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(ijaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (ijaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ijaVar.H0);
            if (z) {
                aub.h(ctb.Wg, ijaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ria(ijaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new cia(ijaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, ijaVar.H0, ijaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, uxe.o(-1, 48));
            a8Var.j(ve6.M0(2131745051, null), 0, null);
            ijaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, ijaVar.H0, ijaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, uxe.o(-1, 48));
            a8Var2.j(ve6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!ijaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: fia
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    ija ijaVar2 = ijaVar;
                    switch (b4) {
                        case 0:
                            ijaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!ijaVar2.z2);
                            break;
                        default:
                            ijaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!ijaVar2.z2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: fia
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    ija ijaVar2 = ijaVar;
                    switch (b4) {
                        case 0:
                            ijaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!ijaVar2.z2);
                            break;
                        default:
                            ijaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!ijaVar2.z2);
                            break;
                    }
                }
            });
            ija.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, ctb.I5, ijaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, uxe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ijaVar.H0);
        if (z) {
            aub.h(ctb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ria(ijaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new cia(ijaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, ijaVar.H0, ijaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            a8Var3.setIconColor(ctb.v0(ctb.H6, ijaVar.H0));
        }
        a8Var3.j(ve6.M0(2131745303, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, uxe.o(-1, 48));
        a8Var3.setOnClickListener(new bia(ijaVar, b3));
        a8 a8Var4 = new a8(0, ijaVar.H0, ijaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            a8Var4.setIconColor(ctb.v0(ctb.H6, ijaVar.H0));
        }
        a8Var4.j(ve6.M0(2131745321, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, uxe.o(-1, 48));
        a8Var4.setOnClickListener(new bia(ijaVar, b4));
        ija.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, ctb.I5, ijaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, uxe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        ijaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        ijaVar.A2.setOutsideTouchable(true);
        ijaVar.A2.setClippingEnabled(true);
        ijaVar.A2.setInputMethodMode(2);
        ijaVar.A2.setSoftInputMode(0);
        ijaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = vja.a;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
        ijaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        ij3Var.getLocationInWindow(iArr);
        ijaVar.A2.showAtLocation(ij3Var, 51, gl.M(8.0f) + ((ij3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!ijaVar.d || (ov1Var = ijaVar.W1) == null || ov1Var.m1.getMeasuredHeight() <= gl.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f) : ij3Var.getMeasuredHeight() + iArr[1]);
        ijaVar.A2.b();
        try {
            ij3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0436, code lost:
    
        if (((lr6) r9).g == null) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0442, code lost:
    
        if (r12.b() != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0454, code lost:
    
        if (r11.isEmpty() != false) goto L204;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0494 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04ba  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r4v8 */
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
        ix5 I;
        qh8 qh8Var;
        boolean lambda$show$8;
        byte b2 = this.a;
        Object obj = this.b;
        byte b3 = 1;
        ?? r4 = 0;
        switch (b2) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    rw rwVar = oVar.L;
                    ix5 I2 = ix5.I(rwVar != null ? rwVar.c : oVar.g0, null, view);
                    int w0 = vja.s0 ? ctb.w0(null, ctb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = vja.s0 ? ctb.w0(null, ctb.G6, false) : gl.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = ctb.p1(0.65f, w02);
                    yv0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r4, itemAtIndex.getTitle(), new zs(currentIndex, i, webView, (byte) r4), r4);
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
                                r4 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof yv) {
                            yv yvVar = (yv) obj2;
                            final byte b4 = 0;
                            I2.b(0, yvVar.b(), new Runnable() { // from class: at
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
                            final byte b5 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: at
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
                                u69 u69Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                u69Var.getLayoutParams().width = gl.M(24.0f);
                                u69Var.setScaleX(1.45f);
                                u69Var.setScaleY(1.45f);
                                B3.d(w02, w02);
                            }
                        }
                    }
                    I2.Z(ctb.K(gl.M(40.0f), oVar.i0.getBackgroundColor()));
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
                        x81Var.B0();
                        x81Var.s0();
                    }
                }
                return false;
            case 2:
                at1 at1Var = (at1) obj;
                ov1 ov1Var = at1Var.c;
                if (gl.P1() || (ov1Var.i8() && !ogc.v(ov1Var.f))) {
                    return false;
                }
                at1Var.b = at1Var.a;
                ov1Var.wa(true);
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
                int i5 = ctb.G8;
                aub.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof ov1;
                v7Var2.G.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.G.I(ctb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new shc() { // from class: nr4
                    @Override // shc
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
                z16 z16Var = (z16) obj;
                int i6 = z16Var.F1;
                if (z16Var.I1 == null) {
                    return true;
                }
                jb8 e = jb8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = jb8.e(i6).k;
                for (int i7 = 0; i7 < z16Var.I1.getItemsCount(); i7++) {
                    View childAt = z16Var.I1.M.getChildAt(i7);
                    if (childAt instanceof x16) {
                        g11 g11Var = (g11) g11.c.get(i7);
                        ((x16) childAt).a(z5 ? g11Var.l() : g11Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                l18 l18Var = (l18) obj;
                int i8 = l18Var.v1;
                if (l18Var.y1 == null) {
                    return true;
                }
                jb8 e2 = jb8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = jb8.e(i8).k;
                for (int i9 = 0; i9 < l18Var.y1.getItemsCount(); i9++) {
                    View childAt2 = l18Var.y1.M.getChildAt(i9);
                    if (childAt2 instanceof j18) {
                        g11 g11Var2 = (g11) g11.c.get(i9);
                        ((j18) childAt2).a(z6 ? g11Var2.l() : g11Var2.d(), z6, true);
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
                fc8 fc8Var = (fc8) obj;
                ov1 ov1Var2 = fc8Var.I;
                if (ov1Var2 != null && fc8Var.J != 1) {
                    TLRPC.User i10 = ov1Var2.i();
                    if (fc8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(fc8Var.getParentActivity(), null);
                        fc8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        fc8Var.M.setOnTouchListener(new by1(fc8Var));
                        byte b6 = 2;
                        fc8Var.M.setDispatchKeyEventListener(new bc8(fc8Var, b6));
                        fc8Var.M.setShownFromBottom(false);
                        fc8Var.N = new a8[2];
                        int i11 = 0;
                        while (i11 < b6) {
                            if ((i11 != 0 || ov1Var2.L4()) && (i11 != 1 || !ogc.D(i10))) {
                                fc8Var.N[i11] = new a8(fc8Var.getParentActivity(), i11 == 0, i11 == 1);
                                a8[] a8VarArr = fc8Var.N;
                                if (i11 != 0) {
                                    a8VarArr[i11].j(ve6.M0(2131745303, null), R.drawable.input_notify_off, null);
                                } else if (ogc.D(i10)) {
                                    a8VarArr[i11].j(ve6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr[i11].j(ve6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                                }
                                fc8Var.N[i11].setMinimumWidth(gl.M(196.0f));
                                fc8Var.M.a(fc8Var.N[i11], uxe.o(-1, 48));
                                fc8Var.N[i11].setOnClickListener(new w0(fc8Var, i11, (byte) 14));
                            }
                            i11++;
                            b6 = 2;
                        }
                        fc8Var.M.setupRadialSelectors(ctb.w0(null, ctb.I5, false));
                        m8 m8Var = new m8(fc8Var.M, -2, -2);
                        fc8Var.L = m8Var;
                        m8Var.b = false;
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        fc8Var.L.setOutsideTouchable(true);
                        fc8Var.L.setClippingEnabled(true);
                        fc8Var.L.setInputMethodMode(2);
                        fc8Var.L.setSoftInputMode(0);
                        fc8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    fc8Var.M.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    fc8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    fc8Var.L.showAtLocation(view, 51, gl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - fc8Var.M.getMeasuredWidth()), (iArr[1] - fc8Var.M.getMeasuredHeight()) - gl.M(2.0f));
                    fc8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                td8 td8Var = (td8) obj;
                ov1 ov1Var3 = td8Var.V;
                if (ov1Var3 != null && td8Var.I != 1) {
                    TLRPC.User i12 = ov1Var3.i();
                    if (td8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(td8Var.getParentActivity(), null);
                        td8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        td8Var.o0.setOnTouchListener(new by1(td8Var));
                        td8Var.o0.setDispatchKeyEventListener(new md8(td8Var, (byte) 4));
                        td8Var.o0.setShownFromBottom(false);
                        td8Var.p0 = new a8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || ov1Var3.L4()) && (i13 != 1 || !ogc.D(i12))) {
                                td8Var.p0[i13] = new a8(td8Var.getParentActivity(), i13 == 0, i13 == 1);
                                a8[] a8VarArr2 = td8Var.p0;
                                if (i13 != 0) {
                                    a8VarArr2[i13].j(ve6.M0(2131745303, null), R.drawable.input_notify_off, null);
                                } else if (ogc.D(i12)) {
                                    a8VarArr2[i13].j(ve6.M0(2131745234, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr2[i13].j(ve6.M0(2131745579, null), R.drawable.msg_calendar2, null);
                                }
                                td8Var.p0[i13].setMinimumWidth(gl.M(196.0f));
                                td8Var.o0.a(td8Var.p0[i13], uxe.o(-1, 48));
                                td8Var.p0[i13].setOnClickListener(new w0(td8Var, i13, (byte) 15));
                            }
                            i13++;
                        }
                        td8Var.o0.setupRadialSelectors(ctb.w0(null, td8Var.x0, false));
                        m8 m8Var2 = new m8(td8Var.o0, -2, -2);
                        td8Var.n0 = m8Var2;
                        m8Var2.b = false;
                        m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        td8Var.n0.setOutsideTouchable(true);
                        td8Var.n0.setClippingEnabled(true);
                        td8Var.n0.setInputMethodMode(2);
                        td8Var.n0.setSoftInputMode(0);
                        td8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    td8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    td8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    td8Var.n0.showAtLocation(view, 51, gl.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - td8Var.o0.getMeasuredWidth()), (iArr2[1] - td8Var.o0.getMeasuredHeight()) - gl.M(2.0f));
                    td8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                qh8 qh8Var2 = photoViewer.d;
                if ((qh8Var2 == null || qh8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    ov1 ov1Var4 = photoViewer.k4;
                    if ((ov1Var4 == null || !ov1Var4.V7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        ov1 ov1Var5 = photoViewer.k4;
                        if (ov1Var5 != null) {
                            X1 = ov1Var5.i();
                            b = photoViewer.k4.L4();
                        } else {
                            qh8 qh8Var3 = photoViewer.d;
                            if (qh8Var3 != null) {
                                long a = qh8Var3.a();
                                X1 = a != 0 ? fg7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b = photoViewer.d.b();
                            }
                        }
                        qh8 qh8Var4 = photoViewer.d;
                        boolean z8 = qh8Var4 != null && qh8Var4.o();
                        qh8 qh8Var5 = photoViewer.d;
                        boolean z9 = qh8Var5 != null && qh8Var5.q();
                        boolean D = ogc.D(X1);
                        qh8 qh8Var6 = photoViewer.d;
                        if (qh8Var6 != null && qh8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof sr6) {
                                    if (((sr6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof wr6) && ((wr6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    ag8 ag8Var = photoViewer.V1;
                                    if ((!ag8Var.U0 || ag8Var.b1 <= 0) && ((qh8Var = photoViewer.d) == null || qh8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            jh8 jh8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof lr6) {
                                                            break;
                                                        }
                                                        if (jh8Var != null) {
                                                            kr6 kr6Var = jh8Var.c;
                                                            if (kr6Var != null) {
                                                                break;
                                                            }
                                                            if (jh8Var.d == null) {
                                                                if (jh8Var.a == null) {
                                                                    ArrayList arrayList2 = jh8Var.e;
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
                                        qh8 qh8Var7 = photoViewer.d;
                                        HashMap u = qh8Var7 != null ? qh8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof lr6) || !((lr6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        qh8 qh8Var8 = photoViewer.d;
                                        boolean z12 = qh8Var8 == null && qh8Var8.G() > 1;
                                        I = ix5.I(photoViewer.f0, new d73(), view);
                                        I.l(R.drawable.msg_sendfile, ve6.M0(z12 ? 2131745355 : 2131745356, null), new ie8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, ve6.M0(2131745354, null), new ie8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, ve6.M0(2131745988, null), new ye8(photoViewer, r4 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, ve6.M0(D ? 2131745234 : 2131745579, null), new ye8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, ve6.M0(2131745303, null), new ye8(photoViewer, (byte) 2), z11);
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
                                qh8 qh8Var82 = photoViewer.d;
                                if (qh8Var82 == null) {
                                }
                                I = ix5.I(photoViewer.f0, new d73(), view);
                                I.l(R.drawable.msg_sendfile, ve6.M0(z12 ? 2131745355 : 2131745356, null), new ie8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, ve6.M0(2131745354, null), new ie8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, ve6.M0(2131745988, null), new ye8(photoViewer, r4 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, ve6.M0(D ? 2131745234 : 2131745579, null), new ye8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, ve6.M0(2131745303, null), new ye8(photoViewer, (byte) 2), z11);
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
                        qh8 qh8Var822 = photoViewer.d;
                        if (qh8Var822 == null) {
                        }
                        I = ix5.I(photoViewer.f0, new d73(), view);
                        I.l(R.drawable.msg_sendfile, ve6.M0(z12 ? 2131745355 : 2131745356, null), new ie8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, ve6.M0(2131745354, null), new ie8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, ve6.M0(2131745988, null), new ye8(photoViewer, r4 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, ve6.M0(D ? 2131745234 : 2131745579, null), new ye8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, ve6.M0(2131745303, null), new ye8(photoViewer, (byte) 2), z11);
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
                return ((wk9) obj).length() != 0;
            case 13:
                return ((ql9) obj).o0(view);
            case 14:
                w82 w82Var = ((s82) obj).a;
                mn9 mn9Var = w82Var.L;
                ysb ysbVar = w82Var.c;
                j22 j22Var = w82Var.d;
                hn9 hn9Var = w82Var.K;
                int i16 = w82Var.J;
                if (!bgc.h(i16).p()) {
                    new np8(j22Var.k1, w82Var.getContext(), w82Var.J, 43, true).show();
                    return true;
                }
                if (hn9Var.m3() && !hn9Var.o3()) {
                    if (hn9Var.O3()) {
                        ArrayList<TL_iv.PageBlock> b32 = hn9Var.b3();
                        if (!b32.isEmpty()) {
                            e eVar2 = j22Var.k1;
                            ov1 ov1Var6 = eVar2 instanceof ov1 ? (ov1) eVar2 : null;
                            aa7 aa7Var = w82Var.l0;
                            if (aa7Var != null) {
                                aa7Var.f(false);
                                w82Var.l0 = null;
                            }
                            aa7 aa7Var2 = new aa7(w82Var.getContext(), ysbVar);
                            w82Var.l0 = aa7Var2;
                            aa7Var2.setOnDismissListener(new o1(w82Var, (byte) 17));
                            long k0 = j22Var.k0();
                            a87 a87Var = ov1Var6 != null ? ov1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = fg7.s1(i16).y1(k0);
                            ov1 ov1Var7 = ov1Var6;
                            tL_message.from_id = fg7.s1(i16).y1(bgc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = b32;
                            richMessage.photos = hn9Var.D2();
                            tL_message.rich_message.documents = hn9Var.A2();
                            if (a87Var != null && !a87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = a87Var.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            a87 a87Var2 = new a87(i16, tL_message, false, false);
                            if (a87Var != null && !a87Var.p) {
                                a87Var2.C = a87Var;
                            }
                            a87Var2.B0 = true;
                            a87Var2.W2 = Boolean.TRUE;
                            a87Var2.n0(null);
                            a87Var2.w1 = true;
                            w82Var.l0.r(of4.u(a87Var2));
                            pz1 sendButton = mn9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            pz1 s = w82Var.l0.s(sendButton, true, new f91(w82Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new pl9(ctb.b0(gl.M(22.0f), ctb.v0(ctb.Fi, ysbVar))));
                                aa7 aa7Var3 = w82Var.l0;
                                int M = gl.M(44.0f);
                                aa7Var3.p0 = true;
                                aa7Var3.Y = M;
                            }
                            ix5 I3 = ix5.I(w82Var, ysbVar, sendButton);
                            boolean z13 = ov1Var7 != null && ogc.D(ov1Var7.i());
                            if (ov1Var7 != null && ov1Var7.L4()) {
                                I3.b(R.drawable.msg_calendar2, ve6.M0(z13 ? 2131745234 : 2131745579, null), new ht((Object) w82Var, k0, (byte) 8), false);
                                if (!z13 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, ve6.M0(2131745306, null), new m82(w82Var, r4 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, ve6.M0(2131745303, null), new m82(w82Var, (byte) 1), false);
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
                    } else if (mn9Var != null) {
                        mn9Var.setSendEnabled(hn9Var.O3());
                    }
                }
                return false;
            case 15:
                h6a h6aVar = (h6a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, h6aVar.getContext());
                String M0 = ve6.M0(2131752027, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131752028, null);
                alertDialog$Builder.j(ve6.M0(2131752058, null), new l4a(h6aVar));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                hdVar.Q0 = false;
                alertDialog$Builder.i(new se8(h6aVar, (byte) 7));
                alertDialog$Builder.o();
                h6aVar.w(1.0f);
                try {
                    h6aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                joa joaVar = (joa) obj;
                if (joaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                goa goaVar = joaVar.d;
                int i17 = joaVar.c[intValue];
                a87 a87Var3 = joaVar.b[intValue];
                fo3 fo3Var = (fo3) goaVar;
                aj4 aj4Var = ((yi4) fo3Var.b).d;
                if (!aj4Var.p0.j0()) {
                    aj4Var.f(a87Var3, joaVar, intValue);
                    return true;
                }
                aj4 aj4Var2 = ((yi4) fo3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = aj4.t0;
                aj4Var2.e(i17, joaVar, a87Var3, intValue);
                return true;
            case 18:
                ugb ugbVar = (ugb) obj;
                Activity activity = ugbVar.b;
                zfb zfbVar = ugbVar.C0;
                if (zfbVar == null || !zfbVar.isFrontface()) {
                    return false;
                }
                ugbVar.n();
                ugbVar.F0.setSelected(true);
                ugbVar.s.e(0.85f, 240L, null);
                ix5 I4 = ix5.I(ugbVar.r, ugbVar.a, ugbVar.F0);
                dsa dsaVar = new dsa(activity, 1);
                dsaVar.c(ugbVar.s.o);
                dsaVar.h = new efb(ugbVar, r4 == true ? (byte) 1 : (byte) 0);
                I4.q(dsaVar);
                I4.o(true);
                dsa dsaVar2 = new dsa(activity, 2);
                dsaVar2.b = 0.65f;
                dsaVar2.c = 1.0f;
                dsaVar2.c(ugbVar.s.p);
                dsaVar2.h = new efb(ugbVar, b3);
                I4.q(dsaVar2);
                I4.p = new dfb(ugbVar, b3);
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
