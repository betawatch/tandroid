// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z35 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new z35());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        bda bdaVar = (bda) view;
        bdaVar.setUser((k2d) v6fVar.H);
        CharSequence charSequence = v6fVar.n;
        if (charSequence != null) {
            bdaVar.setSubtitle(charSequence);
            bdaVar.setSubtitleColorKey(yle.l5);
        }
        bdaVar.setOptions(v6fVar.E);
        bdaVar.setDivider(z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        bda bdaVar = new bda(context, false, false, uleVar, false);
        bdaVar.setCellBackgroundVisible(false);
        return bdaVar;
    }
}
