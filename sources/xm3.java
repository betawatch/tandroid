// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xm3 extends j16 {
    public kg9 e;
    public boolean f;
    public boolean g;
    public final ym3 h;
    public final /* synthetic */ zm3 i;

    public xm3(zm3 zm3Var, ym3 ym3Var) {
        this.i = zm3Var;
        this.h = ym3Var;
    }

    @Override // j16
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // j16
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        zm3 zm3Var;
        xi3 xi3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xi3Var = (zm3Var = this.i).c1) != null) {
            nm.i3(new de(xi3Var, (byte) 1), this.h.y.e);
            zm3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (fna.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (fna.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (fna.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // j16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, kg9 kg9Var) {
        jr5 jr5Var;
        a aVar;
        int i;
        boolean z;
        int i2;
        yxb yxbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        jr5 jr5Var2;
        ym3 ym3Var = this.h;
        if (!ym3Var.y.k()) {
            zm3 zm3Var = this.i;
            jr5Var = ((e) zm3Var).parentLayout;
            if (jr5Var != null) {
                jr5Var2 = ((e) zm3Var).parentLayout;
            }
            if (!zm3Var.K3.c() && zm3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = kg9Var.a;
                    if (view instanceof xi3) {
                        ((xi3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!zm3Var.q2 && ym3Var.a() && zm3Var.b1 == null) {
                    View view2 = kg9Var.a;
                    if (view2 instanceof xi3) {
                        xi3 xi3Var = (xi3) view2;
                        long dialogId = xi3Var.getDialogId();
                        aVar = ((e) zm3Var).actionBar;
                        if (aVar.E(null)) {
                            yxb yxbVar2 = (yxb) zm3Var.getMessagesController().W.f(dialogId);
                            if (zm3Var.d1 && yxbVar2 != null && zm3Var.P3(yxbVar2) && !fj3.C(dialogId) && !zm3Var.S3(ym3Var)) {
                                xi3 xi3Var2 = (xi3) kg9Var.a;
                                zm3Var.c1 = xi3Var2;
                                cke.h(aje.X5, zm3Var.getResourceProvider(), xi3Var2);
                                this.g = false;
                                return j16.m(3, 0);
                            }
                        } else {
                            int i9 = zm3Var.W0;
                            try {
                                i9 = ym3Var.d.h;
                            } catch (Exception unused) {
                            }
                            nm3 nm3Var = zm3Var.D0;
                            if (nm3Var != null && nm3Var.getVisibility() == 0) {
                                i8 = ((e) zm3Var).currentAccount;
                            }
                            if (zm3Var.h1) {
                                if (dialogId == zm3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) zm3Var).currentAccount;
                                }
                                if (zm3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = zm3Var.getMessagesController().y2;
                                    int i11 = gj7.A5;
                                }
                                if (zm3Var.b3 == 0) {
                                    i3 = ((e) zm3Var).currentAccount;
                                    if (dialogId >= 0 || !pe2.Y(gj7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) zm3Var).currentAccount;
                                        if (fna.m(i4) != 3) {
                                            i5 = ((e) zm3Var).currentAccount;
                                            if (fna.m(i5) != 1) {
                                                i6 = ((e) zm3Var).currentAccount;
                                                if (fna.m(i6) != 0) {
                                                    i7 = ((e) zm3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!zm3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) zm3Var).currentAccount;
                                        if (fna.m(i2) == 1 && (yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId)) != null && zm3Var.P4(ym3Var, yxbVar) && zm3Var.getMessagesController().w2(yxbVar)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || fj3.C(xi3Var.getDialogId())) || (fna.m1 && fj3.C(xi3Var.getDialogId()));
                                        xi3Var.setSliding(true);
                                        return j16.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) zm3Var).currentAccount;
                                if (fna.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || fj3.C(xi3Var.getDialogId())) || (fna.m1 && fj3.C(xi3Var.getDialogId()));
                                xi3Var.setSliding(true);
                                return j16.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // j16
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // j16
    public final float h() {
        return 0.45f;
    }

    @Override // j16
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // j16
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        zm3 zm3Var = this.i;
        ArrayList arrayList = zm3Var.f1;
        View view = kg9Var2.a;
        if (view instanceof xi3) {
            long dialogId = ((xi3) view).getDialogId();
            yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
            if (yxbVar != null && zm3Var.P3(yxbVar) && !fj3.C(dialogId)) {
                int b = kg9Var.b();
                int b2 = kg9Var2.b();
                ym3 ym3Var = this.h;
                if (ym3Var.a.getItemAnimator() == null) {
                    ym3Var.a.setItemAnimator(ym3Var.y);
                }
                gl3 gl3Var = ym3Var.d;
                zm3 zm3Var2 = gl3Var.V;
                int i = gl3Var.J;
                ArrayList v3 = zm3Var2.v3(i, gl3Var.h, gl3Var.r, false);
                int H = gl3Var.H(b);
                int H2 = gl3Var.H(b2);
                yxb yxbVar2 = (yxb) v3.get(H);
                yxb yxbVar3 = (yxb) v3.get(H2);
                int i2 = gl3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = gj7.w1(i).Q[gl3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(yxbVar2.id);
                    longSparseIntArray.put(yxbVar2.id, longSparseIntArray.get(yxbVar3.id));
                    longSparseIntArray.put(yxbVar3.id, i3);
                } else {
                    int i4 = yxbVar2.pinnedNum;
                    yxbVar2.pinnedNum = yxbVar3.pinnedNum;
                    yxbVar3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                gl3Var.S(null);
                int i5 = zm3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    zm3Var.e1 = true;
                    return true;
                }
                ni7 ni7Var = zm3Var.getMessagesController().Q[zm3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(ni7Var)) {
                    return true;
                }
                arrayList.add(ni7Var);
                return true;
            }
        }
        return false;
    }

    @Override // j16
    public final void q(kg9 kg9Var, int i) {
        if (kg9Var != null) {
            this.h.a.j1(false);
        }
        this.e = kg9Var;
        if (kg9Var != null) {
            View view = kg9Var.a;
            if (view instanceof xi3) {
                ((xi3) view).w = false;
            }
        }
    }

    @Override // j16
    public final void r(kg9 kg9Var) {
        int i;
        zm3 zm3Var = this.i;
        if (kg9Var == null) {
            zm3Var.b1 = null;
            return;
        }
        xi3 xi3Var = (xi3) kg9Var.a;
        long dialogId = xi3Var.getDialogId();
        boolean C = fj3.C(dialogId);
        ym3 ym3Var = this.h;
        if (C) {
            vm3 vm3Var = ym3Var.a;
            int i2 = vm3.F3;
            vm3Var.L1(false, xi3Var);
            return;
        }
        yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
        if (yxbVar == null) {
            return;
        }
        if (!zm3Var.getMessagesController().K2(dialogId, false) && zm3Var.b3 == 0) {
            i = ((e) zm3Var).currentAccount;
            if (fna.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                zm3Var.S2 = (yxbVar.unread_count > 0 || yxbVar.unread_mark) ? 1 : 0;
                zm3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (pe2.Y(zm3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            zm3Var.S4(arrayList2, yv7.v1, true, false, null);
            return;
        }
        zm3Var.b1 = xi3Var;
        ir1 ir1Var = new ir1((Object) this, (Object) yxbVar, ym3Var.d.b(), kg9Var.b(), (byte) 4);
        zm3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            ir1Var.run();
            return;
        }
        n38 n38Var = zm3Var.a1;
        if (n38Var == null) {
            vm3 vm3Var2 = ym3Var.a;
            n38Var = new n38();
            n38Var.a = new Paint(1);
            Paint paint = new Paint(1);
            n38Var.b = paint;
            n38Var.e = 0L;
            n38Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(2.0f));
            n38Var.c = vm3Var2;
            zm3Var.a1 = n38Var;
        }
        n38Var.d = ir1Var;
        n38Var.h = 0.0f;
        n38Var.g = 0.0f;
        n38Var.e = System.currentTimeMillis();
        n38Var.c.invalidate();
    }
}
