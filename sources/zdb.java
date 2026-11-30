// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    public /* synthetic */ zdb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02eb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        pfb pfbVar;
        ffb ffbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.q();
                break;
            case 1:
                if (qfbVar.u2 >= 0) {
                    ef7.e1().edit().putFloat("frontflash_warmth", qfbVar.s.o).putFloat("frontflash_intensity", qfbVar.s.p).apply();
                }
                qfbVar.s.e(0.0f, 240L, null);
                qfbVar.F0.setSelected(false);
                break;
            case 2:
                qfbVar.getClass();
                qfbVar.e(1.0f, true, new zdb(qfbVar, (byte) 5));
                qfbVar.c1.b(true, true);
                break;
            case 3:
                qfbVar.k();
                qfbVar.X1 = false;
                int i2 = qfbVar.c;
                if (qfbVar.L1 == null) {
                    qfbVar.p(true);
                    break;
                } else {
                    qfbVar.x();
                    aeb aebVar = new aeb(qfbVar, b2);
                    if (qfbVar.I1 == null) {
                        zbb zbbVar = qfbVar.L1;
                        if (zbbVar.K && !zbbVar.v() && !zbbVar.g) {
                            long j = zbbVar.h0;
                            if (j > 0 && !zbbVar.n) {
                                long j2 = (long) ((zbbVar.a0 - zbbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    zbbVar.a0 = (59000.0f / zbbVar.h0) + zbbVar.Z;
                                    arrayList.add(zbbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            zbb g = zbbVar.g();
                                            float f = zbbVar.Z;
                                            float f2 = zbbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + zbbVar.Z;
                                            g.C0 = "";
                                            j4 += j5;
                                            arrayList.add(g);
                                            j3 = j5;
                                            r7 = r7;
                                            j2 = j2;
                                        }
                                    }
                                }
                                i = r7;
                                qfbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    qfbVar.J1 = new ArrayList();
                                    qfbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < qfbVar.I1.size(); i3 = se4.g(i3, i3, 1, qfbVar.K1)) {
                                        qfbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        qfbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (qfbVar.I1 != null) {
                        ArrayList arrayList2 = qfbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (qfbVar.J1.contains(num)) {
                                zbb zbbVar2 = (zbb) qfbVar.I1.get(num.intValue());
                                zbb zbbVar3 = qfbVar.L1;
                                if (zbbVar3 == zbbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = qfbVar.d1.getText();
                                    ArrayList Y = ef7.s1(i2).l5() ? qu6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = qfbVar.L1.C0;
                                    ArrayList Y2 = ef7.s1(i2).l5() ? qu6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    zbb zbbVar4 = qfbVar.L1;
                                    zbbVar4.k = (TextUtils.equals(zbbVar4.C0, charSequenceArr[i]) && qu6.M(Y, Y2)) ? i : 1;
                                    qfbVar.L1.C0 = new SpannableString(qfbVar.d1.getText());
                                } else if (zbbVar2.C0 == null) {
                                    zbbVar3.k = i;
                                    zbbVar3.C0 = new SpannableString("");
                                }
                                aebVar.a(zbbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {qfbVar.d1.getText()};
                        ArrayList Y3 = ef7.s1(i2).l5() ? qu6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = ef7.s1(i2).l5() ? qu6.d0(i2).Y(new CharSequence[]{qfbVar.L1.C0}, true, true) : new ArrayList();
                        zbb zbbVar5 = qfbVar.L1;
                        zbbVar5.k = (TextUtils.equals(zbbVar5.C0, charSequenceArr3[0]) && qu6.M(Y3, Y4)) ? false : true;
                        qfbVar.L1.C0 = new SpannableString(qfbVar.d1.getText());
                        aebVar.a(qfbVar.L1);
                    }
                    long j6 = wec.h(i2).n;
                    TLRPC.InputPeer inputPeer = qfbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = ig3.m(inputPeer);
                    }
                    qfbVar.L1 = null;
                    qfbVar.w = true;
                    qfbVar.x = j6;
                    qfbVar.D2 = true;
                    qfbVar.m();
                    jua juaVar = new jua(qfbVar, j6, (byte) 6);
                    hfb hfbVar = qfbVar.y;
                    if (hfbVar != null) {
                        hfbVar.c(j6, juaVar);
                    } else {
                        juaVar.run();
                    }
                    ef7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                zbb zbbVar6 = qfbVar.L1;
                if (zbbVar6 != null) {
                    zbbVar6.y0 = !zbbVar6.y0;
                    ffb ffbVar2 = qfbVar.Y0;
                    if (ffbVar2 != null) {
                        ffbVar2.u(zbbVar6);
                    }
                    ueb uebVar = qfbVar.w1;
                    if (uebVar != null && uebVar.H0 != null) {
                        while (r7 < qfbVar.w1.H0.getChildCount()) {
                            View childAt = qfbVar.w1.H0.getChildAt(r7);
                            if (childAt instanceof k67) {
                                ((k67) childAt).setupTheme(qfbVar.L1);
                            }
                            r7++;
                        }
                    }
                    qfbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                qfbVar.O();
                break;
            case 6:
                qfbVar.p(true);
                break;
            case 7:
                qfbVar.d = false;
                hl.L3(qfbVar.b);
                if (qfbVar.C0 != null) {
                    if (qfbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(qfbVar.C0.getCameraSession(), false);
                    }
                    qfbVar.u(false);
                }
                ffb ffbVar3 = qfbVar.Y0;
                if (ffbVar3 != null) {
                    ffbVar3.set(null);
                }
                qfbVar.y();
                qfbVar.x();
                File file = qfbVar.H1;
                if (file != null && !qfbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                qfbVar.H1 = null;
                hl.e3(new zdb(qfbVar, (byte) 15), 16L);
                lfb lfbVar = qfbVar.G;
                if (lfbVar != null) {
                    lfbVar.f(false);
                }
                if (qfbVar.y2 != null) {
                    qfbVar.y2 = null;
                }
                qfbVar.m2 = null;
                qfb qfbVar2 = qfb.H2;
                if (qfbVar2 != null) {
                    qfbVar2.p(false);
                }
                qfb.H2 = null;
                pfb pfbVar2 = qfbVar.n;
                if (pfbVar2 != null) {
                    pfbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                ecb ecbVar = qfbVar.m0;
                if (ecbVar != null) {
                    ecbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                efb efbVar = qfbVar.B0;
                if (efbVar != null) {
                    efbVar.b();
                    break;
                }
                break;
            case 8:
                qfbVar.a0(false);
                break;
            case 9:
                qfbVar.B0.setCameraThumb(qfbVar.z());
                veb vebVar = qfbVar.C0;
                if (vebVar != null) {
                    vebVar.destroy(true, null);
                    hl.C2(qfbVar.C0);
                    efb efbVar2 = qfbVar.B0;
                    if (efbVar2 != null) {
                        efbVar2.setCameraView(null);
                    }
                    qfbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                qfbVar.B0.setCameraThumb(qfbVar.z());
                break;
            case 11:
                qfbVar.B0.setCameraThumb(qfbVar.z());
                break;
            case 12:
                pfb pfbVar3 = qfbVar.n;
                j63 j63Var = qfbVar.a;
                new e31(pfbVar3, j63Var).Q(R.raw.voip_invite, 36, hl.O2(xd6.M0(2131744227, null), xrb.Xc, 0, new keb(qfbVar, (byte) 1), j63Var)).k(true);
                break;
            case 13:
                qfbVar.l0(-1, false, true);
                break;
            case 14:
                qfbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = qfbVar.f;
                if (windowManager != null && (pfbVar = qfbVar.n) != null && pfbVar.getParent() != null) {
                    windowManager.removeView(qfbVar.n);
                    break;
                }
                break;
            case 16:
                qfbVar.d(false);
                qfbVar.n2 = null;
                break;
            case 17:
                if (qfbVar.g0 == 1) {
                    qfbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                meb mebVar = qfbVar.e1;
                if (mebVar != null) {
                    int i5 = -(hl.M(24.0f) + qfbVar.d1.getEditTextHeight());
                    mebVar.setTranslationY(i5 - (qfbVar.a1 != null ? r0.getContentHeight() - hl.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                qfbVar.e(1.0f, true, new zdb(qfbVar, (byte) 26));
                break;
            case 20:
                efb efbVar3 = qfbVar.B0;
                if (efbVar3 != null) {
                    efbVar3.c.b(qfbVar.E0.E ? (b29) qfbVar.D0.e : null);
                    break;
                }
                break;
            case 21:
                qfbVar.m0(true);
                break;
            case 22:
                qfbVar.r();
                break;
            case 23:
                gfb gfbVar = qfbVar.d1;
                if (gfbVar != null) {
                    gfbVar.m();
                    break;
                }
                break;
            case 24:
                if (qfbVar.h0 == -1 && qfbVar.g0 == 1) {
                    gfb gfbVar2 = qfbVar.d1;
                    if (!gfbVar2.p0 && !gfbVar2.O1) {
                        hwb hwbVar = qfbVar.a1;
                        if (!hwbVar.Q) {
                            meb mebVar2 = qfbVar.e1;
                            if (mebVar2.N) {
                                mebVar2.d(false, true);
                                break;
                            } else {
                                qfbVar.l0(0, false, true);
                                ueb uebVar2 = qfbVar.w1;
                                if (uebVar2 != null) {
                                    uebVar2.Q0(2);
                                    uebVar2.f2 = true;
                                    uebVar2.l0(true);
                                    qfbVar.w1.C0 = true;
                                    break;
                                }
                            }
                        } else {
                            hwbVar.Q = false;
                            if (hwbVar.F && hwbVar.h == null) {
                                hwbVar.H = true;
                                bwb bwbVar = hwbVar.a;
                                if (bwbVar != null) {
                                    bwbVar.e1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                qfbVar.O1 = true;
                qfbVar.c1.setShareEnabled(false);
                sq3 sq3Var = qfbVar.f1;
                sq3Var.getClass();
                sq3Var.c(xd6.N0("VideoConvertFail"));
                break;
            case 27:
                udb udbVar = qfbVar.r0;
                if (udbVar != null) {
                    udbVar.dismiss();
                }
                qfbVar.J(2, true);
                break;
            case 28:
                if (!qfbVar.L1.b0 && qfbVar.r0 != null && (ffbVar = qfbVar.Y0) != null) {
                    ffbVar.g(new aeb(qfbVar, b3), ffbVar, qfbVar.x1, qfbVar.A1);
                }
                qfbVar.J(1, true);
                break;
            default:
                qfbVar.j0(false);
                qfbVar.f2 = null;
                break;
        }
    }
}
