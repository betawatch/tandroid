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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class xr9 {
    public static EditTextBoldCursor a(Context context, ayb aybVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        gzb.X(editTextBoldCursor, eyb.d5, aybVar);
        editTextBoldCursor.setHintText(str);
        gzb.l(editTextBoldCursor, 34, eyb.B6, aybVar);
        gzb.l(editTextBoldCursor, 35, eyb.F6, aybVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        gzb.F(editTextBoldCursor, eyb.e6, eyb.f6, eyb.j7, aybVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        gzb.C(editTextBoldCursor, eyb.fg, aybVar);
        gzb.l(editTextBoldCursor, 36, eyb.gg, aybVar);
        return editTextBoldCursor;
    }

    public static t06 b(t06 t06Var, e eVar, final jr9 jr9Var, final boolean z) {
        TL_iv.textButton textbutton;
        yr9 yr9Var = jr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (yr9Var == null || (textbutton = yr9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            t06Var.b(R.drawable.media_link_24, ii6.M0(2131752185, null), new Runnable() { // from class: tr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    jr9 jr9Var2 = jr9Var;
                    switch (b3) {
                        case 0:
                            xr9.i(jr9Var2, z2);
                            break;
                        default:
                            xr9.h(jr9Var2, z2);
                            break;
                    }
                }
            }, false);
            t06Var.b(R.drawable.msg_copy, ii6.M0(2131751726, null), new Runnable() { // from class: tr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    jr9 jr9Var2 = jr9Var;
                    switch (b3) {
                        case 0:
                            xr9.i(jr9Var2, z2);
                            break;
                        default:
                            xr9.h(jr9Var2, z2);
                            break;
                    }
                }
            }, false);
            t06Var.b(R.drawable.left_status_profile, ii6.M0(2131745638, null), new iy6((Object) eVar, (Object) jr9Var, z, (byte) 19), false);
            t06Var.c0();
            return t06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(jr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(jr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            jr9Var.f.r3(true);
            k(eVar, z, new ur9(jr9Var, (byte) 2));
        }
        return null;
    }

    public static t06 c(t06 t06Var, e eVar, final Context context, final ayb aybVar, final hr9 hr9Var, final boolean z) {
        int i = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            t06Var.b(R.drawable.media_link_24, ii6.M0(2131752185, null), new Runnable() { // from class: vr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    hr9 hr9Var2 = hr9Var;
                    ayb aybVar2 = aybVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            xr9.e(context2, aybVar2, hr9Var2, z2);
                            break;
                        default:
                            xr9.d(context2, aybVar2, hr9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            t06Var.b(R.drawable.msg_copy, ii6.M0(2131751726, null), new Runnable() { // from class: vr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    hr9 hr9Var2 = hr9Var;
                    ayb aybVar2 = aybVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            xr9.e(context2, aybVar2, hr9Var2, z2);
                            break;
                        default:
                            xr9.d(context2, aybVar2, hr9Var2, z2);
                            break;
                    }
                }
            }, false);
            t06Var.b(R.drawable.left_status_profile, ii6.M0(2131745638, null), new jh7(eVar, (Object) context, (Object) aybVar, (Object) hr9Var, z, (byte) 17), false);
            t06Var.c0();
            return t06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, aybVar, hr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, aybVar, hr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, aybVar, hr9Var, z);
        }
        return null;
    }

    public static void d(Context context, ayb aybVar, hr9 hr9Var, boolean z) {
        boolean c = hr9Var.c();
        int i = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, aybVar, hr9Var, z, ii6.M0(c ? 2131745641 : 2131745645, null), ii6.M0(2131745649, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new sr9(hr9Var, (byte) 2));
    }

    public static void e(Context context, ayb aybVar, hr9 hr9Var, boolean z) {
        boolean c = hr9Var.c();
        int i = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, aybVar, hr9Var, z, ii6.M0(c ? 2131745640 : 2131745644, null), ii6.M0(2131745647, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new sr9(hr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ayb aybVar, hr9 hr9Var, boolean z) {
        boolean c = hr9Var.c();
        LinearLayout i = qs9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ii6.M0(2131745648, null);
        int i3 = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, aybVar, M0, pageButton == null ? "" : iv9.l(pageButton.text));
        i.addView(a, j3f.o(-1, 64));
        oi7 oi7Var = new oi7((Object) a, (Object) eVar, z, (Object) hr9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, aybVar, context) : new ie(0, aybVar, context);
        String M02 = ii6.M0(c ? 2131745639 : 2131745643, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ii6.M0(2131747473, null), new ug(c, (Object) oi7Var, (Object) a, (Object) hr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(ii6.M0(2131745646, null), new un9(oi7Var, (byte) 5));
            String M03 = ii6.M0(2131751557, null);
            sr9 sr9Var = new sr9(hr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = sr9Var;
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            deVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, aybVar);
    }

    public static void g(Context context, ayb aybVar, hr9 hr9Var, boolean z, String str, String str2, String str3, sr9 sr9Var) {
        LinearLayout i = qs9.i(context, 1);
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = ii6.M0(2131745648, null);
        int i2 = hr9Var.b;
        TL_iv.pageBlockButtonRow d = hr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, aybVar, M0, pageButton == null ? "" : iv9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, aybVar, str2, str3);
        i.addView(a, j3f.o(-1, 64));
        i.addView(a2, j3f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, aybVar, context) : new ie(0, aybVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(ii6.M0(2131747473, null), new fd8((Object) a, (Object) a2, (Object) sr9Var, (byte) 7));
        if (hr9Var.c()) {
            alertDialog$Builder.h(ii6.M0(2131751557, null), new sr9(hr9Var, (byte) 3));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, hr9Var.c() ? -3 : 0, aybVar);
    }

    public static void h(jr9 jr9Var, boolean z) {
        TL_iv.textButton textbutton;
        yr9 yr9Var = jr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (yr9Var == null || (textbutton = yr9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : iv9.l(jr9Var.e);
        jr9Var.f.r3(false);
        jr9Var.a.J(ii6.M0(z2 ? 2131745641 : 2131745645, null), ii6.M0(2131745649, null), l, false, !z, new ur9(jr9Var, (byte) 1));
    }

    public static void i(jr9 jr9Var, boolean z) {
        TL_iv.textButton textbutton;
        yr9 yr9Var = jr9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (yr9Var == null || (textbutton = yr9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        jr9Var.f.r3(false);
        jr9Var.a.J(ii6.M0(z2 ? 2131745640 : 2131745644, null), ii6.M0(2131745647, null), str, true, !z, new ur9(jr9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new fi4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i == 0 || !(deVar.d(i) instanceof TextView)) {
            return;
        }
        gzb.X((TextView) deVar.d(i), eyb.k7, aybVar);
    }

    public static void k(e eVar, boolean z, wr9 wr9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new un9(wr9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(om3Var);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        eVar.showAsSheet(om3Var, kh0Var);
    }
}
