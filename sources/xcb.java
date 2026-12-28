// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xcb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, wie wieVar) {
        int i = b6f.w0;
        Context context = eVar.getContext();
        v04 v04Var = new v04(wieVar, context, true, false);
        v04Var.x1 = new tg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            v04Var.show();
        } else {
            eVar.showDialog(v04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, wie wieVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
            String M0 = ki6.M0(2131744312, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131744313, null);
            alertDialog$Builder.j(ki6.M0(2131751521, null), new dx9(runnable, stickerSet, (byte) 10));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, wieVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, wie wieVar, Context context, w7f w7fVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        boolean z = stickerSet != null;
        String M0 = ki6.M0(z ? 2131751145 : 2131747896, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(24.0f), 0, nm.M(20.0f), 0);
        vcb vcbVar = new vcb(context);
        int i = aje.d5;
        cke.X(vcbVar, i, wieVar);
        vcbVar.setInputType(16385);
        vcbVar.setTextSize(1, 16.0f);
        cke.X(vcbVar, i, wieVar);
        cke.l(vcbVar, 36, aje.gg, wieVar);
        cke.l(vcbVar, 35, aje.F6, wieVar);
        vcbVar.setSingleLine(true);
        vcbVar.setFocusable(true);
        vcbVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new e52(vcbVar, (byte) 2)});
        cke.F(vcbVar, aje.e6, aje.f6, aje.j7, wieVar);
        vcbVar.setImeOptions(6);
        vcbVar.setBackground(null);
        vcbVar.requestFocus();
        vcbVar.setPadding(nm.M(ki6.a0 ? 28.0f : 0.0f), 0, nm.M(ki6.a0 ? 0.0f : 28.0f), 0);
        frameLayout.addView(vcbVar);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(aje.v0(null, aje.v6, false));
        numberTextView.setImportantForAccessibility(2);
        frameLayout.addView(numberTextView, nqh.d(26, 20.0f, (ki6.a0 ? 3 : 5) | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        vcbVar.addTextChangedListener(new wcb(numberTextView, vcbVar));
        if (z) {
            vcbVar.setText(stickerSet.title);
            vcbVar.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        zeVar.K = (byte) 4;
        alertDialog$Builder.j(ki6.M0(z ? 2131751277 : 2131751676, null), new rh(vcbVar, w7fVar, context, z));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new saa(vcbVar, (byte) 22));
        ze o = alertDialog$Builder.o();
        o.n0 = false;
        vcbVar.setOnEditorActionListener(new bz9(o, (byte) 1));
    }
}
