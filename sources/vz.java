// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        int i2 = -1;
        Object obj = this.b;
        switch (b) {
            case 0:
                f00 f00Var = (f00) obj;
                f00Var.Y1.setTranslationX(f00Var.X1.getAnimatedWidth() + bm.M(28.0f));
                break;
            case 1:
                ((x00) obj).onBackPressed();
                break;
            case 2:
                sl4 sl4Var = (sl4) obj;
                ((Context) sl4Var.b).unregisterReceiver((a10) sl4Var.c);
                break;
            case 3:
                a10 a10Var = (a10) obj;
                if (a10Var.c.a) {
                    a10Var.a.a.v1(3, false);
                    break;
                }
                break;
            case 4:
                ((f10) obj).o();
                break;
            case 5:
                ((o30) obj).n.n1.setVisibility(8);
                break;
            case 6:
                jf6 jf6Var = (jf6) obj;
                jf6Var.getClass();
                if (Thread.currentThread() == jf6Var.a) {
                    jf6Var.e(-1, new sz((byte) 4));
                    break;
                }
                break;
            case 7:
                ((i80) ((j80) obj).d).I();
                break;
            case 8:
                md0 md0Var = (md0) obj;
                if (!md0Var.x) {
                    md0Var.x = true;
                    g5a.d(new c(md0Var, (byte) 13));
                    break;
                }
                break;
            case 9:
                me0 me0Var = (me0) obj;
                me0Var.b.g3.O(true);
                me0Var.Z(true);
                break;
            case 10:
                rf0 rf0Var = (rf0) obj;
                new vab(rf0Var.getContext(), rf0Var.b).show();
                break;
            case 11:
                try {
                    ((Bitmap) obj).recycle();
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                fm0 fm0Var = (fm0) obj;
                fm0Var.o = true;
                fm0Var.d.invalidate();
                break;
            case 13:
                em0 em0Var = (em0) obj;
                if (!em0Var.a) {
                    fm0 fm0Var2 = em0Var.d;
                    Bitmap[] bitmapArr = fm0Var2.g;
                    Canvas[] canvasArr = fm0Var2.h;
                    fm0Var2.g = fm0Var2.f;
                    fm0Var2.h = fm0Var2.i;
                    fm0Var2.f = bitmapArr;
                    fm0Var2.i = canvasArr;
                    fm0Var2.k = false;
                    k91 k91Var = fm0Var2.d;
                    if (k91Var != null) {
                        k91Var.invalidate();
                        break;
                    }
                }
                break;
            case 14:
                an0 an0Var = ((fn0) obj).t;
                if (an0Var != null) {
                    an0Var.d();
                    break;
                }
                break;
            case 15:
                an0 an0Var2 = (an0) obj;
                an0Var2.o = (Bitmap) an0Var2.n.c;
                an0Var2.d();
                break;
            case 16:
                kn0 kn0Var = (kn0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < kn0Var.a.getChildCount()) {
                        View childAt = kn0Var.a.getChildAt(i3);
                        kn0Var.a.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U < 0) {
                            i3++;
                            i2 = U;
                        } else {
                            i = childAt.getTop();
                            i2 = U;
                        }
                    } else {
                        i = 0;
                    }
                }
                kn0Var.a.g3.O(true);
                za zaVar = kn0Var.a;
                if (i2 < 0) {
                    zaVar.f3.g1(0, 0);
                    break;
                } else {
                    zaVar.f3.g1(i2, i);
                    break;
                }
            case 17:
                gb gbVar = ((kn0) ((jn0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    break;
                }
                break;
            case 18:
                ((ap0) obj).a(null);
                break;
            case 19:
                ((dp0) obj).a(null);
                break;
            case 20:
                ((w85) obj).a(Collections.EMPTY_LIST);
                break;
            case 21:
                ((pq0) obj).invalidateSelf();
                break;
            case 22:
                ((qq0) obj).invalidateSelf();
                break;
            case 23:
                ((sq0) obj).d();
                break;
            case 24:
                fr0 fr0Var = (fr0) obj;
                bm.r(fr0Var.b0);
                fr0Var.N = false;
                fr0Var.invalidate();
                break;
            case 25:
                ((er0) obj).invalidateSelf();
                break;
            case 26:
                ls0 ls0Var = (ls0) obj;
                lra lraVar = ls0Var.G;
                lhb lhbVar = ls0Var.a;
                lraVar.a(lhbVar == null ? "" : lhbVar.E);
                break;
            case 27:
                ((ws0) obj).f();
                break;
            case 28:
            default:
                ((xs0) obj).c();
                break;
        }
    }
}
