// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class z9b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, atb atbVar) {
        int i = dgc.t0;
        Context context = eVar.getContext();
        iy3 iy3Var = new iy3(atbVar, context, true, false);
        iy3Var.u1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            iy3Var.show();
        } else {
            eVar.showDialog(iy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, atb atbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
            String M0 = ue6.M0(2131744503, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131744504, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new u1a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, atbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, atb atbVar, Context context, ohc ohcVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        boolean z = stickerSet != null;
        String M0 = ue6.M0(z ? 2131751179 : 2131748005, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131744508, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        x9b x9bVar = new x9b(context);
        int i = etb.j5;
        cub.X(x9bVar, i, atbVar);
        x9bVar.setInputType(16385);
        x9bVar.setTextSize(1, 16.0f);
        cub.X(x9bVar, i, atbVar);
        cub.l(x9bVar, 36, etb.mg, atbVar);
        cub.l(x9bVar, 35, etb.L6, atbVar);
        x9bVar.setSingleLine(true);
        x9bVar.setFocusable(true);
        x9bVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new t42(x9bVar, (byte) 2)});
        cub.F(x9bVar, etb.k6, etb.l6, etb.p7, atbVar);
        x9bVar.setImeOptions(6);
        x9bVar.setBackground(null);
        x9bVar.requestFocus();
        x9bVar.setPadding(gl.M(ue6.a0 ? 28.0f : 0.0f), 0, gl.M(ue6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(x9bVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(etb.w0(null, etb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, vxe.d(26, 20.0f, (ue6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        x9bVar.addTextChangedListener(new y9b(numberTextView, x9bVar));
        if (z) {
            x9bVar.setText(stickerSet.title);
            x9bVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        hdVar.H = (byte) 4;
        alertDialog$Builder.j(ue6.M0(z ? 2131751311 : 2131751710, null), new zf(x9bVar, ohcVar, context, z));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new ioa(x9bVar, (byte) 16));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        x9bVar.setOnEditorActionListener(new mv9(o, (byte) 1));
    }
}
