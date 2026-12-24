// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ym3 extends fp9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ym3(byte b) {
        this.a = b;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        eg2 eg2Var;
        ai7 currentMessagesGroup;
        eg2 eg2Var2;
        ai7 currentMessagesGroup2;
        eg2 eg2Var3;
        ai7 currentMessagesGroup3;
        switch (this.a) {
            case 0:
                int V = RecyclerView.V(view);
                rect.setEmpty();
                if (V != 1) {
                    if (V == 2) {
                        rect.left = cn.M(31.0f) + (-cn.M(85.0f));
                        break;
                    }
                } else {
                    rect.left = cn.M(31.0f) + (-cn.M(85.0f));
                    break;
                }
                break;
            case 1:
                rect.right = cn.M(2.0f);
                break;
            case 2:
                rect.right = cn.M(2.0f);
                break;
            case 3:
                super.d(rect, view, recyclerView, sp9Var);
                int U = RecyclerView.U(view);
                rect.left = cn.M(8.0f);
                if (U == sp9Var.b() - 1) {
                    rect.right = cn.M(10.0f);
                }
                if (U == 0) {
                    rect.left = cn.M(10.0f);
                    break;
                }
                break;
            case 4:
                int M = cn.M(4.0f);
                rect.top = 0;
                rect.bottom = M;
                rect.right = M;
                rect.left = M;
                if (RecyclerView.U(view) % 3 != 2) {
                    rect.right = 0;
                    break;
                }
                break;
            case 5:
                int M2 = cn.M(5.0f);
                rect.right = M2;
                rect.bottom = M2;
                break;
            case 6:
                rect.top = cn.M(6.0f);
                break;
            case 7:
                rect.bottom = 0;
                if ((view instanceof eg2) && (currentMessagesGroup = (eg2Var = (eg2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList = currentMessagesGroup.e;
                    xh7 currentPosition = eg2Var.getCurrentPosition();
                    if (currentPosition != null && currentPosition.m != null) {
                        Point point = cn.q;
                        float max = Math.max(point.x, point.y) * 0.5f;
                        int extraInsetHeight = eg2Var.getExtraInsetHeight();
                        int i = 0;
                        while (true) {
                            if (i >= currentPosition.m.length) {
                                int round = (Math.round(cn.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                int size = arrayList.size();
                                while (true) {
                                    if (r8 < size) {
                                        xh7 xh7Var = (xh7) arrayList.get(r8);
                                        byte b = xh7Var.c;
                                        byte b2 = currentPosition.c;
                                        if (b != b2 || ((xh7Var.a == currentPosition.a && xh7Var.b == currentPosition.b && b == b2 && xh7Var.d == currentPosition.d) || b != b2)) {
                                            r8++;
                                        } else {
                                            round = dg9.f(4.0f, (int) Math.ceil(max * xh7Var.f), round);
                                        }
                                    }
                                }
                                rect.bottom = -round;
                                break;
                            } else {
                                extraInsetHeight += (int) Math.ceil(r1[i] * max);
                                i++;
                            }
                        }
                    }
                }
                break;
            case 8:
                rect.bottom = 0;
                if ((view instanceof eg2) && (currentMessagesGroup2 = (eg2Var2 = (eg2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList2 = currentMessagesGroup2.e;
                    xh7 currentPosition2 = eg2Var2.getCurrentPosition();
                    if (currentPosition2 != null && currentPosition2.m != null) {
                        Point point2 = cn.q;
                        float max2 = Math.max(point2.x, point2.y) * 0.5f;
                        int extraInsetHeight2 = eg2Var2.getExtraInsetHeight();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= currentPosition2.m.length) {
                                int round2 = (Math.round(cn.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight2;
                                int size2 = arrayList2.size();
                                while (true) {
                                    if (r8 < size2) {
                                        xh7 xh7Var2 = (xh7) arrayList2.get(r8);
                                        byte b3 = xh7Var2.c;
                                        byte b4 = currentPosition2.c;
                                        if (b3 != b4 || ((xh7Var2.a == currentPosition2.a && xh7Var2.b == currentPosition2.b && b3 == b4 && xh7Var2.d == currentPosition2.d) || b3 != b4)) {
                                            r8++;
                                        } else {
                                            round2 = dg9.f(4.0f, (int) Math.ceil(max2 * xh7Var2.f), round2);
                                        }
                                    }
                                }
                                rect.bottom = -round2;
                                break;
                            } else {
                                extraInsetHeight2 += (int) Math.ceil(r1[i2] * max2);
                                i2++;
                            }
                        }
                    }
                }
                break;
            case 9:
                rect.bottom = 0;
                if ((view instanceof eg2) && (currentMessagesGroup3 = (eg2Var3 = (eg2) view).getCurrentMessagesGroup()) != null) {
                    ArrayList arrayList3 = currentMessagesGroup3.e;
                    xh7 currentPosition3 = eg2Var3.getCurrentPosition();
                    if (currentPosition3 != null && currentPosition3.m != null) {
                        Point point3 = cn.q;
                        float max3 = Math.max(point3.x, point3.y) * 0.5f;
                        int extraInsetHeight3 = eg2Var3.getExtraInsetHeight();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= currentPosition3.m.length) {
                                int round3 = (Math.round(cn.p * 7.0f) * (currentPosition3.d - currentPosition3.c)) + extraInsetHeight3;
                                int size3 = arrayList3.size();
                                while (true) {
                                    if (r8 < size3) {
                                        xh7 xh7Var3 = (xh7) arrayList3.get(r8);
                                        byte b5 = xh7Var3.c;
                                        byte b6 = currentPosition3.c;
                                        if (b5 != b6 || ((xh7Var3.a == currentPosition3.a && xh7Var3.b == currentPosition3.b && b5 == b6 && xh7Var3.d == currentPosition3.d) || b5 != b6)) {
                                            r8++;
                                        } else {
                                            round3 = dg9.f(4.0f, (int) Math.ceil(max3 * xh7Var3.f), round3);
                                        }
                                    }
                                }
                                rect.bottom = -round3;
                                break;
                            } else {
                                extraInsetHeight3 += (int) Math.ceil(r1[i3] * max3);
                                i3++;
                            }
                        }
                    }
                }
                break;
            case 10:
                if (view.getLayoutParams() instanceof zh5) {
                    zh5 zh5Var = (zh5) view.getLayoutParams();
                    if (zh5Var.f == 1) {
                        int M3 = cn.M(2.3400002f);
                        int i4 = zh5Var.e;
                        rect.left = (i4 * M3) / 3;
                        rect.right = M3 - (((i4 + 1) * M3) / 3);
                        break;
                    }
                }
                break;
            case 11:
                eo9 eo9Var = (eo9) recyclerView.W(view);
                if (eo9Var == null) {
                    rect.left = cn.M(4.0f);
                    rect.right = cn.M(4.0f);
                    break;
                } else {
                    int b7 = eo9Var.b() % 4;
                    rect.left = b7 == 0 ? 0 : cn.M(4.0f);
                    rect.right = b7 != 3 ? cn.M(4.0f) : 0;
                    break;
                }
            case 12:
                eo9 eo9Var2 = (eo9) recyclerView.W(view);
                if (eo9Var2 == null) {
                    rect.left = cn.M(4.0f);
                    rect.right = cn.M(4.0f);
                    break;
                } else {
                    int b8 = eo9Var2.b() % 4;
                    rect.left = b8 == 0 ? 0 : cn.M(4.0f);
                    rect.right = b8 != 3 ? cn.M(4.0f) : 0;
                    break;
                }
            case 13:
                eo9 eo9Var3 = (eo9) recyclerView.W(view);
                if (eo9Var3 == null) {
                    rect.left = cn.M(4.0f);
                    rect.right = cn.M(4.0f);
                    break;
                } else if (eo9Var3.f == 5) {
                    int b9 = eo9Var3.b() % 4;
                    rect.left = b9 == 0 ? 0 : cn.M(4.0f);
                    rect.right = b9 != 3 ? cn.M(4.0f) : 0;
                    break;
                } else {
                    rect.right = 0;
                    rect.left = 0;
                    break;
                }
            case 14:
                rect.left = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.top = 0;
                break;
            case 15:
                int U2 = RecyclerView.U(view);
                rect.left = cn.M(12.0f);
                rect.top = 0;
                rect.bottom = 0;
                if (U2 == sp9Var.b() - 1) {
                    rect.right = cn.M(12.0f);
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, sp9Var);
                rect.top = 1;
                break;
        }
    }

    @Override // fp9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        switch (this.a) {
            case 16:
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount();
                int i = childCount - 1;
                int i2 = 0;
                while (i2 < i) {
                    View childAt = recyclerView.getChildAt(i2);
                    View childAt2 = i2 < childCount + (-2) ? recyclerView.getChildAt(i2 + 1) : null;
                    if (RecyclerView.U(childAt) < 0 || (childAt instanceof vh5) || (childAt2 instanceof vh5)) {
                        canvas2 = canvas;
                    } else {
                        float bottom = childAt.getBottom();
                        canvas2 = canvas;
                        canvas2.drawLine(xo6.a0 ? 0.0f : cn.M(72.0f), bottom, width - (xo6.a0 ? cn.M(72.0f) : 0), bottom, l8c.h0);
                    }
                    i2++;
                    canvas = canvas2;
                }
                break;
        }
    }
}
