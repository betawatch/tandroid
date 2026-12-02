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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class zvc extends ooc {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;
    public final /* synthetic */ mp7[] f;

    public zvc(ArrayList arrayList, Context context, stb stbVar, Rect rect, int i, mp7[] mp7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = stbVar;
        this.d = rect;
        this.e = i;
        this.f = mp7VarArr;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        frameLayout.addView(ywc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, this.f, true), tye.c(-2.0f, -1));
    }

    @Override // ooc
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = ol.M(20.0f);
        int i2 = xtb.d6;
        stb stbVar = this.c;
        ShapeDrawable c0 = xtb.c0(M, 0, xtb.v0(i2, stbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        rub M2 = vub.M(i2);
        frameLayout.setBackground(insetDrawable);
        vub.j(frameLayout, insetDrawable, M2, null, stbVar);
        return frameLayout;
    }

    @Override // ooc
    public final int e() {
        return this.a.size();
    }
}
