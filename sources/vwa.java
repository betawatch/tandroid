// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vwa extends bec {
    static {
        bec.h(new vwa());
    }

    public static cec i(int i, uwa uwaVar) {
        cec L = cec.L(vwa.class);
        L.v = 1;
        L.A = i;
        L.H = uwaVar;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        String str;
        wwa wwaVar = (wwa) view;
        uwa uwaVar = (uwa) cecVar.H;
        int i = cecVar.A;
        Integer[] numArr = new Integer[1];
        wwaVar.s = i == 0;
        bf0 bf0Var = wwaVar.d;
        TextView textView = wwaVar.e;
        z05 z05Var = wwaVar.c;
        wwaVar.w = uwaVar;
        if (i == 0) {
            z05Var.d(null);
            z05Var.e(null);
            TL_stars.starGiftAttributeModel stargiftattributemodel = uwaVar.c;
            textView.setText(stargiftattributemodel.name);
            wwaVar.b(80, cecVar.H, stargiftattributemodel.document, true);
            bf0Var.setColorFilter(null);
            z05Var.z = wtb.Fi;
            str = q0b.u1(stargiftattributemodel.rarity, numArr);
        } else if (i == 1) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uwaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern = uwaVar.b;
            z05Var.d(stargiftattributebackdrop);
            z05Var.e(stargiftattributepattern);
            z05Var.z = wtb.d6;
            textView.setText(stargiftattributebackdrop.name);
            wwaVar.b(48, cecVar.H, stargiftattributepattern.document, false);
            bf0Var.setColorFilter(new PorterDuffColorFilter(mo2.o(stargiftattributebackdrop.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = q0b.u1(stargiftattributebackdrop.rarity, numArr);
        } else if (i == 2) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = uwaVar.a;
            TL_stars.starGiftAttributePattern stargiftattributepattern2 = uwaVar.b;
            z05Var.d(stargiftattributebackdrop2);
            z05Var.e(stargiftattributepattern2);
            z05Var.z = wtb.d6;
            textView.setText(stargiftattributepattern2.name);
            wwaVar.b(64, cecVar.H, stargiftattributepattern2.document, false);
            bf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = q0b.u1(stargiftattributepattern2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            uub.X(textView, wtb.j5, wwaVar.a);
        } else {
            uub.q(textView);
            textView.setTextColor(-1);
        }
        wwaVar.f.setText(str);
        wwaVar.h = numArr[0];
        wwaVar.a();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new wwa(context, stbVar);
    }
}
