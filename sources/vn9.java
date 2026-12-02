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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public abstract class vn9 {
    public static EditTextBoldCursor a(Context context, atb atbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        cub.X(editTextBoldCursor, etb.j5, atbVar);
        editTextBoldCursor.setHintText(str);
        cub.l(editTextBoldCursor, 34, etb.H6, atbVar);
        cub.l(editTextBoldCursor, 35, etb.L6, atbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        cub.F(editTextBoldCursor, etb.k6, etb.l6, etb.p7, atbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        cub.C(editTextBoldCursor, etb.lg, atbVar);
        cub.l(editTextBoldCursor, 36, etb.mg, atbVar);
        return editTextBoldCursor;
    }

    public static hx5 b(hx5 hx5Var, e eVar, final hn9 hn9Var, final boolean z) {
        TL_iv.textButton textbutton;
        wn9 wn9Var = hn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (wn9Var == null || (textbutton = wn9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            hx5Var.b(R.drawable.media_link_24, ue6.M0(2131752183, null), new Runnable() { // from class: rn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    hn9 hn9Var2 = hn9Var;
                    switch (b3) {
                        case 0:
                            vn9.i(hn9Var2, z2);
                            break;
                        default:
                            vn9.h(hn9Var2, z2);
                            break;
                    }
                }
            }, false);
            hx5Var.b(R.drawable.msg_copy, ue6.M0(2131751724, null), new Runnable() { // from class: rn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    hn9 hn9Var2 = hn9Var;
                    switch (b3) {
                        case 0:
                            vn9.i(hn9Var2, z2);
                            break;
                        default:
                            vn9.h(hn9Var2, z2);
                            break;
                    }
                }
            }, false);
            hx5Var.b(R.drawable.left_status_profile, ue6.M0(2131745713, null), new yu6((Object) eVar, (Object) hn9Var, z, (byte) 18), false);
            hx5Var.c0();
            return hx5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(hn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(hn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            hn9Var.f.q3(true);
            k(eVar, z, new sn9(hn9Var, (byte) 2));
        }
        return null;
    }

    public static hx5 c(hx5 hx5Var, e eVar, final Context context, final atb atbVar, final fn9 fn9Var, final boolean z) {
        int i = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            hx5Var.b(R.drawable.media_link_24, ue6.M0(2131752183, null), new Runnable() { // from class: tn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    fn9 fn9Var2 = fn9Var;
                    atb atbVar2 = atbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            vn9.e(context2, atbVar2, fn9Var2, z2);
                            break;
                        default:
                            vn9.d(context2, atbVar2, fn9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            hx5Var.b(R.drawable.msg_copy, ue6.M0(2131751724, null), new Runnable() { // from class: tn9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    fn9 fn9Var2 = fn9Var;
                    atb atbVar2 = atbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            vn9.e(context2, atbVar2, fn9Var2, z2);
                            break;
                        default:
                            vn9.d(context2, atbVar2, fn9Var2, z2);
                            break;
                    }
                }
            }, false);
            hx5Var.b(R.drawable.left_status_profile, ue6.M0(2131745713, null), new ge7(eVar, (Object) context, (Object) atbVar, (Object) fn9Var, z, (byte) 17), false);
            hx5Var.c0();
            return hx5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, atbVar, fn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, atbVar, fn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, atbVar, fn9Var, z);
        }
        return null;
    }

    public static void d(Context context, atb atbVar, fn9 fn9Var, boolean z) {
        boolean c = fn9Var.c();
        int i = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, atbVar, fn9Var, z, ue6.M0(c ? 2131745716 : 2131745720, null), ue6.M0(2131745724, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new qn9(fn9Var, (byte) 2));
    }

    public static void e(Context context, atb atbVar, fn9 fn9Var, boolean z) {
        boolean c = fn9Var.c();
        int i = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, atbVar, fn9Var, z, ue6.M0(c ? 2131745715 : 2131745719, null), ue6.M0(2131745722, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new qn9(fn9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, atb atbVar, fn9 fn9Var, boolean z) {
        boolean c = fn9Var.c();
        LinearLayout i = nm9.i(context, 1);
        int i2 = 0;
        i.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ue6.M0(2131745723, null);
        int i3 = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, atbVar, M0, pageButton == null ? "" : gr9.l(pageButton.text));
        i.addView(a, vxe.o(-1, 64));
        we7 we7Var = new we7((Object) a, (Object) eVar, z, (Object) fn9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, atbVar, context) : new md(0, atbVar, context);
        String M02 = ue6.M0(c ? 2131745714 : 2131745718, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ue6.M0(2131747545, null), new zf(c, (Object) we7Var, (Object) a, (Object) fn9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ue6.M0(2131745721, null), new tj9(we7Var, (byte) 5));
            String M03 = ue6.M0(2131751555, null);
            qn9 qn9Var = new qn9(fn9Var, (byte) 1);
            hdVar.q0 = M03;
            hdVar.r0 = qn9Var;
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, atbVar);
    }

    public static void g(Context context, atb atbVar, fn9 fn9Var, boolean z, String str, String str2, String str3, qn9 qn9Var) {
        LinearLayout i = nm9.i(context, 1);
        i.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = ue6.M0(2131745723, null);
        int i2 = fn9Var.b;
        TL_iv.pageBlockButtonRow d = fn9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, atbVar, M0, pageButton == null ? "" : gr9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, atbVar, str2, str3);
        i.addView(a, vxe.o(-1, 64));
        i.addView(a2, vxe.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, atbVar, context) : new md(0, atbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ue6.M0(2131747545, null), new y88((Object) a, (Object) a2, (Object) qn9Var, (byte) 7));
        if (fn9Var.c()) {
            alertDialog$Builder.h(ue6.M0(2131751555, null), new qn9(fn9Var, (byte) 3));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, fn9Var.c() ? -3 : 0, atbVar);
    }

    public static void h(hn9 hn9Var, boolean z) {
        TL_iv.textButton textbutton;
        wn9 wn9Var = hn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (wn9Var == null || (textbutton = wn9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : gr9.l(hn9Var.e);
        hn9Var.f.q3(false);
        hn9Var.a.I(ue6.M0(z2 ? 2131745716 : 2131745720, null), ue6.M0(2131745724, null), l, false, !z, new sn9(hn9Var, (byte) 1));
    }

    public static void i(hn9 hn9Var, boolean z) {
        TL_iv.textButton textbutton;
        wn9 wn9Var = hn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (wn9Var == null || (textbutton = wn9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        hn9Var.f.q3(false);
        hn9Var.a.I(ue6.M0(z2 ? 2131745715 : 2131745719, null), ue6.M0(2131745722, null), str, true, !z, new sn9(hn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(new cg4(editTextBoldCursor, (byte) 1));
        hdVar.q(250L);
        if (i == 0 || !(hdVar.c(i) instanceof TextView)) {
            return;
        }
        cub.X((TextView) hdVar.c(i), etb.q7, atbVar);
    }

    public static void k(e eVar, boolean z, un9 un9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        yk3 yk3Var = new yk3(bundle);
        yk3Var.E2 = new tj9(un9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(yk3Var);
            return;
        }
        lg0 lg0Var = new lg0();
        lg0Var.a = true;
        eVar.showAsSheet(yk3Var, lg0Var);
    }
}
