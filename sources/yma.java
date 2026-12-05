// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yma(wy3 wy3Var, int i) {
        this.a = (byte) 27;
        this.b = wy3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ce A[ADDED_TO_REGION, LOOP:1: B:92:0x02ce->B:93:0x02d0, LOOP_START, PHI: r8
      0x02ce: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:91:0x02cc, B:93:0x02d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02fc  */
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
                bqa bqaVar = ((zma) this.b).H;
                if (bqaVar.F1) {
                    bqaVar.p1(false);
                    return;
                }
                return;
            case 1:
                ((hoa) this.b).a.E1(false);
                return;
            case 2:
                e eVar = ((ooa) this.b).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 3:
                ((yma) this.b).run();
                return;
            case 4:
                mpa mpaVar = (mpa) this.b;
                ArrayList arrayList = mpaVar.f;
                if (mpaVar.h) {
                    mpaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < arrayList.size()) {
                        if (((d0a) arrayList.get(i2)).b) {
                            arrayList2.add(Long.valueOf(((d0a) arrayList.get(i2)).a));
                        }
                        i2++;
                    }
                    e0a F1 = mpaVar.y.y1.getMessagesController().F1();
                    ArrayList d = e0a.d(F1.j);
                    int i3 = F1.a;
                    if (arrayList2.size() > (nic.h(i3).p() ? kh7.s1(i3).n4.t2.f() : kh7.s1(i3).n4.s2.f()) || e0a.j(d, arrayList2)) {
                        return;
                    }
                    F1.o(arrayList2);
                    return;
                }
                return;
            case 5:
                ((npa) this.b).F();
                return;
            case 6:
                ((fqa) this.b).h();
                return;
            case 7:
                du9 du9Var = (du9) this.b;
                synchronized (((ArrayDeque) du9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) du9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) du9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 8:
                gsa gsaVar = (gsa) this.b;
                if (gsaVar.g) {
                    return;
                }
                if (gsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = gsaVar.i;
                    if (inputsimbinddiagnosticevent != null) {
                        gsaVar.c(inputsimbinddiagnosticevent);
                        gsaVar.i = null;
                    }
                    gsaVar.j();
                    return;
                }
                gsaVar.i = null;
                gsaVar.d();
                if (gsaVar.b.isEmpty()) {
                    return;
                }
                gsaVar.a();
                return;
            case 9:
                return;
            case 10:
                ((awa) this.b).e();
                return;
            case 11:
                ((mya) this.b).onBackPressed();
                return;
            case 12:
                yxc yxcVar = (yxc) this.b;
                t0d t0dVar = yxcVar.c.p0;
                if (t0dVar != null) {
                    TL_wallet.nftItem nftitem = yxcVar.b;
                    if (t0dVar.B()) {
                        t0dVar.e0(t0dVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                zxc zxcVar = (zxc) this.b;
                t0d t0dVar2 = zxcVar.b.p0;
                if (t0dVar2 != null) {
                    t0dVar2.d0(zxcVar.a);
                    return;
                }
                return;
            case 14:
                c1b c1bVar = (c1b) this.b;
                c1bVar.i0 = false;
                c1bVar.k0 = false;
                c1bVar.a(c1bVar.a0, c1bVar.b0, c1bVar.c0, c1bVar.d0);
                return;
            case 15:
                ((t0b) this.b).invalidateSelf();
                return;
            case 16:
                w0b w0bVar = (w0b) this.b;
                v0b v0bVar = w0bVar.I;
                if (v0bVar != null) {
                    float[] fArr = v0bVar.h;
                    w0b w0bVar2 = v0bVar.a;
                    if (!v0bVar.e && (i = v0bVar.c) != 0) {
                        if (v0bVar.l) {
                            w0bVar2.a();
                        } else {
                            int F = xq8.F(((u0b) v0bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                c = 2;
                                c2 = 1;
                                w0bVar2.a();
                                int i4 = v0bVar.f - 1;
                                v0bVar.f = i4;
                                if (i4 <= 0) {
                                    v0bVar.b();
                                }
                            } else if (F == 3) {
                                c = 2;
                                char c4 = 1;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (v0bVar.f / v0bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(v0bVar.j * f) > 1.0E-4f || Math.abs(v0bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    float f2 = v0bVar.j * f;
                                    Objects.requireNonNull(w0bVar2);
                                    w0b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    w0b.d(fArr2, fArr, fArr);
                                    w0b.b(0.0f, 1.0f, v0bVar.k * f * 0.96f, fArr2);
                                    w0b.d(fArr2, fArr, fArr);
                                }
                                float[] fArr3 = v0bVar.i;
                                float[] fArr4 = w0bVar2.c;
                                int i5 = 0;
                                while (i5 < 16) {
                                    float f3 = fArr[i5];
                                    fArr4[i5] = tg4.A(fArr3[i5], f3, pow, f3);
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
                                w0b.e(fArr5);
                                w0b.c(fArr5, fArr6, fArr7);
                                w0b.e(fArr7);
                                w0b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[c2] = fArr5[c2];
                                fArr4[2] = fArr5[2];
                                fArr4[4] = fArr6[0];
                                fArr4[5] = fArr6[c2];
                                fArr4[6] = fArr6[2];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[c2];
                                fArr4[10] = fArr7[2];
                                int i6 = v0bVar.f - 1;
                                v0bVar.f = i6;
                                if (i6 <= 0) {
                                    System.arraycopy(v0bVar.i, 0, w0bVar2.c, 0, 16);
                                    w0bVar2.d = 0.0f;
                                    w0bVar2.e = 0.0f;
                                    v0bVar.b();
                                }
                            }
                        }
                    }
                    c = 2;
                    c2 = 1;
                } else {
                    c = 2;
                    c2 = 1;
                    if (Math.abs(w0bVar.d) <= 1.0E-4f && Math.abs(w0bVar.e) <= 1.0E-4f) {
                        c3 = 0;
                        if ((w0bVar.H == null ? c2 : c3) != 0) {
                            while (i2 < 6) {
                                Matrix.multiplyMV(w0bVar.n, 0, w0bVar.c, 0, w0bVar.h[i2], 0);
                                w0bVar.r[i2] = w0bVar.n[c];
                                i2++;
                            }
                            Arrays.sort(w0bVar.s, new i01(w0bVar, (byte) 8));
                            w0bVar.invalidate();
                        }
                        if (w0bVar.isAttachedToWindow()) {
                            return;
                        }
                        pl.f3(w0bVar.J, 16L);
                        return;
                    }
                    w0bVar.a();
                }
                c3 = c2;
                if ((w0bVar.H == null ? c2 : c3) != 0) {
                }
                if (w0bVar.isAttachedToWindow()) {
                }
                break;
            case 17:
                ((x0b) this.b).invalidate();
                return;
            case 18:
                ((b1b) this.b).invalidateSelf();
                return;
            case 19:
                z1b z1bVar = (z1b) this.b;
                yma ymaVar = z1bVar.p0;
                bf0[] bf0VarArr = z1bVar.d;
                if (!bf0VarArr[2 - z1bVar.y0].getImageReceiver().C()) {
                    pl.r(ymaVar);
                    pl.f3(ymaVar, 150L);
                    return;
                }
                f1b f1bVar = z1bVar.b0;
                if (f1bVar != null && f1bVar.b == 1 && z1bVar.isAttachedToWindow()) {
                    pl.r(ymaVar);
                    ValueAnimator valueAnimator = z1bVar.o0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        z1bVar.o0 = null;
                    }
                    int i7 = 1 - z1bVar.y0;
                    z1bVar.y0 = i7;
                    u89 y = bf0VarArr[2 - i7].getImageReceiver().y();
                    u89 y2 = bf0VarArr[z1bVar.y0 + 1].getImageReceiver().y();
                    if (y2 != null && y != null) {
                        y2.P(false, y.p());
                    }
                    z1bVar.d0.b();
                    int i8 = z1bVar.y0 + 1;
                    TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = z1bVar.c0;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) z1bVar.f0.b();
                    stargiftattributebackdropArr[i8] = stargiftattributebackdrop;
                    z1bVar.e(i8, stargiftattributebackdrop);
                    z1bVar.g(1, (TL_stars.starGiftAttributePattern) z1bVar.e0.b(), true);
                    z1bVar.a();
                    float f10 = z1bVar.y0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                    z1bVar.o0 = ofFloat;
                    ofFloat.addUpdateListener(new w1b(z1bVar, (byte) 2));
                    z1bVar.o0.addListener(new y1b(z1bVar));
                    z1bVar.o0.setDuration(320L);
                    z1bVar.o0.setInterpolator(j63.h);
                    z1bVar.o0.start();
                    return;
                }
                return;
            case 20:
                t6b t6bVar = (t6b) this.b;
                if (t6bVar.V == null || t6bVar.b0 == -1) {
                    return;
                }
                t6bVar.o1("POSTED_ALIGN");
                t6bVar.V.a();
                return;
            case 21:
                ((jw4) this.b).setPaused(true);
                return;
            case 22:
                ((aba[]) this.b)[0].dismiss();
                return;
            case 23:
                l11.u(((h6b) this.b).getContext(), ag6.M0(2131744564, null));
                return;
            case 24:
                l11.u(((i6b) this.b).getContext(), ag6.M0(2131744564, null));
                return;
            case 25:
                c9b c9bVar = (c9b) this.b;
                c9bVar.n0.a(c9bVar.k0.f0, c9bVar.l0.isAttachedToWindow());
                return;
            case 26:
                m9b m9bVar = (m9b) this.b;
                if (m9bVar.isShowing()) {
                    m9bVar.z0(true);
                    return;
                }
                return;
            case 27:
                ((wy3) this.b).o0(0);
                return;
            case 28:
                w9b w9bVar = (w9b) this.b;
                if (w9bVar.x) {
                    return;
                }
                w9bVar.E = 0.0f;
                return;
            default:
                sw6.d0(nic.t0).d(2, null, ((qab) this.b).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
        }
    }

    public /* synthetic */ yma(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
