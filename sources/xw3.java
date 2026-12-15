// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class xw3 extends EditTextBoldCursor implements hq4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String N1;
    public StaticLayout O1;
    public tub P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public vw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final yxb a2;
    public int b2;
    public de c2;
    public boolean d2;

    public xw3(Context context, yxb yxbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = yxbVar;
        int u0 = cyb.u0(cyb.Dd, yxbVar);
        this.b2 = u0;
        this.E = u0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(wwb wwbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        py6.f(wwbVar, i, selectionEnd, getText(), this.X1);
        if (wwbVar == null) {
            Editable text = getText();
            for (um2 um2Var : (um2[]) text.getSpans(i, selectionEnd, um2.class)) {
                text.removeSpan(um2Var);
            }
            ta9[] ta9VarArr = (ta9[]) text.getSpans(i, selectionEnd, ta9.class);
            for (int i2 = 0; i2 < ta9VarArr.length; i2++) {
                text.removeSpan(ta9VarArr[i2]);
                text.removeSpan(ta9VarArr[i2].s);
                tl tlVar = ta9VarArr[i2].w;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
            }
            if (ta9VarArr.length > 0) {
                g(true);
            }
        }
        vw3 vw3Var = this.U1;
        if (vw3Var != null) {
            vw3Var.e();
        }
    }

    public mic C(String str) {
        return new mic(str, null);
    }

    public final void D() {
        int selectionEnd;
        int v0;
        int v02;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        Context context = getContext();
        wu3 wu3Var = new wu3(i, selectionEnd, this);
        vc vcVar = new vc((byte) 10);
        Pattern pattern = dk.a;
        if (context == null) {
            return;
        }
        yxb yxbVar = this.a2;
        int i2 = cyb.d5;
        if (yxbVar != null) {
            v0 = yxbVar.f(i2);
            v02 = yxbVar.f(cyb.b5);
            yxbVar.f(cyb.sj);
            yxbVar.f(cyb.wj);
            yxbVar.f(cyb.y8);
            yxbVar.f(cyb.A8);
            yxbVar.f(cyb.c6);
            yxbVar.f(cyb.Bi);
            yxbVar.f(cyb.xi);
            yxbVar.f(cyb.zi);
        } else {
            v0 = cyb.v0(null, i2, false);
            v02 = cyb.v0(null, cyb.b5, false);
            cyb.v0(null, cyb.sj, false);
            cyb.v0(null, cyb.wj, false);
            cyb.v0(null, cyb.y8, false);
            cyb.v0(null, cyb.A8, false);
            cyb.v0(null, cyb.c6, false);
            cyb.v0(null, cyb.Bi, false);
            cyb.v0(null, cyb.xi, false);
            cyb.v0(null, cyb.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        akd akdVar = new akd(context, yxbVar);
        Object obj = akdVar.a;
        ((vy0) obj).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        oy7 oy7Var = new oy7(context, yxbVar);
        oy7Var.setTextColor(i3);
        oy7Var.setTextOffset(bm.M(10.0f));
        oy7Var.setItemCount(5);
        oy7Var.setMinValue(1);
        oy7Var.setMaxValue(31);
        oy7Var.setWrapSelectorWheel(false);
        oy7Var.setFormatter(new vg((byte) 14));
        oy7 oy7Var2 = new oy7(context, yxbVar);
        oy7Var2.setTextColor(i3);
        oy7Var2.setTextOffset(-bm.M(10.0f));
        oy7Var2.setItemCount(5);
        oy7Var2.setMinValue(0);
        oy7Var2.setMaxValue(rv7.N3);
        oy7Var2.setValue(rv7.E1);
        oy7Var2.setWrapSelectorWheel(false);
        oy7Var2.setFormatter(new qh((Object) calendar, i5, (byte) 0));
        oy7 oy7Var3 = new oy7(context, yxbVar);
        oy7Var3.setContentDescriptionCallback(new vb((byte) 1));
        oy7Var3.setWrapSelectorWheel(true);
        oy7Var3.setAllItemsCount(24);
        oy7Var3.setItemCount(5);
        oy7Var3.setTextColor(i3);
        oy7Var3.setTextOffset(bm.M(10.0f));
        oy7Var3.setMinValue(0);
        oy7Var3.setMaxValue(23);
        oy7Var3.setFormatter(new vg((byte) 15));
        oy7 oy7Var4 = new oy7(context, yxbVar);
        oy7Var4.setContentDescriptionCallback(new vb((byte) 2));
        oy7Var4.setWrapSelectorWheel(true);
        oy7Var4.setAllItemsCount(60);
        oy7Var4.setItemCount(5);
        oy7Var4.setTextColor(i3);
        oy7Var4.setTextOffset(-bm.M(10.0f));
        oy7Var4.setMinValue(0);
        oy7Var4.setMaxValue(59);
        oy7Var4.setValue(0);
        oy7Var4.setFormatter(new vg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        oy7Var4.setValue(calendar.get(12));
        oy7Var3.setValue(calendar.get(11));
        oy7Var.setValue(calendar.get(5));
        oy7Var2.setValue(calendar.get(2) + rv7.E1);
        tub tubVar = new tub(hi6.a0(null, null, 2131742240, "", "").trim(), 16.0f, null);
        tubVar.o(bm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        tubVar.a();
        tubVar.l(1);
        tubVar.m(i3);
        tub tubVar2 = new tub(":", 18.0f, null);
        tubVar2.o(bm.M(100.0f));
        tubVar2.a();
        tubVar2.l(1);
        tubVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ej ejVar = new ej(context, oy7Var2, oy7Var, oy7Var3, oy7Var4);
        ejVar.setOrientation(1);
        frameLayout.addView(ejVar, h3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ejVar.addView(frameLayout2, h3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131745978, null));
        textView.setTextColor(i3);
        zu2.r(textView, 1, 20.0f);
        frameLayout2.addView(textView, h3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, tubVar2, oy7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ejVar.addView(h7Var, h3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o61 o61Var = new o61(yxbVar, context, true);
        rh rhVar = new rh(o61Var, oy7Var, oy7Var2, oy7Var3, oy7Var4);
        h7Var.addView(oy7Var, h3f.l(0.2f, 0, rv7.s4));
        h7Var.addView(oy7Var2, h3f.l(0.4f, 0, rv7.s4));
        h7Var.addView(oy7Var3, h3f.l(0.2f, 0, rv7.s4));
        h7Var.addView(oy7Var4, h3f.l(0.2f, 0, rv7.s4));
        oy7Var.setOnValueChangedListener(rhVar);
        oy7Var2.setOnValueChangedListener(rhVar);
        oy7Var3.setOnValueChangedListener(rhVar);
        oy7Var4.setOnValueChangedListener(rhVar);
        boolean[] zArr = {true};
        o61Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        o61Var.f();
        ejVar.addView(o61Var, h3f.t(-1, 48, 83, 16, 15, 16, 16));
        o61Var.setOnClickListener(new sh(zArr, oy7Var, oy7Var2, oy7Var3, oy7Var4, wu3Var, new int[1], akdVar));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = frameLayout;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 4));
        vy0Var.o0(i4);
        vy0Var.H(i4);
        dk.c(o61Var, oy7Var, oy7Var2, oy7Var3, oy7Var4);
    }

    public final void E(i92 i92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        J(hi6.M0(2131751703, null), hi6.M0(2131743475, null), "http://", true, this.d2, new n01(this, i, selectionEnd, i92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            vwb vwbVar = new vwb();
            vwbVar.a |= 1;
            B(new wwb(vwbVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            vwb vwbVar2 = new vwb();
            vwbVar2.a |= 2;
            B(new wwb(vwbVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            vwb vwbVar3 = new vwb();
            vwbVar3.a |= 4;
            B(new wwb(vwbVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            vwb vwbVar4 = new vwb();
            vwbVar4.a |= 8;
            B(new wwb(vwbVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            vwb vwbVar5 = new vwb();
            vwbVar5.a |= 16;
            B(new wwb(vwbVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            vwb vwbVar6 = new vwb();
            vwbVar6.a |= 256;
            B(new wwb(vwbVar6, 0));
            h();
            return true;
        }
        if (i == R.id.menu_quote) {
            int i2 = this.V1;
            if (i2 < 0 || (selectionEnd2 = this.W1) < 0) {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            } else {
                this.W1 = -1;
                this.V1 = -1;
            }
            int e = ta9.e(getText(), i2, selectionEnd2, false);
            if (e >= 0) {
                setSelection(e);
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            g(true);
            h();
            return true;
        }
        if (i == R.id.menu_date) {
            D();
            return true;
        }
        if (i != R.id.menu_translate) {
            return false;
        }
        int i3 = this.V1;
        if (i3 < 0 || (selectionEnd = this.W1) < 0) {
            i3 = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        CharSequence subSequence = getText().subSequence(i3, selectionEnd);
        e S = LaunchActivity.S();
        Context context = getContext();
        yxb resourceProvider = S != null ? S.getResourceProvider() : null;
        hec hecVar = new hec(context, null, false, false, 2, resourceProvider);
        yxb yxbVar = resourceProvider;
        hecVar.X1 = 1;
        hecVar.Y1 = new String[]{"formal", "neutral", "casual"};
        hecVar.Z1 = new String[]{"Formal", "Neutral", "Casual"};
        hecVar.b2 = true;
        hecVar.c2 = -1;
        ImageView imageView = new ImageView(context);
        hecVar.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = cyb.A6;
        ezb.s(imageView, i4, yxbVar, PorterDuff.Mode.SRC_ATOP);
        wv9 c0 = cyb.c0(cyb.p1(0.1f, cyb.u0(i4, hecVar.H0)), 1, -1);
        azb K = ezb.K(0.1f, i4);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, K, yxbVar);
        hecVar.k1.addView(imageView, h3f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        r9f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new zdc(hecVar, b));
        String C0 = xdc.C0();
        hecVar.W1 = C0;
        if (C0 == null) {
            hecVar.W1 = hfc.j();
        }
        hecVar.B1 = false;
        hecVar.A1 = bm.M(12.0f);
        int i5 = cyb.U6;
        hecVar.o0(cyb.u0(i5, hecVar.H0));
        FrameLayout frameLayout = new FrameLayout(context);
        hecVar.P1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{cyb.p1(0.0f, cyb.u0(i5, hecVar.H0)), cyb.u0(i5, hecVar.H0), cyb.u0(i5, hecVar.H0)}));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.setRoundRadius(24);
        hecVar.Q1 = o61Var;
        o61Var.setText(hi6.M0(2131747473, null));
        FrameLayout.LayoutParams d = h3f.d(-1, 48.0f, rv7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = hecVar.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(o61Var, d);
        hecVar.b.addView(frameLayout, h3f.e(-1, -2, 80));
        int i8 = hecVar.s0;
        int M = bm.M(66.0f);
        dg9 dg9Var = hecVar.j1;
        dg9Var.setPadding(i8, 0, i8, M);
        dg9Var.setClipToPadding(false);
        dg9Var.y1();
        dg9Var.setOnItemClickListener(new l0(hecVar, yxbVar, (byte) 23));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        dg9Var.setItemAnimator(ve3Var);
        hecVar.a2.O(false);
        hecVar.R1 = subSequence;
        a3f.b(subSequence.toString(), new d3c(hecVar, (byte) 3), new prb((byte) 28), false);
        hecVar.U1 = new sw3(this, i3, selectionEnd);
        hecVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, ww3 ww3Var) {
        CharSequence charSequence;
        yxb yxbVar = this.a2;
        final byte b = 0;
        ?? ieVar = z2 ? new ie(0, yxbVar, getContext()) : new AlertDialog$Builder(0, yxbVar, getContext());
        de deVar = ieVar.a;
        deVar.S = str;
        ?? frameLayout = new FrameLayout(getContext());
        final gu0 gu0Var = new gu0(getContext(), (byte) 3);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setText(str4);
        ezb.X(gu0Var, cyb.d5, yxbVar);
        gu0Var.setHintText(str2);
        ezb.l(gu0Var, 35, cyb.F6, yxbVar);
        gu0Var.setSingleLine(true);
        gu0Var.setFocusable(true);
        gu0Var.setTransformHintToHeader(true);
        ezb.F(gu0Var, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        gu0Var.setImeOptions(6);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.requestFocus();
        gu0Var.setPadding(0, 0, 0, 0);
        ezb.C(gu0Var, cyb.fg, yxbVar);
        ezb.l(gu0Var, 36, cyb.gg, yxbVar);
        frameLayout.addView(gu0Var, h3f.e(-1, -1, rv7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(hi6.M0(2131747077, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i = cyb.i6;
        int u0 = cyb.u0(i, yxbVar);
        ezb.X(textView, i, yxbVar);
        int M = bm.M(6.0f);
        int p1 = cyb.p1(0.12f, u0);
        int p12 = cyb.p1(0.15f, u0);
        wv9 g0 = cyb.g0(M, M, M, M, p1, p12, p12);
        azb K = ezb.K(0.12f, i);
        azb K2 = ezb.K(0.15f, i);
        textView.setBackground(g0);
        ezb.j(textView, g0, K, K2, yxbVar);
        r9f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, h3f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        ih7 ih7Var = new ih7((Object) this, z, (Object) gu0Var, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new c0(this, gu0Var, ih7Var, (byte) 27));
        gu0Var.addTextChangedListener(new d7(ih7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                bg4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                gu0Var.setText(charSequence);
                gu0Var.setSelection(0, gu0Var.getText().length());
            }
        }
        ih7Var.run();
        ieVar.n(frameLayout);
        ieVar.j(hi6.M0(2131747473, null), new l92((Object) ww3Var, (Object) gu0Var, (byte) 28));
        ieVar.g(hi6.M0(2131752564, null), null);
        if (z2) {
            this.c2 = deVar;
            deVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tw3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    gu0 gu0Var2 = gu0Var;
                    switch (b3) {
                        case 0:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            break;
                        default:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            break;
                    }
                }
            });
            this.c2.r(250L);
        } else {
            ieVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: tw3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b3) {
                        case 0:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            break;
                        default:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = bm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = bm.M(36.0f);
            gu0Var.setLayoutParams(marginLayoutParams);
        }
        gu0Var.setSelection(0, gu0Var.getText().length());
    }

    @Override // hq4
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        vwb vwbVar = new vwb();
        vwbVar.a = i;
        py6.f(new wwb(vwbVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        vw3 vw3Var = this.U1;
        if (vw3Var != null) {
            vw3Var.e();
        }
    }

    @Override // hq4
    public void b(int i, int i2, int i3) {
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3) {
            return;
        }
        int min = Math.min(i3, text.length());
        int i4 = i & 256;
        if (i4 != 0) {
            i |= 512;
        }
        for (wwb wwbVar : (wwb[]) text.getSpans(i2, min, wwb.class)) {
            vwb vwbVar = wwbVar.b;
            int i5 = vwbVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(wwbVar);
                int spanEnd = text.getSpanEnd(wwbVar);
                text.removeSpan(wwbVar);
                if (spanStart < i2) {
                    text.setSpan(new wwb(new vwb(vwbVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new wwb(new vwb(vwbVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    vwb vwbVar2 = new vwb(vwbVar);
                    vwbVar2.a = i6;
                    text.setSpan(new wwb(vwbVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        vw3 vw3Var = this.U1;
        if (vw3Var != null) {
            vw3Var.e();
        }
    }

    @Override // hq4
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                wwb[] wwbVarArr = (wwb[]) text.getSpans(max, min, wwb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < wwbVarArr.length; i7++) {
                            wwb wwbVar = wwbVarArr[i7];
                            int i8 = wwbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(wwbVar);
                                int spanEnd = text.getSpanEnd(wwbVarArr[i7]);
                                if (spanStart <= i6 && spanEnd > i6) {
                                    z = true;
                                    i6 = spanEnd;
                                }
                            }
                        }
                    }
                    if (i6 >= min) {
                        i3 |= i5;
                    }
                }
                return i3;
            }
        }
        return 0;
    }

    public boolean getAllowTextEntitiesIntersection() {
        return this.X1;
    }

    public String getCaption() {
        return this.N1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int u0 = cyb.u0(cyb.Dd, this.a2);
            this.b2 = u0;
            this.E = u0;
        }
        canvas.save();
        canvas.translate(0.0f, this.P);
        super.onDraw(canvas);
        try {
            if (this.O1 != null && this.Q1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.T1);
                canvas.save();
                canvas.translate(this.R1, this.S1);
                this.O1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        if (this.P1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, this.T1, canvas2);
        }
        canvas2.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v4 v4Var = new v4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.N1)) {
            v4Var.l(this.N1);
        }
        ArrayList d = v4Var.d();
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            s4 s4Var = (s4) d.get(i);
            if (s4Var.a() == 268435456) {
                v4Var.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) s4Var.a);
                break;
            }
            i++;
        }
        if (hasSelection()) {
            v4Var.b(new s4(R.id.menu_spoiler, hi6.M0(2131744822, null)));
            v4Var.b(new s4(R.id.menu_bold, hi6.M0(2131753658, null)));
            v4Var.b(new s4(R.id.menu_italic, hi6.M0(2131748808, null)));
            v4Var.b(new s4(R.id.menu_mono, hi6.M0(2131748061, null)));
            v4Var.b(new s4(R.id.menu_strike, hi6.M0(2131743993, null)));
            v4Var.b(new s4(R.id.menu_underline, hi6.M0(2131743447, null)));
            v4Var.b(new s4(R.id.menu_link, hi6.M0(2131751703, null)));
            v4Var.b(new s4(R.id.menu_regular, hi6.M0(2131745979, null)));
            v4Var.b(new s4(R.id.menu_date, hi6.M0(2131750544, null)));
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int indexOf;
        try {
            this.Z1 = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
            super.onMeasure(i, i2);
            if (this.Z1) {
                this.Y1 = getLineCount();
            }
            this.Z1 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(51.0f));
            bg4.g(e, true);
        }
        this.O1 = null;
        String str = this.N1;
        if (str == null || str.length() <= 0) {
            return;
        }
        Editable text = getText();
        if (text.length() <= 1 || text.charAt(0) != '@' || (indexOf = TextUtils.indexOf((CharSequence) text, ' ')) == -1) {
            return;
        }
        TextPaint paint = getPaint();
        CharSequence subSequence = text.subSequence(0, indexOf + 1);
        int ceil = (int) Math.ceil(paint.measureText(text, 0, r14));
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        this.Q1 = subSequence.length();
        int i3 = measuredWidth - ceil;
        CharSequence ellipsize = TextUtils.ellipsize(this.N1, paint, i3, TextUtils.TruncateAt.END);
        this.R1 = ceil;
        try {
            StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.O1 = staticLayout;
            if (staticLayout.getLineCount() > 0) {
                this.R1 = (int) (this.R1 + (-this.O1.getLineLeft(0)));
            }
            this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + bm.M(0.5f);
        } catch (Exception e3) {
            bg4.g(e3, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    qy3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                    if (bnVarArr != null) {
                        for (bn bnVar : bnVarArr) {
                            bnVar.applyFontMetrics(getPaint().getFontMetricsInt(), qm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    sa9[] sa9VarArr = (sa9[]) getText().getSpans(max, min, sa9.class);
                    if (sa9VarArr == null || sa9VarArr.length <= 0) {
                        ta9.c(spannableStringBuilder);
                    } else {
                        sa9[] sa9VarArr2 = (sa9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sa9.class);
                        for (int i2 = 0; i2 < sa9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(sa9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(sa9VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max2, min2));
                    bm.X(getContext()).closeContextMenu();
                    zo4 zo4Var = this.Z0;
                    if (zo4Var != null) {
                        zo4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max3, min3));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (max3 != 0) {
                        spannableStringBuilder2.append(getText().subSequence(0, max3));
                    }
                    if (min3 != getText().length()) {
                        spannableStringBuilder2.append(getText().subSequence(min3, getText().length()));
                    }
                    setText(spannableStringBuilder2);
                    setSelection(max3, max3);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        try {
            super.onWindowFocusChanged(z);
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return I(i) || super.performAccessibilityAction(i, bundle);
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.X1 = z;
    }

    public void setCaption(String str) {
        String str2 = this.N1;
        if ((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) {
            return;
        }
        String str3 = this.N1;
        if (str3 == null || !str3.equals(str)) {
            this.N1 = str;
            if (str != null) {
                this.N1 = str.replace('\n', ' ');
            }
            requestLayout();
        }
    }

    public void setDelegate(vw3 vw3Var) {
        this.U1 = vw3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new tub(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new rw3(new uw3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new rw3(new uw3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
