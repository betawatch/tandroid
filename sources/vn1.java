// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vn1(Object obj, byte b) {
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
                wn1 wn1Var = (wn1) obj;
                wn1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                wn1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((fo7) obj);
                break;
            case 2:
                ((yx1) obj).ed();
                break;
            case 3:
                l00 l00Var = ((a52) obj).b;
                if (l00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        l00Var.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                g85 g85Var = (g85) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new w75(g85Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                ka3 ka3Var = (ka3) obj;
                if (i4 - i2 != i8 - i6) {
                    ka3Var.post(new rb5(ka3Var, (byte) 24));
                    break;
                }
                break;
            case 6:
                g76 g76Var = (g76) obj;
                if (g76Var.G()) {
                    g76Var.R();
                    break;
                }
                break;
            case 7:
                ((sa6) obj).d();
                break;
            case 8:
                ((dd9) obj).run();
                break;
            case 9:
                ((d5a) obj).d0();
                break;
            case 10:
                ((rua) obj).x0();
                break;
            case 11:
                a2b a2bVar = (a2b) obj;
                if (i4 - i2 != i8 - i6 && a2bVar.D1 != 0) {
                    view.post(new hya(a2bVar, b2));
                    break;
                }
                break;
            case 12:
                lnb lnbVar = (lnb) obj;
                wi9 wi9Var = lnbVar.h;
                if (wi9Var != null && wi9Var.getLayout() != null) {
                    lnbVar.J = wi9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                mxc mxcVar = (mxc) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new hxc(mxcVar, b2));
                    break;
                }
                break;
            case 14:
                mgd mgdVar = (mgd) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = mgdVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((lgd) it.next()).K = false;
                    }
                    mgdVar.h0();
                    break;
                }
                break;
            default:
                pgd pgdVar = (pgd) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = pgdVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        wid widVar = (wid) obj2;
                        if (widVar.hasFocus()) {
                            widVar.requestRectangleOnScreen(new Rect(0, 0, widVar.getWidth(), widVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
