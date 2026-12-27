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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zt1 extends fpe {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // fpe
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    rx1 rx1Var = (rx1) this.d0;
                    if (rx1Var.L1) {
                        rx1Var.L1 = false;
                        rx1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // fpe
    public final int H() {
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // fpe, android.view.View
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
    @Override // fpe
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
                cu1 cu1Var = ((rx1) obj).I1;
                return cu1Var != null && cu1Var.b > 0.5f;
            case 8:
                ptb ptbVar = (ptb) obj;
                View currentView = ptbVar.k1.getCurrentView();
                if (currentView instanceof ktb) {
                    if (getCurrentPosition() > 0) {
                        ptbVar.B0();
                    } else {
                        ktb ktbVar = (ktb) currentView;
                        ArrayList arrayList = ktbVar.P;
                        oo9 oo9Var = ktbVar.f;
                        if (ktbVar.a == 0 && motionEvent != null && (H = oo9Var.H(motionEvent.getX(), motionEvent.getY() - ktbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            atb atbVar = (atb) arrayList.get(U);
                            if (atbVar.a == 3 && !atbVar.n) {
                                boolean z = qo6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > an.M(100.0f) : x < ktbVar.getWidth() - an.M(100.0f)) {
                                    b = atbVar.i;
                                    if (b != -1) {
                                        ptbVar.F1 = b;
                                        if (b == 3) {
                                            if (!ptbVar.q1.isEmpty() && !ptbVar.r1.isEmpty()) {
                                                ptbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            ptbVar.G1 = b;
                                        } else if (!ptbVar.m1.isEmpty() && !ptbVar.n1.isEmpty()) {
                                            ptbVar.G1 = b;
                                        }
                                        ktbVar.g(true);
                                        ktbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    ptbVar.B0();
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

    @Override // fpe
    public final boolean g(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                y08 y08Var = (y08) this.d0;
                u08[] u08VarArr = y08Var.b;
                int length = u08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        t08 t08Var = u08VarArr[i].h;
                        if (!g19.B(t08Var) || !t08Var.x3) {
                            i++;
                        }
                    } else if (!y08Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override // fpe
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

    @Override // fpe, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // fpe
    public final void s(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                ptb ptbVar = (ptb) this.d0;
                if (ptbVar.d) {
                    ptbVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // fpe
    public final void t() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((it2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // fpe
    public final void u() {
        hh1 hh1Var;
        switch (this.c0) {
            case 4:
                y08 y08Var = (y08) this.d0;
                if (y08Var.Q && TextUtils.isEmpty(y08Var.U)) {
                    y08Var.E0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof ys9) && (hh1Var = ((ys9) getCurrentView()).n) != null) {
                    an.x1(hh1Var);
                    break;
                }
                break;
        }
    }

    @Override // fpe
    public final void v(boolean z) {
        int i;
        zt1 zt1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((rx1) obj).E5();
                break;
            case 1:
                ((it2) obj).b.invalidate();
                break;
            case 2:
                y34 y34Var = (y34) obj;
                zt1 zt1Var2 = y34Var.o1;
                x34 x34Var = y34Var.p1;
                if (x34Var != null) {
                    x34Var.J = zt1Var2.getPositionAnimated();
                    x34Var.invalidate();
                }
                y34Var.b.invalidate();
                invalidate();
                y34.B1 = zt1Var2.getCurrentPosition();
                break;
            case 3:
                ((uy7) obj).b.invalidate();
                break;
            case 4:
                y08 y08Var = (y08) obj;
                m08 m08Var = y08Var.y;
                if (m08Var != null && (zt1Var = y08Var.x) != null && !m08Var.T) {
                    int currentPosition = zt1Var.getCurrentPosition();
                    float positionAnimated = y08Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    m08 m08Var2 = y08Var.y;
                    if (abs < 0.001f) {
                        m08Var2.j(1.0f, currentPosition);
                    } else {
                        m08Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                y08Var.m2();
                int currentPosition2 = getCurrentPosition();
                y08Var.J1(currentPosition2);
                if (currentPosition2 != y08Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    y08Var.k0 = currentPosition2;
                    if (!y08Var.l0) {
                        y08Var.m0 = true;
                        i = ((e) y08Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        p18 e = p18.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            k2d k2dVar = new k2d();
                            k2dVar.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(k2dVar, new vy0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != y08Var.h0) {
                    y08Var.h0 = currentPosition2;
                    y08Var.A1(currentPosition2);
                    y08Var.d2(currentPosition2);
                    y08Var.j2(currentPosition2, true);
                    y08Var.h2(true);
                    break;
                }
                break;
            case 5:
                yk8 yk8Var = (yk8) obj;
                float positionAnimated2 = yk8Var.M.getPositionAnimated();
                yk8Var.Q.setSelected(positionAnimated2);
                yk8Var.e.setProgressToGradient(1.0f - x0h.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                yk8Var.S0();
                rk8 N0 = yk8Var.N0();
                z71 z71Var = yk8Var.U;
                if (z71Var != null && N0 != null && N0 != yk8Var.V) {
                    yk8Var.V = N0;
                    ti4 ti4Var = N0.e;
                    z71Var.i((CharSequence) ti4Var.b, true, true);
                    yk8Var.U.g((SpannableStringBuilder) ti4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((fz8) obj).e();
                break;
            case 7:
                ((zs9) obj).b.invalidate();
                break;
            case 8:
                ((ptb) obj).b.invalidate();
                break;
            case 9:
                ((nxd) obj).e();
                break;
            default:
                pxe pxeVar = (pxe) obj;
                pxeVar.u1();
                uze uzeVar = pxeVar.s0;
                if (uzeVar != null && uzeVar.l1) {
                    uzeVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // fpe
    public final void x(int i) {
        k0f k0fVar;
        switch (this.c0) {
            case 10:
                pxe pxeVar = (pxe) this.d0;
                pxeVar.n0 = i;
                if (i != 1 && (k0fVar = pxeVar.r0) != null) {
                    k0fVar.b(false);
                }
                if (i == 1) {
                    pxeVar.A0.post(new xve(pxeVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt1(e eVar, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
