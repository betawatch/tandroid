// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vq7 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new vq7());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i;
        nn6 nn6Var = (nn6) view;
        long j = affVar.y;
        nn6Var.setDelegate(new g02((rjf) affVar.H, j, (byte) 11));
        iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(j));
        nn6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? rf6.M0(2131752247, null) : rf6.H(',', "Subscribers", i), z);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.y == affVar2.y;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        nn6 nn6Var = new nn6(6, 2, wueVar, context, true);
        for (int i2 = 0; i2 < nn6Var.getChildCount(); i2++) {
            View childAt = nn6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && rf6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = pm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(rf6.a0 ? pm.M(2.7f) : -pm.M(2.7f));
                childAt.setBackground(ave.d0(ave.u0(ave.c6, wueVar), 1, -1));
            }
        }
        return nn6Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.y == affVar2.y;
    }

    @Override // zef
    public final boolean f() {
        return true;
    }
}
