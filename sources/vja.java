// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vja extends c3f {
    static {
        c3f.h(new vja());
    }

    public static d3f i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        d3f M = d3f.M(vja.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        long j = d3fVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        wja wjaVar = (wja) view;
        int i3 = d3fVar.k;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        CharSequence charSequence3 = d3fVar.o;
        TextView textView = wjaVar.e;
        TextView textView2 = wjaVar.f;
        wjaVar.n = (i == 0 && i2 == 0) ? false : true;
        wjaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? nm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? nm.M(2.0f) : 0.0f);
        wjaVar.b.b(i, i2);
        wjaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        wjaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        wjaVar.setValue(charSequence3);
        wjaVar.updateColors();
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new wja(context, wieVar);
    }
}
