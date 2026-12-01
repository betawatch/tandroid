// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vr1 extends xnc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // xnc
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

    @Override // xnc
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
    @Override // xnc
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
                yeb yebVar = (yeb) obj;
                View currentView = yebVar.h1.getCurrentView();
                if (currentView instanceof teb) {
                    if (getCurrentPosition() > 0) {
                        yebVar.A0();
                    } else {
                        teb tebVar = (teb) currentView;
                        ArrayList arrayList = tebVar.M;
                        tb9 tb9Var = tebVar.f;
                        if (tebVar.a == 0 && motionEvent != null && (F = tb9Var.F(motionEvent.getX(), motionEvent.getY() - tebVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            ieb iebVar = (ieb) arrayList.get(S);
                            if (iebVar.a == 3 && !iebVar.n) {
                                boolean z = ve6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > gl.M(100.0f) : x < tebVar.getWidth() - gl.M(100.0f)) {
                                    b = iebVar.i;
                                    if (b != -1) {
                                        yebVar.C1 = b;
                                        if (b == 3) {
                                            if (!yebVar.n1.isEmpty() && !yebVar.o1.isEmpty()) {
                                                yebVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            yebVar.D1 = b;
                                        } else if (!yebVar.j1.isEmpty() && !yebVar.k1.isEmpty()) {
                                            yebVar.D1 = b;
                                        }
                                        tebVar.g(true);
                                        tebVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    yebVar.A0();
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

    @Override // xnc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // xnc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((gq7) this.a0).C0(false);
            default:
                return super.d(motionEvent);
        }
    }

    @Override // xnc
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

    @Override // xnc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // xnc
    public final void r(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                yeb yebVar = (yeb) this.a0;
                if (yebVar.d) {
                    yebVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // xnc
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

    @Override // xnc
    public final void u() {
        gg9 gg9Var;
        switch (this.W) {
            case 4:
                gq7 gq7Var = (gq7) this.a0;
                if (gq7Var.M && TextUtils.isEmpty(gq7Var.Q)) {
                    gq7Var.k0();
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

    @Override // xnc
    public final void v(boolean z) {
        vr1 vr1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj;
                ov1Var.m1.getClass();
                ov1Var.m1.getClass();
                ov1Var.w5();
                break;
            case 1:
                ((aq2) obj).b.invalidate();
                break;
            case 2:
                jy3 jy3Var = (jy3) obj;
                vr1 vr1Var2 = jy3Var.l1;
                iy3 iy3Var = jy3Var.m1;
                if (iy3Var != null) {
                    iy3Var.G = vr1Var2.getPositionAnimated();
                    iy3Var.invalidate();
                }
                jy3Var.b.invalidate();
                invalidate();
                jy3.y1 = vr1Var2.getCurrentPosition();
                break;
            case 3:
                ((fo7) obj).b.invalidate();
                break;
            case 4:
                gq7 gq7Var = (gq7) obj;
                up7 up7Var = gq7Var.x;
                if (up7Var != null && (vr1Var = gq7Var.w) != null && !up7Var.Q) {
                    int currentPosition = vr1Var.getCurrentPosition();
                    float positionAnimated = gq7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    up7 up7Var2 = gq7Var.x;
                    if (abs < 0.001f) {
                        up7Var2.j(1.0f, currentPosition);
                    } else {
                        up7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                gq7Var.g1();
                gq7Var.Q0(getCurrentPosition());
                break;
            case 5:
                q88 q88Var = (q88) obj;
                float positionAnimated2 = q88Var.J.getPositionAnimated();
                q88Var.N.setSelected(positionAnimated2);
                q88Var.e.setProgressToGradient(1.0f - aze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                q88Var.J0();
                j88 E0 = q88Var.E0();
                o51 o51Var = q88Var.R;
                if (o51Var != null && E0 != null && E0 != q88Var.S) {
                    q88Var.S = E0;
                    jl4 jl4Var = E0.e;
                    o51Var.i((CharSequence) jl4Var.b, true, true);
                    q88Var.R.g((SpannableStringBuilder) jl4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((zm8) obj).e();
                break;
            case 7:
                ((ig9) obj).b.invalidate();
                break;
            case 8:
                ((yeb) obj).b.invalidate();
                break;
            case 9:
                ((oyb) obj).e();
                break;
            default:
                cwc cwcVar = (cwc) obj;
                cwcVar.i1();
                hyc hycVar = cwcVar.p0;
                if (hycVar != null && hycVar.i1) {
                    hycVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // xnc
    public final void y(int i) {
        wyc wycVar;
        switch (this.W) {
            case 10:
                cwc cwcVar = (cwc) this.a0;
                cwcVar.k0 = i;
                if (i != 1 && (wycVar = cwcVar.o0) != null) {
                    wycVar.b(false);
                }
                if (i == 1) {
                    cwcVar.x0.post(new juc(cwcVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr1(e eVar, Context context, ysb ysbVar, byte b) {
        super(context, ysbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
