// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ws extends mh9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ws(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mh9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        int U;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                at atVar = (at) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = nm.M(18.0f);
                }
                if (b2 != atVar.getAdapter().b() - 1) {
                    int b3 = atVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = nm.M(24.0f);
                        break;
                    } else {
                        rect.right = ((atVar.getWidth() - nm.M(36.0f)) - (nm.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = nm.M(18.0f);
                    break;
                }
            case 1:
                bt0 bt0Var = (bt0) obj;
                if (!(view instanceof qsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    bt0Var.a((qsa) view);
                    int i = bt0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                yv1 yv1Var = (yv1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if (!(view instanceof pm1) || !apa.B0) {
                    if (view instanceof pd2) {
                        pd2 pd2Var = (pd2) view;
                        if (apa.B0 && yv1Var.H0 != null) {
                            yv1Var.kd(pd2Var, RecyclerView.U(view) - yv1Var.H0.N);
                        }
                        rect.top = pd2Var.getCompactMessageSpacing();
                        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup != null) {
                            ArrayList arrayList = currentMessagesGroup.e;
                            ub7 currentPosition = pd2Var.getCurrentPosition();
                            if (currentPosition != null && currentPosition.m != null) {
                                Point point = nm.q;
                                float max = Math.max(point.x, point.y) * 0.5f;
                                int extraInsetHeight = pd2Var.getExtraInsetHeight();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= currentPosition.m.length) {
                                        int round = (Math.round(nm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                        int size = arrayList.size();
                                        while (true) {
                                            if (r4 < size) {
                                                ub7 ub7Var = (ub7) arrayList.get(r4);
                                                byte b4 = ub7Var.c;
                                                byte b5 = currentPosition.c;
                                                if (b4 != b5 || ((ub7Var.a == currentPosition.a && ub7Var.b == currentPosition.b && b4 == b5 && ub7Var.d == currentPosition.d) || b4 != b5)) {
                                                    r4++;
                                                } else {
                                                    round = y69.f(4.0f, (int) Math.ceil(max * ub7Var.f), round);
                                                }
                                            }
                                        }
                                        rect.bottom = -round;
                                        break;
                                    } else {
                                        extraInsetHeight += (int) Math.ceil(r1[i2] * max);
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int M = nm.M(2.0f);
                    rect.bottom = M;
                    rect.top = M;
                    break;
                }
                break;
            case 3:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = nm.M(4.0f);
                    break;
                }
                break;
            case 4:
                nq3 nq3Var = (nq3) obj;
                if (nq3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) nq3Var.J0;
                    break;
                }
                break;
            case 5:
                rect.right = ((f04) obj).e.C1(RecyclerView.U(view)) ? 0 : nm.M(4.0f);
                rect.bottom = nm.M(4.0f);
                break;
            case 6:
                boolean z = view instanceof e24;
                qx qxVar = ((f24) obj).p1;
                if (!z) {
                    qxVar.getClass();
                    if (RecyclerView.U(view) == 1) {
                        rect.top = nm.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -qxVar.getPaddingLeft();
                    rect.right = -qxVar.getPaddingRight();
                    break;
                }
                break;
            case 7:
                s22 s22Var = (s22) obj;
                rect.set(0, 0, s22Var.b, (!(view.getLayoutParams() instanceof od5) || ((od5) view.getLayoutParams()).f == 1) ? s22Var.b : 0);
                break;
            case 8:
                int U2 = RecyclerView.U(view);
                if (U2 >= 0) {
                    rect.setEmpty();
                    jg5 jg5Var = ((og5) obj).H1;
                    int i3 = jg5Var.K;
                    if (U2 >= i3 && U2 < jg5Var.L) {
                        int i4 = U2 - i3;
                        int i5 = og5.t5 ? 6 : 2;
                        int i6 = i4 % i5;
                        if (i6 != 0) {
                            if (i6 != i5 - 1) {
                                rect.left = nm.M(1.0f);
                                break;
                            } else {
                                rect.left = nm.M(2.0f);
                                break;
                            }
                        } else {
                            rect.right = nm.M(2.0f);
                            break;
                        }
                    }
                }
                break;
            case 9:
                rect.left = 0;
                rect.right = 0;
                rect.top = 0;
                rect.bottom = 0;
                nh9 layoutManager = recyclerView.getLayoutManager();
                l97 l97Var = ((k97) obj).m3;
                if (layoutManager == l97Var.d && (U = RecyclerView.U(view)) != 0 && !l97Var.f.N()) {
                    if (l97Var.f.I() == null && l97Var.f.Y == null) {
                        rect.top = nm.M(2.0f);
                    } else {
                        U--;
                        g97 g97Var = l97Var.d;
                        g97Var.z1();
                        if (U > g97Var.U) {
                            rect.top = nm.M(2.0f);
                        }
                    }
                    rect.right = l97Var.d.C1(U) ? 0 : nm.M(2.0f);
                    break;
                }
                break;
            case 10:
                if (RecyclerView.U(view) == ((kd7) obj).c.size() - 1) {
                    rect.bottom = nm.M(4.0f);
                    break;
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, zh9Var);
                hq7 hq7Var = (hq7) obj;
                if (RecyclerView.U(view) == hq7Var.W1.size()) {
                    rect.bottom = hq7Var.f2;
                    break;
                }
                break;
            case 12:
                int U3 = RecyclerView.U(view);
                fe8 fe8Var = (fe8) obj;
                int i7 = fe8Var.f0;
                if (U3 >= i7) {
                    int i8 = fe8Var.j0;
                    if (U3 < i7 + i8) {
                        int i9 = U3 - i7;
                        int i10 = i9 / 3;
                        boolean z2 = i10 == 0;
                        boolean z3 = i10 == (i8 - 1) / 3;
                        int i11 = i9 % 3;
                        boolean z4 = i11 == 0;
                        boolean z5 = i11 == 2;
                        rect.top = z2 ? nm.M(8.0f) : 0;
                        rect.bottom = z3 ? nm.M(8.0f) : 0;
                        rect.left = z4 ? nm.M(10.0f) : 0;
                        rect.right = z5 ? nm.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 13:
                super.d(rect, view, recyclerView, zh9Var);
                qca qcaVar = (qca) obj;
                if (RecyclerView.U(view) == qcaVar.X1.size()) {
                    rect.bottom = qcaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, zh9Var);
                naf nafVar = (naf) obj;
                if (RecyclerView.U(view) == nafVar.Z1.size()) {
                    rect.bottom = nafVar.j2;
                    break;
                }
                break;
        }
    }
}
