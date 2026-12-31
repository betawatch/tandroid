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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class xv3 extends EditTextBoldCursor implements ro4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String Q1;
    public StaticLayout R1;
    public ore S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public vv3 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final wue d2;
    public int e2;
    public bf f2;
    public boolean g2;

    public xv3(Context context, wue wueVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = wueVar;
        int u0 = ave.u0(ave.Dd, wueVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new u(this, (byte) 23));
        setClipToPadding(true);
    }

    public final void B(rte rteVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        cw6.f(rteVar, i, selectionEnd, getText(), this.a2);
        if (rteVar == null) {
            Editable text = getText();
            for (qk2 qk2Var : (qk2[]) text.getSpans(i, selectionEnd, qk2.class)) {
                text.removeSpan(qk2Var);
            }
            q69[] q69VarArr = (q69[]) text.getSpans(i, selectionEnd, q69.class);
            for (int i2 = 0; i2 < q69VarArr.length; i2++) {
                text.removeSpan(q69VarArr[i2]);
                text.removeSpan(q69VarArr[i2].s);
                hm hmVar = q69VarArr[i2].w;
                if (hmVar != null) {
                    text.removeSpan(hmVar);
                }
            }
            if (q69VarArr.length > 0) {
                g(true);
            }
        }
        vv3 vv3Var = this.X1;
        if (vv3Var != null) {
            vv3Var.l();
        }
    }

    public gff C(String str) {
        return new gff(str, null);
    }

    public final void D() {
        int selectionEnd;
        int v0;
        int v02;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        Context context = getContext();
        wt3 wt3Var = new wt3(i, selectionEnd, this);
        ud udVar = new ud((byte) 10);
        Pattern pattern = sk.a;
        if (context == null) {
            return;
        }
        wue wueVar = this.d2;
        int i2 = ave.d5;
        if (wueVar != null) {
            v0 = wueVar.f(i2);
            v02 = wueVar.f(ave.b5);
            wueVar.f(ave.sj);
            wueVar.f(ave.wj);
            wueVar.f(ave.y8);
            wueVar.f(ave.A8);
            wueVar.f(ave.c6);
            wueVar.f(ave.Bi);
            wueVar.f(ave.xi);
            wueVar.f(ave.zi);
        } else {
            v0 = ave.v0(null, i2, false);
            v02 = ave.v0(null, ave.b5, false);
            ave.v0(null, ave.sj, false);
            ave.v0(null, ave.wj, false);
            ave.v0(null, ave.y8, false);
            ave.v0(null, ave.A8, false);
            ave.v0(null, ave.c6, false);
            ave.v0(null, ave.Bi, false);
            ave.v0(null, ave.xi, false);
            ave.v0(null, ave.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        jt2 jt2Var = new jt2(context, wueVar);
        Object obj = jt2Var.b;
        ((sy0) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        vv7 vv7Var = new vv7(context, wueVar);
        vv7Var.setTextColor(i3);
        vv7Var.setTextOffset(pm.M(10.0f));
        vv7Var.setItemCount(5);
        vv7Var.setMinValue(1);
        vv7Var.setMaxValue(31);
        vv7Var.setWrapSelectorWheel(false);
        vv7Var.setFormatter(new uh((byte) 15));
        vv7 vv7Var2 = new vv7(context, wueVar);
        vv7Var2.setTextColor(i3);
        vv7Var2.setTextOffset(-pm.M(10.0f));
        vv7Var2.setItemCount(5);
        vv7Var2.setMinValue(0);
        vv7Var2.setMaxValue(ws7.O3);
        vv7Var2.setValue(ws7.E1);
        vv7Var2.setWrapSelectorWheel(false);
        vv7Var2.setFormatter(new qi((Object) calendar, i5, (byte) 0));
        vv7 vv7Var3 = new vv7(context, wueVar);
        vv7Var3.setContentDescriptionCallback(new vb((byte) 1));
        vv7Var3.setWrapSelectorWheel(true);
        vv7Var3.setAllItemsCount(24);
        vv7Var3.setItemCount(5);
        vv7Var3.setTextColor(i3);
        vv7Var3.setTextOffset(pm.M(10.0f));
        vv7Var3.setMinValue(0);
        vv7Var3.setMaxValue(23);
        vv7Var3.setFormatter(new uh((byte) 16));
        vv7 vv7Var4 = new vv7(context, wueVar);
        vv7Var4.setContentDescriptionCallback(new vb((byte) 2));
        vv7Var4.setWrapSelectorWheel(true);
        vv7Var4.setAllItemsCount(60);
        vv7Var4.setItemCount(5);
        vv7Var4.setTextColor(i3);
        vv7Var4.setTextOffset(-pm.M(10.0f));
        vv7Var4.setMinValue(0);
        vv7Var4.setMaxValue(59);
        vv7Var4.setValue(0);
        vv7Var4.setFormatter(new uh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        vv7Var4.setValue(calendar.get(12));
        vv7Var3.setValue(calendar.get(11));
        vv7Var.setValue(calendar.get(5));
        vv7Var2.setValue(calendar.get(2) + ws7.E1);
        ore oreVar = new ore(rf6.a0(null, null, 2131742092, "", "").trim(), 16.0f, null);
        oreVar.o(pm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        oreVar.a();
        oreVar.l(1);
        oreVar.m(i3);
        ore oreVar2 = new ore(":", 18.0f, null);
        oreVar2.o(pm.M(100.0f));
        oreVar2.a();
        oreVar2.l(1);
        oreVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        wj wjVar = new wj(context, vv7Var2, vv7Var, vv7Var3, vv7Var4);
        wjVar.setOrientation(1);
        frameLayout.addView(wjVar, g2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        wjVar.addView(frameLayout2, g2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131745867, null));
        textView.setTextColor(i3);
        os2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, oreVar2, vv7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        wjVar.addView(h7Var, g2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        k61 k61Var = new k61(wueVar, context, true);
        si siVar = new si(k61Var, vv7Var, vv7Var2, vv7Var3, vv7Var4);
        h7Var.addView(vv7Var, g2i.l(0.2f, 0, ws7.s4));
        h7Var.addView(vv7Var2, g2i.l(0.4f, 0, ws7.s4));
        h7Var.addView(vv7Var3, g2i.l(0.2f, 0, ws7.s4));
        h7Var.addView(vv7Var4, g2i.l(0.2f, 0, ws7.s4));
        vv7Var.setOnValueChangedListener(siVar);
        vv7Var2.setOnValueChangedListener(siVar);
        vv7Var3.setOnValueChangedListener(siVar);
        vv7Var4.setOnValueChangedListener(siVar);
        boolean[] zArr = {true};
        k61Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        k61Var.f();
        wjVar.addView(k61Var, g2i.t(-1, 48, 83, 16, 15, 16, 16));
        k61Var.setOnClickListener(new ti(zArr, vv7Var, vv7Var2, vv7Var3, vv7Var4, wt3Var, new int[1], jt2Var));
        sy0 sy0Var = (sy0) obj;
        sy0Var.Q = frameLayout;
        sy0Var.show();
        sy0Var.setOnDismissListener(new j5(udVar, zArr, (byte) 4));
        sy0Var.o0(i4);
        sy0Var.E(i4);
        sk.c(k61Var, vv7Var, vv7Var2, vv7Var3, vv7Var4);
    }

    public final void E(v72 v72Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        J(rf6.M0(2131751667, null), rf6.M0(2131743330, null), "http://", true, this.g2, new l01(this, i, selectionEnd, v72Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            qte qteVar = new qte();
            qteVar.a |= 1;
            B(new rte(qteVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            qte qteVar2 = new qte();
            qteVar2.a |= 2;
            B(new rte(qteVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            qte qteVar3 = new qte();
            qteVar3.a |= 4;
            B(new rte(qteVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            qte qteVar4 = new qte();
            qteVar4.a |= 8;
            B(new rte(qteVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            qte qteVar5 = new qte();
            qteVar5.a |= 16;
            B(new rte(qteVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            qte qteVar6 = new qte();
            qteVar6.a |= 256;
            B(new rte(qteVar6, 0));
            h();
            return true;
        }
        if (i == R.id.menu_quote) {
            int i2 = this.Y1;
            if (i2 < 0 || (selectionEnd2 = this.Z1) < 0) {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            } else {
                this.Z1 = -1;
                this.Y1 = -1;
            }
            int e = q69.e(getText(), i2, selectionEnd2, false);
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
        int i3 = this.Y1;
        if (i3 < 0 || (selectionEnd = this.Z1) < 0) {
            i3 = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        CharSequence subSequence = getText().subSequence(i3, selectionEnd);
        e T = LaunchActivity.T();
        Context context = getContext();
        wue resourceProvider = T != null ? T.getResourceProvider() : null;
        zaf zafVar = new zaf(context, null, false, false, 2, resourceProvider);
        wue wueVar = resourceProvider;
        zafVar.a2 = 1;
        zafVar.b2 = new String[]{"formal", "neutral", "casual"};
        zafVar.c2 = new String[]{"Formal", "Neutral", "Casual"};
        zafVar.e2 = true;
        zafVar.f2 = -1;
        ImageView imageView = new ImageView(context);
        zafVar.R1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = ave.A6;
        bwe.s(imageView, i4, wueVar, PorterDuff.Mode.SRC_ATOP);
        rq9 d0 = ave.d0(ave.q1(0.1f, ave.u0(i4, zafVar.K0)), 1, -1);
        xve K = bwe.K(0.1f, i4);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, K, wueVar);
        zafVar.n1.addView(imageView, g2i.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u8i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new raf(zafVar, b));
        String D0 = paf.D0();
        zafVar.Z1 = D0;
        if (D0 == null) {
            zafVar.Z1 = ecf.l();
        }
        zafVar.E1 = false;
        zafVar.D1 = pm.M(12.0f);
        int i5 = ave.U6;
        zafVar.o0(ave.u0(i5, zafVar.K0));
        FrameLayout frameLayout = new FrameLayout(context);
        zafVar.S1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, ave.u0(i5, zafVar.K0)), ave.u0(i5, zafVar.K0), ave.u0(i5, zafVar.K0)}));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        zafVar.T1 = k61Var;
        k61Var.setText(rf6.M0(2131747363, null));
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, ws7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = zafVar.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(k61Var, d);
        zafVar.b.addView(frameLayout, g2i.e(-1, -2, 80));
        int i8 = zafVar.v0;
        int M = pm.M(66.0f);
        rb9 rb9Var = zafVar.m1;
        rb9Var.setPadding(i8, 0, i8, M);
        rb9Var.setClipToPadding(false);
        rb9Var.z1();
        rb9Var.setOnItemClickListener(new k0(zafVar, wueVar, (byte) 23));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        rb9Var.setItemAnimator(ad3Var);
        zafVar.d2.O(false);
        zafVar.U1 = subSequence;
        Pattern pattern = t26.a;
        t26.b(subSequence.toString(), new i9b((Object) zafVar, (byte) 17), new v8f((byte) 2), false);
        zafVar.X1 = new rv3(this, i3, selectionEnd);
        zafVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, wv3 wv3Var) {
        CharSequence charSequence;
        wue wueVar = this.d2;
        final byte b = 0;
        ?? gfVar = z2 ? new gf(0, wueVar, getContext()) : new AlertDialog$Builder(0, wueVar, getContext());
        bf bfVar = gfVar.a;
        bfVar.V = str;
        ?? frameLayout = new FrameLayout(getContext());
        final yc ycVar = new yc(getContext(), (byte) 4);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        ycVar.setTextSize(1, 18.0f);
        ycVar.setText(str4);
        bwe.X(ycVar, ave.d5, wueVar);
        ycVar.setHintText(str2);
        bwe.l(ycVar, 35, ave.F6, wueVar);
        ycVar.setSingleLine(true);
        ycVar.setFocusable(true);
        ycVar.setTransformHintToHeader(true);
        bwe.F(ycVar, ave.e6, ave.f6, ave.j7, wueVar);
        ycVar.setImeOptions(6);
        ycVar.setBackgroundDrawable(null);
        ycVar.requestFocus();
        ycVar.setPadding(0, 0, 0, 0);
        bwe.C(ycVar, ave.fg, wueVar);
        bwe.l(ycVar, 36, ave.gg, wueVar);
        frameLayout.addView(ycVar, g2i.e(-1, -1, ws7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131746967, null));
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView.setGravity(17);
        int i = ave.i6;
        int u0 = ave.u0(i, wueVar);
        bwe.X(textView, i, wueVar);
        int M = pm.M(6.0f);
        int q1 = ave.q1(0.12f, u0);
        int q12 = ave.q1(0.15f, u0);
        rq9 h0 = ave.h0(M, M, M, M, q1, q12, q12);
        xve K = bwe.K(0.12f, i);
        xve K2 = bwe.K(0.15f, i);
        textView.setBackground(h0);
        bwe.j(textView, h0, K, K2, wueVar);
        u8i.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, g2i.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        sd7 sd7Var = new sd7((Object) this, z, (Object) ycVar, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new b0(this, ycVar, sd7Var, (byte) 27));
        ycVar.addTextChangedListener(new u(sd7Var, (byte) 24));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                qe4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                ycVar.setText(charSequence);
                ycVar.setSelection(0, ycVar.getText().length());
            }
        }
        sd7Var.run();
        gfVar.n(frameLayout);
        gfVar.j(rf6.M0(2131747363, null), new sv3(wv3Var, ycVar, b));
        gfVar.g(rf6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = bfVar;
            bfVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tv3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    yc ycVar2 = ycVar;
                    switch (b3) {
                        case 0:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                        default:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                    }
                }
            });
            this.f2.r(250L);
        } else {
            gfVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: tv3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    yc ycVar2 = ycVar;
                    switch (b3) {
                        case 0:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                        default:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ycVar.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = pm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = pm.M(36.0f);
            ycVar.setLayoutParams(marginLayoutParams);
        }
        ycVar.setSelection(0, ycVar.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        qte qteVar = new qte();
        qteVar.a = i;
        cw6.f(new rte(qteVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        vv3 vv3Var = this.X1;
        if (vv3Var != null) {
            vv3Var.l();
        }
    }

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
        for (rte rteVar : (rte[]) text.getSpans(i2, min, rte.class)) {
            qte qteVar = rteVar.b;
            int i5 = qteVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(rteVar);
                int spanEnd = text.getSpanEnd(rteVar);
                text.removeSpan(rteVar);
                if (spanStart < i2) {
                    text.setSpan(new rte(new qte(qteVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new rte(new qte(qteVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    qte qteVar2 = new qte(qteVar);
                    qteVar2.a = i6;
                    text.setSpan(new rte(qteVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        vv3 vv3Var = this.X1;
        if (vv3Var != null) {
            vv3Var.l();
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                rte[] rteVarArr = (rte[]) text.getSpans(max, min, rte.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < rteVarArr.length; i7++) {
                            rte rteVar = rteVarArr[i7];
                            int i8 = rteVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(rteVar);
                                int spanEnd = text.getSpanEnd(rteVarArr[i7]);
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
        return this.a2;
    }

    public String getCaption() {
        return this.Q1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.H == this.e2) {
            int u0 = ave.u0(ave.Dd, this.d2);
            this.e2 = u0;
            this.H = u0;
        }
        canvas.save();
        canvas.translate(0.0f, this.S);
        super.onDraw(canvas);
        try {
            if (this.R1 != null && this.T1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.W1);
                canvas.save();
                canvas.translate(this.U1, this.V1);
                this.R1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (this.S1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + pm.M(1.0f), 1.0f, this.W1, canvas2);
        }
        canvas2.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        x4 x4Var = new x4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.Q1)) {
            x4Var.l(this.Q1);
        }
        ArrayList d = x4Var.d();
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            u4 u4Var = (u4) d.get(i);
            if (u4Var.a() == 268435456) {
                x4Var.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) u4Var.a);
                break;
            }
            i++;
        }
        if (hasSelection()) {
            x4Var.b(new u4(R.id.menu_spoiler, rf6.M0(2131744680, null)));
            x4Var.b(new u4(R.id.menu_bold, rf6.M0(2131753626, null)));
            x4Var.b(new u4(R.id.menu_italic, rf6.M0(2131748729, null)));
            x4Var.b(new u4(R.id.menu_mono, rf6.M0(2131747951, null)));
            x4Var.b(new u4(R.id.menu_strike, rf6.M0(2131743850, null)));
            x4Var.b(new u4(R.id.menu_underline, rf6.M0(2131743302, null)));
            x4Var.b(new u4(R.id.menu_link, rf6.M0(2131751667, null)));
            x4Var.b(new u4(R.id.menu_regular, rf6.M0(2131745868, null)));
            x4Var.b(new u4(R.id.menu_date, rf6.M0(2131750508, null)));
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int indexOf;
        try {
            this.c2 = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
            super.onMeasure(i, i2);
            if (this.c2) {
                this.b2 = getLineCount();
            }
            this.c2 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(51.0f));
            qe4.g(e, true);
        }
        this.R1 = null;
        String str = this.Q1;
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
        this.T1 = subSequence.length();
        int i3 = measuredWidth - ceil;
        CharSequence ellipsize = TextUtils.ellipsize(this.Q1, paint, i3, TextUtils.TruncateAt.END);
        this.U1 = ceil;
        try {
            StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.R1 = staticLayout;
            if (staticLayout.getLineCount() > 0) {
                this.U1 = (int) (this.U1 + (-this.R1.getLineLeft(0)));
            }
            this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + pm.M(0.5f);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(px2.a(primaryClip.getItemAt(0).getHtmlText()));
                    wx3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                    if (pnVarArr != null) {
                        for (pn pnVar : pnVarArr) {
                            pnVar.applyFontMetrics(getPaint().getFontMetricsInt(), en.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    p69[] p69VarArr = (p69[]) getText().getSpans(max, min, p69.class);
                    if (p69VarArr == null || p69VarArr.length <= 0) {
                        q69.c(spannableStringBuilder);
                    } else {
                        p69[] p69VarArr2 = (p69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p69.class);
                        for (int i2 = 0; i2 < p69VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(p69VarArr2[i2]);
                            spannableStringBuilder.removeSpan(p69VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    pm.g(getText().subSequence(max2, min2));
                    pm.X(getContext()).closeContextMenu();
                    in4 in4Var = this.c1;
                    if (in4Var != null) {
                        in4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    pm.g(getText().subSequence(max3, min3));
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
            qe4.g(th, true);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return I(i) || super.performAccessibilityAction(i, bundle);
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.a2 = z;
    }

    public void setCaption(String str) {
        String str2 = this.Q1;
        if ((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) {
            return;
        }
        String str3 = this.Q1;
        if (str3 == null || !str3.equals(str)) {
            this.Q1 = str;
            if (str != null) {
                this.Q1 = str.replace('\n', ' ');
            }
            requestLayout();
        }
    }

    public void setDelegate(vv3 vv3Var) {
        this.X1 = vv3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new ore(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new qv3(new uv3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new qv3(new uv3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
