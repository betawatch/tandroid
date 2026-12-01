// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y8c extends edc {
    static {
        edc.h(new y8c());
    }

    public static fdc i(int i, String str, String str2, String str3, w8c w8cVar) {
        return j(i, str, str2, str3, w8cVar, false, null, null);
    }

    public static fdc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        fdc L = fdc.L(y8c.class);
        L.d = i;
        L.m = str;
        L.n = str2;
        L.o = str3;
        L.E = onClickListener;
        L.e = z;
        L.F = onClickListener2;
        L.H = b0Var;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        z8c z8cVar = (z8c) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        CharSequence charSequence3 = fdcVar.o;
        View.OnClickListener onClickListener = fdcVar.E;
        boolean z2 = fdcVar.e;
        View.OnClickListener onClickListener2 = fdcVar.F;
        Object obj = fdcVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = z8cVar.r;
        LinearLayout linearLayout2 = z8cVar.h;
        LinearLayout linearLayout3 = z8cVar.b;
        z8cVar.c.setText(charSequence);
        z8cVar.d.setText(charSequence2);
        z8cVar.e.setText(charSequence3);
        z8cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        z8cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new gnb(z8cVar, onClickListener3, (byte) 6));
        z8cVar.updateColors();
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return TextUtils.equals(fdcVar.m, fdcVar2.m) && TextUtils.equals(fdcVar.n, fdcVar2.n) && TextUtils.equals(fdcVar.o, fdcVar2.o) && fdcVar.F == fdcVar2.F;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new z8c(context, ysbVar);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
