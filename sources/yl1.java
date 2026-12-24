// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                zl1 zl1Var = (zl1) obj;
                zl1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                zl1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((di7) obj);
                break;
            case 2:
                ((zv1) obj).Vc();
                break;
            case 3:
                ez ezVar = ((u22) obj).b;
                if (ezVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        ezVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                e35 e35Var = (e35) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.g3(new u25(e35Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                y73 y73Var = (y73) obj;
                if (i4 - i2 != i8 - i6) {
                    y73Var.post(new ya5(y73Var, (byte) 18));
                    break;
                }
                break;
            case 6:
                g16 g16Var = (g16) obj;
                if (g16Var.G()) {
                    g16Var.R();
                    break;
                }
                break;
            case 7:
                ((r46) obj).d();
                break;
            case 8:
                ((za9) obj).run();
                break;
            case 9:
                ((ky9) obj).c0();
                break;
            case 10:
                ((bna) obj).q0();
                break;
            case 11:
                kua kuaVar = (kua) obj;
                if (i4 - i2 != i8 - i6 && kuaVar.A1 != 0) {
                    view.post(new qqa(kuaVar, b2));
                    break;
                }
                break;
            case 12:
                qfb qfbVar = (qfb) obj;
                cc9 cc9Var = qfbVar.h;
                if (cc9Var != null && cc9Var.getLayout() != null) {
                    qfbVar.G = cc9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                dpc dpcVar = (dpc) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.g3(new yoc(dpcVar, b2));
                    break;
                }
                break;
            case 14:
                x6d x6dVar = (x6d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = x6dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((w6d) it.next()).K = false;
                    }
                    x6dVar.h0();
                    break;
                }
                break;
            default:
                b7d b7dVar = (b7d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = b7dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        h9d h9dVar = (h9d) obj2;
                        if (h9dVar.hasFocus()) {
                            h9dVar.requestRectangleOnScreen(new Rect(0, 0, h9dVar.getWidth(), h9dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
