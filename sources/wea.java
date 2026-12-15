// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.location.Location;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0259 A[ADDED_TO_REGION, LOOP:1: B:72:0x0259->B:73:0x025b, LOOP_START, PHI: r10
      0x0259: PHI (r10v5 int) = (r10v0 int), (r10v6 int) binds: [B:71:0x0257, B:73:0x025b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0256  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        char c2;
        char c3;
        int i;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((ydb) this.b).a(null);
                return;
            case 1:
                nga ngaVar = (nga) this.b;
                ngaVar.getNotificationCenter().a(ngaVar, ov7.W1);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.Y1);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.X1);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.c2);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.d2);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.e2);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.U1);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.T1);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.a2);
                ngaVar.getNotificationCenter().a(ngaVar, ov7.b2);
                return;
            case 2:
                eq eqVar = (eq) this.b;
                jga jgaVar = (jga) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    jgaVar.q1(location);
                } else {
                    jgaVar.g1();
                }
                eqVar.c();
                return;
            case 3:
                ((SessionsActivity) this.b).n0();
                return;
            case 4:
                ((vma) this.b).b.R0(1);
                return;
            case 5:
                ((yy3) this.b).setVisibility(8);
                return;
            case 6:
                yna ynaVar = (yna) this.b;
                yy3[] yy3VarArr = ynaVar.a;
                if (ynaVar.b != 1) {
                    for (yy3 yy3Var : yy3VarArr) {
                        sva svaVar = (sva) yy3Var.e;
                        svaVar.setAlpha(1.0f);
                        svaVar.setScaleX(1.0f);
                        svaVar.setScaleY(1.0f);
                        ((sva) yy3Var.f).setAlpha(0.0f);
                    }
                    ynaVar.F = false;
                    bm.g3(ynaVar.H, 4000L);
                    return;
                }
                ynaVar.F = !ynaVar.F;
                int length = yy3VarArr.length;
                while (i2 < length) {
                    yy3 yy3Var2 = yy3VarArr[i2];
                    sva svaVar2 = (sva) yy3Var2.e;
                    sva svaVar3 = (sva) yy3Var2.f;
                    svaVar2.setPivotX(0.0f);
                    svaVar3.setPivotX(0.0f);
                    boolean z = ynaVar.F;
                    sva svaVar4 = (sva) yy3Var2.e;
                    if (z) {
                        svaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        svaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        svaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        svaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i2++;
                }
                bm.g3(ynaVar.H, 4000L);
                return;
            case 7:
                nsa nsaVar = ((hpa) this.b).H;
                if (nsaVar.F1) {
                    nsaVar.p1(false);
                    return;
                }
                return;
            case 8:
                ((qqa) this.b).a.E1(false);
                return;
            case 9:
                e eVar = ((xqa) this.b).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 10:
                ((wea) this.b).run();
                return;
            case 11:
                yra yraVar = (yra) this.b;
                ArrayList arrayList = yraVar.f;
                if (yraVar.h) {
                    yraVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((g2a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((g2a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    h2a F1 = yraVar.y.y1.getMessagesController().F1();
                    ArrayList d = h2a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (wkc.h(i3).p() ? ij7.s1(i3).n4.r2.f() : ij7.s1(i3).n4.q2.f()) || h2a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 12:
                ((zra) this.b).F();
                return;
            case 13:
                ((qsa) this.b).h();
                return;
            case 14:
                ym9 ym9Var = (ym9) this.b;
                synchronized (((ArrayDeque) ym9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) ym9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) ym9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 15:
                rua ruaVar = (rua) this.b;
                if (ruaVar.g) {
                    return;
                }
                if (ruaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = ruaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        ruaVar.c(inputsimbinddiagnosticevent);
                        ruaVar.i = null;
                    }
                    ruaVar.j();
                    return;
                }
                ruaVar.i = null;
                ruaVar.d();
                if (ruaVar.b.isEmpty()) {
                    return;
                }
                ruaVar.a();
                return;
            case 16:
                ((jwa) this.b).E();
                return;
            case 17:
                ((hya) this.b).e();
                return;
            case 18:
                ((u0b) this.b).onBackPressed();
                return;
            case 19:
                i0d i0dVar = (i0d) this.b;
                e3d e3dVar = i0dVar.c.p0;
                if (e3dVar != null) {
                    TL_wallet.nftItem nftitem = i0dVar.b;
                    if (e3dVar.B()) {
                        e3dVar.e0(e3dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 20:
                j0d j0dVar = (j0d) this.b;
                e3d e3dVar2 = j0dVar.b.p0;
                if (e3dVar2 != null) {
                    e3dVar2.d0(j0dVar.a);
                    return;
                }
                return;
            case 21:
                n3b n3bVar = (n3b) this.b;
                n3bVar.j0 = false;
                n3bVar.l0 = false;
                n3bVar.b(n3bVar.a0, n3bVar.b0, n3bVar.c0, n3bVar.d0);
                return;
            case 22:
                ((e3b) this.b).invalidateSelf();
                return;
            case 23:
                h3b h3bVar = (h3b) this.b;
                g3b g3bVar = h3bVar.I;
                if (g3bVar != null) {
                    float[] fArr = g3bVar.h;
                    h3b h3bVar2 = g3bVar.a;
                    if (!g3bVar.e && (i = g3bVar.c) != 0) {
                        if (g3bVar.l) {
                            h3bVar2.a();
                        } else {
                            int F = zs8.F(((f3b) g3bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                h3bVar2.a();
                                int i4 = g3bVar.f - 1;
                                g3bVar.f = i4;
                                if (i4 <= 0) {
                                    g3bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (g3bVar.f / g3bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(g3bVar.j * f) > 1.0E-4f || Math.abs(g3bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = g3bVar.j * f;
                                    Objects.requireNonNull(h3bVar2);
                                    h3b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    h3b.d(fArr2, fArr, fArr);
                                    h3b.b(0.0f, 1.0f, g3bVar.k * f * 0.96f, fArr2);
                                    h3b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = g3bVar.i;
                                float[] fArr4 = h3bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = go4.z(fArr3[i5], f3, pow, f3);
                                    i5++;
                                    c4 = c4;
                                }
                                c2 = c4;
                                float f4 = fArr4[0];
                                float f5 = fArr4[c2];
                                float f6 = fArr4[2];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[c2] = f5;
                                fArr5[2] = f6;
                                float f7 = fArr4[4];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[c2] = f8;
                                fArr6[2] = f9;
                                float[] fArr7 = new float[3];
                                h3b.e(fArr5);
                                h3b.c(fArr5, fArr6, fArr7);
                                h3b.e(fArr7);
                                h3b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = g3bVar.f - 1;
                                g3bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(g3bVar.i, 0, h3bVar2.c, 0, 16);
                                    h3bVar2.d = 0.0f;
                                    h3bVar2.e = 0.0f;
                                    g3bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(h3bVar.d) <= 1.0E-4f && Math.abs(h3bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((h3bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(h3bVar.n, 0, h3bVar.c, 0, h3bVar.h[i2], 0);
                                h3bVar.r[i2] = h3bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(h3bVar.s, new s01(h3bVar, (byte) 8));
                            h3bVar.invalidate();
                        }
                        if (h3bVar.isAttachedToWindow()) {
                            return;
                        }
                        bm.g3(h3bVar.J, 16L);
                        return;
                    }
                    h3bVar.a();
                }
                c3 = c2;
                if ((h3bVar.H == null ? c2 : c3) != 0) {
                }
                if (h3bVar.isAttachedToWindow()) {
                }
                break;
            case 24:
                ((i3b) this.b).invalidate();
                return;
            case 25:
                ((m3b) this.b).invalidateSelf();
                return;
            case 26:
                l4b l4bVar = (l4b) this.b;
                wea weaVar = l4bVar.q0;
                mf0[] mf0VarArr = l4bVar.d;
                if (!mf0VarArr[2 - l4bVar.z0].getImageReceiver().C()) {
                    bm.r(weaVar);
                    bm.g3(weaVar, 150L);
                    return;
                }
                q3b q3bVar = l4bVar.c0;
                if (q3bVar != null && q3bVar.b == 1 && l4bVar.isAttachedToWindow()) {
                    bm.r(weaVar);
                    ValueAnimator valueAnimator = l4bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l4bVar.p0 = null;
                    }
                    int i7 = 1 - l4bVar.z0;
                    l4bVar.z0 = i7;
                    ab9 y = mf0VarArr[2 - i7].getImageReceiver().y();
                    ab9 y2 = mf0VarArr[l4bVar.z0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    l4bVar.e0.b();
                    int i8 = l4bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = l4bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) l4bVar.g0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    l4bVar.e(i8, stargiftattributebackdrop);
                    l4bVar.g(1, (TL_stars.starGiftAttributePattern) l4bVar.f0.b(), true);
                    l4bVar.a();
                    float f10 = l4bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    l4bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new h4b(l4bVar, (byte) 2));
                    l4bVar.p0.addListener(new j4b(l4bVar));
                    l4bVar.p0.setDuration(320L);
                    l4bVar.p0.setInterpolator(f73.h);
                    l4bVar.p0.start();
                    return;
                }
                return;
            case 27:
                g9b g9bVar = (g9b) this.b;
                if (g9bVar.V == null || g9bVar.b0 == -1) {
                    return;
                }
                g9bVar.p1("POSTED_ALIGN");
                g9bVar.V.a();
                return;
            case 28:
                ((ex4) this.b).setPaused(true);
                return;
            default:
                ((cda[]) this.b)[0].dismiss();
                return;
        }
    }
}
