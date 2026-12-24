// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xma extends xkc {
    static {
        xkc.h(new xma());
    }

    public static ykc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        ykc M = ykc.M(xma.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        long j = ykcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        yma ymaVar = (yma) view;
        int i3 = ykcVar.k;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        CharSequence charSequence3 = ykcVar.o;
        TextView textView = ymaVar.e;
        TextView textView2 = ymaVar.f;
        ymaVar.n = (i == 0 && i2 == 0) ? false : true;
        ymaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        ymaVar.b.b(i, i2);
        ymaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ymaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        ymaVar.setValue(charSequence3);
        ymaVar.updateColors();
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new yma(context, k0cVar);
    }
}
