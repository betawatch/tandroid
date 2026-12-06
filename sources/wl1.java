// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wl1(Object obj, byte b) {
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
                xl1 xl1Var = (xl1) obj;
                xl1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                xl1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((cf7) obj);
                break;
            case 2:
                ((gw1) obj).Tc();
                break;
            case 3:
                zy zyVar = ((b32) obj).b;
                if (zyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        zyVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                z05 z05Var = (z05) obj;
                if (i4 - i2 != i8 - i6) {
                    ul.e3(new o05(z05Var, b2));
                    break;
                }
                break;
            case 5:
                sy5 sy5Var = (sy5) obj;
                if (sy5Var.G()) {
                    sy5Var.R();
                    break;
                }
                break;
            case 6:
                ((c26) obj).d();
                break;
            case 7:
                ((ic8) obj).run();
                break;
            case 8:
                ((qu9) obj).c0();
                break;
            case 9:
                ((yia) obj).p0();
                break;
            case 10:
                oqa oqaVar = (oqa) obj;
                if (i4 - i2 != i8 - i6 && oqaVar.S1 != 0) {
                    view.post(new nma(oqaVar, b2));
                    break;
                }
                break;
            case 11:
                lbb lbbVar = (lbb) obj;
                e89 e89Var = lbbVar.h;
                if (e89Var != null && e89Var.getLayout() != null) {
                    lbbVar.G = e89Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 12:
                a1d a1dVar = (a1d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = a1dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((z0d) it.next()).K = false;
                    }
                    a1dVar.h0();
                    break;
                }
                break;
            default:
                d1d d1dVar = (d1d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = d1dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        i3d i3dVar = (i3d) obj2;
                        if (i3dVar.hasFocus()) {
                            i3dVar.requestRectangleOnScreen(new Rect(0, 0, i3dVar.getWidth(), i3dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
