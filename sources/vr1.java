// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vr1 extends boc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // boc
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    ov1 ov1Var = (ov1) this.a0;
                    if (ov1Var.H1) {
                        ov1Var.H1 = false;
                        ov1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // boc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // boc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(MotionEvent motionEvent) {
        byte b;
        View F;
        int S;
        byte b2 = this.W;
        Object obj = this.a0;
        switch (b2) {
            case 0:
                xr1 xr1Var = ((ov1) obj).E1;
                return xr1Var != null && xr1Var.b > 0.5f;
            case 8:
                zeb zebVar = (zeb) obj;
                View currentView = zebVar.h1.getCurrentView();
                if (currentView instanceof ueb) {
                    if (getCurrentPosition() > 0) {
                        zebVar.A0();
                    } else {
                        ueb uebVar = (ueb) currentView;
                        ArrayList arrayList = uebVar.M;
                        ub9 ub9Var = uebVar.f;
                        if (uebVar.a == 0 && motionEvent != null && (F = ub9Var.F(motionEvent.getX(), motionEvent.getY() - uebVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            jeb jebVar = (jeb) arrayList.get(S);
                            if (jebVar.a == 3 && !jebVar.n) {
                                boolean z = ue6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > gl.M(100.0f) : x < uebVar.getWidth() - gl.M(100.0f)) {
                                    b = jebVar.i;
                                    if (b != -1) {
                                        zebVar.C1 = b;
                                        if (b == 3) {
                                            if (!zebVar.n1.isEmpty() && !zebVar.o1.isEmpty()) {
                                                zebVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            zebVar.D1 = b;
                                        } else if (!zebVar.j1.isEmpty() && !zebVar.k1.isEmpty()) {
                                            zebVar.D1 = b;
                                        }
                                        uebVar.g(true);
                                        uebVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    zebVar.A0();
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
                return super.c(motionEvent);
        }
    }

    @Override // boc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // boc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((hq7) this.a0).I0(false);
            default:
                return super.d(motionEvent);
        }
    }

    @Override // boc
    public final boolean g(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override // boc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // boc
    public final void r(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                zeb zebVar = (zeb) this.a0;
                if (zebVar.d) {
                    zebVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // boc
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((aq2) this.a0).q1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // boc
    public final void u() {
        gg9 gg9Var;
        switch (this.W) {
            case 4:
                hq7 hq7Var = (hq7) this.a0;
                if (hq7Var.M && TextUtils.isEmpty(hq7Var.Q)) {
                    hq7Var.m0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof hg9) && (gg9Var = ((hg9) getCurrentView()).n) != null) {
                    gl.u1(gg9Var);
                    break;
                }
                break;
        }
    }

    @Override // boc
    public final void v(boolean z) {
        vr1 vr1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                ov1Var.m1.getClass();
                ov1Var.m1.getClass();
                ov1Var.x5();
                break;
            case 1:
                ((aq2) obj).b.invalidate();
                break;
            case 2:
                iy3 iy3Var = (iy3) obj;
                vr1 vr1Var2 = iy3Var.l1;
                hy3 hy3Var = iy3Var.m1;
                if (hy3Var != null) {
                    hy3Var.G = vr1Var2.getPositionAnimated();
                    hy3Var.invalidate();
                }
                iy3Var.b.invalidate();
                invalidate();
                iy3.y1 = vr1Var2.getCurrentPosition();
                break;
            case 3:
                ((fo7) obj).b.invalidate();
                break;
            case 4:
                hq7 hq7Var = (hq7) obj;
                vp7 vp7Var = hq7Var.x;
                if (vp7Var != null && (vr1Var = hq7Var.w) != null && !vp7Var.Q) {
                    int currentPosition = vr1Var.getCurrentPosition();
                    float positionAnimated = hq7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    vp7 vp7Var2 = hq7Var.x;
                    if (abs < 0.001f) {
                        vp7Var2.j(1.0f, currentPosition);
                    } else {
                        vp7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                hq7Var.v1();
                int currentPosition2 = getCurrentPosition();
                hq7Var.Z0(currentPosition2);
                if (currentPosition2 != hq7Var.d0) {
                    hq7Var.d0 = currentPosition2;
                    hq7Var.S0(currentPosition2);
                    hq7Var.n1(currentPosition2);
                    hq7Var.s1(currentPosition2, true);
                    break;
                }
                break;
            case 5:
                r88 r88Var = (r88) obj;
                float positionAnimated2 = r88Var.J.getPositionAnimated();
                r88Var.N.setSelected(positionAnimated2);
                r88Var.e.setProgressToGradient(1.0f - bze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                r88Var.K0();
                k88 F0 = r88Var.F0();
                o51 o51Var = r88Var.R;
                if (o51Var != null && F0 != null && F0 != r88Var.S) {
                    r88Var.S = F0;
                    jl4 jl4Var = F0.e;
                    o51Var.i((CharSequence) jl4Var.b, true, true);
                    r88Var.R.g((SpannableStringBuilder) jl4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((an8) obj).e();
                break;
            case 7:
                ((ig9) obj).b.invalidate();
                break;
            case 8:
                ((zeb) obj).b.invalidate();
                break;
            case 9:
                ((qyb) obj).e();
                break;
            default:
                dwc dwcVar = (dwc) obj;
                dwcVar.j1();
                iyc iycVar = dwcVar.p0;
                if (iycVar != null && iycVar.i1) {
                    iycVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // boc
    public final void y(int i) {
        yyc yycVar;
        switch (this.W) {
            case 10:
                dwc dwcVar = (dwc) this.a0;
                dwcVar.k0 = i;
                if (i != 1 && (yycVar = dwcVar.o0) != null) {
                    yycVar.b(false);
                }
                if (i == 1) {
                    dwcVar.x0.post(new luc(dwcVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr1(e eVar, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
