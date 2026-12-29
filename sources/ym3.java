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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ym3 extends k16 {
    public ci9 e;
    public boolean f;
    public boolean g;
    public final zm3 h;
    public final /* synthetic */ an3 i;

    public ym3(an3 an3Var, zm3 zm3Var) {
        this.i = an3Var;
        this.h = zm3Var;
    }

    @Override // k16
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override // k16
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        an3 an3Var;
        yi3 yi3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (yi3Var = (an3Var = this.i).c1) != null) {
            nm.i3(new de(yi3Var, (byte) 1), this.h.y.e);
            an3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (apa.m(r14) == 4) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e5, code lost:
    
        if (apa.m(r14) != 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (apa.m(r8) != 5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f9, code lost:
    
        if (r14 == 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (((org.telegram.ui.ActionBar.ActionBarLayout) r2).w() == false) goto L8;
     */
    @Override // k16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(RecyclerView recyclerView, ci9 ci9Var) {
        lr5 lr5Var;
        a aVar;
        int i;
        boolean z;
        int i2;
        g0c g0cVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        lr5 lr5Var2;
        zm3 zm3Var = this.h;
        if (!zm3Var.y.k()) {
            an3 an3Var = this.i;
            lr5Var = ((e) an3Var).parentLayout;
            if (lr5Var != null) {
                lr5Var2 = ((e) an3Var).parentLayout;
            }
            if (!an3Var.K3.c() && an3Var.d3 == 0) {
                if (this.f && this.g) {
                    View view = ci9Var.a;
                    if (view instanceof yi3) {
                        ((yi3) view).w = true;
                    }
                    this.f = false;
                    return 0;
                }
                if (!an3Var.q2 && zm3Var.a() && an3Var.b1 == null) {
                    View view2 = ci9Var.a;
                    if (view2 instanceof yi3) {
                        yi3 yi3Var = (yi3) view2;
                        long dialogId = yi3Var.getDialogId();
                        aVar = ((e) an3Var).actionBar;
                        if (aVar.E(null)) {
                            g0c g0cVar2 = (g0c) an3Var.getMessagesController().W.f(dialogId);
                            if (an3Var.d1 && g0cVar2 != null && an3Var.P3(g0cVar2) && !gj3.C(dialogId) && !an3Var.S3(zm3Var)) {
                                yi3 yi3Var2 = (yi3) ci9Var.a;
                                an3Var.c1 = yi3Var2;
                                ane.h(yle.X5, an3Var.getResourceProvider(), yi3Var2);
                                this.g = false;
                                return k16.m(3, 0);
                            }
                        } else {
                            int i9 = an3Var.W0;
                            try {
                                i9 = zm3Var.d.h;
                            } catch (Exception unused) {
                            }
                            om3 om3Var = an3Var.D0;
                            if (om3Var != null && om3Var.getVisibility() == 0) {
                                i8 = ((e) an3Var).currentAccount;
                            }
                            if (an3Var.h1) {
                                if (dialogId == an3Var.getUserConfig().n || dialogId == 777000 || i9 == 7 || i9 == 8) {
                                    i = ((e) an3Var).currentAccount;
                                }
                                if (an3Var.getMessagesController().K2(dialogId, false)) {
                                    int i10 = an3Var.getMessagesController().y2;
                                    int i11 = mk7.A5;
                                }
                                if (an3Var.b3 == 0) {
                                    i3 = ((e) an3Var).currentAccount;
                                    if (dialogId >= 0 || !qe2.Y(mk7.w1(i3).O0(Long.valueOf(-dialogId)))) {
                                        i4 = ((e) an3Var).currentAccount;
                                        if (apa.m(i4) != 3) {
                                            i5 = ((e) an3Var).currentAccount;
                                            if (apa.m(i5) != 1) {
                                                i6 = ((e) an3Var).currentAccount;
                                                if (apa.m(i6) != 0) {
                                                    i7 = ((e) an3Var).currentAccount;
                                                }
                                            }
                                        }
                                    }
                                    if (!an3Var.K3.c()) {
                                        z = true;
                                        i2 = ((e) an3Var).currentAccount;
                                        if (apa.m(i2) == 1 && (g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId)) != null && an3Var.P4(zm3Var, g0cVar) && an3Var.getMessagesController().w2(g0cVar)) {
                                            z = false;
                                        }
                                        this.g = false;
                                        this.f = !(z || gj3.C(yi3Var.getDialogId())) || (apa.m1 && gj3.C(yi3Var.getDialogId()));
                                        yi3Var.setSliding(true);
                                        return k16.m(0, 4);
                                    }
                                }
                                z = false;
                                i2 = ((e) an3Var).currentAccount;
                                if (apa.m(i2) == 1) {
                                    z = false;
                                }
                                this.g = false;
                                this.f = !(z || gj3.C(yi3Var.getDialogId())) || (apa.m1 && gj3.C(yi3Var.getDialogId()));
                                yi3Var.setSliding(true);
                                return k16.m(0, 4);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // k16
    public final float g(float f) {
        return 3500.0f;
    }

    @Override // k16
    public final float h() {
        return 0.45f;
    }

    @Override // k16
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override // k16
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        an3 an3Var = this.i;
        ArrayList arrayList = an3Var.f1;
        View view = ci9Var2.a;
        if (view instanceof yi3) {
            long dialogId = ((yi3) view).getDialogId();
            g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
            if (g0cVar != null && an3Var.P3(g0cVar) && !gj3.C(dialogId)) {
                int b = ci9Var.b();
                int b2 = ci9Var2.b();
                zm3 zm3Var = this.h;
                if (zm3Var.a.getItemAnimator() == null) {
                    zm3Var.a.setItemAnimator(zm3Var.y);
                }
                hl3 hl3Var = zm3Var.d;
                an3 an3Var2 = hl3Var.V;
                int i = hl3Var.J;
                ArrayList v3 = an3Var2.v3(i, hl3Var.h, hl3Var.r, false);
                int H = hl3Var.H(b);
                int H2 = hl3Var.H(b2);
                g0c g0cVar2 = (g0c) v3.get(H);
                g0c g0cVar3 = (g0c) v3.get(H2);
                int i2 = hl3Var.h;
                if (i2 == 7 || i2 == 8) {
                    LongSparseIntArray longSparseIntArray = mk7.w1(i).Q[hl3Var.h == 8 ? (char) 1 : (char) 0].j;
                    int i3 = longSparseIntArray.get(g0cVar2.id);
                    longSparseIntArray.put(g0cVar2.id, longSparseIntArray.get(g0cVar3.id));
                    longSparseIntArray.put(g0cVar3.id, i3);
                } else {
                    int i4 = g0cVar2.pinnedNum;
                    g0cVar2.pinnedNum = g0cVar3.pinnedNum;
                    g0cVar3.pinnedNum = i4;
                }
                Collections.swap(v3, H, H2);
                hl3Var.S(null);
                int i5 = an3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    an3Var.e1 = true;
                    return true;
                }
                sj7 sj7Var = an3Var.getMessagesController().Q[an3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                if (arrayList.contains(sj7Var)) {
                    return true;
                }
                arrayList.add(sj7Var);
                return true;
            }
        }
        return false;
    }

    @Override // k16
    public final void q(ci9 ci9Var, int i) {
        if (ci9Var != null) {
            this.h.a.j1(false);
        }
        this.e = ci9Var;
        if (ci9Var != null) {
            View view = ci9Var.a;
            if (view instanceof yi3) {
                ((yi3) view).w = false;
            }
        }
    }

    @Override // k16
    public final void r(ci9 ci9Var) {
        int i;
        an3 an3Var = this.i;
        if (ci9Var == null) {
            an3Var.b1 = null;
            return;
        }
        yi3 yi3Var = (yi3) ci9Var.a;
        long dialogId = yi3Var.getDialogId();
        boolean C = gj3.C(dialogId);
        zm3 zm3Var = this.h;
        if (C) {
            wm3 wm3Var = zm3Var.a;
            int i2 = wm3.F3;
            wm3Var.L1(false, yi3Var);
            return;
        }
        g0c g0cVar = (g0c) an3Var.getMessagesController().W.f(dialogId);
        if (g0cVar == null) {
            return;
        }
        if (!an3Var.getMessagesController().K2(dialogId, false) && an3Var.b3 == 0) {
            i = ((e) an3Var).currentAccount;
            if (apa.m(i) == 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(dialogId));
                an3Var.S2 = (g0cVar.unread_count > 0 || g0cVar.unread_mark) ? 1 : 0;
                an3Var.S4(arrayList, 101, true, false, null);
                return;
            }
        }
        if (qe2.Y(an3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Long.valueOf(dialogId));
            an3Var.S4(arrayList2, ex7.v1, true, false, null);
            return;
        }
        an3Var.b1 = yi3Var;
        kr1 kr1Var = new kr1((Object) this, (Object) g0cVar, zm3Var.d.b(), ci9Var.b(), (byte) 4);
        an3Var.c5(true, true);
        if (Utilities.b.nextInt(1000) != 1) {
            kr1Var.run();
            return;
        }
        g58 g58Var = an3Var.a1;
        if (g58Var == null) {
            wm3 wm3Var2 = zm3Var.a;
            g58Var = new g58();
            g58Var.a = new Paint(1);
            Paint paint = new Paint(1);
            g58Var.b = paint;
            g58Var.e = 0L;
            g58Var.f = new RectF();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(2.0f));
            g58Var.c = wm3Var2;
            an3Var.a1 = g58Var;
        }
        g58Var.d = kr1Var;
        g58Var.h = 0.0f;
        g58Var.g = 0.0f;
        g58Var.e = System.currentTimeMillis();
        g58Var.c.invalidate();
    }
}
