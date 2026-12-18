// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xm1(Object obj, byte b) {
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
                ym1 ym1Var = (ym1) obj;
                ym1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                ym1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((nm7) obj);
                break;
            case 2:
                ((zw1) obj).Yc();
                break;
            case 3:
                jz jzVar = ((d42) obj).b;
                if (jzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        jzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                y65 y65Var = (y65) obj;
                if (i4 - i2 != i8 - i6) {
                    cm.f3(new n65(y65Var, b2));
                    break;
                }
                break;
            case 5:
                g93 g93Var = (g93) obj;
                if (i4 - i2 != i8 - i6) {
                    g93Var.post(new ff5(g93Var, (byte) 18));
                    break;
                }
                break;
            case 6:
                y56 y56Var = (y56) obj;
                if (y56Var.G()) {
                    y56Var.R();
                    break;
                }
                break;
            case 7:
                ((k96) obj).d();
                break;
            case 8:
                ((es9) obj).run();
                break;
            case 9:
                ((o3a) obj).d0();
                break;
            case 10:
                ((ata) obj).w0();
                break;
            case 11:
                m0b m0bVar = (m0b) obj;
                if (i4 - i2 != i8 - i6 && m0bVar.B1 != 0) {
                    view.post(new pwa(m0bVar, b2));
                    break;
                }
                break;
            case 12:
                nlb nlbVar = (nlb) obj;
                ch9 ch9Var = nlbVar.h;
                if (ch9Var != null && ch9Var.getLayout() != null) {
                    nlbVar.J = ch9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                zdd zddVar = (zdd) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = zddVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((ydd) it.next()).K = false;
                    }
                    zddVar.h0();
                    break;
                }
                break;
            default:
                ced cedVar = (ced) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = cedVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        igd igdVar = (igd) obj2;
                        if (igdVar.hasFocus()) {
                            igdVar.requestRectangleOnScreen(new Rect(0, 0, igdVar.getWidth(), igdVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
