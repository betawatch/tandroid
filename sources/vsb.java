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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ vsb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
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
        mub mubVar;
        cub cubVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.q();
                break;
            case 1:
                if (nubVar.x2 >= 0) {
                    wp7.g1().edit().putFloat("frontflash_warmth", nubVar.s.o).putFloat("frontflash_intensity", nubVar.s.p).apply();
                }
                nubVar.s.e(0.0f, 240L, null);
                nubVar.I0.setSelected(false);
                break;
            case 2:
                nubVar.getClass();
                nubVar.e(1.0f, true, new vsb(nubVar, (byte) 5));
                nubVar.f1.b(true, true);
                break;
            case 3:
                nubVar.k();
                nubVar.a2 = false;
                int i2 = nubVar.c;
                if (nubVar.O1 == null) {
                    nubVar.p(true);
                    break;
                } else {
                    nubVar.x();
                    wsb wsbVar = new wsb(nubVar, b2);
                    if (nubVar.L1 == null) {
                        vqb vqbVar = nubVar.O1;
                        if (vqbVar.K && !vqbVar.v() && !vqbVar.g) {
                            long j = vqbVar.h0;
                            if (j > 0 && !vqbVar.n) {
                                long j2 = (long) ((vqbVar.a0 - vqbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    vqbVar.a0 = (59000.0f / vqbVar.h0) + vqbVar.Z;
                                    arrayList.add(vqbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            vqb g = vqbVar.g();
                                            float f = vqbVar.Z;
                                            float f2 = vqbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + vqbVar.Z;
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
                                nubVar.L1 = arrayList;
                                if (arrayList != null) {
                                    nubVar.M1 = new ArrayList();
                                    nubVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < nubVar.L1.size(); i3 = cz6.f(i3, i3, 1, nubVar.N1)) {
                                        nubVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        nubVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (nubVar.L1 != null) {
                        ArrayList arrayList2 = nubVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (nubVar.M1.contains(num)) {
                                vqb vqbVar2 = (vqb) nubVar.L1.get(num.intValue());
                                vqb vqbVar3 = nubVar.O1;
                                if (vqbVar3 == vqbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = nubVar.g1.getText();
                                    ArrayList Z = wp7.w1(i2).s5() ? c57.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = nubVar.O1.C0;
                                    ArrayList Z2 = wp7.w1(i2).s5() ? c57.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    vqb vqbVar4 = nubVar.O1;
                                    vqbVar4.k = (TextUtils.equals(vqbVar4.C0, charSequenceArr[i]) && c57.N(Z, Z2)) ? i : 1;
                                    nubVar.O1.C0 = new SpannableString(nubVar.g1.getText());
                                } else if (vqbVar2.C0 == null) {
                                    vqbVar3.k = i;
                                    vqbVar3.C0 = new SpannableString("");
                                }
                                wsbVar.a(vqbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {nubVar.g1.getText()};
                        ArrayList Z3 = wp7.w1(i2).s5() ? c57.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = wp7.w1(i2).s5() ? c57.e0(i2).Z(new CharSequence[]{nubVar.O1.C0}, true, true) : new ArrayList();
                        vqb vqbVar5 = nubVar.O1;
                        vqbVar5.k = (TextUtils.equals(vqbVar5.C0, charSequenceArr3[0]) && c57.N(Z3, Z4)) ? false : true;
                        nubVar.O1.C0 = new SpannableString(nubVar.g1.getText());
                        wsbVar.a(nubVar.O1);
                    }
                    long j6 = aee.h(i2).n;
                    TLRPC.InputPeer inputPeer = nubVar.O1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = cm3.m(inputPeer);
                    }
                    nubVar.O1 = null;
                    nubVar.w = true;
                    nubVar.x = j6;
                    nubVar.G2 = true;
                    nubVar.m();
                    f6a f6aVar = new f6a(nubVar, j6, (byte) 9);
                    eub eubVar = nubVar.y;
                    if (eubVar != null) {
                        eubVar.i(j6, f6aVar);
                    } else {
                        f6aVar.run();
                    }
                    wp7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                vqb vqbVar6 = nubVar.O1;
                if (vqbVar6 != null) {
                    vqbVar6.y0 = !vqbVar6.y0;
                    cub cubVar2 = nubVar.b1;
                    if (cubVar2 != null) {
                        cubVar2.u(vqbVar6);
                    }
                    rtb rtbVar = nubVar.z1;
                    if (rtbVar != null && rtbVar.v0 != null) {
                        while (r7 < nubVar.z1.v0.getChildCount()) {
                            View childAt = nubVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof rg7) {
                                ((rg7) childAt).setupTheme(nubVar.O1);
                            }
                            r7++;
                        }
                    }
                    nubVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                nubVar.O();
                break;
            case 6:
                nubVar.p(true);
                break;
            case 7:
                nubVar.d = false;
                an.P3(nubVar.b);
                if (nubVar.F0 != null) {
                    if (nubVar.U1) {
                        CameraController.getInstance().stopVideoRecording(nubVar.F0.getCameraSession(), false);
                    }
                    nubVar.u(false);
                }
                cub cubVar3 = nubVar.b1;
                if (cubVar3 != null) {
                    cubVar3.set(null);
                }
                nubVar.y();
                nubVar.x();
                File file = nubVar.K1;
                if (file != null && !nubVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                nubVar.K1 = null;
                an.i3(new vsb(nubVar, (byte) 15), 16L);
                iub iubVar = nubVar.J;
                if (iubVar != null) {
                    iubVar.f(false);
                }
                if (nubVar.B2 != null) {
                    nubVar.B2 = null;
                }
                nubVar.p2 = null;
                nub nubVar2 = nub.K2;
                if (nubVar2 != null) {
                    nubVar2.p(false);
                }
                nub.K2 = null;
                mub mubVar2 = nubVar.n;
                if (mubVar2 != null) {
                    mubVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                brb brbVar = nubVar.p0;
                if (brbVar != null) {
                    brbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                bub bubVar = nubVar.E0;
                if (bubVar != null) {
                    bubVar.b();
                    break;
                }
                break;
            case 8:
                nubVar.a0(false);
                break;
            case 9:
                nubVar.E0.setCameraThumb(nubVar.z());
                stb stbVar = nubVar.F0;
                if (stbVar != null) {
                    stbVar.destroy(true, null);
                    an.F2(nubVar.F0);
                    bub bubVar2 = nubVar.E0;
                    if (bubVar2 != null) {
                        bubVar2.setCameraView(null);
                    }
                    nubVar.F0 = null;
                    break;
                }
                break;
            case 10:
                nubVar.E0.setCameraThumb(nubVar.z());
                break;
            case 11:
                nubVar.E0.setCameraThumb(nubVar.z());
                break;
            case 12:
                mub mubVar3 = nubVar.n;
                ta3 ta3Var = nubVar.a;
                new w51(mubVar3, ta3Var).Q(R.raw.voip_invite, 36, an.S2(oo6.M0(2131744031, null), fqd.Rc, 0, new gtb(nubVar, (byte) 1), ta3Var)).k(true);
                break;
            case 13:
                nubVar.l0(-1, false, true);
                break;
            case 14:
                nubVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = nubVar.f;
                if (windowManager != null && (mubVar = nubVar.n) != null && mubVar.getParent() != null) {
                    windowManager.removeView(nubVar.n);
                    break;
                }
                break;
            case 16:
                nubVar.d(false);
                nubVar.q2 = null;
                break;
            case 17:
                if (nubVar.j0 == 1) {
                    nubVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                itb itbVar = nubVar.h1;
                if (itbVar != null) {
                    int i5 = -(an.M(24.0f) + nubVar.g1.getEditTextHeight());
                    itbVar.setTranslationY(i5 - (nubVar.d1 != null ? r0.getContentHeight() - an.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                nubVar.e(1.0f, true, new vsb(nubVar, (byte) 26));
                break;
            case 20:
                bub bubVar3 = nubVar.E0;
                if (bubVar3 != null) {
                    bubVar3.c.b(nubVar.H0.H ? (bf9) nubVar.G0.e : null);
                    break;
                }
                break;
            case 21:
                nubVar.m0(true);
                break;
            case 22:
                nubVar.r();
                break;
            case 23:
                dub dubVar = nubVar.g1;
                if (dubVar != null) {
                    dubVar.m();
                    break;
                }
                break;
            case 24:
                if (nubVar.k0 == -1 && nubVar.j0 == 1) {
                    dub dubVar2 = nubVar.g1;
                    if (!dubVar2.s0 && !dubVar2.R1) {
                        bvd bvdVar = nubVar.d1;
                        if (!bvdVar.T) {
                            itb itbVar2 = nubVar.h1;
                            if (itbVar2.Q) {
                                itbVar2.d(false, true);
                                break;
                            } else {
                                nubVar.l0(0, false, true);
                                rtb rtbVar2 = nubVar.z1;
                                if (rtbVar2 != null) {
                                    rtbVar2.L0(2);
                                    rtbVar2.V1 = true;
                                    rtbVar2.f0(true);
                                    nubVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            bvdVar.T = false;
                            if (bvdVar.I && bvdVar.h == null) {
                                bvdVar.K = true;
                                uud uudVar = bvdVar.a;
                                if (uudVar != null) {
                                    uudVar.d1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                nubVar.R1 = true;
                nubVar.f1.setShareEnabled(false);
                vw3 vw3Var = nubVar.i1;
                vw3Var.getClass();
                vw3Var.c(oo6.N0("VideoConvertFail"));
                break;
            case 27:
                qsb qsbVar = nubVar.u0;
                if (qsbVar != null) {
                    qsbVar.dismiss();
                }
                nubVar.J(2, true);
                break;
            case 28:
                if (!nubVar.O1.b0 && nubVar.u0 != null && (cubVar = nubVar.b1) != null) {
                    cubVar.g(new wsb(nubVar, b3), cubVar, nubVar.A1, nubVar.D1);
                }
                nubVar.J(1, true);
                break;
            default:
                nubVar.j0(false);
                nubVar.i2 = null;
                break;
        }
    }
}
