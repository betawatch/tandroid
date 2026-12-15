// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class yeb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, cyb cybVar) {
        int i = ilc.t0;
        Context context = eVar.getContext();
        b04 b04Var = new b04(cybVar, context, true, false);
        b04Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            b04Var.show();
        } else {
            eVar.showDialog(b04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, cyb cybVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
            String M0 = ki6.M0(2131744419, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131744420, null);
            alertDialog$Builder.j(ki6.M0(2131751557, null), new a1a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, cybVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, cyb cybVar, Context context, vmc vmcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        boolean z = stickerSet != null;
        String M0 = ki6.M0(z ? 2131751181 : 2131747973, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131744424, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        web webVar = new web(context);
        int i = gyb.d5;
        izb.X(webVar, i, cybVar);
        webVar.setInputType(16385);
        webVar.setTextSize(1, 16.0f);
        izb.X(webVar, i, cybVar);
        izb.l(webVar, 36, gyb.gg, cybVar);
        izb.l(webVar, 35, gyb.F6, cybVar);
        webVar.setSingleLine(true);
        webVar.setFocusable(true);
        webVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(webVar, (byte) 2)});
        izb.F(webVar, gyb.e6, gyb.f6, gyb.j7, cybVar);
        webVar.setImeOptions(6);
        webVar.setBackground(null);
        webVar.requestFocus();
        webVar.setPadding(bm.M(ki6.a0 ? 28.0f : 0.0f), 0, bm.M(ki6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(webVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(gyb.v0(null, gyb.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, l3f.d(26, 20.0f, (ki6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        webVar.addTextChangedListener(new xeb(numberTextView, webVar));
        if (z) {
            webVar.setText(stickerSet.title);
            webVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        alertDialog$Builder.j(ki6.M0(z ? 2131751313 : 2131751712, null), new ug(webVar, vmcVar, context, z));
        alertDialog$Builder.g(ki6.M0(2131752564, null), new ppa(webVar, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        webVar.setOnEditorActionListener(new tz9(o, (byte) 1));
    }
}
