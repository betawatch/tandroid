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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    public /* synthetic */ wfb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02e5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        mhb mhbVar;
        chb chbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                nhbVar.q();
                break;
            case 1:
                if (nhbVar.u2 >= 0) {
                    yg7.e1().edit().putFloat("frontflash_warmth", nhbVar.s.o).putFloat("frontflash_intensity", nhbVar.s.p).apply();
                }
                nhbVar.s.e(0.0f, 240L, null);
                nhbVar.F0.setSelected(false);
                break;
            case 2:
                nhbVar.getClass();
                nhbVar.e(1.0f, true, new wfb(nhbVar, (byte) 5));
                nhbVar.c1.b(true, true);
                break;
            case 3:
                nhbVar.k();
                nhbVar.X1 = false;
                int i2 = nhbVar.c;
                if (nhbVar.L1 == null) {
                    nhbVar.p(true);
                    break;
                } else {
                    nhbVar.x();
                    yfb yfbVar = new yfb(nhbVar, b2);
                    if (nhbVar.I1 == null) {
                        vdb vdbVar = nhbVar.L1;
                        if (vdbVar.K && !vdbVar.v() && !vdbVar.g) {
                            long j = vdbVar.h0;
                            if (j > 0 && !vdbVar.n) {
                                long j2 = (long) ((vdbVar.a0 - vdbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    vdbVar.a0 = (59000.0f / vdbVar.h0) + vdbVar.Z;
                                    arrayList.add(vdbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            vdb g = vdbVar.g();
                                            float f = vdbVar.Z;
                                            float f2 = vdbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + vdbVar.Z;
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
                                nhbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    nhbVar.J1 = new ArrayList();
                                    nhbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < nhbVar.I1.size(); i3 = ig4.g(i3, i3, 1, nhbVar.K1)) {
                                        nhbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        nhbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (nhbVar.I1 != null) {
                        ArrayList arrayList2 = nhbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (nhbVar.J1.contains(num)) {
                                vdb vdbVar2 = (vdb) nhbVar.I1.get(num.intValue());
                                vdb vdbVar3 = nhbVar.L1;
                                if (vdbVar3 == vdbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = nhbVar.d1.getText();
                                    ArrayList Y = yg7.s1(i2).k5() ? gw6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = nhbVar.L1.C0;
                                    ArrayList Y2 = yg7.s1(i2).k5() ? gw6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    vdb vdbVar4 = nhbVar.L1;
                                    vdbVar4.k = (TextUtils.equals(vdbVar4.C0, charSequenceArr[i]) && gw6.M(Y, Y2)) ? i : 1;
                                    nhbVar.L1.C0 = new SpannableString(nhbVar.d1.getText());
                                } else if (vdbVar2.C0 == null) {
                                    vdbVar3.k = i;
                                    vdbVar3.C0 = new SpannableString("");
                                }
                                yfbVar.a(vdbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {nhbVar.d1.getText()};
                        ArrayList Y3 = yg7.s1(i2).k5() ? gw6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = yg7.s1(i2).k5() ? gw6.d0(i2).Y(new CharSequence[]{nhbVar.L1.C0}, true, true) : new ArrayList();
                        vdb vdbVar5 = nhbVar.L1;
                        vdbVar5.k = (TextUtils.equals(vdbVar5.C0, charSequenceArr3[0]) && gw6.M(Y3, Y4)) ? false : true;
                        nhbVar.L1.C0 = new SpannableString(nhbVar.d1.getText());
                        yfbVar.a(nhbVar.L1);
                    }
                    long j6 = xgc.h(i2).n;
                    TLRPC.InputPeer inputPeer = nhbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = uh3.m(inputPeer);
                    }
                    nhbVar.L1 = null;
                    nhbVar.w = true;
                    nhbVar.x = j6;
                    nhbVar.D2 = true;
                    nhbVar.m();
                    gwa gwaVar = new gwa(nhbVar, j6, (byte) 6);
                    ehb ehbVar = nhbVar.y;
                    if (ehbVar != null) {
                        ehbVar.c(j6, gwaVar);
                    } else {
                        gwaVar.run();
                    }
                    yg7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                vdb vdbVar6 = nhbVar.L1;
                if (vdbVar6 != null) {
                    vdbVar6.y0 = !vdbVar6.y0;
                    chb chbVar2 = nhbVar.Y0;
                    if (chbVar2 != null) {
                        chbVar2.u(vdbVar6);
                    }
                    rgb rgbVar = nhbVar.w1;
                    if (rgbVar != null && rgbVar.L0 != null) {
                        while (r7 < nhbVar.w1.L0.getChildCount()) {
                            View childAt = nhbVar.w1.L0.getChildAt(r7);
                            if (childAt instanceof c87) {
                                ((c87) childAt).setupTheme(nhbVar.L1);
                            }
                            r7++;
                        }
                    }
                    nhbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                nhbVar.O();
                break;
            case 6:
                nhbVar.p(true);
                break;
            case 7:
                nhbVar.d = false;
                ol.L3(nhbVar.b);
                if (nhbVar.C0 != null) {
                    if (nhbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(nhbVar.C0.getCameraSession(), false);
                    }
                    nhbVar.u(false);
                }
                chb chbVar3 = nhbVar.Y0;
                if (chbVar3 != null) {
                    chbVar3.set(null);
                }
                nhbVar.y();
                nhbVar.x();
                File file = nhbVar.H1;
                if (file != null && !nhbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                nhbVar.H1 = null;
                ol.e3(new wfb(nhbVar, (byte) 16), 16L);
                ihb ihbVar = nhbVar.G;
                if (ihbVar != null) {
                    ihbVar.f(false);
                }
                if (nhbVar.y2 != null) {
                    nhbVar.y2 = null;
                }
                nhbVar.m2 = null;
                nhb nhbVar2 = nhb.H2;
                if (nhbVar2 != null) {
                    nhbVar2.p(false);
                }
                nhb.H2 = null;
                mhb mhbVar2 = nhbVar.n;
                if (mhbVar2 != null) {
                    mhbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                aeb aebVar = nhbVar.m0;
                if (aebVar != null) {
                    aebVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                bhb bhbVar = nhbVar.B0;
                if (bhbVar != null) {
                    bhbVar.b();
                    break;
                }
                break;
            case 8:
                nhbVar.a0(false);
                break;
            case 9:
                nhbVar.B0.setCameraThumb(nhbVar.z());
                sgb sgbVar = nhbVar.C0;
                if (sgbVar != null) {
                    sgbVar.destroy(true, null);
                    ol.C2(nhbVar.C0);
                    bhb bhbVar2 = nhbVar.B0;
                    if (bhbVar2 != null) {
                        bhbVar2.setCameraView(null);
                    }
                    nhbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                nhbVar.B0.setCameraThumb(nhbVar.z());
                break;
            case 11:
                nhbVar.B0.setCameraThumb(nhbVar.z());
                break;
            case 12:
                mhb mhbVar3 = nhbVar.n;
                w73 w73Var = nhbVar.a;
                new b41(mhbVar3, w73Var).Q(R.raw.voip_invite, 36, ol.O2(of6.M0(2131744221, null), wtb.Xc, 0, new hgb(nhbVar, (byte) 2), w73Var)).k(true);
                break;
            case 13:
                nhbVar.l0(-1, false, true);
                break;
            case 14:
                nhbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = nhbVar.f;
                if (windowManager != null && (mhbVar = nhbVar.n) != null && mhbVar.getParent() != null) {
                    windowManager.removeView(nhbVar.n);
                    break;
                }
                break;
            case 17:
                nhbVar.d(false);
                nhbVar.n2 = null;
                break;
            case 18:
                if (nhbVar.g0 == 1) {
                    nhbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                jgb jgbVar = nhbVar.e1;
                if (jgbVar != null) {
                    int i5 = -(ol.M(24.0f) + nhbVar.d1.getEditTextHeight());
                    jgbVar.setTranslationY(i5 - (nhbVar.a1 != null ? r0.getContentHeight() - ol.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                nhbVar.e(1.0f, true, new wfb(nhbVar, (byte) 27));
                break;
            case 21:
                bhb bhbVar3 = nhbVar.B0;
                if (bhbVar3 != null) {
                    bhbVar3.c.b(nhbVar.E0.E ? (v39) nhbVar.D0.e : null);
                    break;
                }
                break;
            case 22:
                nhbVar.m0(true);
                break;
            case 23:
                nhbVar.r();
                break;
            case 24:
                dhb dhbVar = nhbVar.d1;
                if (dhbVar != null) {
                    dhbVar.m();
                    break;
                }
                break;
            case 25:
                if (nhbVar.h0 == -1 && nhbVar.g0 == 1) {
                    dhb dhbVar2 = nhbVar.d1;
                    if (!dhbVar2.p0 && !dhbVar2.O1) {
                        hyb hybVar = nhbVar.a1;
                        if (!hybVar.Q) {
                            jgb jgbVar2 = nhbVar.e1;
                            if (jgbVar2.N) {
                                jgbVar2.d(false, true);
                                break;
                            } else {
                                nhbVar.l0(0, false, true);
                                rgb rgbVar2 = nhbVar.w1;
                                if (rgbVar2 != null) {
                                    rgbVar2.S0(2);
                                    rgbVar2.j2 = true;
                                    rgbVar2.n0(true);
                                    nhbVar.w1.G0 = true;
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
            case 26:
                nhbVar.O1 = true;
                nhbVar.c1.setShareEnabled(false);
                gs3 gs3Var = nhbVar.f1;
                gs3Var.getClass();
                gs3Var.c(of6.N0("VideoConvertFail"));
                break;
            case 28:
                rfb rfbVar = nhbVar.r0;
                if (rfbVar != null) {
                    rfbVar.dismiss();
                }
                nhbVar.J(2, true);
                break;
            default:
                if (!nhbVar.L1.b0 && nhbVar.r0 != null && (chbVar = nhbVar.Y0) != null) {
                    chbVar.g(new yfb(nhbVar, b3), chbVar, nhbVar.x1, nhbVar.A1);
                }
                nhbVar.J(1, true);
                break;
        }
    }
}
