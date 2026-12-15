// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class veb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, yxb yxbVar) {
        int i = dlc.t0;
        Context context = eVar.getContext();
        a04 a04Var = new a04(yxbVar, context, true, false);
        a04Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            a04Var.show();
        } else {
            eVar.showDialog(a04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, yxb yxbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
            String M0 = hi6.M0(2131744419, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131744420, null);
            alertDialog$Builder.j(hi6.M0(2131751557, null), new x0a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, yxbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, yxb yxbVar, Context context, qmc qmcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        boolean z = stickerSet != null;
        String M0 = hi6.M0(z ? 2131751181 : 2131747973, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131744424, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        teb tebVar = new teb(context);
        int i = cyb.d5;
        ezb.X(tebVar, i, yxbVar);
        tebVar.setInputType(16385);
        tebVar.setTextSize(1, 16.0f);
        ezb.X(tebVar, i, yxbVar);
        ezb.l(tebVar, 36, cyb.gg, yxbVar);
        ezb.l(tebVar, 35, cyb.F6, yxbVar);
        tebVar.setSingleLine(true);
        tebVar.setFocusable(true);
        tebVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(tebVar, (byte) 2)});
        ezb.F(tebVar, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        tebVar.setImeOptions(6);
        tebVar.setBackground(null);
        tebVar.requestFocus();
        tebVar.setPadding(bm.M(hi6.a0 ? 28.0f : 0.0f), 0, bm.M(hi6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(tebVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(cyb.v0(null, cyb.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, h3f.d(26, 20.0f, (hi6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        tebVar.addTextChangedListener(new ueb(numberTextView, tebVar));
        if (z) {
            tebVar.setText(stickerSet.title);
            tebVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        alertDialog$Builder.j(hi6.M0(z ? 2131751313 : 2131751712, null), new ug(tebVar, qmcVar, context, z));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new mpa(tebVar, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        tebVar.setOnEditorActionListener(new qz9(o, (byte) 1));
    }
}
