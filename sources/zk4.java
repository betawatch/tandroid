// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long j;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bl4 bl4Var = (bl4) ((al4) obj).g;
                ArrayList arrayList = bl4Var.h;
                if (b6f.h(b6f.w0).p()) {
                    return;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((wk4) arrayList.get(i3)).e && i3 != 0) {
                        m82 m82Var = bl4Var.M;
                        bl4 bl4Var2 = (bl4) m82Var.e;
                        ArrayList arrayList2 = bl4Var2.h;
                        SparseIntArray sparseIntArray = bl4Var2.p0;
                        int size = arrayList2.size();
                        if (i3 >= 0 && i3 < size) {
                            ArrayList V0 = gj7.w1(b6f.w0).V0();
                            int i4 = sparseIntArray.get(i3);
                            int i5 = ((wk4) arrayList2.get(i3)).a;
                            for (int i6 = i3 - 1; i6 >= 0; i6--) {
                                sparseIntArray.put(i6 + 1, sparseIntArray.get(i6));
                            }
                            ni7 ni7Var = (ni7) V0.remove(i3);
                            ni7Var.f = 0;
                            V0.add(0, ni7Var);
                            sparseIntArray.put(0, i4);
                            arrayList2.add(0, (wk4) arrayList2.remove(i3));
                            ((wk4) arrayList2.get(0)).a = i5;
                            for (int i7 = 0; i7 <= i3; i7++) {
                                ((wk4) arrayList2.get(i7)).a = i7;
                                ((ni7) V0.get(i7)).f = i7;
                            }
                            int i8 = 0;
                            while (i8 <= i3) {
                                if (bl4Var2.O == i8) {
                                    int i9 = i8 == i3 ? 0 : i8 + 1;
                                    bl4Var2.P = i9;
                                    bl4Var2.O = i9;
                                }
                                if (bl4Var2.v0 == i8) {
                                    int i10 = i8 == i3 ? 0 : i8 + 1;
                                    bl4Var2.w0 = i10;
                                    bl4Var2.v0 = i10;
                                }
                                i8++;
                            }
                            m82Var.j(i3, 0);
                            bl4Var2.N.j(((wk4) arrayList2.get(i3)).a, i5);
                            bl4Var2.o();
                            bl4Var2.H = true;
                            bl4Var2.J.setItemAnimator(bl4Var2.x0);
                        }
                        bl4Var.J.B0(0);
                        bl4Var.g();
                        return;
                    }
                    i3++;
                }
                return;
            case 1:
                ul4 ul4Var = (ul4) obj;
                nm.r(ul4Var.r0);
                ul4Var.a.a(false, true);
                return;
            case 2:
                ul4 ul4Var2 = ((jl4) obj).a;
                ul4Var2.h(ul4Var2.I, ul4Var2.J, ul4Var2.L, ul4Var2.K, ul4Var2.H, ul4Var2.N, ul4Var2.x, false);
                return;
            case 3:
                ((FiltersSetupActivity) ((ov) obj).j3).getMessagesController().v3();
                return;
            case 4:
                zl4 zl4Var = (zl4) obj;
                zl4Var.s.a();
                zl4Var.n.invalidate();
                zl4Var.L.o0(true);
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((al4) obj).g;
                if (!b6f.h(b6f.w0).p()) {
                    ArrayList V02 = filtersSetupActivity.getMessagesController().V0();
                    int i11 = 0;
                    while (true) {
                        if (i11 < V02.size()) {
                            if (!((ni7) V02.get(i11)).d() || i11 == 0) {
                                i11++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList3 = filtersSetupActivity2.getMessagesController().L0;
                                if (i11 >= 0 && i11 < arrayList3.size()) {
                                    arrayList3.add(0, (ni7) arrayList3.remove(i11));
                                    for (int i12 = 0; i12 <= i11; i12++) {
                                        ((ni7) arrayList3.get(i12)).f = i12;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.o0(true);
                                }
                                filtersSetupActivity.a.B0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                u41.b0(filtersSetupActivity).J(R.raw.filter_reorder, nm.X2(ki6.a0("LimitReachedReorderFolder", null, 2131748583, ki6.M0(2131750730, null))), ki6.M0(2131746599, null), 5000, false, new xl4(filtersSetupActivity, b3)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.n0(null);
                return;
            case 6:
                ((CancellationSignal) obj).cancel();
                return;
            case 7:
                lo4 lo4Var = (lo4) obj;
                if (lo4Var.c) {
                    return;
                }
                lo4Var.setLayerType(0, null);
                return;
            case 8:
                ((gq4) obj).invalidate();
                return;
            case 9:
                oq4 oq4Var = (oq4) ((j53) obj).b;
                oq4Var.k.invalidate();
                oq4Var.l.requestLayout();
                return;
            case 10:
                ((mq4) obj).invalidate();
                return;
            case 11:
                br4 br4Var = (br4) ((df) obj).b;
                br4Var.k();
                br4Var.j();
                return;
            case 12:
                br4 br4Var2 = ((xq4) obj).b;
                br4Var2.c.dismiss();
                br4Var2.f.removeAllViews();
                return;
            case 13:
                ((xq4) obj).b.c.dismiss();
                return;
            case 14:
                os4 os4Var = (os4) obj;
                synchronized (os4Var.c) {
                    if (os4Var.g == null) {
                        return;
                    }
                    try {
                        zs4 d = os4Var.d();
                        int i13 = d.e;
                        if (i13 == 2) {
                            synchronized (os4Var.c) {
                            }
                        }
                        if (i13 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + i13 + ")");
                        }
                        try {
                            int i14 = pwe.a;
                            Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Context context = os4Var.a;
                            zs4[] zs4VarArr = {d};
                            b1i b1iVar = t2f.a;
                            s0i.a("TypefaceCompat.createFromFontInfo");
                            try {
                                Typeface b5 = t2f.a.b(context, zs4VarArr, 0);
                                Trace.endSection();
                                MappedByteBuffer d2 = d1i.d(os4Var.a, d.a);
                                if (d2 == null || b5 == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    fha fhaVar = new fha(b5, gsh.a(d2));
                                    Trace.endSection();
                                    synchronized (os4Var.c) {
                                        xih xihVar = os4Var.g;
                                        if (xihVar != null) {
                                            xihVar.b(fhaVar);
                                        }
                                    }
                                    os4Var.b();
                                    return;
                                } finally {
                                    int i15 = pwe.a;
                                }
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        synchronized (os4Var.c) {
                            xih xihVar2 = os4Var.g;
                            if (xihVar2 != null) {
                                xihVar2.a(th2);
                            }
                            os4Var.b();
                            return;
                        }
                    }
                }
            case 15:
                Iterator it = ((bv4) obj).n.iterator();
                if (it.hasNext()) {
                    throw ss6.l(it);
                }
                return;
            case 16:
                e T = LaunchActivity.T();
                ((wv4) obj).dismiss();
                if (T == null || (T instanceof cof)) {
                    return;
                }
                T.presentFragment(new cof());
                return;
            case 17:
                aw4 aw4Var = (aw4) obj;
                int i16 = aw4Var.O + 1;
                aw4Var.O = i16;
                int[] c = bw4.c(i16);
                aw4Var.Q = c;
                aw4Var.c(c, 1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                aw4Var.T = ofFloat;
                ofFloat.addUpdateListener(new xv4(aw4Var, objArr2 == true ? 1 : 0));
                aw4Var.T.addListener(new zv4(aw4Var, objArr == true ? 1 : 0));
                aw4Var.T.setDuration(320L);
                aw4Var.T.setInterpolator(h63.h);
                aw4Var.T.start();
                int[] iArr = {2, 3, 4};
                do {
                    i = iArr[Utilities.c.nextInt(3)];
                } while (i == aw4Var.a0);
                aw4Var.a0 = i;
                while (true) {
                    int[] iArr2 = aw4Var.V;
                    if (i2 >= iArr2.length) {
                        ValueAnimator valueAnimator = aw4Var.d0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        aw4Var.d0 = ofFloat2;
                        ofFloat2.addUpdateListener(new xv4(aw4Var, b3));
                        aw4Var.d0.setDuration(300L);
                        ValueAnimator valueAnimator2 = aw4Var.d0;
                        h63 h63Var = h63.g;
                        valueAnimator2.setInterpolator(h63Var);
                        aw4Var.d0.start();
                        ValueAnimator valueAnimator3 = aw4Var.e0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        aw4Var.e0 = ofFloat3;
                        ofFloat3.addUpdateListener(new xv4(aw4Var, b2));
                        aw4Var.e0.addListener(new zv4(aw4Var, b4));
                        aw4Var.e0.setDuration(320L);
                        aw4Var.e0.setInterpolator(h63Var);
                        aw4Var.e0.start();
                        return;
                    }
                    aw4Var.W[i2] = iArr2[i2];
                    if (iArr2[i2] != 0) {
                        iArr2[i2] = i;
                    }
                    i2++;
                }
            case 18:
                ((yy4) obj).b(null);
                return;
            case 19:
                ((bz4) obj).E();
                return;
            case 20:
                rz4 rz4Var = (rz4) obj;
                h01 h01Var = rz4Var.l;
                long uptimeMillis = SystemClock.uptimeMillis();
                h01Var.a = -1L;
                h01Var.b = uptimeMillis;
                if (a.x) {
                    rz4Var.i = true;
                    return;
                } else {
                    rz4Var.d(1, 0);
                    return;
                }
            case 21:
                q63 q63Var = (q63) obj;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                rz4 rz4Var2 = (rz4) q63Var.b;
                h01 h01Var2 = rz4Var2.l;
                if (rz4Var2.m) {
                    long j2 = h01Var2.a;
                    if (j2 < 0) {
                        j = Math.max(300 + uptimeMillis2, h01Var2.b + 1000);
                        h01Var2.a = j;
                    } else {
                        j = j2;
                    }
                } else {
                    h01Var2.getClass();
                    j = 2000 + uptimeMillis2;
                    h01Var2.a = j;
                }
                nm.r(((rz4) q63Var.b).k);
                nm.i3(((rz4) q63Var.b).k, Math.max(0L, j - uptimeMillis2));
                return;
            case 22:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 23:
                p15 p15Var = ((o15) obj).r;
                xt8 xt8Var = new xt8(p15Var.q1, p15Var.a, null, null, null, p15Var.K0);
                xt8Var.D2 = true;
                xt8Var.W1 = true;
                p15Var.q1.showDialog(xt8Var);
                return;
            case 24:
                b25 b25Var = (b25) obj;
                int i17 = b25.U1;
                if (b25Var.L || b25Var.O1 <= 0) {
                    return;
                }
                ValueAnimator valueAnimator4 = b25Var.S1;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                b25Var.S1 = ofFloat4;
                ofFloat4.addUpdateListener(new j64(b25Var, b25Var.O1, new int[1], b4));
                b25Var.S1.setDuration(250L);
                b25Var.S1.setInterpolator(ib.w);
                b25Var.S1.start();
                return;
            case 25:
                ((ol9) ((p77) obj).b).F0();
                return;
            case 26:
                s25 s25Var = (s25) obj;
                Drawable drawable = s25Var.T;
                if (drawable != null && !s25Var.e0) {
                    drawable.setAlpha(yv7.d4);
                }
                s25Var.a.setAlpha(1.0f);
                if (s25Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) s25Var.getParent()).removeView(s25Var);
                }
                Runnable runnable = s25Var.U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 27:
                EditTextBoldCursor editTextBoldCursor = ((n35) obj).q1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                return;
            case 28:
                o4f o4fVar = ((w45) obj).S1;
                if (o4fVar != null) {
                    o4fVar.O(false);
                    return;
                }
                return;
            default:
                ((m45) obj).c();
                return;
        }
    }
}
