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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class zr9 {
    public static EditTextBoldCursor a(Context context, cyb cybVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        izb.X(editTextBoldCursor, gyb.d5, cybVar);
        editTextBoldCursor.setHintText(str);
        izb.l(editTextBoldCursor, 34, gyb.B6, cybVar);
        izb.l(editTextBoldCursor, 35, gyb.F6, cybVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        izb.F(editTextBoldCursor, gyb.e6, gyb.f6, gyb.j7, cybVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        izb.C(editTextBoldCursor, gyb.fg, cybVar);
        izb.l(editTextBoldCursor, 36, gyb.gg, cybVar);
        return editTextBoldCursor;
    }

    public static v06 b(v06 v06Var, e eVar, final lr9 lr9Var, final boolean z) {
        TL_iv.textButton textbutton;
        as9 as9Var = lr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (as9Var == null || (textbutton = as9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            v06Var.b(R.drawable.media_link_24, ki6.M0(2131752185, null), new Runnable() { // from class: vr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    lr9 lr9Var2 = lr9Var;
                    switch (b3) {
                        case 0:
                            zr9.i(lr9Var2, z2);
                            break;
                        default:
                            zr9.h(lr9Var2, z2);
                            break;
                    }
                }
            }, false);
            v06Var.b(R.drawable.msg_copy, ki6.M0(2131751726, null), new Runnable() { // from class: vr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    lr9 lr9Var2 = lr9Var;
                    switch (b3) {
                        case 0:
                            zr9.i(lr9Var2, z2);
                            break;
                        default:
                            zr9.h(lr9Var2, z2);
                            break;
                    }
                }
            }, false);
            v06Var.b(R.drawable.left_status_profile, ki6.M0(2131745638, null), new ky6((Object) eVar, (Object) lr9Var, z, (byte) 19), false);
            v06Var.c0();
            return v06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(lr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(lr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            lr9Var.f.r3(true);
            k(eVar, z, new wr9(lr9Var, (byte) 2));
        }
        return null;
    }

    public static v06 c(v06 v06Var, e eVar, final Context context, final cyb cybVar, final jr9 jr9Var, final boolean z) {
        int i = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            v06Var.b(R.drawable.media_link_24, ki6.M0(2131752185, null), new Runnable() { // from class: xr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    jr9 jr9Var2 = jr9Var;
                    cyb cybVar2 = cybVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            zr9.e(context2, cybVar2, jr9Var2, z2);
                            break;
                        default:
                            zr9.d(context2, cybVar2, jr9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            v06Var.b(R.drawable.msg_copy, ki6.M0(2131751726, null), new Runnable() { // from class: xr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    jr9 jr9Var2 = jr9Var;
                    cyb cybVar2 = cybVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            zr9.e(context2, cybVar2, jr9Var2, z2);
                            break;
                        default:
                            zr9.d(context2, cybVar2, jr9Var2, z2);
                            break;
                    }
                }
            }, false);
            v06Var.b(R.drawable.left_status_profile, ki6.M0(2131745638, null), new lh7(eVar, (Object) context, (Object) cybVar, (Object) jr9Var, z, (byte) 17), false);
            v06Var.c0();
            return v06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, cybVar, jr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, cybVar, jr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, cybVar, jr9Var, z);
        }
        return null;
    }

    public static void d(Context context, cyb cybVar, jr9 jr9Var, boolean z) {
        boolean c = jr9Var.c();
        int i = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, cybVar, jr9Var, z, ki6.M0(c ? 2131745641 : 2131745645, null), ki6.M0(2131745649, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new ur9(jr9Var, (byte) 2));
    }

    public static void e(Context context, cyb cybVar, jr9 jr9Var, boolean z) {
        boolean c = jr9Var.c();
        int i = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, cybVar, jr9Var, z, ki6.M0(c ? 2131745640 : 2131745644, null), ki6.M0(2131745647, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new ur9(jr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, cyb cybVar, jr9 jr9Var, boolean z) {
        boolean c = jr9Var.c();
        LinearLayout i = ss9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ki6.M0(2131745648, null);
        int i3 = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, cybVar, M0, pageButton == null ? "" : lv9.l(pageButton.text));
        i.addView(a, l3f.o(-1, 64));
        qi7 qi7Var = new qi7((Object) a, (Object) eVar, z, (Object) jr9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, cybVar, context) : new ie(0, cybVar, context);
        String M02 = ki6.M0(c ? 2131745639 : 2131745643, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ki6.M0(2131747473, null), new ug(c, (Object) qi7Var, (Object) a, (Object) jr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ki6.M0(2131745646, null), new wn9(qi7Var, (byte) 5));
            String M03 = ki6.M0(2131751557, null);
            ur9 ur9Var = new ur9(jr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = ur9Var;
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            deVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, cybVar);
    }

    public static void g(Context context, cyb cybVar, jr9 jr9Var, boolean z, String str, String str2, String str3, ur9 ur9Var) {
        LinearLayout i = ss9.i(context, 1);
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ki6.M0(2131745648, null);
        int i2 = jr9Var.b;
        TL_iv.pageBlockButtonRow d = jr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, cybVar, M0, pageButton == null ? "" : lv9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, cybVar, str2, str3);
        i.addView(a, l3f.o(-1, 64));
        i.addView(a2, l3f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, cybVar, context) : new ie(0, cybVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ki6.M0(2131747473, null), new hd8((Object) a, (Object) a2, (Object) ur9Var, (byte) 7));
        if (jr9Var.c()) {
            alertDialog$Builder.h(ki6.M0(2131751557, null), new ur9(jr9Var, (byte) 3));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, jr9Var.c() ? -3 : 0, cybVar);
    }

    public static void h(lr9 lr9Var, boolean z) {
        TL_iv.textButton textbutton;
        as9 as9Var = lr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (as9Var == null || (textbutton = as9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : lv9.l(lr9Var.e);
        lr9Var.f.r3(false);
        lr9Var.a.J(ki6.M0(z2 ? 2131745641 : 2131745645, null), ki6.M0(2131745649, null), l, false, !z, new wr9(lr9Var, (byte) 1));
    }

    public static void i(lr9 lr9Var, boolean z) {
        TL_iv.textButton textbutton;
        as9 as9Var = lr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (as9Var == null || (textbutton = as9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        lr9Var.f.r3(false);
        lr9Var.a.J(ki6.M0(z2 ? 2131745640 : 2131745644, null), ki6.M0(2131745647, null), str, true, !z, new wr9(lr9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new fi4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i == 0 || !(deVar.d(i) instanceof TextView)) {
            return;
        }
        izb.X((TextView) deVar.d(i), gyb.k7, cybVar);
    }

    public static void k(e eVar, boolean z, yr9 yr9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new wn9(yr9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(om3Var);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        eVar.showAsSheet(om3Var, kh0Var);
    }
}
