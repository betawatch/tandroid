// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class web {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ayb aybVar) {
        int i = glc.t0;
        Context context = eVar.getContext();
        b04 b04Var = new b04(aybVar, context, true, false);
        b04Var.u1 = new wf(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            b04Var.show();
        } else {
            eVar.showDialog(b04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ayb aybVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
            String M0 = ii6.M0(2131744419, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131744420, null);
            alertDialog$Builder.j(ii6.M0(2131751557, null), new y0a(runnable, stickerSet, (byte) 8));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, aybVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ayb aybVar, Context context, smc smcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        boolean z = stickerSet != null;
        String M0 = ii6.M0(z ? 2131751181 : 2131747973, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131744424, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(24.0f), 0, bm.M(20.0f), 0);
        ueb uebVar = new ueb(context);
        int i = eyb.d5;
        gzb.X(uebVar, i, aybVar);
        uebVar.setInputType(16385);
        uebVar.setTextSize(1, 16.0f);
        gzb.X(uebVar, i, aybVar);
        gzb.l(uebVar, 36, eyb.gg, aybVar);
        gzb.l(uebVar, 35, eyb.F6, aybVar);
        uebVar.setSingleLine(true);
        uebVar.setFocusable(true);
        uebVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new l52(uebVar, (byte) 2)});
        gzb.F(uebVar, eyb.e6, eyb.f6, eyb.j7, aybVar);
        uebVar.setImeOptions(6);
        uebVar.setBackground(null);
        uebVar.requestFocus();
        uebVar.setPadding(bm.M(ii6.a0 ? 28.0f : 0.0f), 0, bm.M(ii6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(uebVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(eyb.v0(null, eyb.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, j3f.d(26, 20.0f, (ii6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        uebVar.addTextChangedListener(new veb(numberTextView, uebVar));
        if (z) {
            uebVar.setText(stickerSet.title);
            uebVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        deVar.H = (byte) 4;
        alertDialog$Builder.j(ii6.M0(z ? 2131751313 : 2131751712, null), new ug(uebVar, smcVar, context, z));
        alertDialog$Builder.g(ii6.M0(2131752564, null), new npa(uebVar, (byte) 17));
        de o = alertDialog$Builder.o();
        o.k0 = false;
        uebVar.setOnEditorActionListener(new rz9(o, (byte) 1));
    }
}
