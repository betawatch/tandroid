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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ xfb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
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
        nhb nhbVar;
        dhb dhbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.q();
                break;
            case 1:
                if (ohbVar.u2 >= 0) {
                    ah7.e1().edit().putFloat("frontflash_warmth", ohbVar.s.o).putFloat("frontflash_intensity", ohbVar.s.p).apply();
                }
                ohbVar.s.e(0.0f, 240L, null);
                ohbVar.F0.setSelected(false);
                break;
            case 2:
                ohbVar.getClass();
                ohbVar.e(1.0f, true, new xfb(ohbVar, (byte) 5));
                ohbVar.c1.b(true, true);
                break;
            case 3:
                ohbVar.k();
                ohbVar.X1 = false;
                int i2 = ohbVar.c;
                if (ohbVar.L1 == null) {
                    ohbVar.p(true);
                    break;
                } else {
                    ohbVar.x();
                    yfb yfbVar = new yfb(ohbVar, b2);
                    if (ohbVar.I1 == null) {
                        wdb wdbVar = ohbVar.L1;
                        if (wdbVar.K && !wdbVar.v() && !wdbVar.g) {
                            long j = wdbVar.h0;
                            if (j > 0 && !wdbVar.n) {
                                long j2 = (long) ((wdbVar.a0 - wdbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    wdbVar.a0 = (59000.0f / wdbVar.h0) + wdbVar.Z;
                                    arrayList.add(wdbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            wdb g = wdbVar.g();
                                            float f = wdbVar.Z;
                                            float f2 = wdbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + wdbVar.Z;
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
                                ohbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    ohbVar.J1 = new ArrayList();
                                    ohbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < ohbVar.I1.size(); i3 = en4.g(i3, i3, 1, ohbVar.K1)) {
                                        ohbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        ohbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (ohbVar.I1 != null) {
                        ArrayList arrayList2 = ohbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (ohbVar.J1.contains(num)) {
                                wdb wdbVar2 = (wdb) ohbVar.I1.get(num.intValue());
                                wdb wdbVar3 = ohbVar.L1;
                                if (wdbVar3 == wdbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = ohbVar.d1.getText();
                                    ArrayList Y = ah7.s1(i2).m5() ? iw6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = ohbVar.L1.C0;
                                    ArrayList Y2 = ah7.s1(i2).m5() ? iw6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    wdb wdbVar4 = ohbVar.L1;
                                    wdbVar4.k = (TextUtils.equals(wdbVar4.C0, charSequenceArr[i]) && iw6.M(Y, Y2)) ? i : 1;
                                    ohbVar.L1.C0 = new SpannableString(ohbVar.d1.getText());
                                } else if (wdbVar2.C0 == null) {
                                    wdbVar3.k = i;
                                    wdbVar3.C0 = new SpannableString("");
                                }
                                yfbVar.a(wdbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {ohbVar.d1.getText()};
                        ArrayList Y3 = ah7.s1(i2).m5() ? iw6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = ah7.s1(i2).m5() ? iw6.d0(i2).Y(new CharSequence[]{ohbVar.L1.C0}, true, true) : new ArrayList();
                        wdb wdbVar5 = ohbVar.L1;
                        wdbVar5.k = (TextUtils.equals(wdbVar5.C0, charSequenceArr3[0]) && iw6.M(Y3, Y4)) ? false : true;
                        ohbVar.L1.C0 = new SpannableString(ohbVar.d1.getText());
                        yfbVar.a(ohbVar.L1);
                    }
                    long j6 = ygc.h(i2).n;
                    TLRPC.InputPeer inputPeer = ohbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = vh3.m(inputPeer);
                    }
                    ohbVar.L1 = null;
                    ohbVar.w = true;
                    ohbVar.x = j6;
                    ohbVar.D2 = true;
                    ohbVar.m();
                    hwa hwaVar = new hwa(ohbVar, j6, (byte) 6);
                    fhb fhbVar = ohbVar.y;
                    if (fhbVar != null) {
                        fhbVar.c(j6, hwaVar);
                    } else {
                        hwaVar.run();
                    }
                    ah7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                wdb wdbVar6 = ohbVar.L1;
                if (wdbVar6 != null) {
                    wdbVar6.y0 = !wdbVar6.y0;
                    dhb dhbVar2 = ohbVar.Y0;
                    if (dhbVar2 != null) {
                        dhbVar2.u(wdbVar6);
                    }
                    sgb sgbVar = ohbVar.w1;
                    if (sgbVar != null && sgbVar.L0 != null) {
                        while (r7 < ohbVar.w1.L0.getChildCount()) {
                            View childAt = ohbVar.w1.L0.getChildAt(r7);
                            if (childAt instanceof e87) {
                                ((e87) childAt).setupTheme(ohbVar.L1);
                            }
                            r7++;
                        }
                    }
                    ohbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                ohbVar.O();
                break;
            case 6:
                ohbVar.p(true);
                break;
            case 7:
                ohbVar.d = false;
                pl.M3(ohbVar.b);
                if (ohbVar.C0 != null) {
                    if (ohbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(ohbVar.C0.getCameraSession(), false);
                    }
                    ohbVar.u(false);
                }
                dhb dhbVar3 = ohbVar.Y0;
                if (dhbVar3 != null) {
                    dhbVar3.set(null);
                }
                ohbVar.y();
                ohbVar.x();
                File file = ohbVar.H1;
                if (file != null && !ohbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                ohbVar.H1 = null;
                pl.f3(new xfb(ohbVar, (byte) 15), 16L);
                jhb jhbVar = ohbVar.G;
                if (jhbVar != null) {
                    jhbVar.f(false);
                }
                if (ohbVar.y2 != null) {
                    ohbVar.y2 = null;
                }
                ohbVar.m2 = null;
                ohb ohbVar2 = ohb.H2;
                if (ohbVar2 != null) {
                    ohbVar2.p(false);
                }
                ohb.H2 = null;
                nhb nhbVar2 = ohbVar.n;
                if (nhbVar2 != null) {
                    nhbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                beb bebVar = ohbVar.m0;
                if (bebVar != null) {
                    bebVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                chb chbVar = ohbVar.B0;
                if (chbVar != null) {
                    chbVar.b();
                    break;
                }
                break;
            case 8:
                ohbVar.a0(false);
                break;
            case 9:
                ohbVar.B0.setCameraThumb(ohbVar.z());
                tgb tgbVar = ohbVar.C0;
                if (tgbVar != null) {
                    tgbVar.destroy(true, null);
                    pl.D2(ohbVar.C0);
                    chb chbVar2 = ohbVar.B0;
                    if (chbVar2 != null) {
                        chbVar2.setCameraView(null);
                    }
                    ohbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                ohbVar.B0.setCameraThumb(ohbVar.z());
                break;
            case 11:
                ohbVar.B0.setCameraThumb(ohbVar.z());
                break;
            case 12:
                nhb nhbVar3 = ohbVar.n;
                x73 x73Var = ohbVar.a;
                new c41(nhbVar3, x73Var).Q(R.raw.voip_invite, 36, pl.P2(qf6.M0(2131744218, null), wtb.Xc, 0, new igb(ohbVar, (byte) 1), x73Var)).k(true);
                break;
            case 13:
                ohbVar.l0(-1, false, true);
                break;
            case 14:
                ohbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = ohbVar.f;
                if (windowManager != null && (nhbVar = ohbVar.n) != null && nhbVar.getParent() != null) {
                    windowManager.removeView(ohbVar.n);
                    break;
                }
                break;
            case 16:
                ohbVar.d(false);
                ohbVar.n2 = null;
                break;
            case 17:
                if (ohbVar.g0 == 1) {
                    ohbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                kgb kgbVar = ohbVar.e1;
                if (kgbVar != null) {
                    int i5 = -(pl.M(24.0f) + ohbVar.d1.getEditTextHeight());
                    kgbVar.setTranslationY(i5 - (ohbVar.a1 != null ? r0.getContentHeight() - pl.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                ohbVar.e(1.0f, true, new xfb(ohbVar, (byte) 26));
                break;
            case 20:
                chb chbVar3 = ohbVar.B0;
                if (chbVar3 != null) {
                    chbVar3.c.b(ohbVar.E0.E ? (w39) ohbVar.D0.e : null);
                    break;
                }
                break;
            case 21:
                ohbVar.m0(true);
                break;
            case 22:
                ohbVar.r();
                break;
            case 23:
                ehb ehbVar = ohbVar.d1;
                if (ehbVar != null) {
                    ehbVar.m();
                    break;
                }
                break;
            case 24:
                if (ohbVar.h0 == -1 && ohbVar.g0 == 1) {
                    ehb ehbVar2 = ohbVar.d1;
                    if (!ehbVar2.p0 && !ehbVar2.O1) {
                        hyb hybVar = ohbVar.a1;
                        if (!hybVar.Q) {
                            kgb kgbVar2 = ohbVar.e1;
                            if (kgbVar2.N) {
                                kgbVar2.d(false, true);
                                break;
                            } else {
                                ohbVar.l0(0, false, true);
                                sgb sgbVar2 = ohbVar.w1;
                                if (sgbVar2 != null) {
                                    sgbVar2.S0(2);
                                    sgbVar2.j2 = true;
                                    sgbVar2.n0(true);
                                    ohbVar.w1.G0 = true;
                                    break;
                                }
                            }
                        } else {
                            hybVar.Q = false;
                            if (hybVar.F && hybVar.h == null) {
                                hybVar.H = true;
                                ayb aybVar = hybVar.a;
                                if (aybVar != null) {
                                    aybVar.e1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                ohbVar.O1 = true;
                ohbVar.c1.setShareEnabled(false);
                hs3 hs3Var = ohbVar.f1;
                hs3Var.getClass();
                hs3Var.c(qf6.N0("VideoConvertFail"));
                break;
            case 27:
                sfb sfbVar = ohbVar.r0;
                if (sfbVar != null) {
                    sfbVar.dismiss();
                }
                ohbVar.J(2, true);
                break;
            case 28:
                if (!ohbVar.L1.b0 && ohbVar.r0 != null && (dhbVar = ohbVar.Y0) != null) {
                    dhbVar.g(new yfb(ohbVar, b3), dhbVar, ohbVar.x1, ohbVar.A1);
                }
                ohbVar.J(1, true);
                break;
            default:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                break;
        }
    }
}
