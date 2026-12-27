// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yt1 extends qne {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yt1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // qne
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    qx1 qx1Var = (qx1) this.d0;
                    if (qx1Var.L1) {
                        qx1Var.L1 = false;
                        qx1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // qne
    public final int H() {
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // qne, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // qne
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(MotionEvent motionEvent) {
        byte b;
        View H;
        int U;
        byte b2 = this.c0;
        Object obj = this.d0;
        switch (b2) {
            case 0:
                bu1 bu1Var = ((qx1) obj).I1;
                return bu1Var != null && bu1Var.b > 0.5f;
            case 8:
                qsb qsbVar = (qsb) obj;
                View currentView = qsbVar.k1.getCurrentView();
                if (currentView instanceof lsb) {
                    if (getCurrentPosition() > 0) {
                        qsbVar.B0();
                    } else {
                        lsb lsbVar = (lsb) currentView;
                        ArrayList arrayList = lsbVar.P;
                        pn9 pn9Var = lsbVar.f;
                        if (lsbVar.a == 0 && motionEvent != null && (H = pn9Var.H(motionEvent.getX(), motionEvent.getY() - lsbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            bsb bsbVar = (bsb) arrayList.get(U);
                            if (bsbVar.a == 3 && !bsbVar.n) {
                                boolean z = oo6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > an.M(100.0f) : x < lsbVar.getWidth() - an.M(100.0f)) {
                                    b = bsbVar.i;
                                    if (b != -1) {
                                        qsbVar.F1 = b;
                                        if (b == 3) {
                                            if (!qsbVar.q1.isEmpty() && !qsbVar.r1.isEmpty()) {
                                                qsbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            qsbVar.G1 = b;
                                        } else if (!qsbVar.m1.isEmpty() && !qsbVar.n1.isEmpty()) {
                                            qsbVar.G1 = b;
                                        }
                                        lsbVar.g(true);
                                        lsbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    qsbVar.B0();
                                }
                            }
                        }
                        b = -1;
                        if (b != -1) {
                        }
                        if (b != -1) {
                        }
                    }
                }
                return true;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // qne
    public final boolean g(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                k08 k08Var = (k08) this.d0;
                g08[] g08VarArr = k08Var.b;
                int length = g08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        f08 f08Var = g08VarArr[i].h;
                        if (!g09.B(f08Var) || !f08Var.x3) {
                            i++;
                        }
                    } else if (!k08Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override // qne
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override // qne, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // qne
    public final void s(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                qsb qsbVar = (qsb) this.d0;
                if (qsbVar.d) {
                    qsbVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // qne
    public final void t() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((ht2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // qne
    public final void u() {
        gh1 gh1Var;
        switch (this.c0) {
            case 4:
                k08 k08Var = (k08) this.d0;
                if (k08Var.Q && TextUtils.isEmpty(k08Var.U)) {
                    k08Var.E0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof zr9) && (gh1Var = ((zr9) getCurrentView()).n) != null) {
                    an.x1(gh1Var);
                    break;
                }
                break;
        }
    }

    @Override // qne
    public final void v(boolean z) {
        int i;
        yt1 yt1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((qx1) obj).E5();
                break;
            case 1:
                ((ht2) obj).b.invalidate();
                break;
            case 2:
                x34 x34Var = (x34) obj;
                yt1 yt1Var2 = x34Var.o1;
                w34 w34Var = x34Var.p1;
                if (w34Var != null) {
                    w34Var.J = yt1Var2.getPositionAnimated();
                    w34Var.invalidate();
                }
                x34Var.b.invalidate();
                invalidate();
                x34.B1 = yt1Var2.getCurrentPosition();
                break;
            case 3:
                ((gy7) obj).b.invalidate();
                break;
            case 4:
                k08 k08Var = (k08) obj;
                yz7 yz7Var = k08Var.y;
                if (yz7Var != null && (yt1Var = k08Var.x) != null && !yz7Var.T) {
                    int currentPosition = yt1Var.getCurrentPosition();
                    float positionAnimated = k08Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    yz7 yz7Var2 = k08Var.y;
                    if (abs < 0.001f) {
                        yz7Var2.j(1.0f, currentPosition);
                    } else {
                        yz7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                k08Var.m2();
                int currentPosition2 = getCurrentPosition();
                k08Var.J1(currentPosition2);
                if (currentPosition2 != k08Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    k08Var.k0 = currentPosition2;
                    if (!k08Var.l0) {
                        k08Var.m0 = true;
                        i = ((e) k08Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        b18 e = b18.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            c1d c1dVar = new c1d();
                            c1dVar.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(c1dVar, new vy0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != k08Var.h0) {
                    k08Var.h0 = currentPosition2;
                    k08Var.A1(currentPosition2);
                    k08Var.d2(currentPosition2);
                    k08Var.j2(currentPosition2, true);
                    k08Var.h2(true);
                    break;
                }
                break;
            case 5:
                xj8 xj8Var = (xj8) obj;
                float positionAnimated2 = xj8Var.M.getPositionAnimated();
                xj8Var.Q.setSelected(positionAnimated2);
                xj8Var.e.setProgressToGradient(1.0f - lzg.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                xj8Var.S0();
                qj8 N0 = xj8Var.N0();
                y71 y71Var = xj8Var.U;
                if (y71Var != null && N0 != null && N0 != xj8Var.V) {
                    xj8Var.V = N0;
                    si4 si4Var = N0.e;
                    y71Var.i((CharSequence) si4Var.b, true, true);
                    xj8Var.U.g((SpannableStringBuilder) si4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((fy8) obj).e();
                break;
            case 7:
                ((as9) obj).b.invalidate();
                break;
            case 8:
                ((qsb) obj).b.invalidate();
                break;
            case 9:
                ((bwd) obj).e();
                break;
            default:
                bwe bweVar = (bwe) obj;
                bweVar.u1();
                gye gyeVar = bweVar.s0;
                if (gyeVar != null && gyeVar.l1) {
                    gyeVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // qne
    public final void x(int i) {
        wye wyeVar;
        switch (this.c0) {
            case 10:
                bwe bweVar = (bwe) this.d0;
                bweVar.n0 = i;
                if (i != 1 && (wyeVar = bweVar.r0) != null) {
                    wyeVar.b(false);
                }
                if (i == 1) {
                    bweVar.A0.post(new jue(bweVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yt1(e eVar, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
