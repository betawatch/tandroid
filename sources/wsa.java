// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wsa extends yqc {
    static {
        yqc.h(new wsa());
    }

    public static zqc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        zqc M = zqc.M(wsa.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        long j = zqcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        xsa xsaVar = (xsa) view;
        int i3 = zqcVar.k;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        CharSequence charSequence3 = zqcVar.o;
        TextView textView = xsaVar.e;
        TextView textView2 = xsaVar.f;
        xsaVar.n = (i == 0 && i2 == 0) ? false : true;
        xsaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? cm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? cm.M(2.0f) : 0.0f);
        xsaVar.b.b(i, i2);
        xsaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        xsaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        xsaVar.setValue(charSequence3);
        xsaVar.updateColors();
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new xsa(context, f6cVar);
    }
}
