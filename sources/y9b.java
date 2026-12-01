// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class y9b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ysb ysbVar) {
        int i = bgc.t0;
        Context context = eVar.getContext();
        jy3 jy3Var = new jy3(ysbVar, context, true, false);
        jy3Var.u1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            jy3Var.show();
        } else {
            eVar.showDialog(jy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ysb ysbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
            String M0 = ve6.M0(2131744508, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131744509, null);
            alertDialog$Builder.j(ve6.M0(2131751555, null), new t1a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, ysbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ysb ysbVar, Context context, lhc lhcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        boolean z = stickerSet != null;
        String M0 = ve6.M0(z ? 2131751179 : 2131748008, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        w9b w9bVar = new w9b(context);
        int i = ctb.j5;
        aub.X(w9bVar, i, ysbVar);
        w9bVar.setInputType(16385);
        w9bVar.setTextSize(1, 16.0f);
        aub.X(w9bVar, i, ysbVar);
        aub.l(w9bVar, 36, ctb.mg, ysbVar);
        aub.l(w9bVar, 35, ctb.L6, ysbVar);
        w9bVar.setSingleLine(true);
        w9bVar.setFocusable(true);
        w9bVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new t42(w9bVar, (byte) 2)});
        aub.F(w9bVar, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        w9bVar.setImeOptions(6);
        w9bVar.setBackground(null);
        w9bVar.requestFocus();
        w9bVar.setPadding(gl.M(ve6.a0 ? 28.0f : 0.0f), 0, gl.M(ve6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(w9bVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(ctb.w0(null, ctb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, uxe.d(26, 20.0f, (ve6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        w9bVar.addTextChangedListener(new x9b(numberTextView, w9bVar));
        if (z) {
            w9bVar.setText(stickerSet.title);
            w9bVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        hdVar.H = (byte) 4;
        alertDialog$Builder.j(ve6.M0(z ? 2131751311 : 2131751710, null), new zf(w9bVar, lhcVar, context, z));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new cla(w9bVar, (byte) 17));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        w9bVar.setOnEditorActionListener(new lv9(o, (byte) 1));
    }
}
