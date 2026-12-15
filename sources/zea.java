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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zea(Object obj, byte b) {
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
                ((beb) this.b).a(null);
                return;
            case 1:
                qga qgaVar = (qga) this.b;
                qgaVar.getNotificationCenter().a(qgaVar, rv7.W1);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.Y1);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.X1);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.c2);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.d2);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.e2);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.U1);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.T1);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.a2);
                qgaVar.getNotificationCenter().a(qgaVar, rv7.b2);
                return;
            case 2:
                eq eqVar = (eq) this.b;
                mga mgaVar = (mga) eqVar.a;
                Location location = (Location) eqVar.f;
                if (location != null) {
                    mgaVar.q1(location);
                } else {
                    mgaVar.g1();
                }
                eqVar.c();
                return;
            case 3:
                ((SessionsActivity) this.b).n0();
                return;
            case 4:
                ((yma) this.b).b.R0(1);
                return;
            case 5:
                ((az3) this.b).setVisibility(8);
                return;
            case 6:
                boa boaVar = (boa) this.b;
                az3[] az3VarArr = boaVar.a;
                if (boaVar.b != 1) {
                    for (az3 az3Var : az3VarArr) {
                        vva vvaVar = (vva) az3Var.e;
                        vvaVar.setAlpha(1.0f);
                        vvaVar.setScaleX(1.0f);
                        vvaVar.setScaleY(1.0f);
                        ((vva) az3Var.f).setAlpha(0.0f);
                    }
                    boaVar.F = false;
                    bm.g3(boaVar.H, 4000L);
                    return;
                }
                boaVar.F = !boaVar.F;
                int length = az3VarArr.length;
                while (i2 < length) {
                    az3 az3Var2 = az3VarArr[i2];
                    vva vvaVar2 = (vva) az3Var2.e;
                    vva vvaVar3 = (vva) az3Var2.f;
                    vvaVar2.setPivotX(0.0f);
                    vvaVar3.setPivotX(0.0f);
                    boolean z = boaVar.F;
                    vva vvaVar4 = (vva) az3Var2.e;
                    if (z) {
                        vvaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        vvaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        vvaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        vvaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i2++;
                }
                bm.g3(boaVar.H, 4000L);
                return;
            case 7:
                qsa qsaVar = ((kpa) this.b).H;
                if (qsaVar.F1) {
                    qsaVar.p1(false);
                    return;
                }
                return;
            case 8:
                ((tqa) this.b).a.E1(false);
                return;
            case 9:
                e eVar = ((bra) this.b).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 10:
                ((zea) this.b).run();
                return;
            case 11:
                bsa bsaVar = (bsa) this.b;
                ArrayList arrayList = bsaVar.f;
                if (bsaVar.h) {
                    bsaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((j2a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((j2a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    k2a F1 = bsaVar.y.y1.getMessagesController().F1();
                    ArrayList d = k2a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (dlc.h(i3).p() ? lj7.s1(i3).n4.r2.f() : lj7.s1(i3).n4.q2.f()) || k2a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 12:
                ((csa) this.b).F();
                return;
            case 13:
                ((tsa) this.b).h();
                return;
            case 14:
                bn9 bn9Var = (bn9) this.b;
                synchronized (((ArrayDeque) bn9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) bn9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) bn9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 15:
                uua uuaVar = (uua) this.b;
                if (uuaVar.g) {
                    return;
                }
                if (uuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = uuaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        uuaVar.c(inputsimbinddiagnosticevent);
                        uuaVar.i = null;
                    }
                    uuaVar.j();
                    return;
                }
                uuaVar.i = null;
                uuaVar.d();
                if (uuaVar.b.isEmpty()) {
                    return;
                }
                uuaVar.a();
                return;
            case 16:
                ((mwa) this.b).E();
                return;
            case 17:
                ((kya) this.b).f();
                return;
            case 18:
                ((x0b) this.b).onBackPressed();
                return;
            case 19:
                r0d r0dVar = (r0d) this.b;
                n3d n3dVar = r0dVar.c.p0;
                if (n3dVar != null) {
                    TL_wallet.nftItem nftitem = r0dVar.b;
                    if (n3dVar.B()) {
                        n3dVar.e0(n3dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 20:
                s0d s0dVar = (s0d) this.b;
                n3d n3dVar2 = s0dVar.b.p0;
                if (n3dVar2 != null) {
                    n3dVar2.d0(s0dVar.a);
                    return;
                }
                return;
            case 21:
                q3b q3bVar = (q3b) this.b;
                q3bVar.j0 = false;
                q3bVar.l0 = false;
                q3bVar.b(q3bVar.a0, q3bVar.b0, q3bVar.c0, q3bVar.d0);
                return;
            case 22:
                ((h3b) this.b).invalidateSelf();
                return;
            case 23:
                k3b k3bVar = (k3b) this.b;
                j3b j3bVar = k3bVar.I;
                if (j3bVar != null) {
                    float[] fArr = j3bVar.h;
                    k3b k3bVar2 = j3bVar.a;
                    if (!j3bVar.e && (i = j3bVar.c) != 0) {
                        if (j3bVar.l) {
                            k3bVar2.a();
                        } else {
                            int F = ct8.F(((i3b) j3bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                k3bVar2.a();
                                int i4 = j3bVar.f - 1;
                                j3bVar.f = i4;
                                if (i4 <= 0) {
                                    j3bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (j3bVar.f / j3bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(j3bVar.j * f) > 1.0E-4f || Math.abs(j3bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = j3bVar.j * f;
                                    Objects.requireNonNull(k3bVar2);
                                    k3b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    k3b.d(fArr2, fArr, fArr);
                                    k3b.b(0.0f, 1.0f, j3bVar.k * f * 0.96f, fArr2);
                                    k3b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = j3bVar.i;
                                float[] fArr4 = k3bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = io4.z(fArr3[i5], f3, pow, f3);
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
                                k3b.e(fArr5);
                                k3b.c(fArr5, fArr6, fArr7);
                                k3b.e(fArr7);
                                k3b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = j3bVar.f - 1;
                                j3bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(j3bVar.i, 0, k3bVar2.c, 0, 16);
                                    k3bVar2.d = 0.0f;
                                    k3bVar2.e = 0.0f;
                                    j3bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(k3bVar.d) <= 1.0E-4f && Math.abs(k3bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((k3bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(k3bVar.n, 0, k3bVar.c, 0, k3bVar.h[i2], 0);
                                k3bVar.r[i2] = k3bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(k3bVar.s, new s01(k3bVar, (byte) 8));
                            k3bVar.invalidate();
                        }
                        if (k3bVar.isAttachedToWindow()) {
                            return;
                        }
                        bm.g3(k3bVar.J, 16L);
                        return;
                    }
                    k3bVar.a();
                }
                c3 = c2;
                if ((k3bVar.H == null ? c2 : c3) != 0) {
                }
                if (k3bVar.isAttachedToWindow()) {
                }
                break;
            case 24:
                ((l3b) this.b).invalidate();
                return;
            case 25:
                ((p3b) this.b).invalidateSelf();
                return;
            case 26:
                o4b o4bVar = (o4b) this.b;
                zea zeaVar = o4bVar.q0;
                mf0[] mf0VarArr = o4bVar.d;
                if (!mf0VarArr[2 - o4bVar.z0].getImageReceiver().C()) {
                    bm.r(zeaVar);
                    bm.g3(zeaVar, 150L);
                    return;
                }
                t3b t3bVar = o4bVar.c0;
                if (t3bVar != null && t3bVar.b == 1 && o4bVar.isAttachedToWindow()) {
                    bm.r(zeaVar);
                    ValueAnimator valueAnimator = o4bVar.p0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        o4bVar.p0 = null;
                    }
                    int i7 = 1 - o4bVar.z0;
                    o4bVar.z0 = i7;
                    db9 y = mf0VarArr[2 - i7].getImageReceiver().y();
                    db9 y2 = mf0VarArr[o4bVar.z0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    o4bVar.e0.b();
                    int i8 = o4bVar.z0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = o4bVar.d0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o4bVar.g0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    o4bVar.e(i8, stargiftattributebackdrop);
                    o4bVar.g(1, (TL_stars.starGiftAttributePattern) o4bVar.f0.b(), true);
                    o4bVar.a();
                    float f10 = o4bVar.z0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    o4bVar.p0 = ofFloat;
                    ofFloat.addUpdateListener(new k4b(o4bVar, (byte) 2));
                    o4bVar.p0.addListener(new m4b(o4bVar));
                    o4bVar.p0.setDuration(320L);
                    o4bVar.p0.setInterpolator(f73.h);
                    o4bVar.p0.start();
                    return;
                }
                return;
            case 27:
                j9b j9bVar = (j9b) this.b;
                if (j9bVar.V == null || j9bVar.b0 == -1) {
                    return;
                }
                j9bVar.p1("POSTED_ALIGN");
                j9bVar.V.a();
                return;
            case 28:
                ((gx4) this.b).setPaused(true);
                return;
            default:
                ((fda[]) this.b)[0].dismiss();
                return;
        }
    }
}
