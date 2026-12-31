// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ys extends bc9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ys(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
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
                r77 r77Var = view instanceof kw ? (r77) tvVar.b.get(((kw) view).R) : view instanceof cx ? (r77) tvVar.b.get(((cx) view).P) : null;
                if (r77Var != null && r77Var.m != null) {
                    Point point = pm.q;
                    float max = Math.max(point.x, point.y) * 0.5f;
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i >= r77Var.m.length) {
                            int N = (pm.N(11.0f) * (r77Var.d - r77Var.c)) + i2;
                            int size = tvVar.a.size();
                            while (true) {
                                if (r5 < size) {
                                    r77 r77Var2 = (r77) tvVar.a.get(r5);
                                    byte b4 = r77Var2.c;
                                    byte b5 = r77Var.c;
                                    if (b4 != b5 || ((r77Var2.a == r77Var.a && r77Var2.b == r77Var.b && b4 == b5 && r77Var2.d == r77Var.d) || b4 != b5)) {
                                        r5++;
                                    } else {
                                        N = dd8.e(4.0f, (int) Math.ceil(max * r77Var2.f), N);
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
                qs0 qs0Var = (qs0) obj;
                if (!(view instanceof wla)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    qs0Var.a((wla) view);
                    int i3 = qs0Var.f.b;
                    rect.set(0, 0, i3, i3);
                    break;
                }
            case 3:
                wu1 wu1Var = (wu1) obj;
                rect.bottom = 0;
                rect.top = 0;
                if (!(view instanceof wl1) || !oia.B0) {
                    if (view instanceof hc2) {
                        hc2 hc2Var = (hc2) view;
                        if (oia.B0 && wu1Var.H0 != null) {
                            wu1Var.kd(hc2Var, RecyclerView.U(view) - wu1Var.H0.N);
                        }
                        rect.top = hc2Var.getCompactMessageSpacing();
                        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup != null) {
                            ArrayList arrayList = currentMessagesGroup.e;
                            r77 currentPosition = hc2Var.getCurrentPosition();
                            if (currentPosition != null && currentPosition.m != null) {
                                Point point2 = pm.q;
                                float max2 = Math.max(point2.x, point2.y) * 0.5f;
                                int extraInsetHeight = hc2Var.getExtraInsetHeight();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= currentPosition.m.length) {
                                        int round = (Math.round(pm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                                        int size2 = arrayList.size();
                                        while (true) {
                                            if (r5 < size2) {
                                                r77 r77Var3 = (r77) arrayList.get(r5);
                                                byte b6 = r77Var3.c;
                                                byte b7 = currentPosition.c;
                                                if (b6 != b7 || ((r77Var3.a == currentPosition.a && r77Var3.b == currentPosition.b && b6 == b7 && r77Var3.d == currentPosition.d) || b6 != b7)) {
                                                    r5++;
                                                } else {
                                                    round = dd8.e(4.0f, (int) Math.ceil(max2 * r77Var3.f), round);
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
                xo3 xo3Var = (xo3) obj;
                if (xo3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) xo3Var.J0;
                    break;
                }
                break;
            case 6:
                rect.right = ((oy3) obj).e.C1(RecyclerView.U(view)) ? 0 : pm.M(4.0f);
                rect.bottom = pm.M(4.0f);
                break;
            case 7:
                boolean z = view instanceof k04;
                mx mxVar = ((l04) obj).p1;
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
                o12 o12Var = (o12) obj;
                rect.set(0, 0, o12Var.b, (!(view.getLayoutParams() instanceof ua5) || ((ua5) view.getLayoutParams()).f == 1) ? o12Var.b : 0);
                break;
            case 9:
                int U2 = RecyclerView.U(view);
                if (U2 >= 0) {
                    rect.setEmpty();
                    md5 md5Var = ((rd5) obj).H1;
                    int i5 = md5Var.K;
                    if (U2 >= i5 && U2 < md5Var.L) {
                        int i6 = U2 - i5;
                        int i7 = rd5.t5 ? 6 : 2;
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
                cc9 layoutManager = recyclerView.getLayoutManager();
                l57 l57Var = ((k57) obj).m3;
                if (layoutManager == l57Var.d && (U = RecyclerView.U(view)) != 0 && !l57Var.f.N()) {
                    if (l57Var.f.I() == null && l57Var.f.Y == null) {
                        rect.top = pm.M(2.0f);
                    } else {
                        U--;
                        g57 g57Var = l57Var.d;
                        g57Var.z1();
                        if (U > g57Var.U) {
                            rect.top = pm.M(2.0f);
                        }
                    }
                    rect.right = l57Var.d.C1(U) ? 0 : pm.M(2.0f);
                    break;
                }
                break;
            case 11:
                if (RecyclerView.U(view) == ((g97) obj).c.size() - 1) {
                    rect.bottom = pm.M(4.0f);
                    break;
                }
                break;
            case 12:
                super.d(rect, view, recyclerView, oc9Var);
                bm7 bm7Var = (bm7) obj;
                if (RecyclerView.U(view) == bm7Var.W1.size()) {
                    rect.bottom = bm7Var.f2;
                    break;
                }
                break;
            case 13:
                int U3 = RecyclerView.U(view);
                o98 o98Var = (o98) obj;
                int i9 = o98Var.f0;
                if (U3 >= i9) {
                    int i10 = o98Var.j0;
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
                super.d(rect, view, recyclerView, oc9Var);
                q6a q6aVar = (q6a) obj;
                if (RecyclerView.U(view) == q6aVar.X1.size()) {
                    rect.bottom = q6aVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, oc9Var);
                qif qifVar = (qif) obj;
                if (RecyclerView.U(view) == qifVar.Z1.size()) {
                    rect.bottom = qifVar.j2;
                    break;
                }
                break;
        }
    }
}
