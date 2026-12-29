// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wqf extends ijf {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ kt7[] f;

    public wqf(ArrayList arrayList, Context context, ule uleVar, Rect rect, int i, kt7[] kt7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = uleVar;
        this.d = rect;
        this.e = i;
        this.f = kt7VarArr;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(wrf.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), euh.c(-2.0f, -1));
    }

    @Override // ijf
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = nm.M(20.0f);
        int i2 = yle.X5;
        ule uleVar = this.c;
        ShapeDrawable a0 = yle.a0(M, 0, yle.u0(i2, uleVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        wme M2 = ane.M(i2);
        frameLayout.setBackground(insetDrawable);
        ane.j(frameLayout, insetDrawable, M2, null, uleVar);
        return frameLayout;
    }

    @Override // ijf
    public final int e() {
        return this.a.size();
    }
}
