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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;

    public /* synthetic */ zrb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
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
        ptb ptbVar;
        gtb gtbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.q();
                break;
            case 1:
                if (qtbVar.x2 >= 0) {
                    ep7.e1().edit().putFloat("frontflash_warmth", qtbVar.s.o).putFloat("frontflash_intensity", qtbVar.s.p).apply();
                }
                qtbVar.s.e(0.0f, 240L, null);
                qtbVar.I0.setSelected(false);
                break;
            case 2:
                qtbVar.getClass();
                qtbVar.e(1.0f, true, new zrb(qtbVar, (byte) 5));
                qtbVar.f1.b(true, true);
                break;
            case 3:
                qtbVar.k();
                qtbVar.a2 = false;
                int i2 = qtbVar.c;
                if (qtbVar.O1 == null) {
                    qtbVar.p(true);
                    break;
                } else {
                    qtbVar.x();
                    asb asbVar = new asb(qtbVar, b2);
                    if (qtbVar.L1 == null) {
                        aqb aqbVar = qtbVar.O1;
                        if (aqbVar.K && !aqbVar.v() && !aqbVar.g) {
                            long j = aqbVar.h0;
                            if (j > 0 && !aqbVar.n) {
                                long j2 = (long) ((aqbVar.a0 - aqbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    aqbVar.a0 = (59000.0f / aqbVar.h0) + aqbVar.Z;
                                    arrayList.add(aqbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            aqb g = aqbVar.g();
                                            float f = aqbVar.Z;
                                            float f2 = aqbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + aqbVar.Z;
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
                                qtbVar.L1 = arrayList;
                                if (arrayList != null) {
                                    qtbVar.M1 = new ArrayList();
                                    qtbVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < qtbVar.L1.size(); i3 = ny6.e(i3, i3, 1, qtbVar.N1)) {
                                        qtbVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        qtbVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (qtbVar.L1 != null) {
                        ArrayList arrayList2 = qtbVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (qtbVar.M1.contains(num)) {
                                aqb aqbVar2 = (aqb) qtbVar.L1.get(num.intValue());
                                aqb aqbVar3 = qtbVar.O1;
                                if (aqbVar3 == aqbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = qtbVar.g1.getText();
                                    ArrayList Y = ep7.s1(i2).m5() ? l47.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = qtbVar.O1.C0;
                                    ArrayList Y2 = ep7.s1(i2).m5() ? l47.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    aqb aqbVar4 = qtbVar.O1;
                                    aqbVar4.k = (TextUtils.equals(aqbVar4.C0, charSequenceArr[i]) && l47.M(Y, Y2)) ? i : 1;
                                    qtbVar.O1.C0 = new SpannableString(qtbVar.g1.getText());
                                } else if (aqbVar2.C0 == null) {
                                    aqbVar3.k = i;
                                    aqbVar3.C0 = new SpannableString("");
                                }
                                asbVar.a(aqbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {qtbVar.g1.getText()};
                        ArrayList Y3 = ep7.s1(i2).m5() ? l47.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = ep7.s1(i2).m5() ? l47.d0(i2).Y(new CharSequence[]{qtbVar.O1.C0}, true, true) : new ArrayList();
                        aqb aqbVar5 = qtbVar.O1;
                        aqbVar5.k = (TextUtils.equals(aqbVar5.C0, charSequenceArr3[0]) && l47.M(Y3, Y4)) ? false : true;
                        qtbVar.O1.C0 = new SpannableString(qtbVar.g1.getText());
                        asbVar.a(qtbVar.O1);
                    }
                    long j6 = ztc.h(i2).n;
                    TLRPC.InputPeer inputPeer = qtbVar.O1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = gl3.m(inputPeer);
                    }
                    qtbVar.O1 = null;
                    qtbVar.w = true;
                    qtbVar.x = j6;
                    qtbVar.G2 = true;
                    qtbVar.m();
                    hw9 hw9Var = new hw9(qtbVar, j6, (byte) 11);
                    itb itbVar = qtbVar.y;
                    if (itbVar != null) {
                        itbVar.i(j6, hw9Var);
                    } else {
                        hw9Var.run();
                    }
                    ep7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                aqb aqbVar6 = qtbVar.O1;
                if (aqbVar6 != null) {
                    aqbVar6.y0 = !aqbVar6.y0;
                    gtb gtbVar2 = qtbVar.b1;
                    if (gtbVar2 != null) {
                        gtbVar2.u(aqbVar6);
                    }
                    vsb vsbVar = qtbVar.z1;
                    if (vsbVar != null && vsbVar.v0 != null) {
                        while (r7 < qtbVar.z1.v0.getChildCount()) {
                            View childAt = qtbVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof dg7) {
                                ((dg7) childAt).setupTheme(qtbVar.O1);
                            }
                            r7++;
                        }
                    }
                    qtbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                qtbVar.O();
                break;
            case 6:
                qtbVar.p(true);
                break;
            case 7:
                qtbVar.d = false;
                cm.N3(qtbVar.b);
                if (qtbVar.F0 != null) {
                    if (qtbVar.U1) {
                        CameraController.getInstance().stopVideoRecording(qtbVar.F0.getCameraSession(), false);
                    }
                    qtbVar.u(false);
                }
                gtb gtbVar3 = qtbVar.b1;
                if (gtbVar3 != null) {
                    gtbVar3.set(null);
                }
                qtbVar.y();
                qtbVar.x();
                File file = qtbVar.K1;
                if (file != null && !qtbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                qtbVar.K1 = null;
                cm.g3(new zrb(qtbVar, (byte) 15), 16L);
                mtb mtbVar = qtbVar.J;
                if (mtbVar != null) {
                    mtbVar.f(false);
                }
                if (qtbVar.B2 != null) {
                    qtbVar.B2 = null;
                }
                qtbVar.p2 = null;
                qtb qtbVar2 = qtb.K2;
                if (qtbVar2 != null) {
                    qtbVar2.p(false);
                }
                qtb.K2 = null;
                ptb ptbVar2 = qtbVar.n;
                if (ptbVar2 != null) {
                    ptbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                ylb ylbVar = qtbVar.p0;
                if (ylbVar != null) {
                    ylbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                ftb ftbVar = qtbVar.E0;
                if (ftbVar != null) {
                    ftbVar.b();
                    break;
                }
                break;
            case 8:
                qtbVar.a0(false);
                break;
            case 9:
                qtbVar.E0.setCameraThumb(qtbVar.z());
                wsb wsbVar = qtbVar.F0;
                if (wsbVar != null) {
                    wsbVar.destroy(true, null);
                    cm.E2(qtbVar.F0);
                    ftb ftbVar2 = qtbVar.E0;
                    if (ftbVar2 != null) {
                        ftbVar2.setCameraView(null);
                    }
                    qtbVar.F0 = null;
                    break;
                }
                break;
            case 10:
                qtbVar.E0.setCameraThumb(qtbVar.z());
                break;
            case 11:
                qtbVar.E0.setCameraThumb(qtbVar.z());
                break;
            case 12:
                ptb ptbVar3 = qtbVar.n;
                y93 y93Var = qtbVar.a;
                new d51(ptbVar3, y93Var).Q(R.raw.voip_invite, 36, cm.Q2(on6.M0(2131744102, null), j6c.Rc, 0, new lsb(qtbVar, (byte) 1), y93Var)).k(true);
                break;
            case 13:
                qtbVar.l0(-1, false, true);
                break;
            case 14:
                qtbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = qtbVar.f;
                if (windowManager != null && (ptbVar = qtbVar.n) != null && ptbVar.getParent() != null) {
                    windowManager.removeView(qtbVar.n);
                    break;
                }
                break;
            case 16:
                qtbVar.d(false);
                qtbVar.q2 = null;
                break;
            case 17:
                if (qtbVar.j0 == 1) {
                    qtbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                nsb nsbVar = qtbVar.h1;
                if (nsbVar != null) {
                    int i5 = -(cm.M(24.0f) + qtbVar.g1.getEditTextHeight());
                    nsbVar.setTranslationY(i5 - (qtbVar.d1 != null ? r0.getContentHeight() - cm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                qtbVar.e(1.0f, true, new zrb(qtbVar, (byte) 26));
                break;
            case 20:
                ftb ftbVar3 = qtbVar.E0;
                if (ftbVar3 != null) {
                    ftbVar3.c.b(qtbVar.H0.H ? (ne9) qtbVar.G0.d : null);
                    break;
                }
                break;
            case 21:
                qtbVar.m0(true);
                break;
            case 22:
                qtbVar.r();
                break;
            case 23:
                htb htbVar = qtbVar.g1;
                if (htbVar != null) {
                    htbVar.m();
                    break;
                }
                break;
            case 24:
                if (qtbVar.k0 == -1 && qtbVar.j0 == 1) {
                    htb htbVar2 = qtbVar.g1;
                    if (!htbVar2.s0 && !htbVar2.R1) {
                        fbc fbcVar = qtbVar.d1;
                        if (!fbcVar.T) {
                            nsb nsbVar2 = qtbVar.h1;
                            if (nsbVar2.Q) {
                                nsbVar2.d(false, true);
                                break;
                            } else {
                                qtbVar.l0(0, false, true);
                                vsb vsbVar2 = qtbVar.z1;
                                if (vsbVar2 != null) {
                                    vsbVar2.L0(2);
                                    vsbVar2.T1 = true;
                                    vsbVar2.f0(true);
                                    qtbVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            fbcVar.T = false;
                            if (fbcVar.I && fbcVar.h == null) {
                                fbcVar.K = true;
                                zac zacVar = fbcVar.a;
                                if (zacVar != null) {
                                    zacVar.e0(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                qtbVar.R1 = true;
                qtbVar.f1.setShareEnabled(false);
                vv3 vv3Var = qtbVar.i1;
                vv3Var.getClass();
                vv3Var.c(on6.N0("VideoConvertFail"));
                break;
            case 27:
                urb urbVar = qtbVar.u0;
                if (urbVar != null) {
                    urbVar.dismiss();
                }
                qtbVar.J(2, true);
                break;
            case 28:
                if (!qtbVar.O1.b0 && qtbVar.u0 != null && (gtbVar = qtbVar.b1) != null) {
                    gtbVar.g(new asb(qtbVar, b3), gtbVar, qtbVar.A1, qtbVar.D1);
                }
                qtbVar.J(1, true);
                break;
            default:
                qtbVar.j0(false);
                qtbVar.i2 = null;
                break;
        }
    }
}
