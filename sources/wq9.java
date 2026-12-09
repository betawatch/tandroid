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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class wq9 {
    public static EditTextBoldCursor a(Context context, iwb iwbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        lxb.X(editTextBoldCursor, nwb.j5, iwbVar);
        editTextBoldCursor.setHintText(str);
        lxb.l(editTextBoldCursor, 34, nwb.H6, iwbVar);
        lxb.l(editTextBoldCursor, 35, nwb.L6, iwbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        lxb.F(editTextBoldCursor, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        lxb.C(editTextBoldCursor, nwb.lg, iwbVar);
        lxb.l(editTextBoldCursor, 36, nwb.mg, iwbVar);
        return editTextBoldCursor;
    }

    public static wz5 b(wz5 wz5Var, e eVar, final iq9 iq9Var, final boolean z) {
        TL_iv.textButton textbutton;
        xq9 xq9Var = iq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (xq9Var == null || (textbutton = xq9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            wz5Var.b(R.drawable.media_link_24, kh6.M0(2131752184, null), new Runnable() { // from class: sq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    iq9 iq9Var2 = iq9Var;
                    switch (b3) {
                        case 0:
                            wq9.i(iq9Var2, z2);
                            break;
                        default:
                            wq9.h(iq9Var2, z2);
                            break;
                    }
                }
            }, false);
            wz5Var.b(R.drawable.msg_copy, kh6.M0(2131751725, null), new Runnable() { // from class: sq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    iq9 iq9Var2 = iq9Var;
                    switch (b3) {
                        case 0:
                            wq9.i(iq9Var2, z2);
                            break;
                        default:
                            wq9.h(iq9Var2, z2);
                            break;
                    }
                }
            }, false);
            wz5Var.b(R.drawable.left_status_profile, kh6.M0(2131745662, null), new ox6((Object) eVar, (Object) iq9Var, z, (byte) 20), false);
            wz5Var.c0();
            return wz5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(iq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(iq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            iq9Var.f.r3(true);
            k(eVar, z, new tq9(iq9Var, (byte) 2));
        }
        return null;
    }

    public static wz5 c(wz5 wz5Var, e eVar, final Context context, final iwb iwbVar, final gq9 gq9Var, final boolean z) {
        int i = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            wz5Var.b(R.drawable.media_link_24, kh6.M0(2131752184, null), new Runnable() { // from class: uq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    gq9 gq9Var2 = gq9Var;
                    iwb iwbVar2 = iwbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            wq9.e(context2, iwbVar2, gq9Var2, z2);
                            break;
                        default:
                            wq9.d(context2, iwbVar2, gq9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            wz5Var.b(R.drawable.msg_copy, kh6.M0(2131751725, null), new Runnable() { // from class: uq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    gq9 gq9Var2 = gq9Var;
                    iwb iwbVar2 = iwbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            wq9.e(context2, iwbVar2, gq9Var2, z2);
                            break;
                        default:
                            wq9.d(context2, iwbVar2, gq9Var2, z2);
                            break;
                    }
                }
            }, false);
            wz5Var.b(R.drawable.left_status_profile, kh6.M0(2131745662, null), new vg7(eVar, (Object) context, (Object) iwbVar, (Object) gq9Var, z, (byte) 17), false);
            wz5Var.c0();
            return wz5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, iwbVar, gq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, iwbVar, gq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, iwbVar, gq9Var, z);
        }
        return null;
    }

    public static void d(Context context, iwb iwbVar, gq9 gq9Var, boolean z) {
        boolean c = gq9Var.c();
        int i = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, iwbVar, gq9Var, z, kh6.M0(c ? 2131745665 : 2131745669, null), kh6.M0(2131745673, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new rq9(gq9Var, (byte) 2));
    }

    public static void e(Context context, iwb iwbVar, gq9 gq9Var, boolean z) {
        boolean c = gq9Var.c();
        int i = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, iwbVar, gq9Var, z, kh6.M0(c ? 2131745664 : 2131745668, null), kh6.M0(2131745671, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new rq9(gq9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, iwb iwbVar, gq9 gq9Var, boolean z) {
        boolean c = gq9Var.c();
        LinearLayout j = op9.j(context, 1);
        int i = 0;
        j.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = kh6.M0(2131745672, null);
        int i2 = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, iwbVar, M0, pageButton == null ? "" : hu9.l(pageButton.text));
        j.addView(a, k1f.o(-1, 64));
        nh7 nh7Var = new nh7((Object) a, (Object) eVar, z, (Object) gq9Var, (byte) 13);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, iwbVar, context) : new ie(0, iwbVar, context);
        String M02 = kh6.M0(c ? 2131745663 : 2131745667, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ug(c, (Object) nh7Var, (Object) a, (Object) gq9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(kh6.M0(2131745670, null), new qj9(nh7Var, (byte) 6));
            String M03 = kh6.M0(2131751556, null);
            rq9 rq9Var = new rq9(gq9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = rq9Var;
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.H0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        }
        j(alertDialog$Builder, a, i, iwbVar);
    }

    public static void g(Context context, iwb iwbVar, gq9 gq9Var, boolean z, String str, String str2, String str3, rq9 rq9Var) {
        LinearLayout j = op9.j(context, 1);
        j.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = kh6.M0(2131745672, null);
        int i = gq9Var.b;
        TL_iv.pageBlockButtonRow d = gq9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, iwbVar, M0, pageButton == null ? "" : hu9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, iwbVar, str2, str3);
        j.addView(a, k1f.o(-1, 64));
        j.addView(a2, k1f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, iwbVar, context) : new ie(0, iwbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ic8((Object) a, (Object) a2, (Object) rq9Var, (byte) 7));
        if (gq9Var.c()) {
            alertDialog$Builder.h(kh6.M0(2131751556, null), new rq9(gq9Var, (byte) 3));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        } else {
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, gq9Var.c() ? -3 : 0, iwbVar);
    }

    public static void h(iq9 iq9Var, boolean z) {
        TL_iv.textButton textbutton;
        xq9 xq9Var = iq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (xq9Var == null || (textbutton = xq9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : hu9.l(iq9Var.e);
        iq9Var.f.r3(false);
        iq9Var.a.J(kh6.M0(z2 ? 2131745665 : 2131745669, null), kh6.M0(2131745673, null), l, false, !z, new tq9(iq9Var, (byte) 1));
    }

    public static void i(iq9 iq9Var, boolean z) {
        TL_iv.textButton textbutton;
        xq9 xq9Var = iq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (xq9Var == null || (textbutton = xq9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        iq9Var.f.r3(false);
        iq9Var.a.J(kh6.M0(z2 ? 2131745664 : 2131745668, null), kh6.M0(2131745671, null), str, true, !z, new tq9(iq9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new qh4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i == 0 || !(deVar.d(i) instanceof TextView)) {
            return;
        }
        lxb.X((TextView) deVar.d(i), nwb.q7, iwbVar);
    }

    public static void k(e eVar, boolean z, vq9 vq9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        bm3 bm3Var = new bm3(bundle);
        bm3Var.E2 = new qj9(vq9Var, (byte) 5);
        if (!z) {
            eVar.presentFragment(bm3Var);
            return;
        }
        jh0 jh0Var = new jh0();
        jh0Var.a = true;
        eVar.showAsSheet(bm3Var, jh0Var);
    }
}
