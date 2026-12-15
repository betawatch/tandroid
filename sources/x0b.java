// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x0b extends jic {
    static {
        jic.h(new x0b());
    }

    public static kic i(int i, w0b w0bVar) {
        kic M = kic.M(x0b.class);
        M.v = 1;
        M.A = i;
        M.H = w0bVar;
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        String str;
        y0b y0bVar = (y0b) view;
        w0b w0bVar = (w0b) kicVar.H;
        int i = kicVar.A;
        Integer[] numArr = new Integer[1];
        y0bVar.s = i == 0;
        mf0 mf0Var = y0bVar.d;
        TextView textView = y0bVar.e;
        j35 j35Var = y0bVar.c;
        y0bVar.w = w0bVar;
        if (i == 0) {
            j35Var.e(null);
            j35Var.f(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = w0bVar.c;
            textView.setText(stargiftattributemodel.name);
            y0bVar.b(80, kicVar.H, stargiftattributemodel.document, true);
            mf0Var.setColorFilter(null);
            j35Var.B = gyb.xi;
            str = v4b.v1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = w0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = w0bVar.b;
            j35Var.e(stargiftattributebackdrop);
            j35Var.f(stargiftattributepattern);
            j35Var.B = gyb.X5;
            textView.setText(stargiftattributebackdrop.name);
            y0bVar.b(48, kicVar.H, stargiftattributepattern.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(hp2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = v4b.v1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = w0bVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = w0bVar.b;
            j35Var.e(stargiftattributebackdrop2);
            j35Var.f(stargiftattributepattern2);
            j35Var.B = gyb.X5;
            textView.setText(stargiftattributepattern2.name);
            y0bVar.b(64, kicVar.H, stargiftattributepattern2.document, false);
            mf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = v4b.v1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            izb.X(textView, gyb.d5, y0bVar.a);
        } else {
            izb.q(textView);
            textView.setTextColor(-1);
        }
        y0bVar.f.setText(str);
        y0bVar.h = numArr[0];
        y0bVar.a();
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new y0b(context, cybVar);
    }
}
