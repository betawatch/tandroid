// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xk0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;

    public xk0(in4 in4Var) {
        this.a = (byte) 1;
        this.d = in4Var;
        this.b = new Rect();
        this.c = new Rect();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((f1a) obj3).setProgress(yk0.m1);
                ((f1a) obj2).setProgress(yk0.n1);
                ((f1a) obj).setProgress(yk0.o1);
                break;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                in4 in4Var = (in4) obj;
                gn4 gn4Var = in4Var.b;
                if (gn4Var.e() && !rect.equals(rect2)) {
                    in4Var.h = true;
                    if (gn4Var.e()) {
                        in4Var.c();
                        break;
                    }
                }
                break;
        }
    }

    public xk0(f1a f1aVar, f1a f1aVar2, f1a f1aVar3) {
        this.a = (byte) 0;
        this.b = f1aVar;
        this.c = f1aVar2;
        this.d = f1aVar3;
    }
}
