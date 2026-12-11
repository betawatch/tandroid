// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yl1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                zl1 zl1Var = (zl1) obj;
                zl1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                zl1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((vf7) obj);
                break;
            case 2:
                ((hw1) obj).Uc();
                break;
            case 3:
                dz dzVar = ((b32) obj).b;
                if (dzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        dzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                d25 d25Var = (d25) obj;
                if (i4 - i2 != i8 - i6) {
                    am.f3(new s15(d25Var, b2));
                    break;
                }
                break;
            case 5:
                p73 p73Var = (p73) obj;
                if (i4 - i2 != i8 - i6) {
                    p73Var.post(new cb5(p73Var, (byte) 16));
                    break;
                }
                break;
            case 6:
                uz5 uz5Var = (uz5) obj;
                if (uz5Var.G()) {
                    uz5Var.R();
                    break;
                }
                break;
            case 7:
                ((f36) obj).d();
                break;
            case 8:
                ((bl9) obj).k0(i, i3, i5, i7);
                break;
            case 9:
                ((p98) obj).run();
                break;
            case 10:
                ((cv9) obj).c0();
                break;
            case 11:
                ((mja) obj).q0();
                break;
            case 12:
                era eraVar = (era) obj;
                if (i4 - i2 != i8 - i6 && eraVar.S1 != 0) {
                    view.post(new cna(eraVar, b2));
                    break;
                }
                break;
            case 13:
                ccb ccbVar = (ccb) obj;
                a99 a99Var = ccbVar.h;
                if (a99Var != null && a99Var.getLayout() != null) {
                    ccbVar.G = a99Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 14:
                k1d k1dVar = (k1d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = k1dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((j1d) it.next()).K = false;
                    }
                    k1dVar.h0();
                    break;
                }
                break;
            default:
                n1d n1dVar = (n1d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = n1dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        t3d t3dVar = (t3d) obj2;
                        if (t3dVar.hasFocus()) {
                            t3dVar.requestRectangleOnScreen(new Rect(0, 0, t3dVar.getWidth(), t3dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
