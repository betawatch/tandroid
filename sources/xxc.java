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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xxc extends kqc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ nvb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dq7[] f;

    public xxc(ArrayList arrayList, Context context, nvb nvbVar, Rect rect, int i, dq7[] dq7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = nvbVar;
        this.d = rect;
        this.e = i;
        this.f = dq7VarArr;
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(wyc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), n0f.c(-2.0f, -1));
    }

    @Override // kqc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = ul.M(20.0f);
        int i2 = svb.d6;
        nvb nvbVar = this.c;
        ShapeDrawable c0 = svb.c0(M, 0, svb.w0(i2, nvbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        mwb M2 = qwb.M(i2);
        frameLayout.setBackground(insetDrawable);
        qwb.j(frameLayout, insetDrawable, M2, null, nvbVar);
        return frameLayout;
    }

    @Override // kqc
    public final int e() {
        return this.a.size();
    }
}
