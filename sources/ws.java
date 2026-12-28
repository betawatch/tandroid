// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ws extends uf9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ws(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // uf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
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
                if (!(view instanceof xqa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    bt0Var.a((xqa) view);
                    int i = bt0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                yv1 yv1Var = (yv1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if (!(view instanceof om1) || !fna.B0) {
                    if (view instanceof od2) {
                        od2 od2Var = (od2) view;
                        if (fna.B0 && yv1Var.H0 != null) {
                            yv1Var.id(od2Var, RecyclerView.U(view) - yv1Var.H0.N);
                        }
                        rect.top = od2Var.getCompactMessageSpacing();
                        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup != null) {
                            ArrayList arrayList = currentMessagesGroup.e;
                            oa7 currentPosition = od2Var.getCurrentPosition();
                            if (currentPosition != null && currentPosition.m != null) {
                                Point point = nm.q;
                                float max = Math.max(point.x, point.y) * 0.5f;
                                int extraInsetHeight = od2Var.getExtraInsetHeight();
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= currentPosition.m.length) {
                                        int round = (Math.round(nm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                        int size = arrayList.size();
                                        while (true) {
                                            if (r4 < size) {
                                                oa7 oa7Var = (oa7) arrayList.get(r4);
                                                byte b4 = oa7Var.c;
                                                byte b5 = currentPosition.c;
                                                if (b4 != b5 || ((oa7Var.a == currentPosition.a && oa7Var.b == currentPosition.b && b4 == b5 && oa7Var.d == currentPosition.d) || b4 != b5)) {
                                                    r4++;
                                                } else {
                                                    round = g59.f(4.0f, (int) Math.ceil(max * oa7Var.f), round);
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
                mq3 mq3Var = (mq3) obj;
                if (mq3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) mq3Var.J0;
                    break;
                }
                break;
            case 5:
                rect.right = ((e04) obj).e.C1(RecyclerView.U(view)) ? 0 : nm.M(4.0f);
                rect.bottom = nm.M(4.0f);
                break;
            case 6:
                boolean z = view instanceof d24;
                qx qxVar = ((e24) obj).p1;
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
                r22 r22Var = (r22) obj;
                rect.set(0, 0, r22Var.b, (!(view.getLayoutParams() instanceof md5) || ((md5) view.getLayoutParams()).f == 1) ? r22Var.b : 0);
                break;
            case 8:
                int U2 = RecyclerView.U(view);
                if (U2 >= 0) {
                    rect.setEmpty();
                    hg5 hg5Var = ((mg5) obj).H1;
                    int i3 = hg5Var.K;
                    if (U2 >= i3 && U2 < hg5Var.L) {
                        int i4 = U2 - i3;
                        int i5 = mg5.t5 ? 6 : 2;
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
                vf9 layoutManager = recyclerView.getLayoutManager();
                f87 f87Var = ((e87) obj).m3;
                if (layoutManager == f87Var.d && (U = RecyclerView.U(view)) != 0 && !f87Var.f.N()) {
                    if (f87Var.f.I() == null && f87Var.f.Y == null) {
                        rect.top = nm.M(2.0f);
                    } else {
                        U--;
                        a87 a87Var = f87Var.d;
                        a87Var.z1();
                        if (U > a87Var.U) {
                            rect.top = nm.M(2.0f);
                        }
                    }
                    rect.right = f87Var.d.C1(U) ? 0 : nm.M(2.0f);
                    break;
                }
                break;
            case 10:
                if (RecyclerView.U(view) == ((ec7) obj).c.size() - 1) {
                    rect.bottom = nm.M(4.0f);
                    break;
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, hg9Var);
                cp7 cp7Var = (cp7) obj;
                if (RecyclerView.U(view) == cp7Var.W1.size()) {
                    rect.bottom = cp7Var.f2;
                    break;
                }
                break;
            case 12:
                int U3 = RecyclerView.U(view);
                mc8 mc8Var = (mc8) obj;
                int i7 = mc8Var.f0;
                if (U3 >= i7) {
                    int i8 = mc8Var.j0;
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
                super.d(rect, view, recyclerView, hg9Var);
                waa waaVar = (waa) obj;
                if (RecyclerView.U(view) == waaVar.X1.size()) {
                    rect.bottom = waaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, hg9Var);
                u6f u6fVar = (u6f) obj;
                if (RecyclerView.U(view) == u6fVar.Z1.size()) {
                    rect.bottom = u6fVar.j2;
                    break;
                }
                break;
        }
    }
}
