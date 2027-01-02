// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ys extends j89 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ys(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        int U;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ct ctVar = (ct) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = pm.M(18.0f);
                }
                if (b2 != ctVar.getAdapter().b() - 1) {
                    int b3 = ctVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = pm.M(24.0f);
                        break;
                    } else {
                        rect.right = ((ctVar.getWidth() - pm.M(36.0f)) - (pm.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = pm.M(18.0f);
                    break;
                }
            case 1:
                tv tvVar = ((uv) obj).w;
                rect.bottom = 0;
                f57 f57Var = view instanceof kw ? (f57) tvVar.b.get(((kw) view).R) : view instanceof cx ? (f57) tvVar.b.get(((cx) view).P) : null;
                if (f57Var != null && f57Var.m != null) {
                    Point point = pm.q;
                    float max = Math.max(point.x, point.y) * 0.5f;
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i >= f57Var.m.length) {
                            int N = (pm.N(11.0f) * (f57Var.d - f57Var.c)) + i2;
                            int size = tvVar.a.size();
                            while (true) {
                                if (r5 < size) {
                                    f57 f57Var2 = (f57) tvVar.a.get(r5);
                                    byte b4 = f57Var2.c;
                                    byte b5 = f57Var.c;
                                    if (b4 != b5 || ((f57Var2.a == f57Var.a && f57Var2.b == f57Var.b && b4 == b5 && f57Var2.d == f57Var.d) || b4 != b5)) {
                                        r5++;
                                    } else {
                                        N = s98.e(4.0f, (int) Math.ceil(max * f57Var2.f), N);
                                    }
                                }
                            }
                            rect.bottom = -N;
                            break;
                        } else {
                            i2 += (int) Math.ceil(r1[i] * max);
                            i++;
                        }
                    }
                }
                break;
            case 2:
                ns0 ns0Var = (ns0) obj;
                if (!(view instanceof bha)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    ns0Var.a((bha) view);
                    int i3 = ns0Var.f.b;
                    rect.set(0, 0, i3, i3);
                    break;
                }
            case 3:
                ku1 ku1Var = (ku1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if (!(view instanceof pl1) || !yda.B0) {
                    if (view instanceof nb2) {
                        nb2 nb2Var = (nb2) view;
                        if (yda.B0 && ku1Var.H0 != null) {
                            ku1Var.kd(nb2Var, RecyclerView.U(view) - ku1Var.H0.N);
                        }
                        rect.top = nb2Var.getCompactMessageSpacing();
                        i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup != null) {
                            ArrayList arrayList = currentMessagesGroup.e;
                            f57 currentPosition = nb2Var.getCurrentPosition();
                            if (currentPosition != null && currentPosition.m != null) {
                                Point point2 = pm.q;
                                float max2 = Math.max(point2.x, point2.y) * 0.5f;
                                int extraInsetHeight = nb2Var.getExtraInsetHeight();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= currentPosition.m.length) {
                                        int round = (Math.round(pm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                        int size2 = arrayList.size();
                                        while (true) {
                                            if (r5 < size2) {
                                                f57 f57Var3 = (f57) arrayList.get(r5);
                                                byte b6 = f57Var3.c;
                                                byte b7 = currentPosition.c;
                                                if (b6 != b7 || ((f57Var3.a == currentPosition.a && f57Var3.b == currentPosition.b && b6 == b7 && f57Var3.d == currentPosition.d) || b6 != b7)) {
                                                    r5++;
                                                } else {
                                                    round = s98.e(4.0f, (int) Math.ceil(max2 * f57Var3.f), round);
                                                }
                                            }
                                        }
                                        rect.bottom = -round;
                                        break;
                                    } else {
                                        extraInsetHeight += (int) Math.ceil(r1[i4] * max2);
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int M = pm.M(2.0f);
                    rect.bottom = M;
                    rect.top = M;
                    break;
                }
                break;
            case 4:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = pm.M(4.0f);
                    break;
                }
                break;
            case 5:
                on3 on3Var = (on3) obj;
                if (on3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) on3Var.J0;
                    break;
                }
                break;
            case 6:
                rect.right = ((bx3) obj).e.C1(RecyclerView.U(view)) ? 0 : pm.M(4.0f);
                rect.bottom = pm.M(4.0f);
                break;
            case 7:
                boolean z = view instanceof vy3;
                mx mxVar = ((wy3) obj).p1;
                if (!z) {
                    mxVar.getClass();
                    if (RecyclerView.U(view) == 1) {
                        rect.top = pm.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -mxVar.getPaddingLeft();
                    rect.right = -mxVar.getPaddingRight();
                    break;
                }
                break;
            case 8:
                b12 b12Var = (b12) obj;
                rect.set(0, 0, b12Var.b, (!(view.getLayoutParams() instanceof y85) || ((y85) view.getLayoutParams()).f == 1) ? b12Var.b : 0);
                break;
            case 9:
                int U2 = RecyclerView.U(view);
                if (U2 >= 0) {
                    rect.setEmpty();
                    qb5 qb5Var = ((vb5) obj).H1;
                    int i5 = qb5Var.K;
                    if (U2 >= i5 && U2 < qb5Var.L) {
                        int i6 = U2 - i5;
                        int i7 = vb5.t5 ? 6 : 2;
                        int i8 = i6 % i7;
                        if (i8 != 0) {
                            if (i8 != i7 - 1) {
                                rect.left = pm.M(1.0f);
                                break;
                            } else {
                                rect.left = pm.M(2.0f);
                                break;
                            }
                        } else {
                            rect.right = pm.M(2.0f);
                            break;
                        }
                    }
                }
                break;
            case 10:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                k89 layoutManager = recyclerView.getLayoutManager();
                b37 b37Var = ((a37) obj).m3;
                if (layoutManager == b37Var.d && (U = RecyclerView.U(view)) != 0 && !b37Var.f.N()) {
                    if (b37Var.f.I() == null && b37Var.f.Y == null) {
                        rect.top = pm.M(2.0f);
                    } else {
                        U--;
                        x27 x27Var = b37Var.d;
                        x27Var.z1();
                        if (U > x27Var.U) {
                            rect.top = pm.M(2.0f);
                        }
                    }
                    rect.right = b37Var.d.C1(U) ? 0 : pm.M(2.0f);
                    break;
                }
                break;
            case 11:
                if (RecyclerView.U(view) == ((s67) obj).c.size() - 1) {
                    rect.bottom = pm.M(4.0f);
                    break;
                }
                break;
            case 12:
                super.d(rect, view, recyclerView, w89Var);
                mj7 mj7Var = (mj7) obj;
                if (RecyclerView.U(view) == mj7Var.W1.size()) {
                    rect.bottom = mj7Var.f2;
                    break;
                }
                break;
            case 13:
                int U3 = RecyclerView.U(view);
                v68 v68Var = (v68) obj;
                int i9 = v68Var.f0;
                if (U3 >= i9) {
                    int i10 = v68Var.j0;
                    if (U3 < i9 + i10) {
                        int i11 = U3 - i9;
                        int i12 = i11 / 3;
                        boolean z2 = i12 == 0;
                        boolean z3 = i12 == (i10 - 1) / 3;
                        int i13 = i11 % 3;
                        boolean z4 = i13 == 0;
                        boolean z5 = i13 == 2;
                        rect.top = z2 ? pm.M(8.0f) : 0;
                        rect.bottom = z3 ? pm.M(8.0f) : 0;
                        rect.left = z4 ? pm.M(10.0f) : 0;
                        rect.right = z5 ? pm.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 14:
                super.d(rect, view, recyclerView, w89Var);
                e2a e2aVar = (e2a) obj;
                if (RecyclerView.U(view) == e2aVar.X1.size()) {
                    rect.bottom = e2aVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, w89Var);
                pif pifVar = (pif) obj;
                if (RecyclerView.U(view) == pifVar.Z1.size()) {
                    rect.bottom = pifVar.j2;
                    break;
                }
                break;
        }
    }
}
