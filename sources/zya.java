// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.opengl.Matrix;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zya(n04 n04Var, int i) {
        this.a = (byte) 16;
        this.b = n04Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0387 A[ADDED_TO_REGION, LOOP:1: B:136:0x0387->B:137:0x0389, LOOP_START, PHI: r8
      0x0387: PHI (r8v1 int) = (r8v0 int), (r8v2 int) binds: [B:135:0x0385, B:137:0x0389] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0384  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        int i;
        char c3;
        byte b2 = this.a;
        boolean z4 = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ((gza) obj).onBackPressed();
                break;
            case 1:
                knf knfVar = (knf) obj;
                hqf hqfVar = knfVar.c.s0;
                if (hqfVar != null) {
                    TL_wallet.nftItem nftitem = knfVar.b;
                    if (hqfVar.B()) {
                        hqfVar.e0(hqfVar.w(nftitem));
                        break;
                    }
                }
                break;
            case 2:
                lnf lnfVar = (lnf) obj;
                hqf hqfVar2 = lnfVar.b.s0;
                if (hqfVar2 != null) {
                    hqfVar2.d0(lnfVar.a);
                    break;
                }
                break;
            case 3:
                b2b b2bVar = (b2b) obj;
                b2bVar.m0 = false;
                b2bVar.o0 = false;
                b2bVar.b(b2bVar.d0, b2bVar.e0, b2bVar.f0, b2bVar.g0);
                break;
            case 4:
                ((s1b) obj).invalidateSelf();
                break;
            case 5:
                v1b v1bVar = (v1b) obj;
                u1b u1bVar = v1bVar.L;
                if (u1bVar == null) {
                    char c4 = 2;
                    boolean z5 = true;
                    b = 9;
                    if (Math.abs(v1bVar.d) <= 1.0E-4f && Math.abs(v1bVar.e) <= 1.0E-4f) {
                        z = false;
                        z2 = z5;
                        c = c4;
                        if (v1bVar.K == null ? z2 : z) {
                            for (int i2 = 0; i2 < 6; i2++) {
                                Matrix.multiplyMV(v1bVar.n, 0, v1bVar.c, 0, v1bVar.h[i2], 0);
                                v1bVar.r[i2] = v1bVar.n[c];
                            }
                            Arrays.sort(v1bVar.s, new a11(v1bVar, b));
                            v1bVar.invalidate();
                        }
                        if (!v1bVar.isAttachedToWindow()) {
                            nm.i3(v1bVar.M, 16L);
                            break;
                        }
                    } else {
                        v1bVar.a();
                        z3 = z5;
                        c2 = c4;
                    }
                } else {
                    float[] fArr = u1bVar.h;
                    v1b v1bVar2 = u1bVar.a;
                    if (!u1bVar.e && (i = u1bVar.c) != 0) {
                        if (u1bVar.l) {
                            v1bVar2.a();
                        } else {
                            int F = vs8.F(((t1b) u1bVar.b.get(i - 1)).a);
                            if (F == 1 || F == 2) {
                                char c5 = 2;
                                boolean z6 = true;
                                b = 9;
                                v1bVar2.a();
                                int i3 = u1bVar.f - 1;
                                u1bVar.f = i3;
                                z3 = z6;
                                c2 = c5;
                                if (i3 <= 0) {
                                    u1bVar.b();
                                    z3 = z6;
                                    c2 = c5;
                                }
                            } else if (F == 3) {
                                boolean z7 = true;
                                boolean z8 = 4;
                                b = 9;
                                float pow = 1.0f - ((float) Math.pow(1.0f - (1.0f - (u1bVar.f / u1bVar.g)), 3.0d));
                                float f = 1.0f - pow;
                                if (Math.abs(u1bVar.j * f) > 1.0E-4f || Math.abs(u1bVar.k * f) > 1.0E-4f) {
                                    float[] fArr2 = new float[16];
                                    c3 = 2;
                                    float f2 = u1bVar.j * f;
                                    Objects.requireNonNull(v1bVar2);
                                    v1b.b(1.0f, 0.0f, f2 * 0.96f, fArr2);
                                    v1b.d(fArr2, fArr, fArr);
                                    v1b.b(0.0f, 1.0f, u1bVar.k * f * 0.96f, fArr2);
                                    v1b.d(fArr2, fArr, fArr);
                                } else {
                                    c3 = 2;
                                }
                                float[] fArr3 = u1bVar.i;
                                float[] fArr4 = v1bVar2.c;
                                int i4 = 0;
                                while (i4 < 16) {
                                    float f3 = fArr[i4];
                                    fArr4[i4] = rh4.z(fArr3[i4], f3, pow, f3);
                                    i4++;
                                    z8 = z8 ? 1 : 0;
                                }
                                boolean z9 = z8;
                                float f4 = fArr4[0];
                                float f5 = fArr4[1];
                                float f6 = fArr4[c3 == true ? 1 : 0];
                                float[] fArr5 = new float[3];
                                fArr5[0] = f4;
                                fArr5[1] = f5;
                                fArr5[c3 == true ? 1 : 0] = f6;
                                float f7 = fArr4[z9 ? 1 : 0];
                                float f8 = fArr4[5];
                                float f9 = fArr4[6];
                                float[] fArr6 = new float[3];
                                fArr6[0] = f7;
                                fArr6[1] = f8;
                                fArr6[c3 == true ? 1 : 0] = f9;
                                float[] fArr7 = new float[3];
                                v1b.e(fArr5);
                                v1b.c(fArr5, fArr6, fArr7);
                                v1b.e(fArr7);
                                v1b.c(fArr7, fArr5, fArr6);
                                fArr4[0] = fArr5[0];
                                fArr4[1] = fArr5[1];
                                fArr4[c3 == true ? 1 : 0] = fArr5[c3 == true ? 1 : 0];
                                fArr4[z9 ? 1 : 0] = fArr6[0];
                                fArr4[5] = fArr6[1];
                                fArr4[6] = fArr6[c3 == true ? 1 : 0];
                                fArr4[8] = fArr7[0];
                                fArr4[9] = fArr7[1];
                                fArr4[10] = fArr7[c3 == true ? 1 : 0];
                                int i5 = u1bVar.f - 1;
                                u1bVar.f = i5;
                                z3 = z7;
                                c2 = c3;
                                if (i5 <= 0) {
                                    System.arraycopy(u1bVar.i, 0, v1bVar2.c, 0, 16);
                                    v1bVar2.d = 0.0f;
                                    v1bVar2.e = 0.0f;
                                    u1bVar.b();
                                    z3 = z7;
                                    c2 = c3;
                                }
                            }
                        }
                    }
                    c2 = 2;
                    z3 = true;
                    b = 9;
                }
                z = z3 ? 1 : 0;
                z2 = z3;
                c = c2;
                if (v1bVar.K == null ? z2 : z) {
                }
                if (!v1bVar.isAttachedToWindow()) {
                }
                break;
            case 6:
                ((w1b) obj).invalidate();
                break;
            case 7:
                ((a2b) obj).invalidateSelf();
                break;
            case 8:
                y2b y2bVar = (y2b) obj;
                zya zyaVar = y2bVar.t0;
                cg0[] cg0VarArr = y2bVar.d;
                if (!cg0VarArr[2 - y2bVar.C0].getImageReceiver().B()) {
                    nm.r(zyaVar);
                    nm.i3(zyaVar, 150L);
                    break;
                } else {
                    e2b e2bVar = y2bVar.f0;
                    if (e2bVar != null && e2bVar.b == 1 && y2bVar.isAttachedToWindow()) {
                        nm.r(zyaVar);
                        ValueAnimator valueAnimator = y2bVar.s0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            y2bVar.s0 = null;
                        }
                        int i6 = 1 - y2bVar.C0;
                        y2bVar.C0 = i6;
                        pa9 x = cg0VarArr[2 - i6].getImageReceiver().x();
                        pa9 x2 = cg0VarArr[y2bVar.C0 + 1].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                        y2bVar.h0.e();
                        int i7 = y2bVar.C0 + 1;
                        rpc[] rpcVarArr = y2bVar.g0;
                        rpc rpcVar = (rpc) y2bVar.j0.e();
                        rpcVarArr[i7] = rpcVar;
                        y2bVar.e(i7, rpcVar);
                        y2bVar.g(1, (xpc) y2bVar.i0.e(), true);
                        y2bVar.a();
                        float f10 = y2bVar.C0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f10, f10);
                        y2bVar.s0 = ofFloat;
                        ofFloat.addUpdateListener(new v2b(y2bVar, (byte) 2));
                        y2bVar.s0.addListener(new x2b(y2bVar));
                        y2bVar.s0.setDuration(320L);
                        y2bVar.s0.setInterpolator(h63.h);
                        y2bVar.s0.start();
                        break;
                    }
                }
                break;
            case 9:
                s7b s7bVar = (s7b) obj;
                if (s7bVar.Y != null && s7bVar.e0 != -1) {
                    s7bVar.w1("POSTED_ALIGN");
                    s7bVar.Y.a();
                    break;
                }
                break;
            case 10:
                ((ky4) obj).setPaused(true);
                break;
            case 11:
                ((kca[]) obj)[0].dismiss();
                break;
            case 12:
                e21.u(((h7b) obj).getContext(), ki6.M0(2131744419, null));
                break;
            case 13:
                e21.u(((i7b) obj).getContext(), ki6.M0(2131744419, null));
                break;
            case 14:
                z9b z9bVar = (z9b) obj;
                z9bVar.q0.a(z9bVar.n0.i0, z9bVar.o0.isAttachedToWindow());
                break;
            case 15:
                gab gabVar = (gab) obj;
                if (gabVar.isShowing()) {
                    gabVar.A0(true);
                    break;
                }
                break;
            case 16:
                ((n04) obj).q0(0);
                break;
            case 17:
                pab pabVar = (pab) obj;
                if (!pabVar.x) {
                    pabVar.H = 0.0f;
                    break;
                }
                break;
            case 18:
                sy6.e0(b6f.w0).d(2, null, ((kbb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 19:
                ((cdb) obj).b();
                break;
            case 20:
                pu3 pu3Var = (pu3) obj;
                pu3Var.c(pu3Var.b);
                pu3Var.c = false;
                break;
            case 21:
                ((ohb) obj).run();
                break;
            case 22:
                tm9 tm9Var = (tm9) obj;
                tm9Var.c();
                tm9Var.a(true);
                break;
            case 23:
                ((idb) obj).a(null);
                break;
            case 24:
                ((wab) obj).J();
                break;
            case 25:
                web webVar = (web) obj;
                ArrayList arrayList = webVar.c;
                if (arrayList != null) {
                    webVar.a.d1 = arrayList;
                }
                bf8 bf8Var = webVar.a;
                long j = webVar.b;
                if (bf8Var.f1 != j || bf8Var.d1 != null) {
                    bf8Var.f1 = j;
                    bf8Var.b1();
                    bf8Var.Z0();
                    bf8Var.W0(true);
                    nic nicVar = bf8Var.n0.T0;
                    deb debVar = bf8Var.w1;
                    if (nicVar != null) {
                        debVar.U(nicVar, true);
                        break;
                    } else {
                        nic x3 = debVar.x(j);
                        if (x3 == null) {
                            x3 = debVar.y(j);
                            z4 = true;
                        }
                        debVar.U(x3, z4);
                        break;
                    }
                }
                break;
            case 26:
                ((hd6) obj).e(true);
                break;
            case 27:
                ((cgb) obj).requestLayout();
                break;
            case 28:
                chb chbVar = (chb) obj;
                ym5 ym5Var = chbVar.c;
                if (ym5Var != null) {
                    ym5Var.f(true);
                    chbVar.c = null;
                }
                chbVar.b(false);
                break;
            default:
                ahb ahbVar = (ahb) obj;
                if (ahbVar.w) {
                    ahbVar.I = true;
                    ahbVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ahbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    ahbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    ahbVar.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zya(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
