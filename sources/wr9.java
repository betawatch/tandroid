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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class wr9 {
    public static EditTextBoldCursor a(Context context, yxb yxbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        ezb.X(editTextBoldCursor, cyb.d5, yxbVar);
        editTextBoldCursor.setHintText(str);
        ezb.l(editTextBoldCursor, 34, cyb.B6, yxbVar);
        ezb.l(editTextBoldCursor, 35, cyb.F6, yxbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        ezb.F(editTextBoldCursor, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        ezb.C(editTextBoldCursor, cyb.fg, yxbVar);
        ezb.l(editTextBoldCursor, 36, cyb.gg, yxbVar);
        return editTextBoldCursor;
    }

    public static s06 b(s06 s06Var, e eVar, final ir9 ir9Var, final boolean z) {
        TL_iv.textButton textbutton;
        xr9 xr9Var = ir9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (xr9Var == null || (textbutton = xr9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            s06Var.b(R.drawable.media_link_24, hi6.M0(2131752185, null), new Runnable() { // from class: sr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    ir9 ir9Var2 = ir9Var;
                    switch (b3) {
                        case 0:
                            wr9.i(ir9Var2, z2);
                            break;
                        default:
                            wr9.h(ir9Var2, z2);
                            break;
                    }
                }
            }, false);
            s06Var.b(R.drawable.msg_copy, hi6.M0(2131751726, null), new Runnable() { // from class: sr9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    ir9 ir9Var2 = ir9Var;
                    switch (b3) {
                        case 0:
                            wr9.i(ir9Var2, z2);
                            break;
                        default:
                            wr9.h(ir9Var2, z2);
                            break;
                    }
                }
            }, false);
            s06Var.b(R.drawable.left_status_profile, hi6.M0(2131745638, null), new hy6((Object) eVar, (Object) ir9Var, z, (byte) 19), false);
            s06Var.c0();
            return s06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(ir9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(ir9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            ir9Var.f.r3(true);
            k(eVar, z, new tr9(ir9Var, (byte) 2));
        }
        return null;
    }

    public static s06 c(s06 s06Var, e eVar, final Context context, final yxb yxbVar, final gr9 gr9Var, final boolean z) {
        int i = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            s06Var.b(R.drawable.media_link_24, hi6.M0(2131752185, null), new Runnable() { // from class: ur9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    gr9 gr9Var2 = gr9Var;
                    yxb yxbVar2 = yxbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            wr9.e(context2, yxbVar2, gr9Var2, z2);
                            break;
                        default:
                            wr9.d(context2, yxbVar2, gr9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            s06Var.b(R.drawable.msg_copy, hi6.M0(2131751726, null), new Runnable() { // from class: ur9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    gr9 gr9Var2 = gr9Var;
                    yxb yxbVar2 = yxbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            wr9.e(context2, yxbVar2, gr9Var2, z2);
                            break;
                        default:
                            wr9.d(context2, yxbVar2, gr9Var2, z2);
                            break;
                    }
                }
            }, false);
            s06Var.b(R.drawable.left_status_profile, hi6.M0(2131745638, null), new ih7(eVar, (Object) context, (Object) yxbVar, (Object) gr9Var, z, (byte) 17), false);
            s06Var.c0();
            return s06Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, yxbVar, gr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, yxbVar, gr9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, yxbVar, gr9Var, z);
        }
        return null;
    }

    public static void d(Context context, yxb yxbVar, gr9 gr9Var, boolean z) {
        boolean c = gr9Var.c();
        int i = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, yxbVar, gr9Var, z, hi6.M0(c ? 2131745641 : 2131745645, null), hi6.M0(2131745649, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new rr9(gr9Var, (byte) 2));
    }

    public static void e(Context context, yxb yxbVar, gr9 gr9Var, boolean z) {
        boolean c = gr9Var.c();
        int i = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, yxbVar, gr9Var, z, hi6.M0(c ? 2131745640 : 2131745644, null), hi6.M0(2131745647, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new rr9(gr9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, yxb yxbVar, gr9 gr9Var, boolean z) {
        boolean c = gr9Var.c();
        LinearLayout i = ps9.i(context, 1);
        int i2 = 0;
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = hi6.M0(2131745648, null);
        int i3 = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, yxbVar, M0, pageButton == null ? "" : hv9.l(pageButton.text));
        i.addView(a, h3f.o(-1, 64));
        ni7 ni7Var = new ni7((Object) a, (Object) eVar, z, (Object) gr9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, yxbVar, context) : new ie(0, yxbVar, context);
        String M02 = hi6.M0(c ? 2131745639 : 2131745643, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(hi6.M0(2131747473, null), new ug(c, (Object) ni7Var, (Object) a, (Object) gr9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(hi6.M0(2131745646, null), new tn9(ni7Var, (byte) 5));
            String M03 = hi6.M0(2131751557, null);
            rr9 rr9Var = new rr9(gr9Var, (byte) 1);
            deVar.q0 = M03;
            deVar.r0 = rr9Var;
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.H0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i2, yxbVar);
    }

    public static void g(Context context, yxb yxbVar, gr9 gr9Var, boolean z, String str, String str2, String str3, rr9 rr9Var) {
        LinearLayout i = ps9.i(context, 1);
        i.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        String M0 = hi6.M0(2131745648, null);
        int i2 = gr9Var.b;
        TL_iv.pageBlockButtonRow d = gr9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, yxbVar, M0, pageButton == null ? "" : hv9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, yxbVar, str2, str3);
        i.addView(a, h3f.o(-1, 64));
        i.addView(a2, h3f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, yxbVar, context) : new ie(0, yxbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(hi6.M0(2131747473, null), new ed8((Object) a, (Object) a2, (Object) rr9Var, (byte) 7));
        if (gr9Var.c()) {
            alertDialog$Builder.h(hi6.M0(2131751557, null), new rr9(gr9Var, (byte) 3));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, gr9Var.c() ? -3 : 0, yxbVar);
    }

    public static void h(ir9 ir9Var, boolean z) {
        TL_iv.textButton textbutton;
        xr9 xr9Var = ir9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (xr9Var == null || (textbutton = xr9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : hv9.l(ir9Var.e);
        ir9Var.f.r3(false);
        ir9Var.a.J(hi6.M0(z2 ? 2131745641 : 2131745645, null), hi6.M0(2131745649, null), l, false, !z, new tr9(ir9Var, (byte) 1));
    }

    public static void i(ir9 ir9Var, boolean z) {
        TL_iv.textButton textbutton;
        xr9 xr9Var = ir9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (xr9Var == null || (textbutton = xr9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        ir9Var.f.r3(false);
        ir9Var.a.J(hi6.M0(z2 ? 2131745640 : 2131745644, null), hi6.M0(2131745647, null), str, true, !z, new tr9(ir9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(new ei4(editTextBoldCursor, (byte) 1));
        deVar.r(250L);
        if (i == 0 || !(deVar.d(i) instanceof TextView)) {
            return;
        }
        ezb.X((TextView) deVar.d(i), cyb.k7, yxbVar);
    }

    public static void k(e eVar, boolean z, vr9 vr9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        om3 om3Var = new om3(bundle);
        om3Var.E2 = new tn9(vr9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(om3Var);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        eVar.showAsSheet(om3Var, kh0Var);
    }
}
