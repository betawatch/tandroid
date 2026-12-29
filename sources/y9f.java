// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y9f extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new y9f());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        z9f z9fVar = (z9f) view;
        int i = v6fVar.k;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        boolean z2 = v6fVar.r;
        boolean z3 = v6fVar.s;
        int i2 = v6fVar.A;
        TextView textView = z9fVar.e;
        z9fVar.h = z2;
        z9fVar.n = z3;
        z9fVar.b.setImageResource(i);
        ImageView imageView = z9fVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        z9fVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = nm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        z9fVar.c.setPadding(0, M, 0, M);
        z9fVar.updateColors();
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new z9f(context, uleVar);
    }
}
