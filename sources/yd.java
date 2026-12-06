// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd implements by7, fsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ yd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // fsa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ce9 ce9Var = (ce9) recyclerView;
                yl0.a(ce9Var, canvas, rectF, ce9Var, frameLayout);
                break;
            default:
                ce9 ce9Var2 = (ce9) recyclerView;
                yl0.a(ce9Var2, canvas, rectF, ce9Var2, frameLayout);
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        wad wadVar = zadVar.a;
        if (i >= 30) {
            uu5 f = wadVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(wadVar.i().a, wadVar.i().b, wadVar.i().c, wadVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + ul.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return zadVar;
    }
}
