// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class zq9 {
    public static EditTextBoldCursor a(Context context, wie wieVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        cke.X(editTextBoldCursor, aje.d5, wieVar);
        editTextBoldCursor.setHintText(str);
        cke.l(editTextBoldCursor, 34, aje.B6, wieVar);
        cke.l(editTextBoldCursor, 35, aje.F6, wieVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        cke.F(editTextBoldCursor, aje.e6, aje.f6, aje.j7, wieVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        cke.C(editTextBoldCursor, aje.fg, wieVar);
        cke.l(editTextBoldCursor, 36, aje.gg, wieVar);
        return editTextBoldCursor;
    }

    public static g16 b(g16 g16Var, e eVar, final lq9 lq9Var, final boolean z) {
        TL_iv.textButton textbutton;
        ar9 ar9Var = lq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ar9Var == null || (textbutton = ar9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            g16Var.b(R.drawable.media_link_24, ki6.M0(2131752150, null), new Runnable() { // from class: vq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    lq9 lq9Var2 = lq9Var;
                    switch (b3) {
                        case 0:
                            zq9.i(lq9Var2, z2);
                            break;
                        default:
                            zq9.h(lq9Var2, z2);
                            break;
                    }
                }
            }, false);
            g16Var.b(R.drawable.msg_copy, ki6.M0(2131751690, null), new Runnable() { // from class: vq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    lq9 lq9Var2 = lq9Var;
                    switch (b3) {
                        case 0:
                            zq9.i(lq9Var2, z2);
                            break;
                        default:
                            zq9.h(lq9Var2, z2);
                            break;
                    }
                }
            }, false);
            g16Var.b(R.drawable.left_status_profile, ki6.M0(2131745560, null), new dy6((Object) eVar, (Object) lq9Var, z, (byte) 20), false);
            g16Var.c0();
            return g16Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(lq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(lq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            lq9Var.f.t3(true);
            k(eVar, z, new wq9(lq9Var, (byte) 2));
        }
        return null;
    }

    public static g16 c(g16 g16Var, e eVar, final Context context, final wie wieVar, final jq9 jq9Var, final boolean z) {
        int i = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            g16Var.b(R.drawable.media_link_24, ki6.M0(2131752150, null), new Runnable() { // from class: xq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    jq9 jq9Var2 = jq9Var;
                    wie wieVar2 = wieVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            zq9.e(context2, wieVar2, jq9Var2, z2);
                            break;
                        default:
                            zq9.d(context2, wieVar2, jq9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            g16Var.b(R.drawable.msg_copy, ki6.M0(2131751690, null), new Runnable() { // from class: xq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    jq9 jq9Var2 = jq9Var;
                    wie wieVar2 = wieVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            zq9.e(context2, wieVar2, jq9Var2, z2);
                            break;
                        default:
                            zq9.d(context2, wieVar2, jq9Var2, z2);
                            break;
                    }
                }
            }, false);
            g16Var.b(R.drawable.left_status_profile, ki6.M0(2131745560, null), new gh7(eVar, (Object) context, (Object) wieVar, (Object) jq9Var, z, (byte) 17), false);
            g16Var.c0();
            return g16Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, wieVar, jq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, wieVar, jq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, wieVar, jq9Var, z);
        }
        return null;
    }

    public static void d(Context context, wie wieVar, jq9 jq9Var, boolean z) {
        boolean c = jq9Var.c();
        int i = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, wieVar, jq9Var, z, ki6.M0(c ? 2131745563 : 2131745567, null), ki6.M0(2131745571, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new uq9(jq9Var, (byte) 2));
    }

    public static void e(Context context, wie wieVar, jq9 jq9Var, boolean z) {
        boolean c = jq9Var.c();
        int i = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, wieVar, jq9Var, z, ki6.M0(c ? 2131745562 : 2131745566, null), ki6.M0(2131745569, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new uq9(jq9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, wie wieVar, jq9 jq9Var, boolean z) {
        boolean c = jq9Var.c();
        LinearLayout j = g59.j(context, 1);
        int i = 0;
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = ki6.M0(2131745570, null);
        int i2 = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, wieVar, M0, pageButton == null ? "" : ju9.l(pageButton.text));
        j.addView(a, nqh.o(-1, 64));
        ki7 ki7Var = new ki7(a, eVar, z, jq9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, wieVar, context) : new ef(0, wieVar, context);
        String M02 = ki6.M0(c ? 2131745561 : 2131745565, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131747396, null), new rh(c, (Object) ki7Var, (Object) a, (Object) jq9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ki6.M0(2131745568, null), new tb9((Object) ki7Var, (byte) 9));
            String M03 = ki6.M0(2131751521, null);
            uq9 uq9Var = new uq9(jq9Var, (byte) 1);
            zeVar.t0 = M03;
            zeVar.u0 = uq9Var;
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i, wieVar);
    }

    public static void g(Context context, wie wieVar, jq9 jq9Var, boolean z, String str, String str2, String str3, uq9 uq9Var) {
        LinearLayout j = g59.j(context, 1);
        j.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        String M0 = ki6.M0(2131745570, null);
        int i = jq9Var.b;
        TL_iv.pageBlockButtonRow d = jq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, wieVar, M0, pageButton == null ? "" : ju9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, wieVar, str2, str3);
        j.addView(a, nqh.o(-1, 64));
        j.addView(a2, nqh.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, wieVar, context) : new ef(0, wieVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131747396, null), new bd8((Object) a, (Object) a2, (Object) uq9Var, (byte) 7));
        if (jq9Var.c()) {
            alertDialog$Builder.h(ki6.M0(2131751521, null), new uq9(jq9Var, (byte) 3));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, jq9Var.c() ? -3 : 0, wieVar);
    }

    public static void h(lq9 lq9Var, boolean z) {
        TL_iv.textButton textbutton;
        ar9 ar9Var = lq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ar9Var == null || (textbutton = ar9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : ju9.l(lq9Var.e);
        lq9Var.f.t3(false);
        lq9Var.a.J(ki6.M0(z2 ? 2131745563 : 2131745567, null), ki6.M0(2131745571, null), l, false, !z, new wq9(lq9Var, (byte) 1));
    }

    public static void i(lq9 lq9Var, boolean z) {
        TL_iv.textButton textbutton;
        ar9 ar9Var = lq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ar9Var == null || (textbutton = ar9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        lq9Var.f.t3(false);
        lq9Var.a.J(ki6.M0(z2 ? 2131745562 : 2131745566, null), ki6.M0(2131745569, null), str, true, !z, new wq9(lq9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        ze zeVar = alertDialog$Builder.a;
        zeVar.setOnShowListener(new zi4(editTextBoldCursor, (byte) 1));
        zeVar.r(250L);
        if (i == 0 || !(zeVar.d(i) instanceof TextView)) {
            return;
        }
        cke.X((TextView) zeVar.d(i), aje.k7, wieVar);
    }

    public static void k(e eVar, boolean z, yq9 yq9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        zm3 zm3Var = new zm3(bundle);
        zm3Var.H2 = new tb9((Object) yq9Var, (byte) 8);
        if (!z) {
            eVar.presentFragment(zm3Var);
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        eVar.showAsSheet(zm3Var, ai0Var);
    }
}
