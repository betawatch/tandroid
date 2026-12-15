// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vka extends fic {
    static {
        fic.h(new vka());
    }

    public static gic i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        gic M = gic.M(vka.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        long j = gicVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        wka wkaVar = (wka) view;
        int i3 = gicVar.k;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        CharSequence charSequence3 = gicVar.o;
        TextView textView = wkaVar.e;
        TextView textView2 = wkaVar.f;
        wkaVar.n = (i == 0 && i2 == 0) ? false : true;
        wkaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        wkaVar.b.b(i, i2);
        wkaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        wkaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        wkaVar.setValue(charSequence3);
        wkaVar.updateColors();
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new wka(context, yxbVar);
    }
}
