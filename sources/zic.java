// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zic extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new zic());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ajc ajcVar = (ajc) view;
        int i = yfcVar.k;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        boolean z2 = yfcVar.r;
        boolean z3 = yfcVar.s;
        int i2 = yfcVar.A;
        TextView textView = ajcVar.e;
        ajcVar.h = z2;
        ajcVar.n = z3;
        ajcVar.b.setImageResource(i);
        ImageView imageView = ajcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ajcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = ul.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        ajcVar.c.setPadding(0, M, 0, M);
        ajcVar.updateColors();
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ajc(context, nvbVar);
    }
}
