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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yyf extends mrf {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wue c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ep7[] f;

    public yyf(ArrayList arrayList, Context context, wue wueVar, Rect rect, int i, ep7[] ep7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = wueVar;
        this.d = rect;
        this.e = i;
        this.f = ep7VarArr;
    }

    @Override // mrf
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(wzf.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), g2i.c(-2.0f, -1));
    }

    @Override // mrf
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = pm.M(20.0f);
        int i2 = ave.X5;
        wue wueVar = this.c;
        ShapeDrawable a0 = ave.a0(M, 0, ave.u0(i2, wueVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        xve M2 = bwe.M(i2);
        frameLayout.setBackground(insetDrawable);
        bwe.j(frameLayout, insetDrawable, M2, null, wueVar);
        return frameLayout;
    }

    @Override // mrf
    public final int e() {
        return this.a.size();
    }
}
