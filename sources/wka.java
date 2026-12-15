// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wka extends hic {
    static {
        hic.h(new wka());
    }

    public static iic i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        iic M = iic.M(wka.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        long j = iicVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        xka xkaVar = (xka) view;
        int i3 = iicVar.k;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        CharSequence charSequence3 = iicVar.o;
        TextView textView = xkaVar.e;
        TextView textView2 = xkaVar.f;
        xkaVar.n = (i == 0 && i2 == 0) ? false : true;
        xkaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        xkaVar.b.b(i, i2);
        xkaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        xkaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        xkaVar.setValue(charSequence3);
        xkaVar.updateColors();
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new xka(context, aybVar);
    }
}
