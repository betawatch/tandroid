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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class wad extends h3d {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ f6c c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dy7[] f;

    public wad(ArrayList arrayList, Context context, f6c f6cVar, Rect rect, int i, dy7[] dy7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = f6cVar;
        this.d = rect;
        this.e = i;
        this.f = dy7VarArr;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(vbd.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), zdf.c(-2.0f, -1));
    }

    @Override // h3d
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = cm.M(20.0f);
        int i2 = j6c.X5;
        f6c f6cVar = this.c;
        ShapeDrawable Z = j6c.Z(M, 0, j6c.u0(i2, f6cVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        i7c M2 = m7c.M(i2);
        frameLayout.setBackground(insetDrawable);
        m7c.j(frameLayout, insetDrawable, M2, null, f6cVar);
        return frameLayout;
    }

    @Override // h3d
    public final int e() {
        return this.a.size();
    }
}
