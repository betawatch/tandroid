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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class xy9 {
    public static EditTextBoldCursor a(Context context, f6c f6cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        m7c.X(editTextBoldCursor, j6c.d5, f6cVar);
        editTextBoldCursor.setHintText(str);
        m7c.l(editTextBoldCursor, 34, j6c.B6, f6cVar);
        m7c.l(editTextBoldCursor, 35, j6c.F6, f6cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        m7c.F(editTextBoldCursor, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        m7c.C(editTextBoldCursor, j6c.fg, f6cVar);
        m7c.l(editTextBoldCursor, 36, j6c.gg, f6cVar);
        return editTextBoldCursor;
    }

    public static y56 b(y56 y56Var, e eVar, final jy9 jy9Var, final boolean z) {
        TL_iv.textButton textbutton;
        yy9 yy9Var = jy9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (yy9Var == null || (textbutton = yy9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            y56Var.b(R.drawable.media_link_24, on6.M0(2131752185, null), new Runnable() { // from class: ty9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    jy9 jy9Var2 = jy9Var;
                    switch (b3) {
                        case 0:
                            xy9.i(jy9Var2, z2);
                            break;
                        default:
                            xy9.h(jy9Var2, z2);
                            break;
                    }
                }
            }, false);
            y56Var.b(R.drawable.msg_copy, on6.M0(2131751726, null), new Runnable() { // from class: ty9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    jy9 jy9Var2 = jy9Var;
                    switch (b3) {
                        case 0:
                            xy9.i(jy9Var2, z2);
                            break;
                        default:
                            xy9.h(jy9Var2, z2);
                            break;
                    }
                }
            }, false);
            y56Var.b(R.drawable.left_status_profile, on6.M0(2131745602, null), new w37((Object) eVar, (Object) jy9Var, z, (byte) 20), false);
            y56Var.c0();
            return y56Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(jy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(jy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            jy9Var.f.r3(true);
            k(eVar, z, new uy9(jy9Var, (byte) 2));
        }
        return null;
    }

    public static y56 c(y56 y56Var, e eVar, final Context context, final f6c f6cVar, final hy9 hy9Var, final boolean z) {
        int i = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            y56Var.b(R.drawable.media_link_24, on6.M0(2131752185, null), new Runnable() { // from class: vy9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    hy9 hy9Var2 = hy9Var;
                    f6c f6cVar2 = f6cVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            xy9.e(context2, f6cVar2, hy9Var2, z2);
                            break;
                        default:
                            xy9.d(context2, f6cVar2, hy9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            y56Var.b(R.drawable.msg_copy, on6.M0(2131751726, null), new Runnable() { // from class: vy9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    hy9 hy9Var2 = hy9Var;
                    f6c f6cVar2 = f6cVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            xy9.e(context2, f6cVar2, hy9Var2, z2);
                            break;
                        default:
                            xy9.d(context2, f6cVar2, hy9Var2, z2);
                            break;
                    }
                }
            }, false);
            y56Var.b(R.drawable.left_status_profile, on6.M0(2131745602, null), new bn7(eVar, (Object) context, (Object) f6cVar, (Object) hy9Var, z, (byte) 17), false);
            y56Var.c0();
            return y56Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, f6cVar, hy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, f6cVar, hy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, f6cVar, hy9Var, z);
        }
        return null;
    }

    public static void d(Context context, f6c f6cVar, hy9 hy9Var, boolean z) {
        boolean c = hy9Var.c();
        int i = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, f6cVar, hy9Var, z, on6.M0(c ? 2131745605 : 2131745609, null), on6.M0(2131745613, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new sy9(hy9Var, (byte) 2));
    }

    public static void e(Context context, f6c f6cVar, hy9 hy9Var, boolean z) {
        boolean c = hy9Var.c();
        int i = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, f6cVar, hy9Var, z, on6.M0(c ? 2131745604 : 2131745608, null), on6.M0(2131745611, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new sy9(hy9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, f6c f6cVar, hy9 hy9Var, boolean z) {
        boolean c = hy9Var.c();
        LinearLayout k = le9.k(context, 1);
        int i = 0;
        k.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        String M0 = on6.M0(2131745612, null);
        int i2 = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, f6cVar, M0, pageButton == null ? "" : i2a.l(pageButton.text));
        k.addView(a, zdf.o(-1, 64));
        ho7 ho7Var = new ho7((Object) a, (Object) eVar, z, (Object) hy9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, f6cVar, context) : new je(0, f6cVar, context);
        String M02 = on6.M0(c ? 2131745603 : 2131745607, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M02;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131747437, null), new vg(c, (Object) ho7Var, (Object) a, (Object) hy9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(on6.M0(2131745610, null), new dp9((Object) ho7Var, (byte) 7));
            String M03 = on6.M0(2131751557, null);
            sy9 sy9Var = new sy9(hy9Var, (byte) 1);
            eeVar.t0 = M03;
            eeVar.u0 = sy9Var;
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i, f6cVar);
    }

    public static void g(Context context, f6c f6cVar, hy9 hy9Var, boolean z, String str, String str2, String str3, sy9 sy9Var) {
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        String M0 = on6.M0(2131745612, null);
        int i = hy9Var.b;
        TL_iv.pageBlockButtonRow d = hy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, f6cVar, M0, pageButton == null ? "" : i2a.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, f6cVar, str2, str3);
        k.addView(a, zdf.o(-1, 64));
        k.addView(a2, zdf.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, f6cVar, context) : new je(0, f6cVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(k);
        alertDialog$Builder.j(on6.M0(2131747437, null), new xj8((Object) a, (Object) a2, (Object) sy9Var, (byte) 7));
        if (hy9Var.c()) {
            alertDialog$Builder.h(on6.M0(2131751557, null), new sy9(hy9Var, (byte) 3));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, hy9Var.c() ? -3 : 0, f6cVar);
    }

    public static void h(jy9 jy9Var, boolean z) {
        TL_iv.textButton textbutton;
        yy9 yy9Var = jy9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (yy9Var == null || (textbutton = yy9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : i2a.l(jy9Var.e);
        jy9Var.f.r3(false);
        jy9Var.a.J(on6.M0(z2 ? 2131745605 : 2131745609, null), on6.M0(2131745613, null), l, false, !z, new uy9(jy9Var, (byte) 1));
    }

    public static void i(jy9 jy9Var, boolean z) {
        TL_iv.textButton textbutton;
        yy9 yy9Var = jy9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (yy9Var == null || (textbutton = yy9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        jy9Var.f.r3(false);
        jy9Var.a.J(on6.M0(z2 ? 2131745604 : 2131745608, null), on6.M0(2131745611, null), str, true, !z, new uy9(jy9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, f6c f6cVar) {
        ee eeVar = alertDialog$Builder.a;
        eeVar.setOnShowListener(new ul4(editTextBoldCursor, (byte) 1));
        eeVar.r(250L);
        if (i == 0 || !(eeVar.d(i) instanceof TextView)) {
            return;
        }
        m7c.X((TextView) eeVar.d(i), j6c.k7, f6cVar);
    }

    public static void k(e eVar, boolean z, wy9 wy9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        bp3 bp3Var = new bp3(bundle);
        bp3Var.H2 = new dp9((Object) wy9Var, (byte) 6);
        if (!z) {
            eVar.presentFragment(bp3Var);
            return;
        }
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        eVar.showAsSheet(bp3Var, vh0Var);
    }
}
