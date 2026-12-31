// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class v72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om9 b;

    public /* synthetic */ v72(om9 om9Var, byte b) {
        this.a = b;
        this.b = om9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (cq9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                om9Var.H2();
                break;
            case 1:
                om9Var.y3();
                break;
            case 2:
                if (om9Var.I3 != null && !om9Var.y3.w()) {
                    if (om9Var.f5(om9Var.I3, om9Var.G3, om9Var.H3)) {
                        om9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((om9Var.G3 - om9Var.I3.getLeft()) - om9Var.getLeft());
                        int top = (int) ((om9Var.H3 - om9Var.I3.getTop()) - om9Var.getTop());
                        View view = om9Var.I3;
                        if (view instanceof nj9) {
                            nj9 nj9Var = (nj9) view;
                            nj9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!nj9.h(nj9Var.x, f, f2) && !nj9.h(nj9Var.y, f, f2)) {
                                ArrayList arrayList = nj9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (nj9.h((kj9) obj, f, f2)) {
                                    }
                                }
                            }
                            om9Var.L3 = true;
                            break;
                        }
                        View view2 = om9Var.I3;
                        if (view2 instanceof tp9) {
                            tp9 tp9Var = (tp9) view2;
                            if (om9Var.o3(tp9Var, left, top)) {
                                try {
                                    tp9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                om9Var.L3 = true;
                                break;
                            } else {
                                kmc o = tp9Var.o(left, top);
                                if (o != null) {
                                    wx5 wx5Var = om9Var.u4;
                                    if (wx5Var != null) {
                                        om9Var.u4 = null;
                                        wx5Var.v();
                                    }
                                    om9Var.k2(tp9Var);
                                    om9Var.I0();
                                    om9Var.requestDisallowInterceptTouchEvent(true);
                                    om9Var.M3 = true;
                                    om9Var.O3 = o;
                                    om9Var.P3 = o;
                                    tp9Var.y(o, o);
                                    try {
                                        tp9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    om9Var.L3 = true;
                                    break;
                                } else {
                                    om9Var.V4(om9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof cq9) {
                            cq9 cq9Var = (cq9) view2;
                            gk9 gk9Var = cq9Var.h;
                            gk9 gk9Var2 = cq9Var.f;
                            LinearLayout linearLayout = cq9Var.b;
                            if (!cq9.k(gk9Var2, gk9Var2.getLeft() + linearLayout.getLeft(), gk9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (gk9Var.getVisibility() == 0) {
                                    break;
                                }
                                om9Var.V4(om9Var.I3);
                                break;
                            }
                            om9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof vj9) {
                                gk9 gk9Var3 = ((vj9) view2).d;
                                if (gk9Var3.length() == 0 && left >= gk9Var3.getLeft()) {
                                    if (left <= gk9Var3.getWidth() + gk9Var3.getLeft() && top >= gk9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            om9Var.V4(om9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                cm9 cm9Var = om9Var.y3;
                if (cm9Var != null && cm9Var.w()) {
                    for (int i2 = 0; i2 < om9Var.getChildCount(); i2++) {
                        View childAt = om9Var.getChildAt(i2);
                        if ((childAt instanceof cq9) || (childAt instanceof tp9) || (childAt instanceof qj9) || (childAt instanceof vj9)) {
                            childAt.invalidate();
                        }
                    }
                    cm9Var.v();
                    break;
                }
                break;
            case 4:
                om9Var.t3(true);
                break;
            default:
                om9Var.f3();
                break;
        }
    }
}
