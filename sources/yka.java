// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yka extends jic {
    static {
        jic.h(new yka());
    }

    public static kic i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        kic M = kic.M(yka.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        long j = kicVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        zka zkaVar = (zka) view;
        int i3 = kicVar.k;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        CharSequence charSequence3 = kicVar.o;
        TextView textView = zkaVar.e;
        TextView textView2 = zkaVar.f;
        zkaVar.n = (i == 0 && i2 == 0) ? false : true;
        zkaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        zkaVar.b.b(i, i2);
        zkaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        zkaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        zkaVar.setValue(charSequence3);
        zkaVar.updateColors();
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new zka(context, cybVar);
    }
}
